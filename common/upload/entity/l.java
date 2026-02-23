package com.xunmeng.pinduoduo.common.upload.entity;

import com.xunmeng.core.log.Logger;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class l {
    private int g;
    private byte[] h;
    private int i;
    private int j;
    private boolean k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private int p;
    private String q;
    private JSONObject r;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public byte[] f13836a;
        public int b;
        public int c;
        public boolean d;
        public int e = 5242880;
        public JSONObject f;

        public l m() {
            return new l(this);
        }

        public a g(byte[] bArr) {
            this.f13836a = bArr;
            return this;
        }

        public a h(int i) {
            this.c = i;
            return this;
        }

        public a i(int i) {
            this.b = i;
            return this;
        }

        public a j(boolean z) {
            this.d = z;
            return this;
        }

        public a k(int i) {
            this.e = i;
            return this;
        }

        public a l(JSONObject jSONObject) {
            this.f = jSONObject;
            return this;
        }
    }

    public byte[] a() {
        try {
            int i = this.o;
            int i2 = this.p;
            if (i == i2 - 1) {
                int i3 = this.m;
                int i4 = this.n;
                int i5 = (i3 - i4) / 2;
                byte[] copyOfRange = Arrays.copyOfRange(this.h, i4, i4 + i5);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cH\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(this.n), Integer.valueOf(this.n + i5));
                this.o++;
                this.n += i5;
                return copyOfRange;
            } else if (i == i2) {
                byte[] copyOfRange2 = Arrays.copyOfRange(this.h, this.n, this.m);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cH\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(this.n), Integer.valueOf(this.m));
                this.l = true;
                return copyOfRange2;
            } else {
                byte[] bArr = this.h;
                int i6 = this.n;
                byte[] copyOfRange3 = Arrays.copyOfRange(bArr, i6, this.g + i6);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073cH\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(this.n), Integer.valueOf(this.n + this.g));
                this.o++;
                this.n += this.g;
                return copyOfRange3;
            }
        } catch (Exception e) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073dK\u0005\u0007%s", "0", e.toString());
            return null;
        }
    }

    private l(a aVar) {
        this.g = 5242880;
        this.m = 0;
        this.n = 0;
        this.h = aVar.f13836a;
        this.j = aVar.c;
        this.i = aVar.b;
        this.k = aVar.d;
        int i = aVar.e;
        this.g = i;
        int i2 = this.j;
        this.o = i2;
        int length = this.h.length;
        this.m = length;
        this.p = (i2 + (((length - 1) / i) + 1)) - 1;
        JSONArray jSONArray = new JSONArray();
        for (int i3 = this.j; i3 <= this.p; i3++) {
            jSONArray.put(i3);
        }
        this.q = jSONArray.toString();
        this.r = aVar.f;
    }

    public String b() {
        return this.q;
    }

    public int c() {
        return this.i;
    }

    public boolean d() {
        return this.k;
    }

    public boolean e() {
        return this.l;
    }

    public JSONObject f() {
        return this.r;
    }
}
