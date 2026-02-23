package com.xunmeng.pinduoduo.sku_checkout.checkout.components.f;

import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.a;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.d.d;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.r;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.sku_checkout.checkout.components.a {

    /* renamed from: a  reason: collision with root package name */
    public InterfaceC0865a f21291a;
    private View e;
    private d j;
    private TextView k;
    private View l;
    private TextView m;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku_checkout.checkout.components.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0865a {
        void ct();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view) {
        if (this.f21291a == null || aa.b(1000L)) {
            return;
        }
        this.f21291a.ct();
    }

    public a(View view, a.InterfaceC0863a interfaceC0863a) {
        super(view, interfaceC0863a);
        this.e = view;
    }

    private void n(SkuEntity skuEntity) {
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.aP() && this.j != null && skuEntity != null) {
            l.T(this.e, 0);
            com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.d.b bVar = this.j.f21509a;
            if (bVar != null) {
                l.O(this.k, v.b(bVar.b(), -1));
            }
            this.e.setBackgroundColor(r.b(this.j.b, -2638));
            com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.d.a aVar = this.j.c;
            if (aVar != null) {
                com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.d.b bVar2 = aVar.f21506a;
                if (bVar2 != null) {
                    l.O(this.m, v.d(bVar2.b(), -1, null));
                    l.T(this.l, 0);
                    this.l.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.f.b

                        /* renamed from: a  reason: collision with root package name */
                        private final a f21292a;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f21292a.c(view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f21292a = this;
                        }
                    });
                    return;
                }
                l.T(this.l, 8);
                return;
            }
            return;
        }
        l.T(this.e, 8);
    }

    public void b(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar, SkuEntity skuEntity) {
        this.j = (d) f.c(aVar).h(c.f21293a).j(null);
        n(skuEntity);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.a
    protected void d(View view) {
        this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f09053f);
        this.l = view.findViewById(R.id.pdd_res_0x7f090564);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f09055d);
    }
}
