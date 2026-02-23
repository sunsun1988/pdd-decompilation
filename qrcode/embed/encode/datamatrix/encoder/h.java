package com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder;

import java.nio.charset.Charset;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class h {
    private int A;

    /* renamed from: a  reason: collision with root package name */
    int f19677a;
    private final String t;
    private SymbolShapeHint u;
    private com.xunmeng.pinduoduo.qrcode.embed.encode.b v;
    private com.xunmeng.pinduoduo.qrcode.embed.encode.b w;
    private final StringBuilder x;
    private int y;
    private k z;

    public void m() {
        this.y = -1;
    }

    public void s() {
        this.z = null;
    }

    private int B() {
        return com.xunmeng.pinduoduo.aop_defensor.l.m(this.t) - this.A;
    }

    public void c(com.xunmeng.pinduoduo.qrcode.embed.encode.b bVar, com.xunmeng.pinduoduo.qrcode.embed.encode.b bVar2) {
        this.v = bVar;
        this.w = bVar2;
    }

    public char f() {
        return this.t.charAt(this.f19677a);
    }

    public void h(String str) {
        this.x.append(str);
    }

    public void i(char c) {
        this.x.append(c);
    }

    public int j() {
        return this.x.length();
    }

    public boolean n() {
        if (this.f19677a < B()) {
            return true;
        }
        return false;
    }

    public k p() {
        return (k) com.xunmeng.pinduoduo.qrcode.embed.encode.a.a(this.z);
    }

    public void r(int i) {
        k kVar = this.z;
        if (kVar == null || i > kVar.k()) {
            this.z = k.f(i, this.u, this.v, this.w, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(String str) {
        byte[] bytes = str.getBytes(Charset.forName("ISO-8859-1"));
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            char c = (char) (bytes[i] & 255);
            if (c == '?' && str.charAt(i) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c);
        }
        this.t = sb.toString();
        this.u = SymbolShapeHint.FORCE_NONE;
        this.x = new StringBuilder(com.xunmeng.pinduoduo.aop_defensor.l.m(str));
        this.y = -1;
    }

    public int o() {
        return B() - this.f19677a;
    }

    public void q() {
        r(j());
    }

    public void b(SymbolShapeHint symbolShapeHint) {
        this.u = symbolShapeHint;
    }

    public void e(int i) {
        this.A = i;
    }

    public void l(int i) {
        this.y = i;
    }

    public String d() {
        return this.t;
    }

    public StringBuilder g() {
        return this.x;
    }

    public int k() {
        return this.y;
    }
}
