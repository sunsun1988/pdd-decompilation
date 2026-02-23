package com.xunmeng.pinduoduo.wallet.common.util;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g {
    private static com.xunmeng.pinduoduo.mmkv.a b;

    public static com.xunmeng.pinduoduo.mmkv.a a() {
        if (b == null) {
            b = com.xunmeng.pinduoduo.ag.a.d("PDD.Wallet", false, "Wallet");
        }
        return b;
    }
}
