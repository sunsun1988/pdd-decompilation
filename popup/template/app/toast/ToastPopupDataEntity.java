package com.xunmeng.pinduoduo.popup.template.app.toast;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.interfaces.n;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ToastPopupDataEntity implements n {
    public static int DURATION_LONG = 1;
    public static int DURATION_SHORT = 0;
    public static int LOCATION_BOTTOM = 0;
    public static int LOCATION_CENTER = 1;
    public static int LOCATION_TOP = 2;
    @SerializedName("toast_duration")
    private int toastDuration = DURATION_SHORT;
    @SerializedName("toast_location")
    private int toastLocation = LOCATION_CENTER;
    @SerializedName("toast_text")
    private String toastText;

    @Override // com.xunmeng.pinduoduo.interfaces.n
    public boolean checkValid() {
        return !TextUtils.isEmpty(this.toastText);
    }

    public int getLocation() {
        return this.toastLocation;
    }

    public int getTime() {
        return this.toastDuration;
    }

    public String getToastText() {
        return this.toastText;
    }
}
