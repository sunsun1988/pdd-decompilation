package com.xunmeng.pinduoduo.web.d;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {
    private com.xunmeng.pinduoduo.web.d.a.b j;
    private String k;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static e f25956a = new e(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.web.d.e$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f25955a;

        static {
            int[] iArr = new int[FastJS.WebViewKernelType.values().length];
            f25955a = iArr;
            try {
                iArr[FastJS.WebViewKernelType.MECO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f25955a[FastJS.WebViewKernelType.SYSTEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f25955a[FastJS.WebViewKernelType.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b() {
        if (this.j != null) {
            return true;
        }
        try {
            FastJS.WebViewKernelType webViewKernelType = FastJS.getWebViewKernelType();
            this.k = webViewKernelType.name;
            int i = AnonymousClass1.f25955a[webViewKernelType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        return false;
                    }
                } else {
                    this.j = com.xunmeng.pinduoduo.web.d.a.a.a();
                }
            } else {
                this.j = com.xunmeng.pinduoduo.web.d.a.d.a();
            }
            return true;
        } catch (Throwable th) {
            Logger.e("UnoCookie.CookieManageProxy", "ensureInitCookieManage: ", th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String e(String str, String str2) {
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Pw\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        } catch (Throwable th) {
            Logger.e("UnoCookie.CookieManageProxy", "getCookie: exception, ", th);
        }
        if (!b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Px", "0");
            return com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.web.d.a.b bVar = this.j;
        if (bVar != null) {
            return bVar.d(str);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Py", "0");
        return com.pushsdk.a.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(String str, String str2, String str3) {
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Pz\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, com.aimi.android.hybrid.k.a.b(str2), str3);
            if (!b()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qd", "0");
                return;
            }
            com.xunmeng.pinduoduo.web.d.a.b bVar = this.j;
            if (bVar != null) {
                bVar.h(str, str2);
            }
        } catch (Throwable th) {
            Logger.e("UnoCookie.CookieManageProxy", "setCookie: exception, ", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(String str) {
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qe\u0005\u0007%s", "0", str);
            if (!b()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qd", "0");
                return;
            }
            com.xunmeng.pinduoduo.web.d.a.b bVar = this.j;
            if (bVar != null) {
                bVar.e();
            }
        } catch (Throwable th) {
            Logger.e("UnoCookie.CookieManageProxy", "save: exception, ", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(String str) {
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qg\u0005\u0007%s", "0", str);
            if (!b()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qd", "0");
                return;
            }
            com.xunmeng.pinduoduo.web.d.a.b bVar = this.j;
            if (bVar != null) {
                bVar.i();
            }
        } catch (Throwable th) {
            Logger.e("UnoCookie.CookieManageProxy", "removeAllCookie: exception, ", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(String str) {
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075R6\u0005\u0007%s", "0", str);
            if (!b()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qd", "0");
                return;
            }
            com.xunmeng.pinduoduo.web.d.a.b bVar = this.j;
            if (bVar != null) {
                bVar.g();
            }
        } catch (Throwable th) {
            Logger.e("UnoCookie.CookieManageProxy", "removeSessionCookie: exception, ", th);
        }
    }

    /* synthetic */ e(AnonymousClass1 anonymousClass1) {
        this();
    }

    private e() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static e a() {
        return a.f25956a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.xunmeng.pinduoduo.web.d.a.b c() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String d() {
        return this.k;
    }
}
