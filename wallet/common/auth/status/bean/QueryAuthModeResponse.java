package com.xunmeng.pinduoduo.wallet.common.auth.status.bean;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class QueryAuthModeResponse implements Serializable {
    @SerializedName("biom_contract_status")
    private String biometricStatus;

    public boolean isBiometricAvailable() {
        String str = this.biometricStatus;
        if (str != null && TextUtils.equals("1", str)) {
            return true;
        }
        return false;
    }
}
