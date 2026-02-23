package com.xunmeng.pinduoduo.net_logger.c;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public String f18329a;
    public String b;
    public String c;
    public boolean d;
    public boolean e;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f18330a;
        public String b;
        public String c;
        public boolean d;
        public boolean e;

        public static a f() {
            return new a();
        }

        public d l() {
            return new d(this);
        }

        public a g(String str) {
            this.f18330a = str;
            return this;
        }

        public a h(String str) {
            this.b = str;
            return this;
        }

        public a i(String str) {
            this.c = str;
            return this;
        }

        public a j(boolean z) {
            this.d = z;
            return this;
        }

        public a k(boolean z) {
            this.e = z;
            return this;
        }

        private a() {
        }
    }

    public String toString() {
        return "NetUrlCombineStrategy{hostPrefix=" + this.f18329a + ", hostSuffix='" + this.b + "', combineHost=" + this.c + "', takeHost=" + this.d + "', takePath=" + this.e + "'}";
    }

    private d(a aVar) {
        this.f18329a = aVar.f18330a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
    }

    private d() {
    }
}
