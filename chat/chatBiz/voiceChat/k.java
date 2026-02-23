package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat;

import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class k implements a {
    protected WeakReference<com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.h> p;

    public void s(String str) {
        t(str, -1);
    }

    public void q(com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.h hVar) {
        this.p = new WeakReference<>(hVar);
    }

    public void r() {
        WeakReference<com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.h> weakReference = this.p;
        if (weakReference != null) {
            weakReference.clear();
        }
    }

    public void t(String str, int i) {
        WeakReference<com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.h> weakReference = this.p;
        if (weakReference != null && weakReference.get() != null) {
            this.p.get().k();
        }
        WeakReference<com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.h> weakReference2 = this.p;
        if (weakReference2 != null && weakReference2.get() != null && !al.f10613a) {
            if (i < 0) {
                i = VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS;
            }
            this.p.get().j(str, i);
        }
    }

    public void u(final boolean z) {
        v(new com.xunmeng.pinduoduo.chat.api.foundation.c(z) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.l

            /* renamed from: a  reason: collision with root package name */
            private final boolean f10644a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.h) obj).x(this.f10644a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10644a = z;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void v(com.xunmeng.pinduoduo.chat.api.foundation.c<com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.h> cVar) {
        WeakReference<com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.view.h> weakReference = this.p;
        if (weakReference != null && weakReference.get() != null) {
            cVar.accept(this.p.get());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void w() {
        v(m.f10645a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void x() {
        v(n.f10655a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void y() {
        v(o.f10656a);
    }

    public void l() {
    }
}
