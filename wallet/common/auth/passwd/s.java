package com.xunmeng.pinduoduo.wallet.common.auth.passwd;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class s {
    public static com.xunmeng.pinduoduo.wallet.common.network.g a(String str, String str2) {
        return b(1, str, str2);
    }

    private static com.xunmeng.pinduoduo.wallet.common.network.g b(int i, String str, String str2) {
        return new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100038).c("pay_biz_type", Integer.valueOf(i)).c("biz_id", str).c("bind_id", str2);
    }
}
