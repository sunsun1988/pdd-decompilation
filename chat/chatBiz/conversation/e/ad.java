package com.xunmeng.pinduoduo.chat.chatBiz.conversation.e;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ad {
    private static volatile Boolean b;

    private static boolean c() {
        if (b == null) {
            b = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_use_elder_conversation_5850", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(b);
    }

    public static boolean a() {
        if (c()) {
            return com.aimi.android.common.auth.b.S();
        }
        return false;
    }
}
