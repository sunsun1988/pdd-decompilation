package com.xunmeng.pinduoduo.mall.o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class p extends a {
    private ImageView j;

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r6, "TYPE_PRODUCT_BIG") != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            int r6 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(r6)     // Catch: java.lang.Exception -> L6
            goto L7
        L6:
            r6 = 0
        L7:
            java.lang.String r6 = com.xunmeng.pinduoduo.mall.c.al.f(r6)
            r1 = -1
            int r2 = com.xunmeng.pinduoduo.aop_defensor.l.i(r6)
            r3 = 573532139(0x222f67eb, float:2.3771936E-18)
            r4 = 1
            if (r2 == r3) goto L35
            r0 = 1065544188(0x3f82e9fc, float:1.0227656)
            if (r2 == r0) goto L2b
            r0 = 1203024221(0x47b4b15d, float:92514.73)
            if (r2 == r0) goto L21
            goto L3e
        L21:
            java.lang.String r0 = "TYPE_PRODUCT_SINGLE"
            boolean r6 = com.xunmeng.pinduoduo.aop_defensor.l.R(r6, r0)
            if (r6 == 0) goto L3e
            r0 = 1
            goto L3f
        L2b:
            java.lang.String r0 = "TYPE_PRODUCT_NORMAL"
            boolean r6 = com.xunmeng.pinduoduo.aop_defensor.l.R(r6, r0)
            if (r6 == 0) goto L3e
            r0 = 2
            goto L3f
        L35:
            java.lang.String r2 = "TYPE_PRODUCT_BIG"
            boolean r6 = com.xunmeng.pinduoduo.aop_defensor.l.R(r6, r2)
            if (r6 == 0) goto L3e
            goto L3f
        L3e:
            r0 = -1
        L3f:
            if (r0 == 0) goto L4b
            if (r0 == r4) goto L47
            r6 = 2131165869(0x7f0702ad, float:1.7945967E38)
            goto L4e
        L47:
            r6 = 2131165870(0x7f0702ae, float:1.794597E38)
            goto L4e
        L4b:
            r6 = 2131165868(0x7f0702ac, float:1.7945965E38)
        L4e:
            android.widget.ImageView r0 = r5.j
            android.view.View r1 = r5.itemView
            android.content.Context r1 = r1.getContext()
            android.content.res.Resources r1 = r1.getResources()
            android.graphics.drawable.Drawable r6 = r1.getDrawable(r6)
            r0.setImageDrawable(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.o.p.i(java.lang.String):void");
    }

    public p(View view) {
        super(view);
        this.j = (ImageView) view.findViewById(R.id.pdd_res_0x7f09268c);
    }

    public static p h(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new p(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0344, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.mall.o.a, com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: d */
    public void bindData(com.xunmeng.pinduoduo.mall.filter.f fVar) {
        List<com.xunmeng.pinduoduo.mall.filter.f> l = fVar.l();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(l) == 0) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(l);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.mall.filter.f fVar2 = (com.xunmeng.pinduoduo.mall.filter.f) V.next();
            if (fVar2.n()) {
                e(fVar2.getDisplayText(), false);
                i(fVar2.f());
            }
        }
    }
}
