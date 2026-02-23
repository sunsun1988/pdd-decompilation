package com.xunmeng.pinduoduo.force_permission;

import android.app.Application;
import android.app.PddActivityThread;
import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g implements e {
    public static com.android.efix.a h;
    private List<j> C;
    private int D;
    private static final byte[] B = {53, 67, 57, 67, 52, 57, 66, 51, 50, 53, 67, 69, 49, 57, 66, 49};
    static com.xunmeng.pinduoduo.mmkv.a i = com.xunmeng.pinduoduo.ag.a.d("splash", false, "HX");

    private void E(Context context, boolean z) {
        if (com.android.efix.d.c(new Object[]{context, new Byte(z ? (byte) 1 : (byte) 0)}, this, h, false, 6756).f1422a || com.aimi.android.common.build.a.r) {
            return;
        }
        H(context);
        if (N() != -1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073v1", "0");
        } else {
            F(context, z);
        }
    }

    private boolean G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, h, false, 6763);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return w() && !e();
    }

    private void H(Context context) {
        boolean z;
        if (!com.android.efix.d.c(new Object[]{context}, this, h, false, 6771).f1422a && !com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            if (TextUtils.isEmpty(com.aimi.android.common.auth.b.g()) && TextUtils.isEmpty(com.aimi.android.common.auth.b.o())) {
                z = false;
            } else {
                z = true;
            }
            Logger.logI("Pdd.ForcePermissionHelper", "hasUid " + z, "0");
            if (z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073wb", "0");
                c.m();
                return;
            }
            boolean z2 = !TextUtils.isEmpty(com.xunmeng.pinduoduo.basekit.a.b.b().e());
            boolean e = e();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073wo\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z2), Boolean.valueOf(e));
            if (e) {
                c.m();
                com.xunmeng.pinduoduo.apm.crash.core.a.l().B(new IllegalStateException("fixPrivacyState privacyPassed is false; privacy_policy_accepted_4801"));
            } else if (z2) {
                c.m();
                com.xunmeng.pinduoduo.apm.crash.core.a.l().B(new IllegalStateException("fixPrivacyState privacyPassed is false; pdd_id is not empty"));
            }
        }
    }

    private String I(Context context, boolean z, int i2, long j, Map<String, Long> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i2), new Long(j), map}, this, h, false, 6772);
        if (c.f1422a) {
            return (String) c.b;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "enter_req", Long.valueOf(SystemClock.elapsedRealtime() - j));
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "root", Integer.valueOf(l() ? 1 : 0));
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "root_cost", Long.valueOf(SystemClock.elapsedRealtime() - j));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "debug", Integer.valueOf(k() ? 1 : 0));
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "adb_cost", Long.valueOf(SystemClock.elapsedRealtime() - j));
        String b = com.xunmeng.pinduoduo.sensitive_api.k.b.b(com.xunmeng.pinduoduo.supplier.a.b(), "com.xunmeng.pinduoduo.force_permission.ImeiDialogApiController");
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "get_uuid_v3", Long.valueOf(SystemClock.elapsedRealtime() - j));
        if (TextUtils.isEmpty(b) && !J()) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "uuid", com.aimi.android.common.util.b.a(com.xunmeng.pinduoduo.sensitive_api.j.c.p(context, "ImeiDialogApiController_get_android_id_for_lamer"), B));
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "uuid_cost", Long.valueOf(SystemClock.elapsedRealtime() - j));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "uuid_v3", com.aimi.android.common.util.b.a(b, B));
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "uuid_v3_cost", Long.valueOf(SystemClock.elapsedRealtime() - j));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "aes_cost", Long.valueOf(SystemClock.elapsedRealtime() - j));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "system_version", Build.VERSION.RELEASE);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "app_version", com.aimi.android.common.build.a.h);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "api_version", "1.0.0");
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "manufacture", Build.MANUFACTURER);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "channel", com.xunmeng.pinduoduo.basekit.a.b.b().c());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "install_token", DeviceUtil.getUUID(context));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "first_request", Boolean.toString(!m()));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "internal_version", Long.toString(VersionUtils.getVolantisNo()));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "installer", K(context));
        if (z && i2 > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "first_duration", Integer.toString(i2));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "other_info_cost", Long.valueOf(SystemClock.elapsedRealtime() - j));
        HashMap<String, String> b2 = com.xunmeng.pinduoduo.aj.c.b();
        com.xunmeng.pinduoduo.aop_defensor.l.K(b2, "User-Agent", a.a());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "build_headers_cost", Long.valueOf(SystemClock.elapsedRealtime() - j));
        HttpCall.Builder method = HttpCall.get().method("post");
        String call = method.url(com.xunmeng.pinduoduo.aj.b.c() + "/api/lamer/uuid/report").header(b2).params(JSONFormatUtils.toJson(hashMap)).build().call();
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "http_cost", Long.valueOf(SystemClock.elapsedRealtime() - j));
        return call;
    }

    private boolean J() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, h, false, 6773);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        String c2 = com.xunmeng.pinduoduo.basekit.a.b.b().c();
        Logger.logE("Pdd.ForcePermissionHelper", "ch:" + c2, "0");
        if (TextUtils.isEmpty(c2)) {
            return false;
        }
        return v.b(c2) || TextUtils.equals("honor", c2) || TextUtils.equals("vivo", c2) || TextUtils.equals("hw", c2) || TextUtils.equals("xm", c2) || TextUtils.equals("oppo", c2) || TextUtils.equals("main_guanwang", c2) || TextUtils.equals("main_baidu_seo", c2) || TextUtils.equals("gw", c2) || TextUtils.equals("yyb", c2);
    }

    private String K(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, h, false, 6776);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (context != null) {
            try {
                return context.getPackageManager().getInstallerPackageName(context.getPackageName());
            } catch (Throwable th) {
                Logger.e("Pdd.ForcePermissionHelper", th);
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073wK", "0");
        return com.pushsdk.a.d;
    }

    private static String L(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, h, true, 6779);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "privacy_api_" + U(context);
    }

    private static String M(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, h, true, 6785);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "imei_api_" + U(context);
    }

    private static int N() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, h, true, 6786);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int i2 = i.getInt(M(NewBaseApplication.getContext()), -1);
        if (t.a() && i2 == -1) {
            return i.getInt("imei_api_", -1);
        }
        return i2;
    }

    private static String O(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, h, true, 6788);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "admission_api_" + U(context);
    }

    private static String P(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, h, true, 6790);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "refuse_api_" + U(context);
    }

    private static String Q(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, h, true, 6796);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "privacy_dialog_shown_" + U(context);
    }

    private void R(j jVar) {
        if (com.android.efix.d.c(new Object[]{jVar}, this, h, false, 6797).f1422a) {
            return;
        }
        S().add(jVar);
    }

    private List<j> S() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, h, false, 6798);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.C == null) {
            this.C = new CopyOnWriteArrayList();
        }
        return this.C;
    }

    private void T(final boolean z, final boolean z2, final boolean z3, final boolean z4, final int i2, final long j, final boolean z5) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0), new Byte(z4 ? (byte) 1 : (byte) 0), new Integer(i2), new Long(j), new Byte(z5 ? (byte) 1 : (byte) 0)}, this, h, false, 6800).f1422a) {
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.SA).post("ImeiDialogApiController#dispatchCallbacks", new Runnable(this, z, z2, z3, z4, i2, j, z5) { // from class: com.xunmeng.pinduoduo.force_permission.i

            /* renamed from: a  reason: collision with root package name */
            private final g f15281a;
            private final boolean b;
            private final boolean c;
            private final boolean d;
            private final boolean e;
            private final int f;
            private final long g;
            private final boolean h;

            @Override // java.lang.Runnable
            public void run() {
                this.f15281a.z(this.b, this.c, this.d, this.e, this.f, this.g, this.h);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15281a = this;
                this.b = z;
                this.c = z2;
                this.d = z3;
                this.e = z4;
                this.f = i2;
                this.g = j;
                this.h = z5;
            }
        });
    }

    private static String U(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, h, true, 6801);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.sensitive_api.j.c.p(context, "com.xunmeng.pinduoduo.force_permission.ImeiDialogApiController");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, h, true, 6774);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        try {
            return Settings.Secure.getInt(com.xunmeng.pinduoduo.sa.e.c.a(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.force_permission.ImeiDialogApiController"), "adb_enabled", 0) == 1;
        } catch (Throwable th) {
            Logger.e("Pdd.ForcePermissionHelper", th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, h, true, 6775);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        try {
            return com.xunmeng.pinduoduo.secure_interface.d.a().x();
        } catch (Throwable th) {
            Logger.e("Pdd.ForcePermissionHelper", th);
            return false;
        }
    }

    static boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, h, true, 6778);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return t() != -1;
    }

    public static int q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, h, true, 6781);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return i.getInt(n(), 1);
    }

    public static boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, h, true, 6782);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return i.getBoolean(o(), true);
    }

    public static long s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, h, true, 6783);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return i.getLong(p(), 0L);
    }

    public static int t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, h, true, 6784);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int i2 = i.getInt(L(NewBaseApplication.getContext()), -1);
        if (t.a() && i2 == -1) {
            return i.getInt("privacy_api_", -1);
        }
        return i2;
    }

    static int u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, h, true, 6789);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int i2 = i.getInt(O(NewBaseApplication.getContext()), -1);
        if (t.a() && i2 == -1) {
            return i.getInt("admission_api_", -1);
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, h, true, 6791);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int i2 = i.getInt(P(NewBaseApplication.getContext()), -1);
        if (t.a() && i2 == -1) {
            return i.getInt("refuse_api_", -1);
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, h, true, 6792);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return i.getBoolean(Q(NewBaseApplication.getContext()), false);
    }

    public static boolean x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, h, true, 6794);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return i.getBoolean("isFirstLamerRequest", true);
    }

    public static void y() {
        if (com.android.efix.d.c(new Object[0], null, h, true, 6795).f1422a) {
            return;
        }
        i.putBoolean("isFirstLamerRequest", false);
    }

    @Override // com.xunmeng.pinduoduo.force_permission.e
    public void a(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, h, false, 6754).f1422a) {
            return;
        }
        E(context, false);
    }

    @Override // com.xunmeng.pinduoduo.force_permission.e
    public void b(j jVar) {
        List<j> list;
        if (!com.android.efix.d.c(new Object[]{jVar}, this, h, false, 6799).f1422a && jVar != null && (list = this.C) != null) {
            list.remove(jVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.force_permission.e
    public void c() {
        Application application;
        if (com.android.efix.d.c(new Object[0], this, h, false, 6755).f1422a || (application = PddActivityThread.getApplication()) == null) {
            return;
        }
        E(application, true);
    }

    @Override // com.xunmeng.pinduoduo.force_permission.e
    public boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, h, false, 6765);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return i.getInt("privacy_policy_accepted_4801", 0) == 1;
    }

    @Override // com.xunmeng.pinduoduo.force_permission.e
    public void f() {
        if (com.android.efix.d.c(new Object[0], this, h, false, 6769).f1422a) {
            return;
        }
        i.putInt("privacy_policy_accepted_4801", 1);
    }

    @Override // com.xunmeng.pinduoduo.force_permission.e
    public void g() {
        if (com.android.efix.d.c(new Object[0], this, h, false, 6793).f1422a) {
            return;
        }
        i.putBoolean(Q(NewBaseApplication.getContext()), true);
    }

    boolean j(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, h, false, 6761);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean z2 = !TextUtils.isEmpty(com.xunmeng.pinduoduo.basekit.a.b.b().e());
        boolean G = G();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073vL\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(G));
        return (z && !z2) || G;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void A(j jVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073wZ", "0");
        jVar.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void F(android.content.Context r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.force_permission.g.F(android.content.Context, boolean):void");
    }

    @Override // com.xunmeng.pinduoduo.force_permission.e
    public void d(final j jVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        if (com.android.efix.d.c(new Object[]{jVar}, this, h, false, 6777).f1422a) {
            return;
        }
        int N = N();
        int t = t();
        int u = u();
        int v = v();
        int q = q();
        long s = s();
        boolean r = r();
        if (N == -1) {
            R(jVar);
            ThreadPool.getInstance().getMainHandler(ThreadBiz.SA).postDelayed("ImeiDialogApiController#checkImeiDialogApiResult", new Runnable(jVar) { // from class: com.xunmeng.pinduoduo.force_permission.h

                /* renamed from: a  reason: collision with root package name */
                private final j f15280a;

                @Override // java.lang.Runnable
                public void run() {
                    g.A(this.f15280a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15280a = jVar;
                }
            }, 1300L);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("api return with cache privacy:");
        if (t != 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" imei:");
        if (N != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        Logger.logI("Pdd.ForcePermissionHelper", sb.toString(), "0");
        if (t == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (N != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (u != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (v == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        jVar.b(z3, z4, z5, z6, q, s, r);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(boolean z, boolean z2, boolean z3, boolean z4, int i2, long j, boolean z5) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(S());
        while (V.hasNext()) {
            ((j) V.next()).b(z, z2, z3, z4, i2, j, z5);
        }
    }

    static String n() {
        return "privacy_api_ui_style";
    }

    static String o() {
        return "privacy_enterViewMode";
    }

    static String p() {
        return "privacy_api_interval";
    }
}
