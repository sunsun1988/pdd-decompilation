package com.xunmeng.pinduoduo.chat.service.init.oninit;

import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static void a() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mark_logistics_read_when_cold_start_5620", true)) {
            return;
        }
        final String h = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(7);
        if (com.aimi.android.common.auth.b.K() && com.xunmeng.pinduoduo.chat.datasdk.sync.b.b(h)) {
            com.xunmeng.pinduoduo.chat.newChat.init.g.a();
            if (!com.xunmeng.pinduoduo.chat.sync.b.b.y().g("mark_read_logistics_new_chat_key_v2")) {
                m.b.i(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(h).k()).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(h) { // from class: com.xunmeng.pinduoduo.chat.service.init.oninit.c

                    /* renamed from: a  reason: collision with root package name */
                    private final String f12841a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.f12841a).u(((Conversation) obj).getUid());
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12841a = h;
                    }
                });
                com.xunmeng.pinduoduo.chat.sync.b.b.y().putBoolean("mark_read_logistics_new_chat_key_v2", true);
            }
        }
    }
}
