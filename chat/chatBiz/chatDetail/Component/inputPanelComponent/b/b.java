package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a.h i;
    private com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a.a j;
    private final a k;

    public void a(int i, boolean z, boolean z2) {
        LinkedBlockingQueue linkedBlockingQueue;
        if (z2) {
            linkedBlockingQueue = new LinkedBlockingQueue();
            this.j = new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a.a(linkedBlockingQueue, this.k);
        } else {
            linkedBlockingQueue = null;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a.h hVar = new com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a.h(linkedBlockingQueue, this.k);
        this.i = hVar;
        hVar.e(i, z);
    }

    public boolean c() {
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a.h hVar = this.i;
        if (hVar != null && hVar.f()) {
            return true;
        }
        return false;
    }

    public void d() {
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a.h hVar = this.i;
        if (hVar == null) {
            return;
        }
        hVar.g();
        if (this.i.f()) {
            m.a(this.j, d.f9829a);
        } else {
            m.a(this.j, e.f9830a);
        }
    }

    public void e() {
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a.h hVar = this.i;
        if (hVar == null || hVar.c) {
            return;
        }
        if (this.i.f()) {
            this.i.j();
            m.a(this.j, f.f9831a);
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00072TX", "0");
    }

    public void f() {
        m.a(this.i, g.f9832a);
    }

    public void g() {
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a.h hVar = this.i;
        if (hVar != null && hVar.f()) {
            this.i.l();
            m.a(this.j, h.f9833a);
        }
    }

    public b(a aVar) {
        this.k = aVar;
    }

    public void b(final String str, final String str2) {
        if (TextUtils.isEmpty(str2)) {
            if (l.R(MConversation.getOfficialMallId(), str)) {
                str2 = "chat";
            } else {
                str2 = "merchant";
            }
        }
        m.a(this.j, new com.xunmeng.pinduoduo.chat.api.foundation.c(str, str2) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.c

            /* renamed from: a  reason: collision with root package name */
            private final String f9828a;
            private final String b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.b.a.a) obj).g(this.f9828a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9828a = str;
                this.b = str2;
            }
        });
    }
}
