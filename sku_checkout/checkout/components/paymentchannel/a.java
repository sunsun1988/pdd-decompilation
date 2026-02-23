package com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.checkout_core.data.pay.d;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.sku.n.r;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.a;
import com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent;
import com.xunmeng.pinduoduo.ui.span.GlideCenterImageSpan;
import com.xunmeng.pinduoduo.util.aa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.sku_checkout.checkout.components.a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public InterfaceC0869a f21432a;
    PayMethod b;
    private TextView j;
    private List<PayButtonContent> k;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0869a {
        void bV();
    }

    private boolean p(List<PayButtonContent> list, List<PayButtonContent> list2) {
        if (list == null || list2 == null || l.u(list) != l.u(list2)) {
            return false;
        }
        int u = l.u(list);
        for (int i = 0; i < u; i++) {
            PayButtonContent payButtonContent = (PayButtonContent) l.y(list, i);
            PayButtonContent payButtonContent2 = (PayButtonContent) l.y(list2, i);
            if (payButtonContent == null || payButtonContent2 == null || !payButtonContent.equals(payButtonContent2)) {
                return false;
            }
        }
        return true;
    }

    public void c(com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar) {
        if (aVar == null) {
            l.T(i(), 0);
        } else if (aVar.h()) {
            l.T(i(), 0);
        } else if (aVar.i()) {
            l.T(i(), 8);
        } else {
            l.T(i(), 0);
        }
    }

    private void l(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, boolean z) {
        List<PayButtonContent> v;
        d.a aVar;
        if (bVar != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            this.b = bVar.b;
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.bj() && bVar.j != null && bVar.x()) {
                v = bVar.j.d();
            } else {
                v = bVar.v();
                if (v == null) {
                    return;
                }
                if (bVar.b.type == 14 && (aVar = (d.a) this.b.getExtra("key_selected_installment")) != null && aVar.g() != null) {
                    v = aVar.g();
                }
            }
            if (!z && p(this.k, v)) {
                return;
            }
            this.k = v;
            spannableStringBuilder.append((CharSequence) v.d(v, com.xunmeng.pinduoduo.aop_defensor.h.a("#ff58595B"), this.j));
            l.O(this.j, spannableStringBuilder);
            n(bVar);
            EventTrackSafetyUtils.with(i().getContext()).pageElSn(4259116).appendSafely("payment_method", bc.k(bVar)).impr().track();
        }
    }

    private void m(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        List<PayButtonContent> v;
        if (bVar != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.bj() && bVar.j != null && bVar.x()) {
                v = bVar.j.d();
            } else {
                v = bVar.v();
            }
            if (v == null) {
                return;
            }
            spannableStringBuilder.append((CharSequence) v.d(v, com.xunmeng.pinduoduo.aop_defensor.h.a("#ff58595B"), this.j));
            l.O(this.j, spannableStringBuilder);
        }
    }

    private void n(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        int displayWidth = ScreenUtil.getDisplayWidth(this.j.getContext()) - ScreenUtil.dip2px(25.0f);
        int o = o(this.j.getText());
        List<PayButtonContent> v = bVar.v();
        ArrayList arrayList = new ArrayList();
        if (v != null) {
            Iterator V = l.V(v);
            while (V.hasNext()) {
                arrayList.add(Integer.valueOf(((PayButtonContent) V.next()).getFontSize()));
            }
        }
        int i = 0;
        boolean z = false;
        while (!z && o > displayWidth) {
            List<PayButtonContent> v2 = bVar.v();
            if (v2 != null) {
                Iterator V2 = l.V(v2);
                while (V2.hasNext()) {
                    PayButtonContent payButtonContent = (PayButtonContent) V2.next();
                    int fontSize = payButtonContent.getFontSize();
                    if (fontSize > 0) {
                        if (fontSize >= 12) {
                            payButtonContent.setFontSize(fontSize - 1);
                        } else {
                            z = true;
                        }
                    }
                }
            }
            if (!z) {
                m(bVar);
                o = o(this.j.getText());
            }
        }
        if (v != null) {
            Iterator V3 = l.V(v);
            while (V3.hasNext()) {
                ((PayButtonContent) V3.next()).setFontSize(p.b((Integer) l.y(arrayList, i)));
                i++;
            }
        }
    }

    private int o(CharSequence charSequence) {
        int i;
        if (!(charSequence instanceof Spanned)) {
            return 0;
        }
        Spanned spanned = (Spanned) charSequence;
        GlideCenterImageSpan[] glideCenterImageSpanArr = (GlideCenterImageSpan[]) spanned.getSpans(0, spanned.length(), GlideCenterImageSpan.class);
        if (glideCenterImageSpanArr != null && glideCenterImageSpanArr.length > 0) {
            for (GlideCenterImageSpan glideCenterImageSpan : glideCenterImageSpanArr) {
                if (glideCenterImageSpan != null) {
                    TextPaint paint = this.j.getPaint();
                    i = glideCenterImageSpan.getSize(paint, charSequence, 0, spanned.length(), paint.getFontMetricsInt()) + 0;
                    break;
                }
            }
        }
        i = 0;
        v.a[] aVarArr = (v.a[]) spanned.getSpans(0, spanned.length(), v.a.class);
        if (aVarArr != null && aVarArr.length > 0) {
            for (v.a aVar : aVarArr) {
                if (aVar != null) {
                    TextPaint paint2 = this.j.getPaint();
                    return i + aVar.getSize(paint2, charSequence, 0, spanned.length(), paint2.getFontMetricsInt());
                }
            }
        }
        return i;
    }

    public a(View view, a.InterfaceC0863a interfaceC0863a) {
        super(view, interfaceC0863a);
        this.k = null;
        this.b = null;
        e(null, null);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.a
    protected void d(View view) {
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f091b7a);
        view.setOnClickListener(this);
    }

    public void e(com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        c(aVar);
        l(bVar, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        if (aa.a()) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("用户打开支付方式弹窗，当前支付方式为:");
        PayMethod payMethod = this.b;
        if (payMethod != null) {
            str = payMethod.toString();
        } else {
            str = com.pushsdk.a.d;
        }
        sb.append(str);
        r.b("CheckoutSelectedPayChannelView", sb.toString());
        InterfaceC0869a interfaceC0869a = this.f21432a;
        if (interfaceC0869a != null) {
            interfaceC0869a.bV();
        }
    }
}
