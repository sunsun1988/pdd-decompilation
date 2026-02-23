package com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu;

import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10568a;
    public static volatile Boolean b;

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f10568a, true, 5140);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (b == null) {
            b = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_set_scroll_show_5830", true));
        }
        return p.g(b);
    }
}
