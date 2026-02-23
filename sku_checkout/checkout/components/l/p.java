package com.xunmeng.pinduoduo.sku_checkout.checkout.components.l;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.checkout_core.data.AdditionalDisplayVo;
import com.xunmeng.pinduoduo.checkout_core.data.additionalService.AdditionalSrvItem;
import java.util.Iterator;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21359a;
    private Context c;
    private LinearLayout d;
    private com.xunmeng.pinduoduo.sku_checkout.a e;
    private AdditionalDisplayVo f;

    public void b(AdditionalDisplayVo additionalDisplayVo) {
        if (com.android.efix.d.c(new Object[]{additionalDisplayVo}, this, f21359a, false, 12907).f1422a) {
            return;
        }
        this.d.removeAllViews();
        this.f = additionalDisplayVo;
        if (additionalDisplayVo != null && additionalDisplayVo.getAdditionalSrvItems() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(additionalDisplayVo.getAdditionalSrvItems()) != 0) {
            this.d.setVisibility(0);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(additionalDisplayVo.getAdditionalSrvItems());
            while (V.hasNext()) {
                View inflate = LayoutInflater.from(this.c).inflate(R.layout.pdd_res_0x7f0c0500, (ViewGroup) this.d, false);
                o oVar = new o(inflate, this.e);
                a aVar = new a();
                aVar.i((AdditionalSrvItem) V.next());
                oVar.c(aVar);
                oVar.b = this.e;
                this.d.addView(inflate);
            }
            return;
        }
        this.d.setVisibility(8);
    }

    public p(Context context, LinearLayout linearLayout, com.xunmeng.pinduoduo.sku_checkout.a aVar) {
        this.c = context;
        this.d = linearLayout;
        this.e = aVar;
    }
}
