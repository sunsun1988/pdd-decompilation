package com.xunmeng.pinduoduo.chat.biz.b.a;

import android.support.v4.view.ViewPager;
import android.view.View;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private final ViewPager j;
    private final View k;
    private com.xunmeng.pinduoduo.chat.biz.emotion.a l;
    private final com.xunmeng.pinduoduo.chat.chatBiz.view.widget.a m = new com.xunmeng.pinduoduo.chat.chatBiz.view.widget.a();
    private b n;

    private void o() {
        if (this.n == null) {
            b bVar = new b(this.j, (ImageView) this.k.findViewById(R.id.pdd_res_0x7f090ae3));
            this.n = bVar;
            this.m.b = bVar;
        }
        this.m.c(p());
        com.xunmeng.pinduoduo.chat.biz.emotion.a aVar = this.l;
        if (aVar != null) {
            this.m.f10546a = aVar.d;
        }
        this.j.setAdapter(this.m);
    }

    private List<ImageAction> p() {
        com.xunmeng.pinduoduo.chat.biz.emotion.a aVar = this.l;
        if (aVar != null && aVar.A() != null && l.u(this.l.A()) > 0) {
            return this.l.A();
        }
        return new ArrayList();
    }

    public void a(com.xunmeng.pinduoduo.chat.biz.emotion.a aVar) {
        this.l = aVar;
        o();
    }

    public void b() {
        this.m.notifyDataSetChanged();
    }

    public void c(int i) {
        this.j.setVisibility(i);
        l.T(this.k, i);
    }

    public void d(List<ImageAction> list) {
        if (list != null && l.u(list) > 0) {
            List<ImageAction> p = p();
            p.addAll(list);
            ArrayList arrayList = new ArrayList(new LinkedHashSet(p));
            p.clear();
            p.addAll(arrayList);
            this.m.c(arrayList);
        }
    }

    public void e(ImageAction imageAction) {
        if (imageAction != null) {
            List<ImageAction> p = p();
            l.C(p, 0, imageAction);
            this.m.c(p);
        }
    }

    public void f(List<ImageAction> list) {
        if (list != null && l.u(list) > 0) {
            this.m.c(list);
        }
    }

    public void h(int i, boolean z) {
        this.m.f(i, z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007c, code lost:
        if (r1.getType() != 18) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
        com.aimi.android.common.stat.util.NewEventTrackerUtils.with(r5.j.getContext()).pageElSn(3030155).impr().track();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i() {
        /*
            r5 = this;
            com.xunmeng.pinduoduo.chat.chatBiz.view.widget.a r0 = r5.m
            java.util.List r0 = r0.d()
            boolean r1 = com.xunmeng.pinduoduo.chat.base.c.b.b(r0)
            if (r1 != 0) goto L104
            java.util.Iterator r0 = com.xunmeng.pinduoduo.aop_defensor.l.V(r0)
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L104
            java.lang.Object r1 = r0.next()
            com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction r1 = (com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction) r1
            if (r1 == 0) goto L74
            int r2 = r1.getType()
            r3 = 17
            if (r2 != r3) goto L74
            com.xunmeng.pinduoduo.chat.biz.emotion.a r2 = r5.l
            if (r2 == 0) goto L74
            com.xunmeng.pinduoduo.chat.unifylayer.config.b r2 = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a()
            com.xunmeng.pinduoduo.chat.biz.emotion.a r3 = r5.l
            java.lang.String r3 = r3.c
            int r2 = r2.g(r3)
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r4 = 2
            if (r2 != r4) goto L47
            com.xunmeng.pinduoduo.chat.biz.emotion.a r2 = r5.l
            java.lang.String r2 = r2.f9106a
            java.lang.String r4 = "mall_id"
            com.xunmeng.pinduoduo.aop_defensor.l.I(r3, r4, r2)
        L47:
            android.support.v4.view.ViewPager r2 = r5.j
            android.content.Context r2 = r2.getContext()
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r2 = com.aimi.android.common.stat.util.NewEventTrackerUtils.with(r2)
            java.lang.String r1 = r1.getLogoRes()
            java.lang.String r4 = "\ue68d"
            boolean r1 = android.text.TextUtils.equals(r4, r1)
            if (r1 == 0) goto L61
            r1 = 6180927(0x5e503f, float:8.661324E-39)
            goto L64
        L61:
            r1 = 669335(0xa3697, float:9.37938E-40)
        L64:
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r1 = r2.pageElSn(r1)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r1 = r1.append(r3)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r1 = r1.impr()
            r1.track()
            goto L10
        L74:
            if (r1 == 0) goto L98
            int r2 = r1.getType()
            r3 = 18
            if (r2 != r3) goto L98
            android.support.v4.view.ViewPager r1 = r5.j
            android.content.Context r1 = r1.getContext()
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r1 = com.aimi.android.common.stat.util.NewEventTrackerUtils.with(r1)
            r2 = 3030155(0x2e3c8b, float:4.246152E-39)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r1 = r1.pageElSn(r2)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r1 = r1.impr()
            r1.track()
            goto L10
        L98:
            if (r1 == 0) goto Lbc
            int r2 = r1.getType()
            r3 = 19
            if (r2 != r3) goto Lbc
            android.support.v4.view.ViewPager r1 = r5.j
            android.content.Context r1 = r1.getContext()
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r1 = com.aimi.android.common.stat.util.NewEventTrackerUtils.with(r1)
            r2 = 4307393(0x41b9c1, float:6.035943E-39)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r1 = r1.pageElSn(r2)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r1 = r1.impr()
            r1.track()
            goto L10
        Lbc:
            if (r1 == 0) goto Le0
            int r2 = r1.getType()
            r3 = 11
            if (r2 != r3) goto Le0
            android.support.v4.view.ViewPager r1 = r5.j
            android.content.Context r1 = r1.getContext()
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r1 = com.aimi.android.common.stat.util.NewEventTrackerUtils.with(r1)
            r2 = 5577019(0x55193b, float:7.815068E-39)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r1 = r1.pageElSn(r2)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r1 = r1.impr()
            r1.track()
            goto L10
        Le0:
            if (r1 == 0) goto L10
            int r1 = r1.getType()
            r2 = 15
            if (r1 != r2) goto L10
            android.support.v4.view.ViewPager r1 = r5.j
            android.content.Context r1 = r1.getContext()
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r1 = com.aimi.android.common.stat.util.NewEventTrackerUtils.with(r1)
            r2 = 2413478(0x24d3a6, float:3.382003E-39)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r1 = r1.pageElSn(r2)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r1 = r1.impr()
            r1.track()
            goto L10
        L104:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.biz.b.a.a.i():void");
    }

    public a(ViewPager viewPager, View view) {
        this.j = viewPager;
        this.k = view;
    }

    public void g(int i) {
        List<ImageAction> p = p();
        Iterator V = l.V(p);
        while (V.hasNext()) {
            ImageAction imageAction = (ImageAction) V.next();
            if (imageAction != null && imageAction.getType() == i) {
                V.remove();
            }
        }
        this.m.c(p);
    }
}
