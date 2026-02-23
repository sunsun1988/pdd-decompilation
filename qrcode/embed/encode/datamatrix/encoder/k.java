package com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder;

import com.xunmeng.pinduoduo.timeline.constant.Consts;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k {
    static final k[] c;
    private static k[] n;
    public final int d;
    public final int e;
    private final boolean o;
    private final int p;
    private final int q;
    private final int r;
    private final int s;
    private final int t;

    public k(boolean z, int i, int i2, int i3, int i4, int i5) {
        this(z, i, i2, i3, i4, i5, i, i2);
    }

    static {
        k[] kVarArr = {new k(false, 3, 5, 8, 8, 1), new k(false, 5, 7, 10, 10, 1), new k(true, 5, 7, 16, 6, 1), new k(false, 8, 10, 12, 12, 1), new k(true, 10, 11, 14, 6, 2), new k(false, 12, 12, 14, 14, 1), new k(true, 16, 14, 24, 10, 1), new k(false, 18, 14, 16, 16, 1), new k(false, 22, 18, 18, 18, 1), new k(true, 22, 18, 16, 10, 2), new k(false, 30, 20, 20, 20, 1), new k(true, 32, 24, 16, 14, 2), new k(false, 36, 24, 22, 22, 1), new k(false, 44, 28, 24, 24, 1), new k(true, 49, 28, 22, 14, 2), new k(false, 62, 36, 14, 14, 4), new k(false, 86, 42, 16, 16, 4), new k(false, Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS, 48, 18, 18, 4), new k(false, 144, 56, 20, 20, 4), new k(false, 174, 68, 22, 22, 4), new k(false, 204, 84, 24, 24, 4, 102, 42), new k(false, 280, 112, 14, 14, 16, 140, 56), new k(false, 368, 144, 16, 16, 16, 92, 36), new k(false, 456, 192, 18, 18, 16, Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS, 48), new k(false, 576, 224, 20, 20, 16, 144, 56), new k(false, 696, 272, 22, 22, 16, 174, 68), new k(false, 816, 336, 24, 24, 16, 136, 56), new k(false, 1050, 408, 18, 18, 36, 175, 68), new k(false, 1304, 496, 20, 20, 36, 163, 62), new d()};
        c = kVarArr;
        n = kVarArr;
    }

    public static k f(int i, SymbolShapeHint symbolShapeHint, com.xunmeng.pinduoduo.qrcode.embed.encode.b bVar, com.xunmeng.pinduoduo.qrcode.embed.encode.b bVar2, boolean z) {
        k[] kVarArr;
        for (k kVar : n) {
            if ((symbolShapeHint != SymbolShapeHint.FORCE_SQUARE || !kVar.o) && ((symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || kVar.o) && ((bVar == null || (kVar.i() >= bVar.a() && kVar.j() >= bVar.b())) && ((bVar2 == null || (kVar.i() <= bVar2.a() && kVar.j() <= bVar2.b())) && i <= kVar.p)))) {
                return kVar;
            }
        }
        if (!z) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: " + i);
    }

    private int u() {
        int i = this.r;
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2 && i != 4) {
                if (i == 16) {
                    return 4;
                }
                if (i == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i2;
    }

    private int v() {
        int i = this.r;
        if (i == 1 || i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public int a() {
        return this.p / this.s;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.o) {
            str = "Rectangular Symbol:";
        } else {
            str = "Square Symbol:";
        }
        sb.append(str);
        sb.append(" data region ");
        sb.append(this.d);
        sb.append('x');
        sb.append(this.e);
        sb.append(", symbol size ");
        sb.append(i());
        sb.append('x');
        sb.append(j());
        sb.append(", symbol data size ");
        sb.append(g());
        sb.append('x');
        sb.append(h());
        sb.append(", codewords ");
        sb.append(this.p);
        sb.append('+');
        sb.append(this.q);
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.o = z;
        this.p = i;
        this.q = i2;
        this.d = i3;
        this.e = i4;
        this.r = i5;
        this.s = i6;
        this.t = i7;
    }

    public final int g() {
        return u() * this.d;
    }

    public final int h() {
        return v() * this.e;
    }

    public final int i() {
        return g() + (u() * 2);
    }

    public final int j() {
        return h() + (v() * 2);
    }

    public int b(int i) {
        return this.s;
    }

    public final int m(int i) {
        return this.t;
    }

    public final int k() {
        return this.p;
    }

    public final int l() {
        return this.q;
    }
}
