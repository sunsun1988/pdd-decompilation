package com.xunmeng.pinduoduo.ut.a;

import android.app.PddActivityThread;
import android.content.Context;
import android.os.PddSystemProperties;
import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.sensitive_api.j.c;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25169a;
    private static com.xunmeng.pinduoduo.mmkv.a k;
    private static boolean l;

    public static void b(Context context) {
        if (d.c(new Object[]{context}, null, f25169a, true, 17987).f1422a) {
            return;
        }
        l = m(context);
        Logger.logI("Pdd.NPL", "init -- is first pull up: " + l, "0");
        n();
    }

    public static void c(final Context context) {
        if (d.c(new Object[]{context}, null, f25169a, true, 17989).f1422a) {
            return;
        }
        if (!l) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075uX", "0");
            return;
        }
        final int d = d(context);
        if (d == 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075uY", "0");
            return;
        }
        Logger.logI("Pdd.NPL", "track new install pull up, install type：" + d, "0");
        ThreadPool.getInstance().computeTask(ThreadBiz.CS, "install_track", new Runnable(context, d) { // from class: com.xunmeng.pinduoduo.ut.a.b

            /* renamed from: a  reason: collision with root package name */
            private final Context f25171a;
            private final int b;

            @Override // java.lang.Runnable
            public void run() {
                a.j(this.f25171a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25171a = context;
                this.b = d;
            }
        });
    }

    public static int d(Context context) {
        e c = d.c(new Object[]{context}, null, f25169a, true, 17992);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (l) {
            return i(context) == h(context) ? 1 : 2;
        }
        return 0;
    }

    public static String g() {
        e c = d.c(new Object[0], null, f25169a, true, 18001);
        if (c.f1422a) {
            return (String) c.b;
        }
        return o().b("titan_install_id");
    }

    private static boolean m(Context context) {
        e c = d.c(new Object[]{context}, null, f25169a, true, 17997);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        long j = o().getLong("last_titan_pull_up_check_ts", 0L);
        Logger.logI("Pdd.NPL", "last titan pull up check time: " + j, "0");
        if (j == 0) {
            o().putLong("last_titan_pull_up_check_ts", System.currentTimeMillis());
            return true;
        } else if (h(context) <= j) {
            return false;
        } else {
            o().putLong("last_titan_pull_up_check_ts", System.currentTimeMillis());
            return true;
        }
    }

    private static void n() {
        if (d.c(new Object[0], null, f25169a, true, 17999).f1422a) {
            return;
        }
        String b = o().b("titan_install_id");
        if (TextUtils.isEmpty(b)) {
            String uuid = UUID.randomUUID().toString();
            o().putString("titan_install_id", uuid);
            Logger.logI("Pdd.NPL", "generate titan install id: " + uuid, "0");
            return;
        }
        Logger.logI("Pdd.NPL", "exists titan install id: " + b, "0");
    }

    private static com.xunmeng.pinduoduo.mmkv.a o() {
        e c = d.c(new Object[0], null, f25169a, true, 18003);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.mmkv.a) c.b;
        }
        if (k == null) {
            synchronized (a.class) {
                if (k == null) {
                    k = MMKVCompat.m(MMKVModuleSource.CS, "ut_extra", true);
                }
            }
        }
        return k;
    }

    private static boolean p() {
        e c = d.c(new Object[0], null, f25169a, true, 18010);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (RomOsUtil.b()) {
            String str = PddSystemProperties.get("persist.sys.ent_activated");
            Logger.logI("Pdd.NPL", "is ent: " + str, "0");
            return l.S("true", str);
        }
        return false;
    }

    public static String e(Context context) {
        e c = d.c(new Object[]{context}, null, f25169a, true, 17995);
        if (c.f1422a) {
            return (String) c.b;
        }
        try {
            String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
            Logger.logI("Pdd.NPL", "installer is: " + installerPackageName, "0");
            return installerPackageName;
        } catch (Exception e) {
            Logger.i("Pdd.NPL", "fail to get installer name", e);
            return com.pushsdk.a.d;
        }
    }

    public static long h(Context context) {
        e c = d.c(new Object[]{context}, null, f25169a, true, 18005);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        long j = 0;
        try {
            j = com.xunmeng.pinduoduo.aop_defensor.d.a(context.getPackageManager(), context.getPackageName(), TDnsSourceType.kDSourceSession).lastUpdateTime;
        } catch (Exception e) {
            Logger.e("Pdd.NPL", "fail to get last update time", e);
        }
        Logger.logI("Pdd.NPL", "app lastUpdateTime: " + j, "0");
        return j;
    }

    public static long i(Context context) {
        e c = d.c(new Object[]{context}, null, f25169a, true, 18007);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        long j = 0;
        try {
            j = com.xunmeng.pinduoduo.aop_defensor.d.a(context.getPackageManager(), context.getPackageName(), TDnsSourceType.kDSourceSession).firstInstallTime;
        } catch (Exception e) {
            Logger.e("Pdd.NPL", "fail to get first install time", e);
        }
        Logger.logI("Pdd.NPL", "app firstInstallTime: " + j, "0");
        return j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(Context context, int i) {
        String str;
        String b = com.xunmeng.pinduoduo.sensitive_api.k.b.b(com.xunmeng.pinduoduo.supplier.a.b(), "com.xunmeng.pinduoduo.ut.helper.NewPLHelper");
        if (TextUtils.isEmpty(b)) {
            str = c.p(context, "com.xunmeng.pinduoduo.ut.helper.NewPLHelper");
        } else {
            str = com.pushsdk.a.d;
        }
        ITracker.event().with(PddActivityThread.getApplication()).op(IEventTrack.Op.EVENT).subOp("install").appendSafely("titan_install_id", g()).appendSafely("android_id", str).appendSafely("oaid", b).appendSafely("channel", com.xunmeng.pinduoduo.basekit.a.b.b().c()).appendSafely("system_version", DeviceUtil.getSystemName()).appendSafely("install_type", String.valueOf(i)).appendSafely("installer_name", e(context)).appendSafely("install_time", Long.valueOf(i(context))).appendSafely("update_time", Long.valueOf(h(context))).appendSafely("pull_up_time", Long.valueOf(com.aimi.android.common.build.b.b)).appendSafely("pull_up_type", f()).appendSafely("ent", String.valueOf(p())).track();
    }

    public static Integer f() {
        return null;
    }
}
