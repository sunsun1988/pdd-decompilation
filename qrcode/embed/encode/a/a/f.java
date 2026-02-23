package com.xunmeng.pinduoduo.qrcode.embed.encode.a.a;

import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.LinkedList;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    static final f f19674a = new f(g.b, 0, 0, 0);
    private final int k;
    private final g l;
    private final int m;
    private final int n;

    public String toString() {
        return h.h("%s bits=%d bytes=%d", d.f19672a[this.k], Integer.valueOf(this.n), Integer.valueOf(this.m));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f e(int i, int i2) {
        int i3;
        int i4 = this.n;
        g gVar = this.l;
        if (i != this.k) {
            int b = l.b(d.b[this.k], i);
            int i5 = 65535 & b;
            int i6 = b >> 16;
            gVar = gVar.d(i5, i6);
            i4 += i6;
        }
        if (i == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        return new f(gVar.d(i2, i3), i, 0, i4 + i3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f f(int i, int i2) {
        int i3;
        g gVar = this.l;
        if (this.k == 2) {
            i3 = 4;
        } else {
            i3 = 5;
        }
        return new f(gVar.d(l.b(d.c[this.k], i), i3).d(i2, 5), this.k, 0, this.n + i3 + 5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f g(int i) {
        int i2;
        g gVar = this.l;
        int i3 = this.k;
        int i4 = this.n;
        if (i3 == 4 || i3 == 2) {
            int b = l.b(d.b[i3], 0);
            int i5 = 65535 & b;
            int i6 = b >> 16;
            gVar = gVar.d(i5, i6);
            i4 += i6;
            i3 = 0;
        }
        int i7 = this.m;
        if (i7 != 0 && i7 != 31) {
            if (i7 == 62) {
                i2 = 9;
            } else {
                i2 = 8;
            }
        } else {
            i2 = 18;
        }
        f fVar = new f(gVar, i3, this.m + 1, i4 + i2);
        if (fVar.m == 2078) {
            return fVar.h(i + 1);
        }
        return fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f h(int i) {
        int i2 = this.m;
        if (i2 == 0) {
            return this;
        }
        return new f(this.l.e(i - i2, i2), this.k, 0, this.n);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean i(f fVar) {
        int i;
        int b = this.n + (l.b(d.b[this.k], fVar.k) >> 16);
        int i2 = fVar.m;
        if (i2 > 0 && ((i = this.m) == 0 || i > i2)) {
            b += 10;
        }
        if (b <= fVar.n) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.xunmeng.pinduoduo.qrcode.embed.encode.common.a j(byte[] bArr) {
        LinkedList<g> linkedList = new LinkedList();
        for (g gVar = h(bArr.length).l; gVar != null; gVar = gVar.c()) {
            linkedList.addFirst(gVar);
        }
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar = new com.xunmeng.pinduoduo.qrcode.embed.encode.common.a();
        for (g gVar2 : linkedList) {
            gVar2.a(aVar, bArr);
        }
        return aVar;
    }

    private f(g gVar, int i, int i2, int i3) {
        this.l = gVar;
        this.k = i;
        this.m = i2;
        this.n = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return this.n;
    }
}
