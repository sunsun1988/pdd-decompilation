package com.xunmeng.pinduoduo.app_push_base;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private static final boolean c = AbTest.instance().isFlowControl("ab_notification_add_logo_5580", false);
    private static final boolean d = AbTest.instance().isFlowControl("ab_disable_system_banner_for_vivo11_5630", false);

    public static boolean a() {
        return c;
    }

    public static boolean b() {
        return d;
    }
}
