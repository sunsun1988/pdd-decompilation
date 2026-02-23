package com.xunmeng.pinduoduo.chat.biz.c;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pdd_av_foundation.playcontrol.data.PlayConstant;
import com.xunmeng.pdd_av_foundation.playcontrol.data.b;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public View f9072a;
    public String b;
    public String c;
    public boolean d;
    public boolean e = false;
    private com.xunmeng.pdd_av_foundation.playcontrol.control.d v;
    private View w;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(int i, Bundle bundle) {
        this.e = false;
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.w, h.f9079a);
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.f9072a, i.f9080a);
    }

    public void f(ViewGroup viewGroup) {
        if (viewGroup != null && this.v == null) {
            this.w = viewGroup;
            this.v = new com.xunmeng.pdd_av_foundation.playcontrol.control.d(viewGroup.getContext());
            com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
            cVar.c("int32_audio_focus_type", 2);
            this.v.B(1045, cVar);
            com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar2 = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
            cVar2.c("int32_fill_mode", 1);
            this.v.B(1001, cVar2);
            if (this.d) {
                this.v.q(0);
            }
            this.v.q(1);
            this.v.g(viewGroup);
            this.v.a(new IPlayEventListener(this) { // from class: com.xunmeng.pinduoduo.chat.biz.c.b

                /* renamed from: a  reason: collision with root package name */
                private final a f9073a;

                @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener
                public void onPlayerEvent(int i, Bundle bundle) {
                    this.f9073a.s(i, bundle);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9073a = this;
                }
            });
            this.v.b(new IPlayErrorListener(this) { // from class: com.xunmeng.pinduoduo.chat.biz.c.c

                /* renamed from: a  reason: collision with root package name */
                private final a f9074a;

                @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener
                public void onError(int i, Bundle bundle) {
                    this.f9074a.p(i, bundle);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9074a = this;
                }
            });
        }
    }

    public void g() {
        if (this.v != null) {
            b.a P = new b.a().K(1).O(PlayConstant.BUSINESS_ID.MALL_CHAT_REPLAY.value).P(PlayConstant.SUB_BUSINESS_ID.DEFAULT_NONE.value);
            if (!TextUtils.isEmpty(this.c)) {
                P.ae(this.c);
            } else if (!TextUtils.isEmpty(this.b)) {
                P.J(this.b);
            }
            this.v.k(P.ak());
        }
    }

    public void h() {
        com.xunmeng.pdd_av_foundation.playcontrol.control.d dVar = this.v;
        if (dVar != null) {
            dVar.l();
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.w, d.f9075a);
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.f9072a, e.f9076a);
        }
    }

    public void i(boolean z) {
        com.xunmeng.pdd_av_foundation.playcontrol.control.d dVar = this.v;
        if (dVar != null) {
            if (dVar.t()) {
                this.v.m();
            }
            if (z) {
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.w, f.f9077a);
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.f9072a, g.f9078a);
            }
        }
    }

    public void j() {
        com.xunmeng.pdd_av_foundation.playcontrol.control.d dVar = this.v;
        if (dVar != null) {
            this.e = false;
            dVar.o();
            this.v = null;
        }
    }

    public boolean k() {
        com.xunmeng.pdd_av_foundation.playcontrol.control.d dVar = this.v;
        if (dVar != null) {
            return dVar.t();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(int i, Bundle bundle) {
        if (i == 1001) {
            this.e = true;
            h();
        } else if (i == 1003 && !this.d) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.w, j.f9081a);
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.f9072a, k.f9082a);
        }
    }
}
