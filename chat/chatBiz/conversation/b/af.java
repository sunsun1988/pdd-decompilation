package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b;

import com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.an;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class af {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10103a;

    public static com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d b(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f10103a, true, 21354);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d) c.b;
        }
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.A()) {
            int g = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(str);
            if (g == 2) {
                return new com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.m(str);
            }
            if (g == 8) {
                return new an(str);
            }
            if (g == 0) {
                return new com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.a(str);
            }
            if (g == 1) {
                return new com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.ab(str);
            }
            if (g == 6) {
                return new com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.aj(str);
            }
            if (g == 7) {
                return new com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.e(str);
            }
            if (g != 9) {
                return null;
            }
            return new com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.f(str);
        }
        return ag.b().c(str);
    }
}
