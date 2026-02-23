package com.xunmeng.pinduoduo.wallet.c;

import com.xunmeng.core.config.Configuration;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    public static String a() {
        return com.xunmeng.pinduoduo.wallet.common.util.a.a("real_name_info");
    }

    public static String b() {
        return com.xunmeng.pinduoduo.wallet.common.util.a.a("recharge_result");
    }

    public static String c() {
        return Configuration.getInstance().getConfiguration("wallet.bank_card_detail_lego_url", com.xunmeng.pinduoduo.wallet.common.util.a.c());
    }
}
