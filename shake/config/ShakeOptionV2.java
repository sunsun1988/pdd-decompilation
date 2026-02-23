package com.xunmeng.pinduoduo.shake.config;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ShakeOptionV2 {
    @SerializedName("ab")
    private String ab;
    @SerializedName("algorithm")
    private String algorithm = "PDD_SHAKE_ALGORITHM";
    @SerializedName("sensitivity")
    private int sensitivity;

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.ab) && !com.xunmeng.pinduoduo.apollo.a.l().s(this.ab, false)) {
            return false;
        }
        return true;
    }

    public String getAb() {
        return this.ab;
    }

    public String getAlgorithm() {
        return this.algorithm;
    }

    public int getSensitivity() {
        return this.sensitivity;
    }
}
