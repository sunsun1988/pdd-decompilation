package com.xunmeng.pinduoduo.secure;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.aimi.android.common.http.HttpCall;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class u implements MessageReceiver {
    private static volatile u l;
    private static long m;
    private static long o;
    private static boolean u;
    private ScheduledFuture n;
    private int p = 0;
    private int q = 0;
    private boolean r = false;
    private boolean s = false;
    private boolean t = false;
    private Set<Integer> v = new CopyOnWriteArraySet();
    private CopyOnWriteArraySet<String> w = new CopyOnWriteArraySet<>();

    private void C(int i, String str, Map<String, String> map) {
        String str2;
        String str3 = null;
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            String a2 = ak.a(NewBaseApplication.getContext(), p.b(i, this.r, map));
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!this.t) {
                com.xunmeng.pinduoduo.sensitive_api.h.a.a("read_phone_state", "mac", "com.xunmeng.pinduoduo.secure.MetaInfoHelper");
                this.t = true;
            }
            if (!TextUtils.isEmpty(a2)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074OZ\u0005\u0007%s", "0", Integer.valueOf(a2.length()));
                JSONObject jSONObject = new JSONObject(a2);
                jSONObject.put("platform", "android");
                jSONObject.put("name", "pdd");
                jSONObject.put("collect_begin_time", elapsedRealtime);
                jSONObject.put("collect_end_time", elapsedRealtime2);
                str3 = jSONObject.toString();
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074Pb", "0");
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Pc\u0005\u0007%s", "0", th.toString());
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "exception_name", th.getClass().getName());
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "stack_trace", Log.getStackTraceString(th));
            if (!com.xunmeng.pinduoduo.util.n.d(NewBaseApplication.getContext())) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "lib_found", "no");
            }
            if (SecureNative.a()) {
                str2 = "yes";
            } else {
                str2 = "no";
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "lib_loaded", str2);
            EventTrackSafetyUtils.trackError(NewBaseApplication.getContext(), 10501, hashMap);
        }
        synchronized (this) {
            this.q++;
        }
        String call = HttpCall.get().method("post").url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/project/meta_info").params(str3).header(com.xunmeng.pinduoduo.aj.c.b()).build().call();
        synchronized (this) {
            this.q--;
        }
        D(i, str, str3, call);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void f(Context context, String str, String str2) {
        String str3;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074QQ\u0005\u0007%s", "0", str2);
        String b = ak.b(context, n.b(str2));
        if (!TextUtils.isEmpty(b)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("encryptInfo", b);
                str3 = jSONObject.toString();
            } catch (JSONException unused) {
                str3 = null;
            }
            ak.e(str, str3, "doGetLableImpl");
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074Re", "0");
    }

    public static void c(boolean z, int i, Map<String, String> map) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074MX\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), Integer.valueOf(i));
        a();
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Na", "0");
        } else if (z) {
            a().A(i, map);
        } else if (SystemClock.elapsedRealtime() - m > 3000) {
            a().A(i, map);
        }
    }

    public static void d(int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Nq\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Boolean.valueOf(com.xunmeng.pinduoduo.sensitive_api.e.b.d()));
        a().A(i, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(int i) {
        A(i, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(int i, String str, boolean z, Map map) {
        boolean z2 = true;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074RO\u0005\u0007%s", "0", Integer.valueOf(i));
        ai.f20529a = i;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074RP\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(z), Integer.valueOf(this.q));
        if (!TextUtils.isEmpty(str) && z && !com.xunmeng.pinduoduo.app_status.c.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074S2", "0");
            this.s = true;
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "meta_type", "all");
        if (map != null) {
            hashMap.putAll(map);
        }
        if (!TextUtils.isEmpty(str) && z) {
            z2 = false;
        }
        if (z2) {
            HashMap hashMap2 = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "meta_type", "sub");
            if (map != null) {
                hashMap2.putAll(map);
            }
            C(i, str, hashMap2);
        }
        C(i, str, hashMap);
    }

    private Runnable B(final int i, final String str, final boolean z, final Map<String, String> map) {
        return new Runnable(this, i, str, z, map) { // from class: com.xunmeng.pinduoduo.secure.x

            /* renamed from: a  reason: collision with root package name */
            private final u f20556a;
            private final int b;
            private final String c;
            private final boolean d;
            private final Map e;

            @Override // java.lang.Runnable
            public void run() {
                this.f20556a.i(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20556a = this;
                this.b = i;
                this.c = str;
                this.d = z;
                this.e = map;
            }
        };
    }

    private void D(final int i, String str, String str2, String str3) {
        String str4;
        boolean z;
        if (TextUtils.isEmpty(str3)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074PB", "0");
            if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.basekit.a.b.b().e())) {
                StringBuilder sb = new StringBuilder();
                sb.append("pdd start-e :");
                sb.append(MD5Utils.digest(com.xunmeng.pinduoduo.basekit.a.b.b().e() + "pdd@2020").toLowerCase());
                Log.i("Pdd.MetaInfoHelper", sb.toString());
            }
            z(str2, "null_response");
            int i2 = this.p;
            if (i2 == 0) {
                A(i, null);
                this.p++;
                return;
            } else if (i2 == 1) {
                ThreadPool.getInstance().newWorkerHandler(ThreadBiz.SECURE).postDelayed("MtHlp#dRqMt", new Runnable(this, i) { // from class: com.xunmeng.pinduoduo.secure.y

                    /* renamed from: a  reason: collision with root package name */
                    private final u f20557a;
                    private final int b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f20557a.h(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20557a = this;
                        this.b = i;
                    }
                }, 30000L);
                this.p++;
                return;
            } else {
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074PN\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(this.q), str3);
        try {
            JSONObject jSONObject = new JSONObject(str3);
            PLog.logI("Pdd.MetaInfoHelper", "getAPPInfo success response = " + jSONObject.toString(4), "0");
            String optString = jSONObject.optString("pdd_id", com.pushsdk.a.d);
            if (!TextUtils.isEmpty(optString)) {
                SharedPreferences a2 = com.xunmeng.pinduoduo.sp_monitor.a.a(NewBaseApplication.c(), "pdd_config_common", 4, "com.xunmeng.pinduoduo.secure.h_2#a");
                if (!TextUtils.equals(str, optString)) {
                    s.a().o("pdd_id", optString);
                    E(a2, optString);
                    PLog.logI("Pdd.MetaInfoHelper", "lastPddId: " + str + " pddid: " + optString, "0");
                    com.xunmeng.pinduoduo.ut.a.b().h(optString, s.c().getBoolean("imei_permission_request_completed_4610", false));
                    Message0 message0 = new Message0();
                    message0.name = "PDD_ID_CONFIRM_4540";
                    message0.put("first_get", Boolean.valueOf(TextUtils.isEmpty(str)));
                    message0.put("last_pddid", str);
                    MessageCenter.getInstance().send(message0, true);
                } else if (TextUtils.isEmpty(a2.getString("pdd_id_v1", com.pushsdk.a.d))) {
                    E(a2, optString);
                }
                o = SystemClock.elapsedRealtime();
                if (i == 1) {
                    e(NewBaseApplication.getContext(), i);
                    ag.b().c(3, com.pushsdk.a.d);
                }
            } else {
                if (TextUtils.isEmpty(str2)) {
                    str4 = "local_err";
                } else {
                    str4 = "response_err";
                }
                z(str2, str4);
            }
            if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.basekit.a.b.b().e())) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("pdd start-i :");
                sb2.append(MD5Utils.digest(com.xunmeng.pinduoduo.basekit.a.b.b().e() + "pdd@2020").toLowerCase());
                Log.i("Pdd.MetaInfoHelper", sb2.toString());
            }
            final JSONObject optJSONObject = jSONObject.optJSONObject("ext_data");
            if (TextUtils.isEmpty(optString) && AbTest.instance().isFlowControl("ab_secure_extdata_nonnull_6390", true)) {
                z = true;
            } else {
                z = false;
            }
            if (optJSONObject != null && !z) {
                String optString2 = optJSONObject.optString("access_type");
                String optString3 = optJSONObject.optString("extra_access");
                if ("2".equals(optString2)) {
                    com.xunmeng.pinduoduo.api_login.c.a.b(true);
                } else {
                    com.xunmeng.pinduoduo.api_login.c.a.b(false);
                }
                if ("1".equals(optString3)) {
                    com.xunmeng.pinduoduo.api_login.c.a.c(1);
                }
                ThreadPool.getInstance().delayTask(ThreadBiz.SECURE, "MtHlp#dRqMt#aftMt", new Runnable(this, optJSONObject) { // from class: com.xunmeng.pinduoduo.secure.z

                    /* renamed from: a  reason: collision with root package name */
                    private final u f20558a;
                    private final JSONObject b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f20558a.g(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20558a = this;
                        this.b = optJSONObject;
                    }
                }, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
            }
            PLog.logI("Pdd.MetaInfoHelper", "response pddId: " + optString, "0");
            if (str2 == null) {
                F();
            }
            com.xunmeng.basiccomponent.titan.i.k(new com.xunmeng.basiccomponent.titan.e.b(optString, com.xunmeng.pinduoduo.basekit.a.b.b().c()));
        } catch (Exception e) {
            PLog.e("Pdd.MetaInfoHelper", "getAPPInfo failed", e);
            z(str2, com.xunmeng.pinduoduo.aop_defensor.h.h("exception:%s", e));
        }
    }

    private void E(SharedPreferences sharedPreferences, String str) {
        sharedPreferences.edit().remove("pdd_id").putString("pdd_id_v1", Base64.encodeToString(com.xunmeng.pinduoduo.secure.d.a.r(str.getBytes(), "bANoelxRIifGL8dUr5zc2ncyYkebkUkd"), 0)).commit();
    }

    private void G(Context context, JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject != null && (optJSONObject = jSONObject.optJSONObject("ext_data")) != null) {
            String optString = optJSONObject.optString("keys");
            if (optJSONObject.optInt("ct") == 1) {
                s.b().apply();
            }
            if (!TextUtils.isEmpty(optString)) {
                H(context, com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/phantom/gbdbpdv/extra", optString);
            }
        }
    }

    private void J(JSONObject jSONObject) {
        String optString = jSONObject.optString("pcd");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("1", optString) || com.xunmeng.pinduoduo.aop_defensor.l.R("0", optString)) {
            s.b().o("pcd", optString);
        }
    }

    private void L(JSONObject jSONObject, String str, String str2) {
        if (this.w.contains(str)) {
            return;
        }
        String optString = jSONObject.optString(str);
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        int i = 0;
        try {
            i = Integer.parseInt(optString);
        } catch (Exception unused) {
        }
        if (i != 1) {
            return;
        }
        this.w.add(str);
        ak.d(str2, null);
    }

    public static u a() {
        if (l == null) {
            synchronized (u.class) {
                if (l == null) {
                    l = new u();
                }
            }
        }
        return l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(Context context, Runnable runnable) {
        try {
            context.getSystemService("clipboard");
        } catch (Exception unused) {
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.SECURE, "MtHlp#dRqMt#mtRb", runnable);
    }

    private void x(Context context) {
        if (!AppUtils.a(context)) {
            return;
        }
        ScheduledFuture scheduledFuture = this.n;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.n = null;
        }
        try {
            long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(com.xunmeng.pinduoduo.apollo.a.l().y("base.meta_req_interval", "1200000"));
            if (b < 1) {
                b = 1200000;
            }
            long j = b;
            if (o != 0 && SystemClock.elapsedRealtime() - o > j) {
                c(false, 5, null);
            }
            this.n = ThreadPool.getInstance().scheduleWithFixedDelay(ThreadBiz.SECURE, "MtHlp#st#rqMt", new Runnable() { // from class: com.xunmeng.pinduoduo.secure.u.1
                @Override // java.lang.Runnable
                public void run() {
                    u.c(false, 5, null);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074Mo\u0005\u0007%s", "0", com.xunmeng.pinduoduo.util.l.b());
                }
            }, j, j, TimeUnit.MILLISECONDS);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074Mu", "0");
        } catch (RuntimeException e) {
            PLog.logE("Pdd.MetaInfoHelper", e.getMessage(), "0");
        }
    }

    private void y() {
        ScheduledFuture scheduledFuture = this.n;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.n = null;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074MG", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(Context context, int i) {
        if (this.v.contains(Integer.valueOf(i))) {
            return;
        }
        if (i != 1 && !this.v.contains(1)) {
            this.v.add(Integer.valueOf(i));
            return;
        }
        if (i == 1 && this.v.contains(11)) {
            this.v.add(Integer.valueOf(i));
            i = 11;
        }
        this.v.add(Integer.valueOf(i));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Qm\u0005\u0007%s", "0", Integer.valueOf(i));
        String str = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/phantom/gbdbpdv/extra";
        String str2 = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String b = ak.b(context, n.a(i));
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        if (!TextUtils.isEmpty(b)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("encryptInfo", b);
                jSONObject.put("collect_begin_time", elapsedRealtime);
                jSONObject.put("collect_end_time", elapsedRealtime2);
                str2 = jSONObject.toString();
            } catch (JSONException unused) {
            }
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074QG\u0005\u0007%s", "0", Integer.valueOf(i));
        }
        JSONObject e = ak.e(str, str2, "doGetExtra " + i);
        if (i == 1) {
            G(context, e);
        }
    }

    private u() {
        MessageCenter.getInstance().register(this, Arrays.asList(BotMessageConstants.NETWORK_STATUS_CHANGE, BotMessageConstants.LOGIN_STATUS_CHANGED, BotMessageConstants.APP_GO_TO_FRONT, BotMessageConstants.APP_GO_TO_BACK));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(int i, Map<String, String> map) {
        if (com.xunmeng.pinduoduo.sensitive_api.o.b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074NY\u0005\u0007%s", "0", Integer.valueOf(i));
            return;
        }
        if (!u) {
            ai.c();
            ai.b();
        }
        u = true;
        if (AppUtils.a(NewBaseApplication.getContext())) {
            this.r = true;
        }
        if (!TextUtils.isEmpty(com.aimi.android.common.auth.b.g()) && TextUtils.isEmpty(com.xunmeng.pinduoduo.basekit.a.b.b().e())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074O8", "0");
            z("init", "init_has_uid");
        }
        final Context context = NewBaseApplication.getContext();
        String e = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        boolean n = com.xunmeng.pinduoduo.secure.d.a.n();
        if (!TextUtils.isEmpty(e) && n && !com.aimi.android.common.build.b.v() && !this.r) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ot\u0005\u0007%s\u0005\u0007%s", "0", e, Boolean.valueOf(n));
            this.s = true;
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074OF\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Boolean.valueOf(this.r), Boolean.valueOf(com.aimi.android.common.build.b.v()));
        m = SystemClock.elapsedRealtime();
        final Runnable B = B(i, e, n, map);
        long j = 0;
        if (!TextUtils.isEmpty(e)) {
            j = 2000;
        }
        ThreadPool.getInstance().newWorkerHandler(ThreadBiz.SECURE).postDelayed("MtHlp#dRqMt#C_S", new Runnable(context, B) { // from class: com.xunmeng.pinduoduo.secure.w

            /* renamed from: a  reason: collision with root package name */
            private final Context f20555a;
            private final Runnable b;

            @Override // java.lang.Runnable
            public void run() {
                u.j(this.f20555a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20555a = context;
                this.b = B;
            }
        }, j);
    }

    private void F() {
        String p = com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.secure.MetaInfoHelper");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Qb\u0005\u0007%s", "0", p);
        String str = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/phantom/gbdbpdv/extra/plain";
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data_type", GalerieService.APPID_C);
            jSONObject.put("id", p);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jSONObject.toString());
            String jSONObject3 = jSONObject2.toString();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Qc\u0005\u0007%s", "0", jSONObject3);
            ak.e(str, jSONObject3, "doPhantomPlain");
        } catch (JSONException unused) {
        }
    }

    private void H(final Context context, final String str, final String str2) {
        ThreadPool.getInstance().ioTask(ThreadBiz.SECURE, "MtHlp#dGLb", new Runnable(this, context, str, str2) { // from class: com.xunmeng.pinduoduo.secure.aa

            /* renamed from: a  reason: collision with root package name */
            private final u f20513a;
            private final Context b;
            private final String c;
            private final String d;

            @Override // java.lang.Runnable
            public void run() {
                this.f20513a.f(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20513a = this;
                this.b = context;
                this.c = str;
                this.d = str2;
            }
        });
    }

    private void K(JSONObject jSONObject) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_close_collect_report_5340", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Rr", "0");
            return;
        }
        ac.h().m(jSONObject);
        ac.h().j(jSONObject);
        ac.h().i(com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.secure.MetaInfoHelper"));
    }

    private void z(String str, String str2) {
        boolean m2 = com.aimi.android.common.e.d.a().m();
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "detail", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "params", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "new_install", String.valueOf(m2));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "local_pddid", com.xunmeng.pinduoduo.basekit.a.b.b().e());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "android_id", com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.secure.MetaInfoHelper"));
        ITracker.error().e(30074).d(-1).c(NewBaseApplication.getContext()).g(hashMap).l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(JSONObject jSONObject) {
        p.c();
        J(jSONObject);
        K(jSONObject);
        L(jSONObject, "type_5_config", "5");
        L(jSONObject, "javah", "12");
        L(jSONObject, "mma", "16");
        ah.a(jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        if (NewBaseApplication.getContext() == null) {
            return;
        }
        String str = message0.name;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074NB\u0005\u0007%s", "0", str);
        char c = 65535;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case -2008640565:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.APP_GO_TO_BACK)) {
                    c = 3;
                    break;
                }
                break;
            case -1443605460:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.NETWORK_STATUS_CHANGE)) {
                    c = 0;
                    break;
                }
                break;
            case -844089281:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.APP_GO_TO_FRONT)) {
                    c = 2;
                    break;
                }
                break;
            case 997811965:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                    c = 1;
                    break;
                }
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c == 3) {
                        y();
                        return;
                    }
                    return;
                }
                this.r = true;
                x(NewBaseApplication.getContext());
                if (this.s) {
                    this.s = false;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074NX", "0");
                    ThreadPool.getInstance().ioTask(ThreadBiz.SECURE, "MtHlp#dRqMt#mtRb", v.f20554a);
                }
            } else if (message0.payload.optInt("type") == 0) {
                c(true, 4, null);
            }
        } else if (message0.payload.optBoolean("available")) {
            if (TextUtils.isEmpty(com.xunmeng.pinduoduo.basekit.a.b.b().e()) || o == 0) {
                c(false, 3, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.q;
    }
}
