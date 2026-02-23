package com.xunmeng.pinduoduo.chat.mallsdk.c;

import android.text.TextUtils;
import com.orm.a;
import com.xunmeng.pinduoduo.chat.mallsdk.b.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static void a() {
        com.orm.a.a().d(b.c(), new a.InterfaceC0117a() { // from class: com.xunmeng.pinduoduo.chat.mallsdk.c.a.1
            @Override // com.orm.a.InterfaceC0117a
            public void a(String str) {
                if (TextUtils.equals(str, b.c())) {
                    com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("MallDbInitHelper", "onDbCreated resetMallChatSeqId");
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.a.b(1, 0L);
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.a.a.b(11, 0L);
                }
            }
        });
    }
}
