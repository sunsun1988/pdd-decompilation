package com.xunmeng.pinduoduo.bridge;

import android.app.PddActivityThread;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;
import java.io.Serializable;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static d E = new d();

    /* renamed from: a  reason: collision with root package name */
    public static final Uri f8862a = r.a("content://com.xunmeng.hutaojie.bridge");

    private static int F(File file) {
        File[] listFiles;
        if (file == null || !file.isDirectory() || (listFiles = file.listFiles()) == null) {
            return 0;
        }
        int i = 0;
        for (File file2 : listFiles) {
            i += G(file2);
        }
        return i;
    }

    public static Boolean x(String str) {
        return y(str, false);
    }

    public static int z(String str) {
        return A(str, 0);
    }

    public static int A(String str, int i) {
        return E.f(str, i);
    }

    public static long B(String str, int i) {
        return E.g(str, i);
    }

    public static void D(Context context, String str, String str2, String str3, int i) {
        Intent intent = new Intent();
        intent.setAction("htj_wx_mini_program").addFlags(268435456);
        intent.putExtra("app_id", str);
        intent.putExtra("user_name", str2);
        intent.putExtra("path", str3);
        intent.putExtra("mini_program_type", i);
        com.xunmeng.pinduoduo.sa.aop.b.a(context, intent, "com.xunmeng.pinduoduo.bridge.HtjBridge#openWxMiniProgram");
    }

    public static void d(Context context) {
        try {
            Bundle call = com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.bridge.HtjBridge").call(f8862a, "getDebugConfig", (String) null, (Bundle) null);
            if (call == null) {
                Log.i("Pdd.htj.HtjBridge", "reflashData, getDebugConfig get null.");
                return;
            }
            Serializable serializable = call.getSerializable(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
            if (serializable == null) {
                Log.i("Pdd.htj.HtjBridge", "reflashData, getDebugConfig data is null.");
            } else if (serializable instanceof String) {
                String string = call.getString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
                Log.i("Pdd.htj.HtjBridge", "reflashData get values: " + string);
                E.b();
                E.c(string);
            } else if (serializable instanceof Map) {
                Log.e("Pdd.htj.HtjBridge", "old htj_tools not support from 5.8");
                E.c("{\n  \"htj\": {\n    \"old_version\": 1\n  }\n}");
            }
        } catch (Exception unused) {
            Log.i("Pdd.htj.HtjBridge", h.h("call remote ContentProvider GET_DEBUG_CONFIG error : %s", "com.xunmeng.hutaojie.bridge"));
        }
    }

    public static boolean e() {
        if (!E.a() && c.a().b()) {
            return true;
        }
        return false;
    }

    public static boolean f() {
        return !E.a();
    }

    public static void g(Context context) {
        E.b();
        h(context, com.pushsdk.a.d);
    }

    public static void h(Context context, String str) {
        if (context == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("sessionToken", str);
        try {
            com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.bridge.HtjBridge").call(f8862a, "save_session_token", (String) null, bundle);
        } catch (Exception unused) {
            Log.i("Pdd.htj.HtjBridge", h.h("call remote ContentProvider SAVE_SESSION_TOKEN error : %s", "com.xunmeng.hutaojie.bridge"));
        }
    }

    public static void i(Context context, String str, String str2, String str3) {
        if (context == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("business", str);
        bundle.putString("key", str2);
        bundle.putString("value", str3);
        try {
            com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.bridge.HtjBridge").call(f8862a, "business_data", (String) null, bundle);
        } catch (Exception unused) {
            Log.i("Pdd.htj.HtjBridge", h.h("call remote ContentProvider BUSINESS_DATA error : %s", "com.xunmeng.hutaojie.bridge"));
        }
    }

    public static boolean k() {
        if (z("cur_env.server_type") == 1) {
            return true;
        }
        return false;
    }

    public static boolean l() {
        if (z("cur_env.server_type") == 2) {
            return true;
        }
        return false;
    }

    public static String m() {
        return w("common.install_token");
    }

    @Deprecated
    public static int n() {
        return A("log.log_level", 2);
    }

    @Deprecated
    public static Boolean o() {
        return y("log.log_2_logcat", false);
    }

    @Deprecated
    public static Boolean p() {
        return y("network.titan_newproto_open", true);
    }

    @Deprecated
    public static Boolean q() {
        return y("network.titan_open", true);
    }

    @Deprecated
    public static Boolean r() {
        return y("network.https_open", true);
    }

    @Deprecated
    public static Boolean s() {
        return x("cur_env.panduoduo_open");
    }

    @Deprecated
    public static Boolean t() {
        return x("web_container.tools_enable");
    }

    public static Boolean u() {
        return x("common.lego_cm2_enable");
    }

    @Deprecated
    public static String v() {
        return w("components.env_level");
    }

    public static String w(String str) {
        return E.d(str);
    }

    public static Boolean y(String str, boolean z) {
        return E.e(str, z);
    }

    public static void C(Context context) {
        do {
        } while (F(l.E(context).getParentFile()) > 0);
    }

    private static int G(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                return 0;
            }
            int i = 0;
            for (File file2 : listFiles) {
                i += G(file2);
            }
            return i;
        } else if (!StorageApi.a.a(file, "com.xunmeng.pinduoduo.bridge.HtjBridge")) {
            return 0;
        } else {
            return 1;
        }
    }

    public static Context b(Context context) {
        if (k()) {
            return new C0505a(context);
        }
        return context;
    }

    public static void c(Context context, boolean z) {
        if (!b.a(context, z)) {
            Log.w("Pdd.htj.HtjBridge", "signature not correct");
            return;
        }
        boolean equals = TextUtils.equals(PddActivityThread.currentProcessName(), l.F(context));
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_main_process", equals);
        Bundle bundle2 = null;
        boolean z2 = false;
        try {
            bundle2 = com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.bridge.HtjBridge").call(f8862a, "support_htq_data", (String) null, bundle);
        } catch (Exception unused) {
            Log.i("Pdd.htj.HtjBridge", h.h("call remote ContentProvider SUPPORT_HTQ_DATA error : %s", "com.xunmeng.hutaojie.bridge"));
        }
        if (bundle2 != null) {
            z2 = bundle2.getBoolean("start_up.support_htq_one_time_activation", false);
        }
        if (z2) {
            c.a().a();
        }
        d(context);
    }

    @Deprecated
    public static boolean j(Context context) {
        return k();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.bridge.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0505a extends ContextWrapper {
        @Override // android.content.ContextWrapper, android.content.Context
        public String getPackageName() {
            return "com.xunmeng.hutaojie";
        }

        public C0505a(Context context) {
            super(context);
        }
    }
}
