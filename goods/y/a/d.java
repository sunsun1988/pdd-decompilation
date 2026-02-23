package com.xunmeng.pinduoduo.goods.y.a;

import android.view.ViewStub;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.entity.BubbleSection;
import com.xunmeng.pinduoduo.goods.entity.RulerTag;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private boolean g = false;
    private e h;
    private final ViewStub i;

    public void a(BubbleSection bubbleSection) {
        if (bubbleSection != null && this.h != null) {
            String type = bubbleSection.getType();
            if (type == null) {
                type = "empty";
            }
            char c = 65535;
            int i = l.i(type);
            if (i != 3492908) {
                if (i == 746324807 && l.R(type, "black_brand")) {
                    c = 0;
                }
            } else if (l.R(type, RulerTag.RANK)) {
                c = 1;
            }
            if (c != 0) {
                if (c != 1) {
                    this.h.e();
                    return;
                } else {
                    this.h.d(bubbleSection.getRank());
                    return;
                }
            }
            this.h.c(bubbleSection.getBlackBrand());
        }
    }

    public void b() {
        if (this.h == null) {
            return;
        }
        if (this.i.getParent() != null) {
            this.h.b(this.i);
        }
        this.h.f();
        this.h.g(0.0f);
    }

    public void c(float f) {
        boolean z;
        e eVar = this.h;
        if (eVar == null) {
            return;
        }
        eVar.g(f);
        if (this.h.f16311a != null && this.h.f16311a.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!this.g && f >= 1.0f && z) {
            this.h.i();
            this.g = true;
        }
    }

    public boolean d() {
        e eVar = this.h;
        if (eVar != null && eVar.h()) {
            return true;
        }
        return false;
    }

    public void e() {
        e eVar = this.h;
        if (eVar == null) {
            return;
        }
        eVar.j();
    }

    public void f() {
        e eVar = this.h;
        if (eVar == null) {
            return;
        }
        eVar.k();
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r6, "black_brand") == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public d(android.view.ViewStub r6, com.xunmeng.pinduoduo.goods.entity.BubbleSection r7) {
        /*
            r5 = this;
            r5.<init>()
            r0 = 0
            r5.g = r0
            r5.i = r6
            if (r7 != 0) goto Lb
            return
        Lb:
            java.lang.String r6 = r7.getType()
            if (r6 != 0) goto L13
            java.lang.String r6 = "empty"
        L13:
            r1 = -1
            int r2 = com.xunmeng.pinduoduo.aop_defensor.l.i(r6)
            r3 = 3492908(0x354c2c, float:4.894607E-39)
            r4 = 1
            if (r2 == r3) goto L2d
            r3 = 746324807(0x2c7c0347, float:3.5813173E-12)
            if (r2 == r3) goto L24
            goto L37
        L24:
            java.lang.String r2 = "black_brand"
            boolean r6 = com.xunmeng.pinduoduo.aop_defensor.l.R(r6, r2)
            if (r6 == 0) goto L37
            goto L38
        L2d:
            java.lang.String r0 = "rank"
            boolean r6 = com.xunmeng.pinduoduo.aop_defensor.l.R(r6, r0)
            if (r6 == 0) goto L37
            r0 = 1
            goto L38
        L37:
            r0 = -1
        L38:
            if (r0 == 0) goto L50
            if (r0 == r4) goto L44
            com.xunmeng.pinduoduo.goods.y.a.e r6 = new com.xunmeng.pinduoduo.goods.y.a.e
            r6.<init>()
            r5.h = r6
            goto L5b
        L44:
            com.xunmeng.pinduoduo.goods.y.a.e r6 = new com.xunmeng.pinduoduo.goods.y.a.e
            com.xunmeng.pinduoduo.goods.entity.bubble.Rank r7 = r7.getRank()
            r6.<init>(r7)
            r5.h = r6
            goto L5b
        L50:
            com.xunmeng.pinduoduo.goods.y.a.e r6 = new com.xunmeng.pinduoduo.goods.y.a.e
            com.xunmeng.pinduoduo.goods.entity.bubble.BlackBrand r7 = r7.getBlackBrand()
            r6.<init>(r7)
            r5.h = r6
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.y.a.d.<init>(android.view.ViewStub, com.xunmeng.pinduoduo.goods.entity.BubbleSection):void");
    }
}
