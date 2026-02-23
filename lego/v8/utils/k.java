package com.xunmeng.pinduoduo.lego.v8.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.lego.debug.ILegoDebugServiceCore;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k {
    private static Paint B;
    private static Pattern A = Pattern.compile("[/?=&]");
    private static volatile int C = -1;
    private static volatile int D = -1;
    private static volatile int E = -1;

    public static String[] q(JSONArray jSONArray) {
        if (jSONArray == null) {
            return new String[0];
        }
        int length = jSONArray.length();
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = jSONArray.optString(i);
        }
        return strArr;
    }

    private static void G() {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        Paint paint = new Paint();
        B = paint;
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public static long a() {
        if (Build.VERSION.SDK_INT >= 17) {
            return SystemClock.elapsedRealtimeNanos();
        }
        return System.nanoTime();
    }

    public static float b(long j) {
        return ((float) (j / VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT)) / 100.0f;
    }

    public static boolean c(String str, boolean z, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String str2;
        if (cVar != null) {
            str2 = cVar.bC();
        } else {
            str2 = com.pushsdk.a.d;
        }
        return F(str, z, str2);
    }

    public static String f(String str) {
        return A.matcher(str).replaceAll("_");
    }

    public static String h() {
        return Integer.toHexString(com.xunmeng.pinduoduo.aop_defensor.l.q(new Object()));
    }

    public static void i(View view, boolean z) {
        if (view != null) {
            if (z && B == null) {
                G();
            }
            if (z) {
                view.setLayerType(2, B);
            } else {
                view.setLayerType(2, null);
            }
        }
    }

    public static void k(int i, String str, String str2) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lego_ssr_api", str2);
        com.xunmeng.pinduoduo.lego.dependency.a.g().ad(null, 100032, null, Integer.valueOf(i), null, str, "lego_ssr_api multi encode: " + str2, hashMap, null, null, null);
    }

    public static boolean p(Activity activity) {
        if (activity != null && !activity.isFinishing() && (Build.VERSION.SDK_INT < 17 || !activity.isDestroyed())) {
            return false;
        }
        return true;
    }

    public static void t(String str, String str2) {
        String str3 = "canvas组件已废弃, " + str + " " + str2;
        PLog.logW("LegoV8.Canvas", str3, "0");
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "instanceId", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exprType", str2);
        com.xunmeng.pinduoduo.lego.dependency.a.g().ad(null, 100032, null, 151401, str, null, str3, hashMap, null, null, null);
    }

    public static void u(String str, int i, int i2, int i3) {
        String str2 = "cm2 leak found, " + str + " count:" + i + " size:" + i2 + " java count:" + i3;
        PLog.logE("LegoV8.Leak", str2, "0");
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "instanceId", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "leak_count", String.valueOf(i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "leak_size", String.valueOf(i2));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "leak_java_count", String.valueOf(i3));
        com.xunmeng.pinduoduo.lego.dependency.a.g().ad(null, 100032, null, 130002, str, null, str2, hashMap, null, null, null);
    }

    public static void y(com.xunmeng.pinduoduo.lego.v8.core.c cVar, int i) {
        if (E == -1) {
            E = d("ab_lego_android_fs_op_7010", false) ? 1 : 0;
        }
        if (E == 1) {
            String az = cVar.az();
            String valueOf = String.valueOf(i);
            String str = "废弃op, " + az + " " + valueOf;
            PLog.logE("Lego.VM", str, "0");
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", az);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "op", valueOf);
            com.xunmeng.pinduoduo.lego.dependency.a.g().ad(null, 100032, null, 200001, valueOf, null, str, hashMap, null, null, null);
        }
    }

    private static boolean F(String str, boolean z, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return com.xunmeng.pinduoduo.lego.dependency.a.g().d(str, z);
        }
        String replace = str2.replace('.', '_').replace('-', '_');
        return com.xunmeng.pinduoduo.lego.dependency.a.g().d(replace + "_" + str, com.xunmeng.pinduoduo.lego.dependency.a.g().d(str, z));
    }

    public static boolean d(String str, boolean z) {
        String str2;
        com.xunmeng.pinduoduo.lego.dependency.j g = com.xunmeng.pinduoduo.lego.dependency.a.g();
        if (z) {
            str2 = "true";
        } else {
            str2 = "false";
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("true", g.v(str, str2));
    }

    public static String e(String str, String str2, boolean z, com.xunmeng.pinduoduo.lego.dependency.e eVar) {
        return com.xunmeng.pinduoduo.lego.dependency.a.g().w(str, str2, z, eVar);
    }

    public static boolean g(String str, boolean z, String str2) {
        String replace;
        if (TextUtils.isEmpty(str2)) {
            return d(str, z);
        }
        if (str2.startsWith("/")) {
            replace = A.matcher(str2).replaceAll("_");
        } else {
            replace = str2.replace('.', '_').replace('-', '_');
        }
        String v = com.xunmeng.pinduoduo.lego.dependency.a.g().v(replace + "_" + str, com.pushsdk.a.d);
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(com.pushsdk.a.d, v)) {
            return d(str, z);
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("true", v);
    }

    public static boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("%");
    }

    public static void l(int i, String str) {
        com.xunmeng.pinduoduo.lego.dependency.a.g().ad(null, 100032, null, Integer.valueOf(i), null, null, str, null, null, null, null);
    }

    public static void m(int i, String str) {
        com.xunmeng.pinduoduo.lego.dependency.a.g().ad(null, 100032, null, Integer.valueOf(i), null, null, str, null, null, null, null);
    }

    public static void n(String str, String str2, Map<String, String> map) {
        com.xunmeng.pinduoduo.lego.dependency.a.g().ad(null, 100032, null, 130004, str2, null, str, map, null, null, null);
    }

    public static void o(com.xunmeng.pinduoduo.lego.v8.core.c cVar, String str) {
        cVar.aL().a(cVar.cI(), str, true);
    }

    public static void r(String str, String str2) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        String str3 = "不支持子线程初始化lego引擎, " + str + " " + str2;
        PLog.logE("Lego.VM", str3, "0");
        if (C == -1) {
            C = d("ab_lego_android_vm_init_thread_6820", false) ? 1 : 0;
        }
        if (C == 1) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "name", str2);
            com.xunmeng.pinduoduo.lego.dependency.a.g().ad(null, 100032, null, 131002, str2, null, str3, hashMap, null, null, null);
        }
    }

    public static void s(String str, String str2) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        String str3 = "lego引擎子线程执行, " + str + " " + str2;
        PLog.logW("Lego.VM", str3, "0");
        if (D == -1) {
            D = com.xunmeng.pinduoduo.lego.dependency.a.g().x("ab_lego_android_vm_exe_thread_6850", false) ? 1 : 0;
        }
        if (D == 1) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "instanceId", str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exprType", str2);
            com.xunmeng.pinduoduo.lego.dependency.a.g().ad(null, 100032, null, 131003, str, null, str3, hashMap, null, null, null);
        }
    }

    public static void v(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (!cVar.aT()) {
            return;
        }
        String str = cVar.ai;
        if (TextUtils.isEmpty(str)) {
            Object cl = cVar.cl("routerUrl");
            if (cl instanceof String) {
                str = (String) cl;
            }
        }
        String cL = cVar.cL();
        String str2 = "m1 deprecated, " + cL;
        PLog.logE("LegoV8.m1_deprecated", str2, "0");
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "instanceId", cL);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_url", str);
        com.xunmeng.pinduoduo.lego.dependency.j g = com.xunmeng.pinduoduo.lego.dependency.a.g();
        if (!com.xunmeng.pinduoduo.m2.core.a.f()) {
            str = null;
        }
        g.ad(null, 100032, null, 130005, cL, str, str2, hashMap, null, null, null);
    }

    public static void w(String str, int i, int i2, int i3) {
        ILegoDebugServiceCore c = com.xunmeng.pinduoduo.lego.v8.e.a.b().c();
        if (c != null && !c.isShowLeakDialog()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073O2", "0");
        } else if (com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
            Activity m = com.xunmeng.pinduoduo.lego.dependency.a.g().m();
            if (!p(m)) {
                AlertDialog.Builder title = new AlertDialog.Builder(m).setTitle("LegoVM存在泄漏");
                StringBuilder sb = new StringBuilder();
                sb.append("泄漏总数：");
                sb.append(i);
                sb.append("\n泄漏大小：");
                double d = i2;
                Double.isNaN(d);
                sb.append(d / 1024.0d);
                sb.append(" KB\n其中java个数: ");
                sb.append(i3);
                sb.append("\n页面ID：");
                sb.append(str);
                sb.append("\n可联系Lego小助手排查");
                title.setMessage(sb.toString()).create().show();
            }
        }
    }

    public static void x(final String str, final String str2, final long j, final boolean z) {
        if (com.xunmeng.pinduoduo.lego.dependency.a.g().e() && com.xunmeng.pinduoduo.m2.core.a.Q()) {
            com.xunmeng.pinduoduo.lego.a.f(new Runnable(str, str2, j, z) { // from class: com.xunmeng.pinduoduo.lego.v8.utils.l

                /* renamed from: a  reason: collision with root package name */
                private final String f16942a;
                private final String b;
                private final long c;
                private final boolean d;

                @Override // java.lang.Runnable
                public void run() {
                    k.z(this.f16942a, this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16942a = str;
                    this.b = str2;
                    this.c = j;
                    this.d = z;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void z(String str, String str2, long j, boolean z) {
        Activity m = com.xunmeng.pinduoduo.lego.dependency.a.g().m();
        if (!p(m)) {
            AlertDialog.Builder title = new AlertDialog.Builder(m).setTitle("LegoVM执行异常弹窗");
            title.setMessage("当前Lego执行方法不匹配：\n页面ID：" + str + "\n前页面ID：" + str2 + "\n函数ID：" + j + "\n上一Lego是否释放：" + z + "\n\n请联系Lego小助手排查").create().show();
        }
    }
}
