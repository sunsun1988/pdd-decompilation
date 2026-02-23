package com.xunmeng.pinduoduo.util;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.a;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f {
    private static a c = new a();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a implements a.InterfaceC0493a {
        private com.xunmeng.pinduoduo.mmkv.a e;

        @Override // com.xunmeng.pinduoduo.basekit.util.a.InterfaceC0493a
        public synchronized void a(String str, String str2, String str3) {
            f(str);
            com.xunmeng.pinduoduo.mmkv.a aVar = this.e;
            if (aVar != null) {
                aVar.putString(str2, str3);
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.util.a.InterfaceC0493a
        public synchronized void b(String str, String str2, long j) {
            f(str);
            com.xunmeng.pinduoduo.mmkv.a aVar = this.e;
            if (aVar != null) {
                aVar.putLong(str2, j);
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.util.a.InterfaceC0493a
        public synchronized String c(String str, String str2) {
            f(str);
            com.xunmeng.pinduoduo.mmkv.a aVar = this.e;
            if (aVar != null) {
                return aVar.b(str2);
            }
            return com.pushsdk.a.d;
        }

        @Override // com.xunmeng.pinduoduo.basekit.util.a.InterfaceC0493a
        public synchronized long d(String str, String str2) {
            f(str);
            com.xunmeng.pinduoduo.mmkv.a aVar = this.e;
            if (aVar != null) {
                return aVar.e(str2);
            }
            return 0L;
        }

        private void f(String str) {
            if (this.e == null) {
                this.e = com.xunmeng.pinduoduo.ag.a.f(str, "PddUI");
            }
        }

        private a() {
        }
    }

    public static boolean a() {
        return d("com.tencent.mm");
    }

    public static String b() {
        return com.xunmeng.pinduoduo.basekit.util.a.e(c);
    }

    private static boolean d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String b = b();
        if (TextUtils.isEmpty(b)) {
            return false;
        }
        return b.contains(str);
    }
}
