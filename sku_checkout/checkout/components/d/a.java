package com.xunmeng.pinduoduo.sku_checkout.checkout.components.d;

import android.view.View;
import android.view.ViewGroup;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayChannel;
import com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku.view.h;
import com.xunmeng.pinduoduo.sku_checkout.entity.a.a;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends h {
    public static com.android.efix.a o;

    private boolean t(com.xunmeng.pinduoduo.sku_checkout.entity.a.a aVar, b bVar) {
        PayChannel payChannel;
        String channel;
        e c = d.c(new Object[]{aVar, bVar}, this, o, false, 12772);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (bVar == null || aVar.c == null || aVar.c.isEmpty() || (payChannel = bVar.f13214a) == null || (channel = payChannel.getChannel()) == null) {
            return false;
        }
        return aVar.c.contains(channel);
    }

    public void p(com.xunmeng.pinduoduo.sku_checkout.entity.a.a aVar, b bVar) {
        if (d.c(new Object[]{aVar, bVar}, this, o, false, 12769).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.sku_service.util.a.d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wp", "0");
            return;
        }
        j();
        h();
        if (aVar != null && !t(aVar, bVar)) {
            i(true);
            EventTrackSafetyUtils.with(this.b.getContext()).pageElSn(7909427).impr().track();
            if (this.c != null) {
                this.c.o(null, null);
            }
            if (this.d != null) {
                l.O(this.d, v.c(aVar.f21623a, -16777216, this.d));
            }
            if (this.e != null && aVar.b != null && !aVar.b.isEmpty()) {
                l.O(this.e, ((a.C0877a) l.y(aVar.b, 0)).f21624a);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.d.a.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f21277a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (d.c(new Object[]{view}, this, f21277a, false, 12768).f1422a) {
                            return;
                        }
                        a.this.f = false;
                        a.this.b.setVisibility(8);
                        a.this.f21001a.bC();
                        EventTrackSafetyUtils.with(a.this.e.getContext()).pageElSn(7909427).click().track();
                    }
                };
                this.e.setOnClickListener(onClickListener);
                this.b.setOnClickListener(onClickListener);
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074WT", "0");
        i(false);
    }

    public a(ViewGroup viewGroup, h.a aVar) {
        super(viewGroup, aVar);
    }
}
