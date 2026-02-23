package com.xunmeng.pinduoduo.common.upload.entity;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {
    private String c;
    private String d;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f13830a;
        public String b;

        public static a c() {
            return new a();
        }

        public g f() {
            return new g(this);
        }

        private a() {
        }

        public a d(String str) {
            this.f13830a = str;
            return this;
        }

        public a e(String str) {
            this.b = str;
            return this;
        }
    }

    public String toString() {
        return "ApplicationHostEntity{applicationSignatureHost=" + this.c + "', applicationUploadHost=" + this.d + '}';
    }

    private g(a aVar) {
        this.c = aVar.f13830a;
        this.d = aVar.b;
    }

    private g() {
    }

    public String a() {
        return this.c;
    }

    public String b() {
        return this.d;
    }
}
