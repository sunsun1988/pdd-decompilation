package com.xunmeng.pinduoduo.wallet.common.card.auth;

import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BioAuthInfo implements Serializable {
    public boolean needReopenFingerprint;
    public String payToken;
    public String verifyTip;

    public String toString() {
        return "BioAuthInfo{verifyTip=" + this.verifyTip + ", needReopenFingerprint=" + this.needReopenFingerprint + ", payToken=" + this.payToken + '}';
    }
}
