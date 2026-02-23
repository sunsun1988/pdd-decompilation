package com.xunmeng.pinduoduo.secure;

import android.content.Context;
import android.util.Log;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class SecureNative {
    private static boolean A = true;
    private static boolean B;
    private static boolean C;

    private static native byte[] ad(byte[] bArr, byte[] bArr2, byte[] bArr3);

    private static native byte[] adw(byte[] bArr, byte[] bArr2);

    private static native byte[] ae(byte[] bArr, byte[] bArr2, byte[] bArr3);

    private static native byte[] aew(byte[] bArr, byte[] bArr2);

    public static native JSONObject ale(Context context, int i);

    public static native JSONObject alm(Context context, int i);

    public static native byte[] b(int i);

    public static native int cps();

    public static native int cr();

    public static native Map<String, Object> dsi(Context context, Map<String, Object> map);

    private static native byte[] dv(byte[] bArr);

    private static native byte[] ea(byte[] bArr);

    private static native String eb4(byte[] bArr);

    private static native String eca(byte[] bArr);

    private static native String ecb(byte[] bArr);

    private static native String ecn(byte[] bArr);

    private static native String egv(String str);

    public static native Object gal(Context context, Map<String, Object> map);

    private static native int gvv();

    public static native void itst();

    public static native String mhk(Object obj, int i, String str, String str2);

    private static native String ne(JSONObject jSONObject);

    private static native String ng(byte[] bArr);

    private static native String ng2(Context context, String str, String str2, String str3, String str4, String str5, long j, String str6);

    private static native byte[] re(byte[] bArr, byte[] bArr2);

    public static native long rs();

    public static native String s(int i);

    public static native void sb(List<String> list);

    public static native Map<String, Object> sdr(Context context, Map<String, Object> map);

    static {
        com.xunmeng.pinduoduo.secure.d.e.d("Pdd.SecureNative", "now load lib");
        try {
            try {
                com.xunmeng.pinduoduo.dynamic_so.aa.a("c++_shared");
                com.xunmeng.pinduoduo.dynamic_so.aa.a("pdd_secure");
            } catch (UnsatisfiedLinkError e) {
                Log.d("Pdd.SecureNative", "UnsatisfiedLinkError e:" + e.getMessage());
                com.xunmeng.pinduoduo.secure.d.e.h("Pdd.SecureNative", "UnsatisfiedLinkError e:%s", e.getMessage());
                A = false;
            }
        } catch (UnsatisfiedLinkError unused) {
            com.xunmeng.pinduoduo.dynamic_so.aa.a("pdd_secure");
        }
        com.xunmeng.pinduoduo.secure.d.e.e("Pdd.SecureNative", "load lib end, isLibraryLoaded: %s", Boolean.valueOf(A));
        C = false;
    }

    private static void D() {
        if (B) {
            return;
        }
        B = true;
        try {
            SE.it();
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.secure.d.e.g("Pdd.SecureNative", "tryInitEagle SE.it err:" + th);
        }
    }

    public static String c(Context context, Map<String, String> map) {
        if (!A) {
            return com.pushsdk.a.d;
        }
        String remove = map.remove(GroupMemberFTSPO.UID);
        String remove2 = map.remove("cookie");
        String remove3 = map.remove("pddid");
        return h(context, remove, remove2, remove3, null, o.a(context, remove3, map), System.currentTimeMillis(), StringUtil.getNonNullString((String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "meta_type")));
    }

    public static String f(Context context, Map<String, String> map) {
        String str;
        JSONObject jSONObject;
        if (!A) {
            return com.pushsdk.a.d;
        }
        try {
            if (map.containsKey("data_type")) {
                str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "data_type");
            } else {
                str = com.pushsdk.a.d;
            }
        } catch (Throwable th) {
            th = th;
            str = com.pushsdk.a.d;
        }
        try {
            if ("4".equals(str)) {
                jSONObject = r.a(context, map);
            } else if ("5".equals(str)) {
                jSONObject = r.b(context, map);
            } else if ("6".equals(str)) {
                jSONObject = r.c(context, map);
            } else if ("7".equals(str)) {
                jSONObject = new JSONObject();
            } else if ("12".equals(str)) {
                jSONObject = new k().a(map);
            } else {
                if (!"13".equals(str) && !"15".equals(str)) {
                    if ("16".equals(str)) {
                        jSONObject = new m().a(map);
                    } else {
                        return i(a.a().b(context, map));
                    }
                }
                jSONObject = new JSONObject();
                for (String str2 : map.keySet()) {
                    jSONObject.put(str2, com.xunmeng.pinduoduo.aop_defensor.l.h(map, str2));
                }
            }
            if (jSONObject == null) {
                com.xunmeng.pinduoduo.secure.d.e.h("Pdd.SecureNative", "getExtraInfo %s result is null", str);
                return null;
            }
            return g(jSONObject.toString().getBytes());
        } catch (Throwable th2) {
            th = th2;
            com.xunmeng.pinduoduo.secure.d.e.h("Pdd.SecureNative", "getExtraInfo %s err:%s", str, th.toString());
            return com.pushsdk.a.d;
        }
    }

    public static String t(Context context, Long l) {
        if (context == null) {
            return null;
        }
        return DeviceNative.info2(context, com.xunmeng.pinduoduo.aop_defensor.p.c(l));
    }

    public static String u(Context context, Long l, String str) {
        if (context == null) {
            return null;
        }
        return DeviceNative.info3(context, com.xunmeng.pinduoduo.aop_defensor.p.c(l), str);
    }

    public static String d(long j) {
        D();
        try {
            return SE.ue(j);
        } catch (Throwable th) {
            return "err:" + th;
        }
    }

    public static String e(long j) {
        D();
        try {
            return SE.ues(j);
        } catch (Throwable th) {
            return "err:" + th;
        }
    }

    public static String g(byte[] bArr) {
        return ng(bArr);
    }

    public static String h(Context context, String str, String str2, String str3, String str4, String str5, long j, String str6) {
        return ng2(context, str, str2, str3, str4, str5, j, str6);
    }

    public static String i(JSONObject jSONObject) {
        try {
            return ne(jSONObject);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.secure.d.e.g("Pdd.SecureNative", "ne th:" + th);
            return null;
        }
    }

    public static String j(String str) {
        return k(str.getBytes());
    }

    public static String k(byte[] bArr) {
        return eca(bArr);
    }

    public static String l(String str) {
        return egv(str);
    }

    public static String m(byte[] bArr) {
        return ecn(bArr);
    }

    public static byte[] n(byte[] bArr, byte[] bArr2) {
        return re(bArr, bArr2);
    }

    public static byte[] o(byte[] bArr, byte[] bArr2) {
        return aew(bArr, bArr2);
    }

    public static byte[] p(byte[] bArr, byte[] bArr2) {
        return adw(bArr, bArr2);
    }

    public static void q(String str, String str2, String str3, String str4, byte[] bArr, byte[] bArr2, boolean z, Map<String, String> map) {
        D();
        SE.as(str, str2, str3, str4, bArr, bArr2, z, map);
    }

    public static void r(String str, String str2, String str3, Map<String, String> map, String str4, int i) {
        D();
        SE.ts(str, str2, str3, map, str4, i);
    }

    public static byte[] v(byte[] bArr) {
        return dv(bArr);
    }

    public static int w() {
        return gvv();
    }

    public static byte[] x(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return ae(bArr, bArr2, bArr3);
    }

    public static byte[] y(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return ad(bArr, bArr2, bArr3);
    }

    public static boolean a() {
        return A;
    }

    public static boolean z() {
        return C;
    }
}
