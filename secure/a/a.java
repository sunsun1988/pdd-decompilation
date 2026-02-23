package com.xunmeng.pinduoduo.secure.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.File;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.secure.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0837a {

        /* renamed from: a  reason: collision with root package name */
        static final byte[] f20511a = {97, 110, 100, 114, 111, 105, 100, 120, 120, 46, 77, 100, 102, 121, 72, 101, 108, 112, 101, 114};
        static final byte[] b = {105, 115, 77, 100, 102, 121, 66, 121, 95, 112, 97, 99, 107, 97, 103, 101, 78, 97, 109, 101};
        static final byte[] c = {103, 101, 116, 83, 115, 105, 100, 82, 97, 110, 100, 111, 109};
        static final byte[] d = {97, 110, 100, 114, 111, 105, 100, 120, 120, 46, 74, 105, 122, 104, 97, 110, 72, 101, 108, 112, 101, 114};
        static final byte[] e = {103, 101, 116, 74, 122, 80, 108};
        static final byte[] f = {47, 100, 97, 116, 97, 47, 108, 111, 99, 97, 108, 47, 116, 109, 112, 47, 115, 101, 114, 105, 97, 108, 46, 112, 108};
        static final byte[] g = {47, 100, 97, 116, 97, 47, 108, 111, 99, 97, 108, 47, 116, 109, 112, 47, 97, 115, 115, 101, 116, 115, 47, 114, 97, 119, 47, 108, 105, 98, 97, 117, 116, 111, 106, 115, 46, 115, 111};

        static boolean h(String str, String str2) {
            try {
                Class<?> cls = Class.forName(str);
                if (cls != null) {
                    for (Method method : cls.getMethods()) {
                        if (method.getName().contains(str2)) {
                            return true;
                        }
                    }
                    return false;
                }
                return false;
            } catch (Exception unused) {
                return false;
            }
        }

        static int i() {
            int i;
            byte[] bArr = f20511a;
            if (h(new String(bArr), new String(b))) {
                i = 1;
            } else {
                i = 0;
            }
            if (h(new String(bArr), new String(c))) {
                i |= 2;
            }
            if (h(new String(d), new String(e))) {
                i |= 4;
            }
            if (l.G(new File(new String(f))) && l.G(new File(new String(g)))) {
                return i | 8;
            }
            return i;
        }

        static String j() {
            try {
                return "\"antInfo\":{\"exits\":" + i() + "}";
            } catch (Exception unused) {
                return "=";
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        static final byte[] f20512a = {106, 97, 118, 97, 46, 108, 97, 110, 103, 46, 87, 103, 122, 115, 85, 116, 105, 108};
        static final byte[] b = {103, 101, 116, 71, 74, 86, 97, 108, 117, 101};
        static final byte[] c = {106, 97, 118, 97, 46, 108, 97, 110, 103, 46, 119, 103, 122, 115, 46, 68, 101, 118, 105, 99, 101, 73, 110, 102, 111, 80, 114, 111, 112};
        static final byte[] d = {112, 101, 114, 115, 105, 115, 116, 46, 112, 104, 111, 110, 101, 46, 105, 100};

        static int e() {
            try {
                Class<?> cls = Class.forName(new String(f20512a));
                if (cls == null) {
                    return 0;
                }
                return cls.getMethod(new String(b), String.class) != null ? 1 : 0;
            } catch (Exception unused) {
                return 0;
            }
        }

        static String f() {
            try {
                Class<?> cls = Class.forName(new String(c));
                return cls == null ? com.pushsdk.a.d : (String) cls.getDeclaredMethod("getSystemProperty", String.class).invoke(cls, new String(d));
            } catch (Exception unused) {
                return com.pushsdk.a.d;
            }
        }

        static String g() {
            try {
                return "\"vInfo\":{\"exits\":" + e() + ",\"id\":\"" + f() + "\"}";
            } catch (Exception unused) {
                return "=";
            }
        }
    }

    public static String a() {
        try {
            return "fk_result={" + com.xunmeng.pinduoduo.secure.d.a.d(b.g()) + "," + com.xunmeng.pinduoduo.secure.d.a.d(C0837a.j()) + "}";
        } catch (Exception unused) {
            return "fk_result=";
        }
    }
}
