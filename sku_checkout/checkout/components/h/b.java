package com.xunmeng.pinduoduo.sku_checkout.checkout.components.h;

import android.support.constraint.ConstraintLayout;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.sku.n.r;
import com.xunmeng.pinduoduo.sku.view.RichCheckView;
import com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.a;
import com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.x;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends com.xunmeng.pinduoduo.sku_checkout.checkout.components.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21298a;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.b b;
    public a c;
    private RichCheckView s;
    private ImageView t;
    private View u;
    private List<PayButtonContent> v;
    private List<PayButtonContent> w;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        boolean aO();

        String aQ();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.a
    public void d(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f21298a, false, 12812).f1422a) {
            return;
        }
        RichCheckView richCheckView = (RichCheckView) view.findViewById(R.id.pdd_res_0x7f091b87);
        this.s = richCheckView;
        richCheckView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.c

            /* renamed from: a  reason: collision with root package name */
            private final b f21300a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f21300a.r(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21300a = this;
            }
        });
        EventTrackSafetyUtils.with(i().getContext()).pageElSn(4259117).append("type", 1).impr().track();
    }

    public View e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21298a, false, 12813);
        if (c.f1422a) {
            return (View) c.b;
        }
        RichCheckView richCheckView = this.s;
        if (richCheckView != null) {
            return richCheckView.getMainContainer();
        }
        return null;
    }

    public void j(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f21298a, false, 12814).f1422a) {
            return;
        }
        l.T(i(), i);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(java.lang.CharSequence r9, boolean r10) {
        /*
            r8 = this;
            r0 = 2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r0[r1] = r9
            java.lang.Byte r2 = new java.lang.Byte
            r2.<init>(r10)
            r3 = 1
            r0[r3] = r2
            com.android.efix.a r2 = com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.b.f21298a
            r3 = 23130(0x5a5a, float:3.2412E-41)
            com.android.efix.e r0 = com.android.efix.d.c(r0, r8, r2, r1, r3)
            boolean r0 = r0.f1422a
            if (r0 == 0) goto L1b
            return
        L1b:
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.b$a r0 = r8.c
            if (r0 == 0) goto L2b
            java.lang.String r0 = r0.aQ()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L2b
            r4 = r0
            goto L2c
        L2b:
            r4 = r9
        L2c:
            boolean r9 = com.xunmeng.pinduoduo.sku_checkout.i.a.br()
            r8.m()
            com.xunmeng.pinduoduo.sku.view.RichCheckView r2 = r8.s
            if (r2 == 0) goto L4b
            r3 = 1
            r0 = 0
            if (r9 == 0) goto L3f
            java.util.List<com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent> r1 = r8.v
            r5 = r1
            goto L40
        L3f:
            r5 = r0
        L40:
            if (r9 == 0) goto L46
            java.util.List<com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent> r9 = r8.w
            r6 = r9
            goto L47
        L46:
            r6 = r0
        L47:
            r7 = r10
            r2.b(r3, r4, r5, r6, r7)
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.b.k(java.lang.CharSequence, boolean):void");
    }

    public void l(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, List<PayButtonContent> list, List<PayButtonContent> list2, boolean z) {
        if (com.android.efix.d.c(new Object[]{bVar, list, list2, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21298a, false, 23135).f1422a) {
            return;
        }
        m();
        bc.G(this.s, bVar, list, list2, z);
    }

    public void m() {
        if (com.android.efix.d.c(new Object[0], this, f21298a, false, 12819).f1422a) {
            return;
        }
        f fVar = (f) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.b).h(d.f21301a).j(null);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.cp() && com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.P(fVar) && this.s != null && this.t.getVisibility() == 8) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.s.getLayoutParams();
            layoutParams.leftMargin = ScreenUtil.dip2px(12.0f);
            layoutParams.rightMargin = ScreenUtil.dip2px(12.0f);
            layoutParams.bottomMargin = ScreenUtil.dip2px(8.0f);
            this.s.setLayoutParams(layoutParams);
            if (this.s.getRender() != null) {
                this.s.getRender().ai(ScreenUtil.dip2px(4.0f));
            }
            if (x.a(i().getContext())) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.t.getLayoutParams();
                layoutParams2.width = ScreenUtil.dip2px(fVar.b);
                layoutParams2.height = ScreenUtil.dip2px(fVar.c);
                float f = 32.5f - (fVar.c / 2);
                if (f < 0.0f) {
                    f = 0.0f;
                }
                layoutParams2.bottomMargin = ScreenUtil.dip2px(f);
                this.t.setLayoutParams(layoutParams2);
                l.U(this.t, 0);
                GlideUtils.with(i().getContext()).load(fVar.f21302a).crossFade(false).diskCacheStrategy(DiskCacheStrategy.ALL).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.b.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f21299a;

                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj, obj2, target, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f21299a, false, 23126);
                        if (c.f1422a) {
                            return ((Boolean) c.b).booleanValue();
                        }
                        if (obj instanceof com.bumptech.glide.load.resource.c.c) {
                            ((com.bumptech.glide.load.resource.c.c) obj).b(1);
                        }
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                        return false;
                    }
                }).into(this.t);
            }
            ((ConstraintLayout.LayoutParams) this.u.getLayoutParams()).bottomMargin = ScreenUtil.dip2px(48.0f);
        }
    }

    public void p(boolean z) {
        RichCheckView richCheckView;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21298a, false, 12818).f1422a && (richCheckView = this.s) != null) {
            richCheckView.setPause(z);
        }
    }

    public void q() {
        if (com.android.efix.d.c(new Object[0], this, f21298a, false, 23150).f1422a) {
            return;
        }
        l.U(this.t, 8);
        p(true);
    }

    public b(View view, ImageView imageView, View view2, a.InterfaceC0863a interfaceC0863a) {
        super(view, interfaceC0863a);
        this.t = imageView;
        this.u = view2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(View view) {
        if (aa.a()) {
            return;
        }
        r.b("CheckoutPayView", "点击立即支付按钮");
        a aVar = this.c;
        if (aVar != null) {
            aVar.aO();
        }
    }

    public void n(List<PayButtonContent> list) {
        this.v = list;
    }

    public void o(List<PayButtonContent> list) {
        this.w = list;
    }
}
