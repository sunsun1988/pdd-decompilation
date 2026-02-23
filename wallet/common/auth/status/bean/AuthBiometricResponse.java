package com.xunmeng.pinduoduo.wallet.common.auth.status.bean;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class AuthBiometricResponse implements Serializable {
    @SerializedName("biometric_id_re_contract")
    private String needReopen;
    @SerializedName("pay_token")
    public String token;

    public boolean isNeedReopen() {
        return l.R("1", this.needReopen);
    }
}
