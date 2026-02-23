package com.xunmeng.pinduoduo.social.common.vo;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b<T> {

    /* renamed from: a  reason: collision with root package name */
    public Status f22251a;
    public String b;
    public T c;
    public ReqState d;
    public HttpError e;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f22251a != bVar.f22251a) {
            return false;
        }
        String str = this.b;
        if (str == null ? bVar.b != null : !l.R(str, bVar.b)) {
            return false;
        }
        T t = this.c;
        T t2 = bVar.c;
        if (t != null) {
            return t.equals(t2);
        }
        return t2 == null;
    }

    public static <T> b<T> f(T t) {
        return new b<>(Status.SUCCESS, t, com.pushsdk.a.d);
    }

    public static <T> b<T> g(String str, T t) {
        return new b<>(Status.ERROR, t, str);
    }

    public static <T> b<T> h(HttpError httpError, T t) {
        return new b<>(Status.ERROR, t, httpError);
    }

    public static <T> b<T> i(T t) {
        return new b<>(Status.LOADING, t, com.pushsdk.a.d);
    }

    public int hashCode() {
        int i;
        int hashCode = this.f22251a.hashCode() * 31;
        String str = this.b;
        int i2 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i3 = (hashCode + i) * 31;
        T t = this.c;
        if (t != null) {
            i2 = l.q(t);
        }
        return i3 + i2;
    }

    public String toString() {
        return "Resource{status=" + this.f22251a + ", message='" + this.b + "', data=" + this.c + '}';
    }

    public b(Status status, T t, HttpError httpError) {
        this.f22251a = status;
        this.c = t;
        this.e = httpError;
    }

    public b(Status status, T t, String str) {
        this.f22251a = status;
        this.c = t;
        this.b = str;
    }
}
