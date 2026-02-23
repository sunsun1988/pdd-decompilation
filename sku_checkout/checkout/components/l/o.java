package com.xunmeng.pinduoduo.sku_checkout.checkout.components.l;

import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.checkout_core.data.AdditionalDisplayVo;
import com.xunmeng.pinduoduo.checkout_core.data.additionalService.AdditionalSrvItem;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.a;
import com.xunmeng.pinduoduo.util.aa;
import java.util.ArrayList;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o extends com.xunmeng.pinduoduo.sku_checkout.checkout.components.a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21358a;
    public a b;
    private LinearLayout e;
    private TextView j;
    private TextView k;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.a l;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void cp(AdditionalDisplayVo additionalDisplayVo);
    }

    private void m() {
        if (com.android.efix.d.c(new Object[0], this, f21358a, false, 12906).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.a aVar = this.l;
        if (aVar == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(i(), 8);
        } else if (TextUtils.isEmpty(aVar.c)) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(i(), 8);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(i(), 0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, this.l.c);
            this.j.setTextSize(1, this.l.g);
            this.j.setTextColor(com.xunmeng.pinduoduo.util.r.b(this.l.e, -15395562));
            if (TextUtils.isEmpty(this.l.d)) {
                this.k.setVisibility(8);
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.e.getLayoutParams();
                layoutParams.topMargin = ScreenUtil.dip2px(17.0f);
                layoutParams.bottomMargin = ScreenUtil.dip2px(17.0f);
                this.e.setLayoutParams(layoutParams);
                return;
            }
            this.k.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, this.l.d);
            this.k.setTextSize(1, this.l.h);
            this.k.setTextColor(com.xunmeng.pinduoduo.util.r.b(this.l.f, -6513508));
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.e.getLayoutParams();
            layoutParams2.topMargin = ScreenUtil.dip2px(13.0f);
            layoutParams2.bottomMargin = ScreenUtil.dip2px(13.0f);
            this.e.setLayoutParams(layoutParams2);
        }
    }

    public void c(com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f21358a, false, 12905).f1422a) {
            return;
        }
        this.l = aVar;
        m();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.a
    public void d(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f21358a, false, 12903).f1422a) {
            return;
        }
        this.e = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090ec4);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f091973);
        this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f091971);
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AdditionalSrvItem additionalSrvItem;
        if (com.android.efix.d.c(new Object[]{view}, this, f21358a, false, 12904).f1422a || aa.a()) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.a aVar = this.l;
        if (aVar != null) {
            additionalSrvItem = aVar.b;
        } else {
            additionalSrvItem = null;
        }
        if (additionalSrvItem != null) {
            AdditionalDisplayVo additionalDisplayVo = new AdditionalDisplayVo();
            ArrayList arrayList = new ArrayList();
            arrayList.add(additionalSrvItem);
            additionalDisplayVo.setAdditionalSrvItems(arrayList);
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutAdditionServiceView", "用户点击新服务栏");
            this.b.cp(additionalDisplayVo);
        }
    }

    public o(View view, a.InterfaceC0863a interfaceC0863a) {
        super(view, interfaceC0863a);
    }
}
