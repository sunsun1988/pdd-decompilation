package com.xunmeng.pinduoduo.sensitive_api_impl.a;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sensitive_api_impl.k.f;
import com.xunmeng.pinduoduo.sensitive_api_impl.k.g;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements com.xunmeng.pinduoduo.sensitive_api.j.a {
    public static com.android.efix.a A;
    Boolean B;
    private final f C;
    private final f D;
    private final f E;
    private final HashSet<String> F;
    private final HashSet<String> G;
    private final HashSet<String> H;
    private HashSet<String> I;
    private f J;

    private f L(String str, String str2) {
        e c = d.c(new Object[]{str, str2}, this, A, false, 11978);
        if (c.f1422a) {
            return (f) c.b;
        }
        if (com.xunmeng.pinduoduo.e.e.a("ab_phone_info_use_default_provider_5590", false, true)) {
            return this.D;
        }
        if (com.xunmeng.pinduoduo.sensitive_api.m.b.a().b("4", str, str2)) {
            return this.E;
        }
        if (this.F.contains(str)) {
            return this.J;
        }
        if (this.G.contains(str)) {
            return this.C;
        }
        return this.D;
    }

    private boolean M(String str) {
        e c = d.c(new Object[]{str}, this, A, false, 11994);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (N()) {
            return false;
        }
        return TextUtils.equals("ImeiDialogApiController_get_android_id_for_lamer", str) || TextUtils.equals("com.xunmeng.pinduoduo.market_ad_common.scheduler.network.OfflineV2HttpTask", str) || TextUtils.equals("com.xunmeng.pinduoduo.ut.install.NewInstallPullUpHelper", str);
    }

    private boolean N() {
        e c = d.c(new Object[0], this, A, false, 12007);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.B == null) {
            this.B = Boolean.valueOf(O());
        }
        return this.B.booleanValue();
    }

    private boolean O() {
        e c = d.c(new Object[0], this, A, false, 12008);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (TextUtils.equals(com.xunmeng.pinduoduo.basekit.a.b.b().c(), "yyb") && TextUtils.equals(Build.MANUFACTURER.toLowerCase(), "rockchip")) || (TextUtils.equals(com.xunmeng.pinduoduo.basekit.a.b.b().c(), "yyb") && TextUtils.equals(Build.MANUFACTURER.toLowerCase(), "google"));
    }

    private boolean P() {
        e c = d.c(new Object[0], this, A, false, 12009);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.sensitive_api_impl.c.L()) {
            return false;
        }
        return ("Pixel 3 XL".equals(Build.MODEL) && "dev-keys".equals(Build.TAGS) && com.xunmeng.pinduoduo.sa.b.a.b()) || Build.MODEL.contains("SandBox") || Build.MODEL.contains("Standard PC");
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String a(Context context, String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 11979);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (K(context) && !com.xunmeng.pinduoduo.sa.b.a.a()) {
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String b(Context context, String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 11980);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (K(context) && Build.VERSION.SDK_INT >= 26 && !com.xunmeng.pinduoduo.sa.b.a.a()) {
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String c(Context context, int i, String str) {
        e c = d.c(new Object[]{context, new Integer(i), str}, this, A, false, 11981);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (K(context) && !com.xunmeng.pinduoduo.sa.b.a.a()) {
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String d(Context context, String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 11982);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (K(context) && Build.VERSION.SDK_INT >= 26 && com.xunmeng.pinduoduo.sa.b.a.a() && P()) {
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String e(Context context, int i, String str) {
        e c = d.c(new Object[]{context, new Integer(i), str}, this, A, false, 11983);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (K(context) && com.xunmeng.pinduoduo.sa.b.a.a() && P()) {
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String f(Context context, int i, String str) {
        e c = d.c(new Object[]{context, new Integer(i), str}, this, A, false, 11984);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (K(context) && !com.xunmeng.pinduoduo.sa.b.a.a()) {
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String g(Context context, int i, String str) {
        e c = d.c(new Object[]{context, new Integer(i), str}, this, A, false, 11985);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (K(context) && !com.xunmeng.pinduoduo.sa.b.a.a()) {
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String h(final Context context, final String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 11986);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!com.xunmeng.pinduoduo.sa.b.a.a()) {
            return com.pushsdk.a.d;
        }
        return L("getMacAddress", str).a("getMacAddress", new com.xunmeng.pinduoduo.sensitive_api_impl.k.a<String>() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.a.c.1
            @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.a
            /* renamed from: d */
            public String e() {
                com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", "getMacAddress", str);
                return b.b(context);
            }
        }, com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String i(WifiInfo wifiInfo, String str) {
        e c = d.c(new Object[]{wifiInfo, str}, this, A, false, 11987);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!com.xunmeng.pinduoduo.sa.b.a.a()) {
            return com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", "MacInRealTime", str);
        if (Build.VERSION.SDK_INT >= 23) {
            return "02:00:00:00:00:00";
        }
        return wifiInfo.getMacAddress();
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String j(final String str) {
        e c = d.c(new Object[]{str}, this, A, false, 11988);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!com.xunmeng.pinduoduo.sa.b.a.a()) {
            return com.pushsdk.a.d;
        }
        return L("MacFromHardware", str).a("MacFromHardware", new com.xunmeng.pinduoduo.sensitive_api_impl.k.a<String>() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.a.c.2
            @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.a
            /* renamed from: c */
            public String e() {
                com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", "MacFromHardware", str);
                String a2 = com.xunmeng.pinduoduo.sensitive_api.k.d.a();
                if (com.xunmeng.pinduoduo.sensitive_api_impl.h.a.a(a2)) {
                    com.xunmeng.pinduoduo.sensitive_api_impl.b.h(str);
                }
                return a2;
            }
        }, com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String k(final String str) {
        e c = d.c(new Object[]{str}, this, A, false, 11989);
        if (c.f1422a) {
            return (String) c.b;
        }
        return L("getSerialNumber", str).a("getSerialNumber", new com.xunmeng.pinduoduo.sensitive_api_impl.k.a<String>() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.a.c.3
            @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.a
            /* renamed from: c */
            public String e() {
                com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", "getSerialNumber", str);
                return b.e(null);
            }
        }, com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String l(Context context, String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 11990);
        if (c.f1422a) {
            return (String) c.b;
        }
        return a.f().i(b.a(context), str);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String m(Context context, String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 11991);
        if (c.f1422a) {
            return (String) c.b;
        }
        return a.f().h(b.a(context), str);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String n(final Context context, final String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 11992);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!com.xunmeng.pinduoduo.sa.b.a.a()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074No", "0");
            return com.pushsdk.a.d;
        }
        return L("getAndroidId", str).a("getAndroidId", new com.xunmeng.pinduoduo.sensitive_api_impl.k.a<String>() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.a.c.4
            @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.a
            /* renamed from: f */
            public String e() {
                com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", r2, str);
                String o = c.this.o(context, str);
                if (TextUtils.isEmpty(o)) {
                    return UUID.randomUUID().toString().replaceAll("-", com.pushsdk.a.d);
                }
                return o;
            }
        }, com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String o(final Context context, final String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 11993);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!com.xunmeng.pinduoduo.sa.b.a.a() && !M(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074ND", "0");
            com.xunmeng.pinduoduo.sensitive_api_impl.b.g(str);
            return com.pushsdk.a.d;
        }
        String a2 = L("getSystemAndroidId", str).a("getSystemAndroidId", new com.xunmeng.pinduoduo.sensitive_api_impl.k.a<String>() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.a.c.5

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20579a;

            @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.a
            /* renamed from: g */
            public String e() {
                e c2 = d.c(new Object[0], this, f20579a, false, 11976);
                if (c2.f1422a) {
                    return (String) c2.b;
                }
                com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", r2, str);
                String c3 = b.c(context);
                if (TextUtils.isEmpty(c3)) {
                    Logger.logE("SAPDD.PhoneInfo", "get empty a id, caller:" + str, "0");
                    com.xunmeng.pinduoduo.sensitive_api_impl.b.f(str);
                }
                return c3;
            }
        }, com.pushsdk.a.d);
        if (!com.xunmeng.pinduoduo.sensitive_api_impl.d.c.f20585a.d(a2) && com.xunmeng.pinduoduo.sensitive_api_impl.c.v()) {
            String b = this.J.b("getAndroidId", com.pushsdk.a.d);
            if (!TextUtils.isEmpty(b) && !TextUtils.equals(a2, b)) {
                String format = String.format("android id changed from[%s] to[%s] ,clean cache", b, a2);
                Logger.logE("SAPDD.PhoneInfo", format, "0");
                if (com.xunmeng.pinduoduo.sensitive_api_impl.c.w()) {
                    com.xunmeng.pinduoduo.apm.crash.core.a.l().B(new RuntimeException(format));
                }
                this.J.c();
            }
        }
        return a2;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public int p(Context context, String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 11995);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return a.f().g(b.a(context), str);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String q(Context context, String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 11996);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (K(context) && com.xunmeng.pinduoduo.sa.b.a.a() && P()) {
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String r(Context context, String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 11997);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (K(context) && !com.xunmeng.pinduoduo.sa.b.a.a()) {
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public int s(Context context, String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 11998);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return a.f().k(b.a(context), str);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String t(Context context, String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 11999);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (K(context) && !com.xunmeng.pinduoduo.sa.b.a.a()) {
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String u(final Context context, final String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 12000);
        if (c.f1422a) {
            return (String) c.b;
        }
        return L("getPhoneType", str).a("getPhoneType", new com.xunmeng.pinduoduo.sensitive_api_impl.k.a<String>() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.a.c.6
            @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.a
            /* renamed from: f */
            public String e() {
                com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", r2, str);
                return b.d(context);
            }
        }, com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public ServiceState v(Context context, String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 12001);
        if (c.f1422a) {
            return (ServiceState) c.b;
        }
        return a.f().j(b.a(context), str);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public List<SubscriptionInfo> w(final Context context, final String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 12002);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (!com.xunmeng.pinduoduo.sa.b.a.a() && com.xunmeng.pinduoduo.sa.b.a.b()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074NS", "0");
            return new ArrayList();
        }
        return L("getActiveSubscriptionInfoList", str).d("getActiveSubscriptionInfoList", new com.xunmeng.pinduoduo.sensitive_api_impl.k.a<List<SubscriptionInfo>>() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.a.c.7

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20581a;

            @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.a
            /* renamed from: g */
            public List<SubscriptionInfo> e() {
                e c2 = d.c(new Object[0], this, f20581a, false, 11977);
                if (c2.f1422a) {
                    return (List) c2.b;
                }
                com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", r2, str);
                if (Build.VERSION.SDK_INT >= 22) {
                    try {
                        return SubscriptionManager.from(context).getActiveSubscriptionInfoList();
                    } catch (Throwable th) {
                        Logger.e("SAPDD.PhoneInfo", th);
                        return null;
                    }
                }
                return null;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public String x(final Context context, final String str) {
        e c = d.c(new Object[]{context, str}, this, A, false, 12003);
        if (c.f1422a) {
            return (String) c.b;
        }
        return L("getSN", str).a("getSN", new com.xunmeng.pinduoduo.sensitive_api_impl.k.a<String>() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.a.c.8
            @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.a
            /* renamed from: f */
            public String e() {
                com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", r2, str);
                return b.e(context);
            }
        }, com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public byte[] y(NetworkInterface networkInterface, String str) {
        e c = d.c(new Object[]{networkInterface, str}, this, A, false, 12004);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            Logger.logE("SAPDD.PhoneInfo", "intercept getHardwareAddress,caller:" + str, "0");
            return null;
        }
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", "getHardwareAddress", str);
        try {
            return networkInterface.getHardwareAddress();
        } catch (SocketException e) {
            Logger.e("SAPDD.PhoneInfo", e);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.j.a
    public Enumeration<InetAddress> z(NetworkInterface networkInterface, String str) {
        e c = d.c(new Object[]{networkInterface, str}, this, A, false, 12005);
        if (c.f1422a) {
            return (Enumeration) c.b;
        }
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            Logger.logE("SAPDD.PhoneInfo", "intercept getInetAddresses,caller:" + str, "0");
            return new Enumeration<InetAddress>() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.a.c.9
                @Override // java.util.Enumeration
                /* renamed from: b */
                public InetAddress nextElement() {
                    return null;
                }

                @Override // java.util.Enumeration
                public boolean hasMoreElements() {
                    return false;
                }
            };
        }
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", "getInetAddresses", str);
        return networkInterface.getInetAddresses();
    }

    public c() {
        HashSet<String> hashSet = new HashSet<>();
        this.F = hashSet;
        HashSet<String> hashSet2 = new HashSet<>();
        this.G = hashSet2;
        this.H = new HashSet<>();
        this.B = null;
        this.I = new HashSet<>();
        this.C = new g();
        this.D = new com.xunmeng.pinduoduo.sensitive_api_impl.k.c();
        this.E = new com.xunmeng.pinduoduo.sensitive_api_impl.k.e();
        this.J = new com.xunmeng.pinduoduo.sensitive_api_impl.k.d("phone_info");
        hashSet.add("getDeviceId");
        hashSet.add("getImei");
        hashSet.add("getMeid");
        hashSet.add("getImsi");
        hashSet.add("getDeviceIdForSlot");
        hashSet.add("getMacAddress");
        hashSet.add("getSerialNumber");
        hashSet.add("getAndroidId");
        hashSet.add("getSimSerialNumber");
        hashSet.add("getSubscriberId");
        hashSet.add("getPhoneType");
        hashSet.add("getSN");
        hashSet2.add("getSystemAndroidId");
        hashSet2.add("getLine1Number");
        hashSet2.add("MacFromHardware");
        hashSet2.add("getActiveSubscriptionInfoList");
    }

    private static boolean K(Context context) {
        return false;
    }
}
