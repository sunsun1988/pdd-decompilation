package com.xunmeng.pinduoduo.wallet.pay.internal.c;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static int a() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.apollo.a.l().I().e("pinduoduo_android.wallet_config_live_window_top_margin", "50"));
    }

    public static boolean b() {
        return AbTest.instance().isFlowControl("ab_wallet_pay_enable_sign_type_all_pay_requests_6100", true);
    }

    public static boolean c() {
        return AbTest.instance().isFlowControl("ab_wallet_pay_use_balance_args_6200", false);
    }

    public static boolean d() {
        return AbTest.instance().isFlowControl("ab_wallet_pay_promotion_not_support_combine_6200", false);
    }
}
