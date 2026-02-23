package com.xunmeng.pinduoduo.chat.service.init.oninit;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    public static void a() {
        String h = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(6);
        if (com.aimi.android.common.auth.b.K() && com.xunmeng.pinduoduo.chat.datasdk.sync.b.b(h)) {
            com.xunmeng.pinduoduo.chat.newChat.init.g.a();
            if (TextUtils.isEmpty(com.xunmeng.pinduoduo.chat.sync.b.b.y().b("moments_fts_init_key"))) {
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(h).n(m.b.i(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.a(h).k()).n(f.f12842a).k());
                com.xunmeng.pinduoduo.chat.sync.b.b.y().putString("moments_fts_init_key", "true");
            }
        }
    }
}
