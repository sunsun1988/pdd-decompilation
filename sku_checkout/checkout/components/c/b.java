package com.xunmeng.pinduoduo.sku_checkout.checkout.components.c;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.util.r;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public final e f21267a;
    public final f b;

    public b(com.xunmeng.pinduoduo.sku_checkout.checkout.data.a.a aVar) {
        boolean z;
        e eVar = new e();
        this.f21267a = eVar;
        f fVar = new f();
        this.b = fVar;
        eVar.f21270a = aVar.f21475a;
        eVar.b = aVar.b;
        eVar.d = aVar.c;
        eVar.f = aVar.e;
        eVar.e = r.b(aVar.d, -6513508);
        Integer num = aVar.f;
        boolean z2 = false;
        if (num != null && p.b(num) == 1) {
            z = true;
        } else {
            z = false;
        }
        eVar.g = z;
        Integer num2 = aVar.g;
        if (num2 != null && p.b(num2) == 1) {
            z2 = true;
        }
        eVar.h = z2;
        eVar.i = aVar.o;
        if (!TextUtils.isEmpty(eVar.f21270a) && !TextUtils.isEmpty(eVar.b)) {
            eVar.c = eVar.f21270a + "，" + eVar.b;
        }
        eVar.k = aVar.p;
        eVar.l = aVar.q;
        eVar.j = aVar.m;
        fVar.b = aVar.h;
        fVar.f21271a = aVar.n;
        fVar.c = aVar.i;
        fVar.d = aVar.j;
        fVar.e = aVar.k;
    }
}
