package com.example.spendingmanagerment.data.local.excel;

import com.example.spendingmanagerment.core.utils.DateUtils;
import com.example.spendingmanagerment.data.local.entity.TransactionEntity;
import java.io.IOException;
import java.io.FilterOutputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.inject.Inject;

public class TransactionExcel {
    private static final String[] HEADERS = {"ID", "Type", "Category", "Account", "Note", "Date", "Amount"};
    private static final String XML = "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
    private static final String SHEET_NS = "http://schemas.openxmlformats.org/spreadsheetml/2006/main";
    private static final int MAX_ROWS = 50_000;



    @Inject public TransactionExcel() { }



    public void write(OutputStream output, List<TransactionEntity> transactions) throws IOException {
        if (transactions.size() > MAX_ROWS) {
            throw new IOException("Too many rows");
        }

        try (ZipOutputStream zip = new ZipOutputStream(new FilterOutputStream(output) {
            @Override public void close() throws IOException { flush(); }
        })) {
            entry(zip, "[Content_Types].xml", XML + "<Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\">"
                    + "<Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/>"
                    + "<Default Extension=\"xml\" ContentType=\"application/xml\"/>"
                    + "<Override PartName=\"/xl/workbook.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml\"/>"
                    + "<Override PartName=\"/xl/worksheets/sheet1.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml\"/></Types>");
            entry(zip, "_rels/.rels", XML + "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">"
                    + "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"xl/workbook.xml\"/></Relationships>");
            entry(zip, "xl/workbook.xml", XML + "<workbook xmlns=\"" + SHEET_NS + "\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\">"
                    + "<sheets><sheet name=\"Transactions\" sheetId=\"1\" r:id=\"rId1\"/></sheets></workbook>");
            entry(zip, "xl/_rels/workbook.xml.rels", XML + "<Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">"
                    + "<Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet\" Target=\"worksheets/sheet1.xml\"/></Relationships>");
            zip.putNextEntry(new ZipEntry("xl/worksheets/sheet1.xml"));
            writeXml(zip, XML + "<worksheet xmlns=\"" + SHEET_NS + "\"><sheetData><row r=\"1\">");
            for (int column = 0; column < HEADERS.length; column++) cell(zip, column, 1, HEADERS[column], false);
            writeXml(zip, "</row>");
            int row = 2;
            for (TransactionEntity transaction : transactions) {
                writeXml(zip, "<row r=\"" + row + "\">");
                cell(zip, 0, row, Long.toString(transaction.id), false);
                cell(zip, 1, row, transaction.type, false);
                cell(zip, 2, row, transaction.category, false);
                cell(zip, 3, row, transaction.account, false);
                cell(zip, 4, row, transaction.note, false);
                cell(zip, 5, row, DateUtils.fromMillis(transaction.date).toString(), false);
                cell(zip, 6, row, Long.toString(transaction.amount), true);
                writeXml(zip, "</row>");
                row++;
            }
            writeXml(zip, "</sheetData></worksheet>");
            zip.closeEntry();
        }
    }

    private static void entry(ZipOutputStream zip, String name, String content) throws IOException {
        zip.putNextEntry(new ZipEntry(name));
        writeXml(zip, content);
        zip.closeEntry();
    }

    private static void cell(OutputStream output, int column, int row, String value, boolean numeric) throws IOException {
        String reference = String.valueOf((char) ('A' + column)) + row;
        writeXml(output, numeric ? "<c r=\"" + reference + "\"><v>" + value + "</v></c>"
                : "<c r=\"" + reference + "\" t=\"inlineStr\"><is><t xml:space=\"preserve\">" + escape(value) + "</t></is></c>");
    }

    private static String escape(String value) {
        StringBuilder clean = new StringBuilder();
        value.codePoints().filter(c -> c == 9 || c == 10 || c == 13 || c >= 32 && c <= 0xD7FF
                || c >= 0xE000 && c <= 0xFFFD || c >= 0x10000 && c <= 0x10FFFF).forEach(clean::appendCodePoint);
        return clean.toString().replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\r", "&#13;");
    }

    private static void writeXml(OutputStream output, String xml) throws IOException {
        output.write(xml.getBytes(StandardCharsets.UTF_8));
    }
}
