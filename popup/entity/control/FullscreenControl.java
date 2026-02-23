package com.xunmeng.pinduoduo.popup.entity.control;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class FullscreenControl {
    public static final int ACTIVITY_WINDOW = 1;
    public static final int DIALOG_WINDOW = 2;
    public static final int NO_NEW_WINDOW = 0;
    @SerializedName("new_window")
    private int newWindow = 0;

    public boolean isActivityWindow() {
        if (this.newWindow == 1) {
            return true;
        }
        return false;
    }

    public boolean isDialogWindow() {
        if (this.newWindow == 2) {
            return true;
        }
        return false;
    }

    public boolean isNewWindow() {
        int i = this.newWindow;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public void setNewWindow(int i) {
        this.newWindow = i;
    }

    public int getNewWindow() {
        return this.newWindow;
    }
}
