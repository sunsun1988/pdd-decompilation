package com.xunmeng.pinduoduo.mall.o;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends a {
    private ImageView k;
    private Drawable l;
    private Drawable m;
    private Drawable n;
    private Drawable o;

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(com.xunmeng.pinduoduo.mall.filter.f r6, com.xunmeng.pinduoduo.mall.filter.h r7) {
        /*
            r5 = this;
            if (r6 != 0) goto L3
            return
        L3:
            r0 = 0
            int r1 = r6.d()
            r2 = 1
            if (r1 != r2) goto L10
            java.util.List r0 = r6.l()
            goto L1b
        L10:
            int r1 = r6.d()
            r3 = 3
            if (r1 != r3) goto L1b
            java.util.List r0 = r7.j()
        L1b:
            if (r0 == 0) goto L83
            int r7 = com.xunmeng.pinduoduo.aop_defensor.l.u(r0)
            if (r7 != 0) goto L24
            goto L83
        L24:
            java.util.Iterator r7 = com.xunmeng.pinduoduo.aop_defensor.l.V(r0)
        L28:
            boolean r1 = r7.hasNext()
            r3 = 0
            if (r1 == 0) goto L58
            java.lang.Object r1 = r7.next()
            com.xunmeng.pinduoduo.mall.filter.f r1 = (com.xunmeng.pinduoduo.mall.filter.f) r1
            boolean r4 = r1.g()
            if (r4 != 0) goto L41
            boolean r4 = r1.isTemporarySelected()
            if (r4 == 0) goto L28
        L41:
            int r7 = r6.d()
            if (r7 != r2) goto L4f
            java.lang.String r7 = r1.getDisplayText()
            r5.e(r7, r2)
            goto L56
        L4f:
            java.lang.String r7 = r6.getDisplayText()
            r5.e(r7, r2)
        L56:
            r7 = 1
            goto L59
        L58:
            r7 = 0
        L59:
            if (r7 != 0) goto L76
            int r1 = r6.d()
            if (r1 != r2) goto L6f
            java.lang.Object r0 = com.xunmeng.pinduoduo.aop_defensor.l.y(r0, r3)
            com.xunmeng.pinduoduo.mall.filter.f r0 = (com.xunmeng.pinduoduo.mall.filter.f) r0
            java.lang.String r0 = r0.getDisplayText()
            r5.e(r0, r3)
            goto L76
        L6f:
            java.lang.String r0 = r6.getDisplayText()
            r5.e(r0, r3)
        L76:
            android.widget.ImageView r0 = r5.k
            boolean r6 = r6.h()
            android.graphics.drawable.Drawable r6 = r5.j(r7, r6)
            r0.setBackgroundDrawable(r6)
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.o.e.i(com.xunmeng.pinduoduo.mall.filter.f, com.xunmeng.pinduoduo.mall.filter.h):void");
    }

    protected Drawable j(boolean z, boolean z2) {
        if (z) {
            if (z2) {
                return this.m;
            }
            return this.o;
        } else if (z2) {
            return this.l;
        } else {
            return this.n;
        }
    }

    public e(View view) {
        super(view);
        this.k = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909be);
        Resources resources = view.getContext().getResources();
        this.l = resources.getDrawable(R.drawable.pdd_res_0x7f0703a4);
        this.m = com.xunmeng.pinduoduo.app_search_common.g.b.a(resources.getDrawable(R.drawable.pdd_res_0x7f0703a4), -2085340);
        this.n = resources.getDrawable(R.drawable.pdd_res_0x7f0703a3);
        this.o = com.xunmeng.pinduoduo.app_search_common.g.b.a(resources.getDrawable(R.drawable.pdd_res_0x7f0703a3), -2085340);
    }

    public static e h(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new e(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0343, viewGroup, false));
    }
}
