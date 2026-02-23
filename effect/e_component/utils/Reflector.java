package com.xunmeng.pinduoduo.effect.e_component.utils;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Reflector {

    /* renamed from: a  reason: collision with root package name */
    public static final String f14422a = com.xunmeng.pinduoduo.effect.e_component.a.b.a("Reflector");
    protected Class<?> b;
    protected Constructor c;
    protected Field d;
    protected Method e;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends Reflector {
        protected Throwable k;

        public static a m(String str, boolean z, ClassLoader classLoader) {
            Class cls;
            Class cls2 = null;
            try {
            } catch (Throwable th) {
                th = th;
            }
            try {
                return q(Class.forName(str, z, classLoader), null);
            } catch (Throwable th2) {
                th = th2;
                cls2 = cls;
                return q(cls2, th);
            }
        }

        public static a l(String str) {
            return m(str, true, a.class.getClassLoader());
        }

        private static a q(Class<?> cls, Throwable th) {
            a aVar = new a();
            aVar.b = cls;
            aVar.k = th;
            return aVar;
        }

        protected boolean o() {
            if (this.b == null) {
                return true;
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.effect.e_component.utils.Reflector
        public <R> R j(Object... objArr) {
            if (n()) {
                return null;
            }
            try {
                this.k = null;
                return (R) super.j(objArr);
            } catch (Throwable th) {
                this.k = th;
                return null;
            }
        }

        protected boolean n() {
            if (!o() && this.k == null) {
                return false;
            }
            return true;
        }

        @Override // com.xunmeng.pinduoduo.effect.e_component.utils.Reflector
        /* renamed from: p */
        public a i(Class<?>... clsArr) {
            if (o()) {
                return this;
            }
            try {
                this.k = null;
                super.i(clsArr);
            } catch (Throwable th) {
                this.k = th;
            }
            return this;
        }

        protected a() {
        }
    }

    public static Reflector f(String str) throws ReflectedException {
        return g(str, true, Reflector.class.getClassLoader());
    }

    public static Reflector h(Class<?> cls) {
        Reflector reflector = new Reflector();
        reflector.b = cls;
        return reflector;
    }

    public Reflector i(Class<?>... clsArr) throws ReflectedException {
        try {
            Constructor<?> declaredConstructor = this.b.getDeclaredConstructor(clsArr);
            this.c = declaredConstructor;
            declaredConstructor.setAccessible(true);
            this.d = null;
            this.e = null;
            return this;
        } catch (Throwable th) {
            throw new ReflectedException("Oops!", th);
        }
    }

    public <R> R j(Object... objArr) throws ReflectedException {
        Constructor constructor = this.c;
        if (constructor != null) {
            try {
                return (R) constructor.newInstance(objArr);
            } catch (InvocationTargetException e) {
                throw new ReflectedException("Oops!", e.getTargetException());
            } catch (Throwable th) {
                throw new ReflectedException("Oops!", th);
            }
        }
        throw new ReflectedException("Constructor was null!");
    }

    public static Reflector g(String str, boolean z, ClassLoader classLoader) throws ReflectedException {
        try {
            return h(Class.forName(str, z, classLoader));
        } catch (Throwable th) {
            throw new ReflectedException("Oops!", th);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class ReflectedException extends Exception {
        public ReflectedException(String str) {
            super(str);
        }

        public ReflectedException(String str, Throwable th) {
            super(str, th);
        }
    }

    protected Reflector() {
    }
}
