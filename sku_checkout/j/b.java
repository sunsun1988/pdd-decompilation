package com.xunmeng.pinduoduo.sku_checkout.j;

import android.support.v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku_checkout.e.a;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import java.util.Arrays;
import java.util.Iterator;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends RecyclerView.ViewHolder implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21714a;
    private LinearLayout e;
    private TextView f;
    private View g;
    private View h;
    private final a.InterfaceC0876a i;
    private com.xunmeng.pinduoduo.checkout_core.data.g j;
    private boolean k;

    public static RecyclerView.ViewHolder b(ViewGroup viewGroup, LayoutInflater layoutInflater, a.InterfaceC0876a interfaceC0876a) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, layoutInflater, interfaceC0876a}, null, f21714a, true, 13517);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        return new b(layoutInflater.inflate(R.layout.pdd_res_0x7f0c051e, viewGroup, false), interfaceC0876a);
    }

    public void c(String str, com.xunmeng.pinduoduo.checkout_core.data.g gVar, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{str, gVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f21714a, false, 13518).f1422a) {
            return;
        }
        this.j = gVar;
        if (gVar != null && gVar.a() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(gVar.a()) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(gVar.a());
            while (V.hasNext()) {
                DisplayItem displayItem = (DisplayItem) V.next();
                if (!TextUtils.isEmpty(displayItem.getUrl())) {
                    displayItem.setMargins(Arrays.asList(Integer.valueOf(displayItem.getLeftMargin()), 0, Integer.valueOf(displayItem.getRightMargin()), -1));
                }
            }
        }
        if (gVar != null && gVar.b() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(gVar.b()) > 0) {
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(gVar.b());
            while (V2.hasNext()) {
                DisplayItem displayItem2 = (DisplayItem) V2.next();
                if (!TextUtils.isEmpty(displayItem2.getUrl())) {
                    displayItem2.setMargins(Arrays.asList(Integer.valueOf(displayItem2.getLeftMargin()), 0, Integer.valueOf(displayItem2.getRightMargin()), -1));
                }
            }
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.bI() && gVar != null && gVar.a() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(gVar.a()) > 0 && !z2) {
            this.k = true;
            SpannableStringBuilder f = v.f(gVar.a(), -1, this.f, true, false);
            this.f.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, f);
            this.e.setOnTouchListener(this);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 8);
        } else {
            this.k = false;
            if (TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, str);
        }
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 8);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{view, motionEvent}, this, f21714a, false, 13519);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.j != null && this.k) {
            Logger.logI("MultiSkuTextHolder", "onTouch " + motionEvent.getAction(), "0");
            if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, v.f(this.j.a(), -1, this.f, true, false));
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, v.f(this.j.b(), -1, this.f, true, false));
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view, View view2) {
        if (this.i instanceof com.xunmeng.pinduoduo.sku_checkout.a) {
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(6663725).click().track();
            ((com.xunmeng.pinduoduo.sku_checkout.a) this.i).bT(null, 1);
        }
    }

    public b(final View view, a.InterfaceC0876a interfaceC0876a) {
        super(view);
        this.k = false;
        this.i = interfaceC0876a;
        this.e = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090ee6);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f0919b9);
        this.h = view.findViewById(R.id.pdd_res_0x7f090a0e);
        this.e.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.sku_checkout.j.c

            /* renamed from: a  reason: collision with root package name */
            private final b f21715a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f21715a.d(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21715a = this;
                this.b = view;
            }
        });
        this.g = view.findViewById(R.id.pdd_res_0x7f091d3c);
    }
}
