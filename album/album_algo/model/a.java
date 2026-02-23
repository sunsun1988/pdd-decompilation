package com.xunmeng.pinduoduo.album.album_algo.model;

import android.graphics.Bitmap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public String f6181a;
    public String b;
    public Bitmap c;
    public boolean d;
    public boolean e;
    public float[] f;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.album.album_algo.model.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0335a {
        private String f;
        private String g;
        private Bitmap h;
        private boolean i;
        private float[] j;
        private boolean k;

        public a e() {
            a aVar = new a();
            aVar.f6181a = this.f;
            aVar.c = this.h;
            aVar.b = this.g;
            aVar.d = this.i;
            aVar.f = this.j;
            aVar.e = this.k;
            return aVar;
        }

        public C0335a a(String str) {
            this.f = str;
            return this;
        }

        public C0335a b(Bitmap bitmap) {
            this.h = bitmap;
            return this;
        }

        public C0335a c(float[] fArr) {
            this.j = fArr;
            return this;
        }

        public C0335a d(boolean z) {
            this.k = z;
            return this;
        }
    }

    public String toString() {
        return "AlgoRequest{playType='" + this.f6181a + "', imageUrl='" + this.b + "', bitmap=" + this.c + ", isCover=" + this.d + ", download=" + this.e + '}';
    }

    private a() {
    }

    public String g() {
        return this.f6181a;
    }

    public String h() {
        return this.b;
    }

    public Bitmap i() {
        return this.c;
    }

    public boolean j() {
        return this.d;
    }

    public float[] k() {
        return this.f;
    }

    public boolean l() {
        return this.e;
    }
}
