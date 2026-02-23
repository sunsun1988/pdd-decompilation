package com.xunmeng.pinduoduo.common.upload.entity;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public String f13825a;
    public long b;
    public long c;
    public String d;
    public String e;
    public long f;
    public long g;
    public long h;
    public long i;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f13826a;
        public long b;
        public long c;
        public String d;
        public String e;
        public long f;
        public long g;
        public long h;
        public long i;

        public static a j() {
            return new a();
        }

        public c k() {
            return new c(this);
        }

        private a() {
        }

        public a l(long j) {
            this.b = j;
            return this;
        }

        public a m(String str) {
            this.f13826a = str;
            return this;
        }

        public a n(long j) {
            this.c = j;
            return this;
        }

        public a o(String str) {
            this.d = str;
            return this;
        }

        public a p(String str) {
            this.e = str;
            return this;
        }

        public a q(long j) {
            this.g = j;
            return this;
        }

        public a r(long j) {
            this.f = j;
            return this;
        }

        public a s(long j) {
            this.i = j;
            return this;
        }

        public a t(long j) {
            this.h = j;
            return this;
        }
    }

    public String toString() {
        return "ImageUploadResponse{url='" + this.f13825a + "', width=" + this.b + ", height=" + this.c + ", size=" + this.f + ", eTag='" + this.d + "', processedWidth='" + this.h + "', processedHeight='" + this.i + "', processedSize='" + this.g + "', processedUrl='" + this.e + "'}";
    }

    private c(a aVar) {
        this.f13825a = aVar.f13826a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.i = aVar.i;
        this.h = aVar.h;
    }

    public String j() {
        return this.f13825a;
    }

    public long k() {
        return this.b;
    }

    public long l() {
        return this.c;
    }

    public String m() {
        return this.d;
    }
}
