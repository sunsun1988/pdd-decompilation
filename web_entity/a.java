package com.xunmeng.pinduoduo.web_entity;

import com.xunmeng.pinduoduo.meepo.core.base.Page;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public Page f26156a;
    public String b;
    public String c;
    public String d;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.web_entity.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0948a {
        private Page g;
        private String h;
        private String i;
        private String j;

        public static C0948a a() {
            return new C0948a();
        }

        public a f() {
            a aVar = new a();
            aVar.b = this.h;
            aVar.f26156a = this.g;
            aVar.c = this.i;
            aVar.d = this.j;
            return aVar;
        }

        public C0948a b(Page page) {
            this.g = page;
            return this;
        }

        public C0948a c(String str) {
            this.h = str;
            return this;
        }

        public C0948a d(String str) {
            this.i = str;
            return this;
        }

        public C0948a e(String str) {
            this.j = str;
            return this;
        }

        private C0948a() {
        }
    }

    public String toString() {
        return "CookiePageHost{page=" + this.f26156a + ", host='" + this.b + "', webViewTypeName='" + this.c + "', requestUrl='" + this.d + "'}";
    }

    public Page e() {
        return this.f26156a;
    }

    public String f() {
        return this.b;
    }

    public String g() {
        return this.d;
    }
}
