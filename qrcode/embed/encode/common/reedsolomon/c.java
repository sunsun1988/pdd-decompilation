package com.xunmeng.pinduoduo.qrcode.embed.encode.common.reedsolomon;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class c {
    private final a b;
    private final List<b> c;

    private b d(int i) {
        if (i >= l.u(this.c)) {
            List<b> list = this.c;
            b bVar = (b) l.y(list, l.u(list) - 1);
            for (int u = l.u(this.c); u <= i; u++) {
                a aVar = this.b;
                bVar = bVar.f(new b(aVar, new int[]{1, aVar.l((u - 1) + aVar.p())}));
                this.c.add(bVar);
            }
        }
        return (b) l.y(this.c, i);
    }

    public void a(int[] iArr, int i) {
        if (i != 0) {
            int length = iArr.length - i;
            if (length > 0) {
                b d = d(i);
                int[] iArr2 = new int[length];
                System.arraycopy(iArr, 0, iArr2, 0, length);
                int[] a2 = new b(this.b, iArr2).g(i, 1).h(d)[1].a();
                int length2 = i - a2.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    iArr[length + i2] = 0;
                }
                System.arraycopy(a2, 0, iArr, length + length2, a2.length);
                return;
            }
            throw new IllegalArgumentException("No data bytes provided");
        }
        throw new IllegalArgumentException("No error correction bytes");
    }

    public c(a aVar) {
        this.b = aVar;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        arrayList.add(new b(aVar, new int[]{1}));
    }
}
