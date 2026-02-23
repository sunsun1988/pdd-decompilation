package com.xunmeng.pinduoduo.app_widget.stub.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.pushsdk.a;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class StubCornerMark {
    @SerializedName("corner_mark_pic")
    private String cornerMarkPic;
    @SerializedName("shake_status")
    private int shakeStatus;

    public String getCornerMarkPic() {
        if (TextUtils.isEmpty(this.cornerMarkPic)) {
            return a.d;
        }
        return this.cornerMarkPic;
    }

    public boolean isShake() {
        if (this.shakeStatus == 1 && !TextUtils.isEmpty(this.cornerMarkPic)) {
            return true;
        }
        return false;
    }

    public void setCornerMarkPic(String str) {
        this.cornerMarkPic = str;
    }

    public void setShakeStatus(int i) {
        this.shakeStatus = i;
    }

    public int getShakeStatus() {
        return this.shakeStatus;
    }
}
