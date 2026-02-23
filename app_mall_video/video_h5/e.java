package com.xunmeng.pinduoduo.app_mall_video.video_h5;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.playcontrol.control.IPlayController;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    private com.xunmeng.pinduoduo.app_mall_video.e.b N;
    private aa O;
    private Context P;
    private ViewGroup Q;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ View F(FrameLayout frameLayout) {
        for (int i = 0; i < frameLayout.getChildCount(); i++) {
            if (frameLayout.getChildAt(i) instanceof com.xunmeng.pdd_av_fundation.pddplayer.render.a) {
                return frameLayout.getChildAt(i);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void G(boolean z, aa aaVar) {
        if (z) {
            aaVar.e(6);
        } else {
            aaVar.f(6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void I(boolean z, aa aaVar) {
        if (z) {
            aaVar.e(1);
        } else {
            aaVar.f(1);
        }
    }

    public View A() {
        return (View) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).h(l.f7595a).h(m.f7596a).h(n.f7597a).j(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(final aa aaVar) {
        aaVar.c(new com.xunmeng.pdd_av_foundation.pddplayerkit.f.e(this, aaVar) { // from class: com.xunmeng.pinduoduo.app_mall_video.video_h5.p

            /* renamed from: a  reason: collision with root package name */
            private final e f7598a;
            private final aa b;

            @Override // com.xunmeng.pdd_av_foundation.pddplayerkit.f.e
            public void onPlayerEvent(int i, Bundle bundle) {
                this.f7598a.D(this.b, i, bundle);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7598a = this;
                this.b = aaVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(aa aaVar, int i, Bundle bundle) {
        com.xunmeng.pinduoduo.app_mall_video.e.b bVar = this.N;
        if (bVar == null) {
            return;
        }
        switch (i) {
            case 1001:
                bVar.e();
                break;
            case 1002:
                bVar.h();
                this.N.k();
                break;
            case 1003:
                bVar.f();
                break;
            case 1005:
                bVar.g();
                break;
            case 1006:
                bVar.h();
                break;
            case 1010:
                bVar.i(bundle.getLong("long_buffer_percent"));
                break;
            case BotMessageConstants.LOGIN_CODE_COUPON /* 1011 */:
                bVar.l();
                break;
            case BotMessageConstants.LOGIN_CODE_FAVORITE /* 1012 */:
                bVar.m();
                break;
            case BotMessageConstants.LOGIN_CODE_GOODS_CODE /* 1013 */:
                int i2 = 0;
                if (bundle != null) {
                    i2 = bundle.getInt("int_data");
                }
                this.N.d(i2);
                break;
            case 1017:
                bVar.n();
                break;
        }
        aaVar.d(new com.xunmeng.pdd_av_foundation.pddplayerkit.f.a(this) { // from class: com.xunmeng.pinduoduo.app_mall_video.video_h5.q

            /* renamed from: a  reason: collision with root package name */
            private final e f7599a;

            @Override // com.xunmeng.pdd_av_foundation.pddplayerkit.f.a
            public void onErrorEvent(int i3, Bundle bundle2) {
                this.f7599a.E(i3, bundle2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7599a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(int i, Bundle bundle) {
        com.xunmeng.pinduoduo.app_mall_video.e.b bVar = this.N;
        if (bVar != null) {
            bVar.j();
        }
    }

    public IPlayController a() {
        aa aaVar = this.O;
        if (aaVar != null) {
            return aaVar.a();
        }
        return null;
    }

    public void b(com.xunmeng.pinduoduo.app_mall_video.e.b bVar) {
        if (bVar == null) {
            return;
        }
        this.N = bVar;
        R(this.O);
    }

    public void c(final String str, final String str2) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(str, str2) { // from class: com.xunmeng.pinduoduo.app_mall_video.video_h5.f
            private final String b;
            private final String c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((aa) obj).b(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = str;
                this.c = str2;
            }
        });
    }

    public void d(int i) {
        if (i != 0) {
            if (i != 1) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000726g", "0");
                return;
            } else {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).f(r.b);
                return;
            }
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).f(g.b);
    }

    public void e(boolean z, final String str) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(str) { // from class: com.xunmeng.pinduoduo.app_mall_video.video_h5.s
            private final String b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                e.J(this.b, (aa) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = str;
            }
        });
    }

    public void f(String str) {
        aa aaVar = this.O;
        if (aaVar != null) {
            aaVar.i(str);
        }
    }

    public void g() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).f(t.b);
    }

    public void i() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).f(u.b);
    }

    public void j() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).f(v.b);
    }

    public int k() {
        aa aaVar = this.O;
        if (aaVar == null) {
            return 0;
        }
        return (int) aaVar.n();
    }

    public int l() {
        aa aaVar = this.O;
        if (aaVar == null) {
            return 0;
        }
        return (int) aaVar.m();
    }

    public void m(int i) {
        aa aaVar = this.O;
        if (aaVar != null) {
            aaVar.p(i);
        }
    }

    public boolean n() {
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).h(w.f7600a).j(false));
    }

    public void o(final boolean z) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(z) { // from class: com.xunmeng.pinduoduo.app_mall_video.video_h5.x
            private final boolean b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                e.I(this.b, (aa) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = z;
            }
        });
    }

    public void p() {
        aa aaVar = this.O;
        if (aaVar != null) {
            if (aaVar.u()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000726u", "0");
            } else {
                this.O.e(0);
            }
        }
    }

    public boolean q() {
        aa aaVar = this.O;
        if (aaVar == null) {
            return false;
        }
        return aaVar.v(0);
    }

    public Bitmap r() {
        return (Bitmap) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).h(y.f7601a).j(null);
    }

    public void s() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000726v", "0");
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).f(h.b);
    }

    public void t(boolean z, final String str) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(str) { // from class: com.xunmeng.pinduoduo.app_mall_video.video_h5.i
            private final String b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                e.H(this.b, (aa) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = str;
            }
        });
    }

    public boolean v() {
        aa aaVar = this.O;
        if (aaVar != null) {
            return aaVar.u();
        }
        return false;
    }

    public View w(int i, ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        View inflate = LayoutInflater.from(this.P).inflate(i, viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) inflate.findViewById(R.id.pdd_res_0x7f091ecd);
        this.Q = viewGroup2;
        if (viewGroup2 != null) {
            com.xunmeng.pdd_av_foundation.playcontrol.control.d dVar = new com.xunmeng.pdd_av_foundation.playcontrol.control.d(NewBaseApplication.getContext());
            dVar.g(this.Q);
            this.O = new aa(dVar);
        }
        return inflate;
    }

    public void x() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).f(j.b);
    }

    public void y(final boolean z) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.O).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(z) { // from class: com.xunmeng.pinduoduo.app_mall_video.video_h5.k
            private final boolean b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                e.G(this.b, (aa) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = z;
            }
        });
    }

    public e(Context context) {
        this.P = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void H(String str, aa aaVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        aaVar.h(str);
        aaVar.j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void J(String str, aa aaVar) {
        aaVar.h(str);
        aaVar.j();
    }

    private void R(aa aaVar) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(aaVar).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.app_mall_video.video_h5.o
            private final e b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.C((aa) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public void u(int i) {
        View h = h();
        if (h != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(h, i);
        }
    }

    public void z(boolean z) {
    }

    @Deprecated
    public void B() {
    }

    @Deprecated
    public View h() {
        return this.Q;
    }
}
