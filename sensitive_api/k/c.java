package com.xunmeng.pinduoduo.sensitive_api.k;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static Class<com.xunmeng.pinduoduo.sensitive_api.k.a> f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a implements com.xunmeng.pinduoduo.sensitive_api.k.a {
        private TelephonyManager f(Context context) {
            if (context == null) {
                return null;
            }
            try {
                return (TelephonyManager) context.getSystemService("phone");
            } catch (Throwable th) {
                ThrowableExtension.printStackTrace(th);
                return null;
            }
        }

        @Override // com.xunmeng.pinduoduo.sensitive_api.k.a
        public String a(Context context, String str) {
            TelephonyManager f = f(context);
            if (f != null) {
                try {
                    return f.getNetworkOperatorName();
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                    return com.pushsdk.a.d;
                }
            }
            return com.pushsdk.a.d;
        }

        @Override // com.xunmeng.pinduoduo.sensitive_api.k.a
        public String b(Context context, String str) {
            TelephonyManager f = f(context);
            if (f != null) {
                try {
                    return f.getNetworkOperator();
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                    return com.pushsdk.a.d;
                }
            }
            return com.pushsdk.a.d;
        }

        @Override // com.xunmeng.pinduoduo.sensitive_api.k.a
        public String c(WifiInfo wifiInfo, String str) {
            return wifiInfo.getMacAddress();
        }

        @Override // com.xunmeng.pinduoduo.sensitive_api.k.a
        public String d(String str) {
            return d.a();
        }

        @Override // com.xunmeng.pinduoduo.sensitive_api.k.a
        public String e(Context context, String str) {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        }

        a() {
        }
    }

    private static com.xunmeng.pinduoduo.sensitive_api.k.a g() {
        Class<com.xunmeng.pinduoduo.sensitive_api.k.a> cls = f;
        if (cls != null) {
            try {
                return cls.newInstance();
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return new a();
    }

    private static void h() {
        f = com.xunmeng.pinduoduo.sensitive_api.j.b.class;
    }

    public static String a(Context context, String str) {
        return g().a(context, str);
    }

    public static String b(Context context, String str) {
        return g().b(context, str);
    }

    public static String c(WifiInfo wifiInfo, String str) {
        return g().c(wifiInfo, str);
    }

    public static String d(String str) {
        return g().d(str);
    }

    public static String e(Context context, String str) {
        return g().e(context, str);
    }

    static {
        h();
    }
}
