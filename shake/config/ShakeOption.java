package com.xunmeng.pinduoduo.shake.config;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ShakeOption {
    @SerializedName("ab")
    private String ab;
    @SerializedName("sensitivity")
    private int sensitivity = 13;

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.ab) && !com.xunmeng.pinduoduo.apollo.a.l().s(this.ab, false)) {
            return false;
        }
        return true;
    }

    public String getAb() {
        return this.ab;
    }

    public int getSensitive() {
        return this.sensitivity;
    }
}
