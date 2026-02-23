package com.xunmeng.pinduoduo.bridge;

import android.util.Log;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static volatile c b;
    private com.xunmeng.pinduoduo.bridge.a.a c;
    private Class<? extends com.xunmeng.pinduoduo.bridge.a.a> d;

    public static com.xunmeng.pinduoduo.bridge.a.a a() {
        if (b == null) {
            synchronized (c.class) {
                if (b == null) {
                    b = new c();
                }
            }
        }
        return b.e();
    }

    private com.xunmeng.pinduoduo.bridge.a.a e() {
        com.xunmeng.pinduoduo.bridge.a.a aVar = this.c;
        if (aVar != null) {
            return aVar;
        }
        com.xunmeng.pinduoduo.bridge.a.a f = f();
        this.c = f;
        if (f == null) {
            return new a();
        }
        return f;
    }

    private com.xunmeng.pinduoduo.bridge.a.a f() {
        Class<? extends com.xunmeng.pinduoduo.bridge.a.a> cls = this.d;
        if (cls != null) {
            try {
                return cls.newInstance();
            } catch (Exception e) {
                Log.e("SupportHtqService", String.valueOf(e));
                return null;
            }
        }
        return null;
    }

    private void h() {
        this.d = com.xunmeng.pinduoduo.debug.a.c.class;
    }

    private c() {
        h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a implements com.xunmeng.pinduoduo.bridge.a.a {
        a() {
        }

        @Override // com.xunmeng.pinduoduo.bridge.a.a
        public void a() {
        }

        @Override // com.xunmeng.pinduoduo.bridge.a.a
        public boolean b() {
            return true;
        }

        @Override // com.xunmeng.pinduoduo.bridge.a.a
        public boolean c(String str) {
            return false;
        }
    }

    static {
        g();
    }

    private static void g() {
    }
}
