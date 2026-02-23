package com.xunmeng.pinduoduo.basekit.util;

import android.app.PddActivityThread;
import android.os.Build;
import android.os.IBinder;
import android.os.Process;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.aa;
import com.xunmeng.pinduoduo.chat.api.entity.chat.User;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static List<String> f8798a = null;
    public static String b = "";
    private static boolean h;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.basekit.util.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0493a {
        void a(String str, String str2, String str3);

        void b(String str, String str2, long j);

        String c(String str, String str2);

        long d(String str, String str2);
    }

    private static boolean p(String str) {
        aa.a a2 = aa.a(str);
        if (a2 != null && !a2.c.isEmpty() && !TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(a2.c, 0))) {
            String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(a2.c, 0);
            if (!TextUtils.isEmpty(str2) && str2.contains("file")) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String g(List<Integer> list, List<String> list2, String str, boolean z) {
        if (Build.VERSION.SDK_INT < 21 || list2 == null || list2.isEmpty() || list == null) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder(com.pushsdk.a.d);
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list2);
        int[] iArr = new int[u];
        for (int i = 0; i != u; i++) {
            iArr[i] = 0;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str2 = "cd /data/user/" + com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
            if (p(str2)) {
                if (!TextUtils.isEmpty(str)) {
                    if (p(str2 + "/" + str)) {
                        continue;
                    }
                }
                String[] strArr = new String[com.xunmeng.pinduoduo.aop_defensor.l.u(list2)];
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                int i2 = 0;
                while (V2.hasNext()) {
                    strArr[i2] = str2 + "/" + ((String) V2.next());
                    i2++;
                }
                List<String> list3 = aa.a(strArr).c;
                if (list3 == null) {
                    if (!z) {
                        return com.pushsdk.a.d;
                    }
                } else {
                    Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(list3);
                    int i3 = 0;
                    while (V3.hasNext()) {
                        String str3 = (String) V3.next();
                        if (!TextUtils.isEmpty(str3) && !str3.contains("file")) {
                            iArr[i3] = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i3) + 1;
                        }
                        i3++;
                    }
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(list3) < com.xunmeng.pinduoduo.aop_defensor.l.u(list2)) {
                        iArr[i3] = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i3) + 1;
                    }
                    if (!z) {
                        break;
                    }
                }
            }
        }
        for (int i4 = 0; i4 != u; i4++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i4);
            if (b2 > 0) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append((String) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, i4));
            }
            if (b2 > 1) {
                sb.append(b2);
            }
        }
        return sb.toString();
    }

    private static void j() {
        if (f8798a != null) {
            return;
        }
        String str = "com.tencent.mm,com.tencent.mobileqq,com.tencent.qqlite,com.eg.android.AlipayGphone,com.xunmeng.pinduoduo";
        String configuration = Configuration.getInstance().getConfiguration("common.app_clone_packages", "com.tencent.mm,com.tencent.mobileqq,com.tencent.qqlite,com.eg.android.AlipayGphone,com.xunmeng.pinduoduo");
        if (!TextUtils.isEmpty(configuration)) {
            str = configuration;
        }
        try {
            f8798a = Arrays.asList(str.split(","));
        } catch (Exception unused) {
        }
        if (f8798a == null) {
            f8798a = new ArrayList();
        }
    }

    private static void l(final InterfaceC0493a interfaceC0493a) {
        if (TextUtils.isEmpty(b) && interfaceC0493a != null) {
            b = interfaceC0493a.c("app_clone", "cache_result");
        }
        if (!h && k()) {
            if (interfaceC0493a != null) {
                if (System.currentTimeMillis() - interfaceC0493a.d("app_clone", "cache_time") < i()) {
                    return;
                }
            }
            h = true;
            j();
            ThreadPool.getInstance().ioTask(ThreadBiz.Tool, "AppCloneUtils#startClonedScan", new Runnable() { // from class: com.xunmeng.pinduoduo.basekit.util.a.1
                @Override // java.lang.Runnable
                public void run() {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072LI", "0");
                    long currentTimeMillis = System.currentTimeMillis();
                    a.b = a.f(a.f8798a) + ";scanTime=" + (System.currentTimeMillis() - currentTimeMillis) + ";lastTime=" + DateUtil.longToString(currentTimeMillis, BotDateUtil.FORMAT_MONTH_DAY_TIME_24);
                    InterfaceC0493a interfaceC0493a2 = InterfaceC0493a.this;
                    if (interfaceC0493a2 != null) {
                        interfaceC0493a2.a("app_clone", "cache_result", a.b);
                        InterfaceC0493a.this.b("app_clone", "cache_time", currentTimeMillis);
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072LZ", "0");
                }
            });
        }
    }

    private static String m(String str) {
        int myUid;
        StringBuilder sb = new StringBuilder(str);
        try {
            myUid = Process.myUid() / 100000;
        } catch (Throwable th) {
            Logger.logI("AppCloneUtils", Log.getStackTraceString(th), "0");
        }
        if (myUid == 0) {
            return sb.toString();
        }
        sb.append(";curUserId:");
        sb.append(myUid);
        return sb.toString();
    }

    private static String n() {
        List<String> list;
        StringBuilder sb = new StringBuilder(com.pushsdk.a.d);
        try {
            Class<?> cls = Class.forName("oppo.util.OppoMultiLauncherUtil");
            list = (List) cls.getMethod("getCreatedMultiApp", new Class[0]).invoke(cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), new Object[0]);
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
        if (list == null) {
            return sb.toString();
        }
        for (String str : list) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(str);
        }
        return sb.toString();
    }

    private static String o(List<String> list) {
        StringBuilder sb = new StringBuilder(com.pushsdk.a.d);
        if (Build.VERSION.SDK_INT < 17) {
            return sb.toString();
        }
        try {
            UserManager userManager = (UserManager) PddActivityThread.currentApplication().getApplicationContext().getSystemService(User.ROLE_USER);
            Method method = UserManager.class.getMethod("isDoubleAppUserExist", new Class[0]);
            Method method2 = UserManager.class.getMethod("getDoubleAppUserId", new Class[0]);
            ((Boolean) method.invoke(userManager, new Object[0])).booleanValue();
            int intValue = ((Integer) method2.invoke(userManager, new Object[0])).intValue();
            Object invoke = Class.forName("android.content.pm.IPackageManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, (IBinder) Class.forName("android.os.ServiceManager").getMethod("getService", String.class).invoke(null, "package"));
            Method method3 = Class.forName("android.content.pm.IPackageManager").getMethod("isPackageAvailable", String.class, Integer.TYPE);
            for (String str : list) {
                if (((Boolean) method3.invoke(invoke, str, Integer.valueOf(intValue))).booleanValue()) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(str);
                }
            }
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<Integer> c(String str) {
        String str2 = "{\n\"DEF\": {\n\"start_user_id\": 1,\n\"end_user_id\": 1024\n},\n\"MIUI\": {\n\"user_id_array\": [\n999\n]\n}\n}";
        String configuration = Configuration.getInstance().getConfiguration("common.app_clone_user_id", "{\n\"DEF\": {\n\"start_user_id\": 1,\n\"end_user_id\": 1024\n},\n\"MIUI\": {\n\"user_id_array\": [\n999\n]\n}\n}");
        if (!TextUtils.isEmpty(configuration)) {
            str2 = configuration;
        }
        LinkedList linkedList = new LinkedList();
        try {
            JSONObject jSONObject = new JSONObject(str2);
            JSONObject optJSONObject = jSONObject.optJSONObject(str);
            if (optJSONObject == null) {
                optJSONObject = jSONObject.optJSONObject("DEF");
            }
            if (optJSONObject == null) {
                return linkedList;
            }
            b bVar = (b) JSONFormatUtils.fromJson(optJSONObject, b.class);
            if (bVar == null) {
                return linkedList;
            }
            for (int i = bVar.f8800a; i <= bVar.b; i++) {
                if (i > 0) {
                    linkedList.add(Integer.valueOf(i));
                }
            }
            if (bVar.c == null) {
                return linkedList;
            }
            int[] iArr = bVar.c;
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i2);
                if (b2 > 0) {
                    linkedList.add(Integer.valueOf(b2));
                }
            }
            return linkedList;
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
            return linkedList;
        }
    }

    public static boolean d() {
        if (!RomOsUtil.e() && !RomOsUtil.d() && !RomOsUtil.c() && !RomOsUtil.b() && !k()) {
            return false;
        }
        return true;
    }

    public static String e(InterfaceC0493a interfaceC0493a) {
        boolean d = d();
        String str = com.pushsdk.a.d;
        if (!d) {
            return com.pushsdk.a.d;
        }
        if (RomOsUtil.e()) {
            str = i.c();
        } else if (RomOsUtil.c()) {
            j();
            str = o(f8798a);
        } else if (RomOsUtil.d()) {
            str = n();
        } else if (RomOsUtil.b()) {
            j();
            str = n.d(f8798a);
        } else if (k()) {
            l(interfaceC0493a);
            str = b;
        }
        return m(str);
    }

    public static String f(List<String> list) {
        if (RomOsUtil.a()) {
            return y.a(list);
        }
        if (RomOsUtil.i()) {
            return ac.a(list);
        }
        return com.pushsdk.a.d;
    }

    private static long i() {
        String str = "120";
        String configuration = Configuration.getInstance().getConfiguration("common.app_clone_cache_stale_mins", "120");
        if (!TextUtils.isEmpty(configuration)) {
            str = configuration;
        }
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(str, 120L) * 60 * 1000;
    }

    private static boolean k() {
        if (!RomOsUtil.a() && !RomOsUtil.i()) {
            return false;
        }
        return true;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class b {
        @SerializedName("start_user_id")

        /* renamed from: a  reason: collision with root package name */
        int f8800a;
        @SerializedName("end_user_id")
        int b;
        @SerializedName("user_id_array")
        int[] c;

        private b() {
        }
    }
}
