package com.xunmeng.pinduoduo.secure.d;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private static a e = new a() { // from class: com.xunmeng.pinduoduo.secure.d.d.1
        @Override // com.xunmeng.pinduoduo.secure.d.d.a
        public String a(String str, String str2) {
            return str2;
        }

        @Override // com.xunmeng.pinduoduo.secure.d.d.a
        public void b(String str, String str2) {
        }

        @Override // com.xunmeng.pinduoduo.secure.d.d.a
        public void c(String str) {
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        String a(String str, String str2);

        void b(String str, String str2);

        void c(String str);
    }

    public static String b(String str, String str2) {
        return e.a(str, str2);
    }

    public static void c(String str, String str2) {
        e.b(str, str2);
    }

    public static void d(String str) {
        e.c(str);
    }

    public static void a(a aVar) {
        e = aVar;
    }
}
