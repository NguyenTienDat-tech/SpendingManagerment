# 💰 Spending Management App – Ứng dụng quản lý chi tiêu cá nhân

Ứng dụng Android native hỗ trợ ghi chép thu nhập và chi tiêu hằng ngày, phân loại giao dịch theo danh mục và theo dõi thu chi bằng biểu đồ trực quan. Ứng dụng được phát triển bằng **Java và XML**, lưu dữ liệu cục bộ bằng **Room Database**.

---

## 🚀 Chức năng chính

- Ghi chép **thu nhập** và **chi tiêu** hằng ngày.
- **Thêm, sửa, xóa giao dịch** với ngày, số tiền, danh mục, tài khoản và ghi chú.
- Phân loại theo danh mục: **Lương, Kinh doanh, Đầu tư, Khoản vay, Thuê nhà, Khác**.
- Ghi nhận tài khoản: **Tiền mặt, Ngân hàng, MB Bank, Viettel Money, Khác**.
- Xem danh sách và tổng thu, tổng chi, chênh lệch thu chi theo **ngày hoặc tháng**.
- Hiển thị **biểu đồ tròn** thống kê thu nhập hoặc chi tiêu theo danh mục.
- Xuất toàn bộ giao dịch ra file **Excel (.xlsx)**.

---

## 🛠 Công nghệ sử dụng

- **Android Native (Java, XML)** – phát triển ứng dụng và giao diện.
- **MVVM, ViewModel, LiveData** – tổ chức code và quản lý trạng thái giao diện.
- **SavedStateHandle** – lưu trạng thái bộ lọc và bản nháp giao dịch.
- **Room Database** – lưu trữ và truy vấn dữ liệu giao dịch cục bộ.
- **Hilt** – quản lý và cung cấp dependency.
- **ExecutorService** – xử lý ghi dữ liệu và thao tác file trên luồng nền.
- **MPAndroidChart** – hiển thị biểu đồ thống kê.
- **Navigation Component** – điều hướng giữa các màn hình.
- **View Binding, Material Components, RecyclerView** – xây dựng giao diện và danh sách giao dịch.
- **JUnit, AndroidX Test, Espresso** – kiểm thử logic, database và giao diện.

---

## 📸 Screenshots

Ảnh chụp trực tiếp từ ứng dụng trên điện thoại Android thực tế. Thanh điều hướng gồm **Giao dịch**, **Thống kê** và **Thêm**.

Tại thời điểm chụp, ngày và tháng đang chọn chưa có giao dịch, nên tổng thu chi bằng **0 đ** và màn hình thống kê hiển thị trạng thái trống. Các ảnh biểu mẫu được chụp trước khi nhập hoặc lưu giao dịch.

### 📋 Danh sách giao dịch

| **Giao dịch theo ngày** | **Giao dịch theo tháng** |
| :---: | :---: |
| <img src="images/giao_dich_ngay.png" alt="Màn hình giao dịch theo ngày trên điện thoại khi chưa có giao dịch" width="280"> | <img src="images/giao_dich_thang.png" alt="Màn hình giao dịch theo tháng trên điện thoại với tổng thu chi bằng 0 đ" width="280"> |

### ✍️ Thêm giao dịch

| **Thêm thu nhập** | **Thêm chi tiêu** |
| :---: | :---: |
| <img src="images/them_thu.png" alt="Biểu mẫu thêm giao dịch thu nhập" width="280"> | <img src="images/them_chi.png" alt="Biểu mẫu thêm giao dịch chi tiêu" width="280"> |

### 📊 Thống kê thu chi

Chọn **Ngày/Tháng** và **Thu nhập/Chi tiêu** để xem thống kê. Biểu đồ theo danh mục được hiển thị khi kỳ đã chọn có giao dịch phù hợp.

| **Thống kê chi tiêu** | **Thống kê thu nhập** |
| :---: | :---: |
| <img src="images/thong_ke_chi.png" alt="Thống kê chi tiêu theo tháng trên điện thoại khi chưa có giao dịch" width="280"> | <img src="images/thong_ke_thu.png" alt="Thống kê thu nhập theo tháng trên điện thoại khi chưa có giao dịch" width="280"> |

### 📂 Xuất báo cáo Excel

Chọn **Thêm → Xuất Excel**, chọn nơi lưu file `Transactions.xlsx`, sau đó nhấn **Lưu**. Menu **Thêm** hiện chỉ có chức năng xuất Excel.

| **Menu xuất Excel** | **Chọn nơi lưu file Excel** |
| :---: | :---: |
| <img src="images/menu_du_lieu.png" alt="Menu Thêm trên điện thoại chỉ có mục Xuất Excel" width="280"> | <img src="images/xuat_excel.png" alt="Hộp thoại Android chọn nơi lưu file Transactions.xlsx trên điện thoại" width="280"> |

---

## ▶️ Cách chạy

### 1. Clone repository

```bash
git clone https://github.com/NguyenTienDat-tech/SpendingManagerment.git
cd SpendingManagerment
```

### 2. Chuẩn bị môi trường

- **Android Studio** hỗ trợ Android Gradle Plugin **9.1.1**.
- **JDK 21** theo cấu hình Gradle daemon của dự án.
- **Android SDK Platform API 36.1**.
- Thiết bị hoặc máy ảo chạy **Android 8.0 (API 26)** trở lên.
- Kết nối Internet cho lần đồng bộ và tải thư viện đầu tiên.

### 3. Chạy ứng dụng

1. Mở thư mục dự án trong **Android Studio**.
2. Cấu hình đường dẫn Android SDK trên máy.
3. Chọn **Sync Project with Gradle Files**.
4. Chọn module **app** và thiết bị/máy ảo.
5. Nhấn **Run ▶️** để chạy ứng dụng.

### 4. Build APK

Chạy tại thư mục gốc dự án trên Windows PowerShell:

```powershell
.\gradlew.bat :app:assembleDebug
```

File APK được tạo tại:

```text
app/build/outputs/apk/debug/app-debug.apk
```

Trên macOS/Linux, dùng `./gradlew` thay cho `.\gradlew.bat`.

---

## 📖 Hướng dẫn sử dụng

1. **Giao dịch:** chọn ngày/tháng để xem danh sách và tổng thu chi; nhấn **+** để thêm giao dịch.
2. **Thêm giao dịch:** chọn Thu nhập/Chi tiêu, nhập số tiền, ngày, danh mục, tài khoản và ghi chú, sau đó nhấn **Lưu**.
3. **Sửa hoặc xóa:** nhấn vào giao dịch đã có để chỉnh sửa hoặc xóa sau khi xác nhận.
4. **Thống kê:** chọn Thu nhập/Chi tiêu và kỳ cần xem để hiển thị biểu đồ theo danh mục.
5. **Xuất Excel:** chọn **Thêm → Xuất Excel**, sau đó chọn nơi lưu file `Transactions.xlsx`.

Số tiền sử dụng đơn vị **VND**, là số nguyên từ **1 đến 999.999.999.999**. Danh mục và tài khoản là thông tin bắt buộc.

---

## 📂 Cấu trúc mã nguồn

```text
app/src/main/java/com/example/spendingmanagerment/
├── core/
│   ├── base/           # Sự kiện giao diện
│   └── utils/          # Xử lý ngày, tiền tệ, danh mục và tài khoản
├── data/
│   ├── local/          # Room Database, DAO, Entity và xử lý Excel
│   └── repository/     # Truy cập dữ liệu giao dịch và xuất Excel
└── ui/
    ├── application/    # Khởi tạo ứng dụng
    └── home_user/
        ├── activitymain/
        ├── transaction/
        ├── addtransaction/
        └── stats/
```

---

## 🧪 Kiểm thử

Chạy unit test:

```powershell
.\gradlew.bat :app:testDebugUnitTest
```

Kiểm tra bằng Android Lint:

```powershell
.\gradlew.bat :app:lintDebug
```

Chạy kiểm thử trên thiết bị hoặc máy ảo đang kết nối:

```powershell
.\gradlew.bat :app:connectedDebugAndroidTest
```
