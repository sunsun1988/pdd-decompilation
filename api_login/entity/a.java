package com.xunmeng.pinduoduo.api_login.entity;

import com.xunmeng.pinduoduo.api_login.interfaces.f;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    final String f6450a;
    final String b;
    final String c;
    final String d;
    int e;
    WeakReference<f> f;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.api_login.entity.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static final class C0352a {

        /* renamed from: a  reason: collision with root package name */
        String f6451a;
        String b;
        String c;
        String d;
        int e;
        WeakReference<f> f;

        public C0352a l(f fVar) {
            this.f = new WeakReference<>(fVar);
            return this;
        }

        public a m() {
            return new a(this);
        }

        public C0352a g(String str) {
            this.f6451a = str;
            return this;
        }

        public C0352a h(String str) {
            this.b = str;
            return this;
        }

        public C0352a i(String str) {
            this.c = str;
            return this;
        }

        public C0352a j(String str) {
            this.d = str;
            return this;
        }

        public C0352a k(int i) {
            this.e = i;
            return this;
        }
    }

    private a() {
        this(new C0352a());
    }

    private a(C0352a c0352a) {
        this.f6450a = c0352a.f6451a;
        this.b = c0352a.b;
        this.c = c0352a.c;
        this.d = c0352a.d;
        this.e = c0352a.e;
        this.f = c0352a.f;
    }

    public String g() {
        return this.f6450a;
    }

    public String h() {
        return this.b;
    }

    public String i() {
        return this.c;
    }

    public String j() {
        return this.d;
    }

    public int k() {
        return this.e;
    }

    public WeakReference<f> l() {
        return this.f;
    }
}
