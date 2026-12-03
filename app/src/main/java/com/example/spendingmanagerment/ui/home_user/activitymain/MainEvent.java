package com.example.spendingmanagerment.ui.home_user.activitymain;


public final class MainEvent {
    public enum Type {
        EXPORT_PICKER,
        CONFIRM_CLEAR,
        MESSAGE
    }



    public final Type type;
    public final int messageRes;
    public final int count;



    public MainEvent(Type type, int messageRes, int count) {
        this.type = type;
        this.messageRes = messageRes;
        this.count = count;
    }
}
