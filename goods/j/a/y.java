package com.xunmeng.pinduoduo.goods.j.a;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.stat.EventStat;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.LegoSection;
import com.xunmeng.pinduoduo.goods.utils.track.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class y implements com.xunmeng.pinduoduo.lego.service.a {
    public static com.android.efix.a b;
    public x c;
    private final LegoSection e;
    private final GoodsDynamicSection f;

    private void g(Context context, com.xunmeng.pinduoduo.goods.entity.h hVar) {
        if (!com.android.efix.d.c(new Object[]{context, hVar}, this, b, false, 7782).f1422a && hVar != null && context != null) {
            if (!com.xunmeng.pinduoduo.goods.util.j.ax()) {
                com.xunmeng.pinduoduo.goods.dynamic.b.b.f(context, hVar);
                return;
            }
            EventStat.Op d = com.xunmeng.pinduoduo.goods.utils.track.b.d(hVar.c);
            String str = hVar.d;
            if (d != null) {
                b.a g = com.xunmeng.pinduoduo.goods.dynamic.b.b.g(context, hVar);
                g.q(d);
                if (!TextUtils.isEmpty(str)) {
                    g.r(str);
                }
                g.p();
                return;
            }
            com.xunmeng.pinduoduo.goods.dynamic.b.b.f(context, hVar);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00b6, code lost:
        if (r4.equals("updateImprTrackList") == false) goto L21;
     */
    @Override // com.xunmeng.pinduoduo.lego.service.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(java.util.List<java.lang.Object> r8, android.content.Context r9) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 384
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.j.a.y.a(java.util.List, android.content.Context):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0058, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r1, "openUrl") != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(android.content.Context r8, com.xunmeng.pinduoduo.goods.j.a.w r9) {
        /*
            r7 = this;
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r8
            r3 = 1
            r1[r3] = r9
            com.android.efix.a r4 = com.xunmeng.pinduoduo.goods.j.a.y.b
            r5 = 7777(0x1e61, float:1.0898E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r7, r4, r2, r5)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L16
            return
        L16:
            com.xunmeng.pinduoduo.goods.entity.h r1 = r9.c
            r7.g(r8, r1)
            java.lang.String r1 = r9.f15989a
            if (r1 != 0) goto L20
            return
        L20:
            r4 = 0
            r5 = -1
            int r6 = com.xunmeng.pinduoduo.aop_defensor.l.i(r1)
            switch(r6) {
                case -1931275169: goto L65;
                case -1913642710: goto L5b;
                case -1263203643: goto L52;
                case -710984497: goto L48;
                case -516304011: goto L3e;
                case 994074554: goto L34;
                case 1524121173: goto L2a;
                default: goto L29;
            }
        L29:
            goto L6f
        L2a:
            java.lang.String r0 = "openGroup"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r0)
            if (r0 == 0) goto L6f
            r0 = 0
            goto L70
        L34:
            java.lang.String r0 = "promoteTag"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r0)
            if (r0 == 0) goto L6f
            r0 = 6
            goto L70
        L3e:
            java.lang.String r0 = "joinGroup"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r0)
            if (r0 == 0) goto L6f
            r0 = 1
            goto L70
        L48:
            java.lang.String r0 = "highLayer"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r0)
            if (r0 == 0) goto L6f
            r0 = 3
            goto L70
        L52:
            java.lang.String r2 = "openUrl"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r2)
            if (r1 == 0) goto L6f
            goto L70
        L5b:
            java.lang.String r0 = "showToast"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r0)
            if (r0 == 0) goto L6f
            r0 = 5
            goto L70
        L65:
            java.lang.String r0 = "showAlert"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r0)
            if (r0 == 0) goto L6f
            r0 = 4
            goto L70
        L6f:
            r0 = -1
        L70:
            switch(r0) {
                case 0: goto L92;
                case 1: goto L92;
                case 2: goto L8c;
                case 3: goto L86;
                case 4: goto L80;
                case 5: goto L7a;
                case 6: goto L74;
                default: goto L73;
            }
        L73:
            goto L97
        L74:
            com.xunmeng.pinduoduo.goods.j.a.n r4 = new com.xunmeng.pinduoduo.goods.j.a.n
            r4.<init>()
            goto L97
        L7a:
            com.xunmeng.pinduoduo.goods.j.a.t r4 = new com.xunmeng.pinduoduo.goods.j.a.t
            r4.<init>()
            goto L97
        L80:
            com.xunmeng.pinduoduo.goods.j.a.d r4 = new com.xunmeng.pinduoduo.goods.j.a.d
            r4.<init>()
            goto L97
        L86:
            com.xunmeng.pinduoduo.goods.j.a.p r4 = new com.xunmeng.pinduoduo.goods.j.a.p
            r4.<init>()
            goto L97
        L8c:
            com.xunmeng.pinduoduo.goods.j.a.s r4 = new com.xunmeng.pinduoduo.goods.j.a.s
            r4.<init>()
            goto L97
        L92:
            com.xunmeng.pinduoduo.goods.j.a.q r4 = new com.xunmeng.pinduoduo.goods.j.a.q
            r4.<init>()
        L97:
            if (r4 == 0) goto La0
            com.google.gson.JsonElement r9 = r9.b
            com.xunmeng.pinduoduo.goods.entity.LegoSection r0 = r7.e
            r4.a(r8, r9, r0)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.j.a.y.d(android.content.Context, com.xunmeng.pinduoduo.goods.j.a.w):void");
    }

    public y(GoodsDynamicSection goodsDynamicSection, LegoSection legoSection) {
        this.f = goodsDynamicSection;
        this.e = legoSection;
    }
}
