package com.xunmeng.pinduoduo.ut.track;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.util.g;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.clipboard.manager.i;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ut.util.UTConsts;
import com.xunmeng.pinduoduo.ut.util.Utils;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d implements c {
    public static com.android.efix.a p = null;
    private static boolean y = true;
    public final i q = new i() { // from class: com.xunmeng.pinduoduo.ut.track.d.1
        @Override // com.xunmeng.pinduoduo.clipboard.manager.i
        public void b(com.xunmeng.pinduoduo.clipboard.a aVar) {
            if (aVar != null && !TextUtils.isEmpty(aVar.f13330a)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075vh", "0");
                long k = aVar.k();
                HashMap hashMap = new HashMap();
                d.this.s(hashMap, aVar.f13330a, k);
                d.this.r(hashMap, UTConsts.ACTION.ADS_TOKEN);
                com.xunmeng.pinduoduo.clipboard.f.k(d.this.q, "com.xunmeng.pinduoduo.ut.track.UTTrackerImpl");
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075vi", "0");
            }
        }
    };
    private int w;
    private String x;

    private String A() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, p, false, 18092);
        if (c.f1422a) {
            return (String) c.b;
        }
        String b = new MMKVCompat.a(MMKVModuleSource.CS, "push.plugin_kv").a(MMKVCompat.ProcessMode.multiProcess).f().b("banner_status");
        Logger.logI("UTTrackerImpl", "notification banner status: " + b, "0");
        return b;
    }

    private void B(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, p, false, 18094).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075x6", "0");
        HashMap hashMap = new HashMap();
        l.I(hashMap, "sub_op", "app_start");
        String e = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        try {
            String b = com.aimi.android.common.f.a.b(NewBaseApplication.getContext());
            String c = com.aimi.android.common.f.a.c(1);
            if (!TextUtils.isEmpty(b)) {
                hashMap.put("boot_time", b);
            }
            if (!TextUtils.isEmpty(c)) {
                hashMap.put("resume_time", c);
            }
            if (!TextUtils.isEmpty(e)) {
                hashMap.put("pdd_id", e);
            }
            if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.ut.util.a.b(false))) {
                hashMap.put(Utils.i("cHJlX2NoYW5uZWw="), com.xunmeng.pinduoduo.ut.util.a.b(false));
            }
        } catch (Throwable unused) {
        }
        if (map != null) {
            hashMap.putAll(map);
        }
        com.aimi.android.common.stat.c.d().e(EventStat.Event.APP_START, hashMap);
    }

    private void C(final boolean z, final Map<String, String> map, final UTConsts.ACTION action) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), map, action}, this, p, false, 18181).f1422a) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.CS, "UTTrackerImpl_track", new Runnable(this, action, map, z) { // from class: com.xunmeng.pinduoduo.ut.track.e

            /* renamed from: a  reason: collision with root package name */
            private final d f25180a;
            private final UTConsts.ACTION b;
            private final Map c;
            private final boolean d;

            @Override // java.lang.Runnable
            public void run() {
                this.f25180a.v(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25180a = this;
                this.b = action;
                this.c = map;
                this.d = z;
            }
        });
    }

    private String D() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, p, false, 18223);
        if (c.f1422a) {
            return (String) c.b;
        }
        String b = MMKVCompat.m(MMKVModuleSource.CS, "ut_extra", true).b("titan_install_id");
        Logger.logI("UTTrackerImpl", "titan install id: " + b, "0");
        return b;
    }

    private void E(UTConsts.ACTION action, CharSequence charSequence) {
        if (!com.android.efix.d.c(new Object[]{action, charSequence}, this, p, false, 18230).f1422a && action == UTConsts.ACTION.APP_START && Build.VERSION.SDK_INT >= 29 && TextUtils.isEmpty(charSequence)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075A5", "0");
            com.xunmeng.pinduoduo.clipboard.f.j(this.q, new com.xunmeng.pinduoduo.clipboard.d(), "com.xunmeng.pinduoduo.ut.track.UTTrackerImpl");
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.CS).postDelayed("ut_clip", new Runnable(this) { // from class: com.xunmeng.pinduoduo.ut.track.f

                /* renamed from: a  reason: collision with root package name */
                private final d f25181a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25181a.u();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25181a = this;
                }
            }, com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("cs_group.ut_action2_max_delay", String.valueOf(5000L)), 5000L));
        }
    }

    private long F(Context context, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, new Byte(z ? (byte) 1 : (byte) 0)}, this, p, false, 18246);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        try {
            PackageInfo a2 = com.xunmeng.pinduoduo.aop_defensor.d.a(context.getApplicationContext().getPackageManager(), context.getPackageName(), 0);
            long j = a2.firstInstallTime;
            long j2 = a2.lastUpdateTime;
            Logger.logI("UTTrackerImpl", "first install time : " + j + " last update time :" + j2, "0");
            if (!z) {
                return j2;
            }
            return j;
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return 0L;
        }
    }

    private String G(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, p, false, 18250);
        if (c.f1422a) {
            return (String) c.b;
        }
        try {
            return context.getPackageManager().getInstallerPackageName(context.getPackageName());
        } catch (Throwable unused) {
            return null;
        }
    }

    private String H() {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, p, false, 18256);
        if (c.f1422a) {
            return (String) c.b;
        }
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream("/proc/sys/kernel/random/boot_id");
        } catch (Exception e) {
            e = e;
            fileInputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th) {
            th = th;
            byteArrayOutputStream = null;
            g.d(fileInputStream2);
            g.d(byteArrayOutputStream);
            throw th;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Exception e2) {
            e = e2;
            byteArrayOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
            fileInputStream2 = fileInputStream;
            g.d(fileInputStream2);
            g.d(byteArrayOutputStream);
            throw th;
        }
        try {
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        String str = new String(byteArrayOutputStream.toByteArray());
                        g.d(fileInputStream);
                        g.d(byteArrayOutputStream);
                        return str;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileInputStream2 = fileInputStream;
                g.d(fileInputStream2);
                g.d(byteArrayOutputStream);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            Logger.i("UTTrackerImpl", "fail to getBootId", e);
            g.d(fileInputStream);
            g.d(byteArrayOutputStream);
            return null;
        }
    }

    private String I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, p, false, 18259);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (Build.VERSION.SDK_INT >= 27) {
            return J();
        }
        return K();
    }

    private String L(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, p, false, 18261);
        if (c.f1422a) {
            return (String) c.b;
        }
        try {
            Date parse = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSSSSS", Locale.getDefault()).parse(str);
            if (parse == null) {
                return null;
            }
            long time = parse.getTime() / 1000;
            long time2 = parse.getTime();
            Long.signum(time);
            long j = time2 - (time * 1000);
            int indexOf = str.indexOf(46);
            if (indexOf >= 0) {
                return time + str.substring(indexOf);
            }
            return time + "." + (j * 1000);
        } catch (Exception e) {
            Logger.e("UTTrackerImpl", "fail to parseUpdateMarkTime", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, p, true, 18244);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        try {
            return com.xunmeng.pinduoduo.device_compat.a.b().hasPermission(NewBaseApplication.getContext(), "OVERLAY");
        } catch (Exception e) {
            Logger.logE("UTTrackerImpl", l.s(e), "0");
            return false;
        }
    }

    private void z() {
        if (!com.android.efix.d.c(new Object[0], this, p, false, 18087).f1422a && !DateUtil.isSameDay(com.xunmeng.pinduoduo.ut.util.b.f25183a.getLong("last_permission_track_ts", 0L), p.c(TimeStamp.getRealLocalTime()))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075vZ", "0");
            if (n()) {
                com.xunmeng.pinduoduo.ut.util.b.f25183a.putLong("last_permission_track_ts", p.c(TimeStamp.getRealLocalTime()));
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075wv", "0");
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.ut.track.c
    public void a(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, p, false, 18072).f1422a) {
            return;
        }
        if ((Utils.d() && y) || com.xunmeng.pinduoduo.ut.util.b.d(NewBaseApplication.b)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075vk", "0");
            y = false;
            com.xunmeng.pinduoduo.ut.util.b.e(NewBaseApplication.b);
            Utils.e("firstOpen");
            C(false, map, UTConsts.ACTION.FIRST_OPEN);
        }
    }

    @Override // com.xunmeng.pinduoduo.ut.track.c
    public void b(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, p, false, 18078).f1422a) {
            return;
        }
        String b = com.aimi.android.common.f.a.b(NewBaseApplication.getContext());
        String c = com.aimi.android.common.f.a.c(1);
        boolean equals = TextUtils.equals(com.aimi.android.common.f.a.d(), c);
        com.aimi.android.common.f.a.e();
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_ut_app_boot_url_fix_6040", false);
        String str = "0";
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075vs\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(isFlowControl), Boolean.valueOf(equals));
        if (isFlowControl && equals) {
            return;
        }
        if (map != null && !TextUtils.isEmpty((CharSequence) l.h(map, "boot_url"))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075vt", "0");
            HashMap hashMap = new HashMap();
            l.I(hashMap, "sub_op", "app_url_boot");
            String e = com.xunmeng.pinduoduo.basekit.a.b.b().e();
            try {
                if (!TextUtils.isEmpty(b)) {
                    hashMap.put("boot_time", b);
                }
                if (!TextUtils.isEmpty(c)) {
                    hashMap.put("resume_time", c);
                }
                if (equals) {
                    str = "1";
                }
                hashMap.put("foreground", str);
                if (!TextUtils.isEmpty(e)) {
                    hashMap.put("pdd_id", e);
                }
                if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.ut.util.a.b(false))) {
                    hashMap.put(Utils.i("cHJlX2NoYW5uZWw="), com.xunmeng.pinduoduo.ut.util.a.b(false));
                }
            } catch (Throwable unused) {
            }
            hashMap.putAll(map);
            com.aimi.android.common.stat.c.d().e(EventWrapper.wrap(EventStat.Op.EVENT), hashMap);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075vU", "0");
    }

    @Override // com.xunmeng.pinduoduo.ut.track.c
    public void c(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, p, false, 18081).f1422a) {
            return;
        }
        C(true, map, UTConsts.ACTION.APP_START);
    }

    @Override // com.xunmeng.pinduoduo.ut.track.c
    public void d(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, p, false, 18097).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075xd", "0");
        HashMap hashMap = new HashMap();
        l.I(hashMap, "sub_op", "app_resume");
        String e = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        try {
            String b = com.aimi.android.common.f.a.b(NewBaseApplication.getContext());
            String c = com.aimi.android.common.f.a.c(1);
            if (!TextUtils.isEmpty(b)) {
                hashMap.put("boot_time", b);
            }
            if (!TextUtils.isEmpty(c)) {
                hashMap.put("resume_time", c);
            }
            if (!TextUtils.isEmpty(e)) {
                hashMap.put("pdd_id", e);
            }
            if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.ut.util.a.b(false))) {
                hashMap.put(Utils.i("cHJlX2NoYW5uZWw="), com.xunmeng.pinduoduo.ut.util.a.b(false));
            }
        } catch (Throwable unused) {
        }
        if (map != null) {
            hashMap.putAll(map);
        }
        com.aimi.android.common.stat.c.d().e(EventStat.Event.APP_RESUME, hashMap);
    }

    @Override // com.xunmeng.pinduoduo.ut.track.c
    public void e() {
        if (com.android.efix.d.c(new Object[0], this, p, false, 18102).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "sub_op", "app_pause");
        String e = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        try {
            Context context = NewBaseApplication.getContext();
            String b = com.aimi.android.common.f.a.b(context);
            String c = com.aimi.android.common.f.a.c(2);
            if (!TextUtils.isEmpty(b)) {
                hashMap.put("boot_time", b);
            }
            if (!TextUtils.isEmpty(c)) {
                hashMap.put("resume_time", c);
            }
            if (!TextUtils.isEmpty(e)) {
                hashMap.put("pdd_id", e);
            }
            if (Build.VERSION.SDK_INT >= 23) {
                hashMap.put("notification_num", String.valueOf(com.xunmeng.pinduoduo.basekit.util.p.c(context)));
            }
            if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.ut.util.a.b(false))) {
                hashMap.put(Utils.i("cHJlX2NoYW5uZWw="), com.xunmeng.pinduoduo.ut.util.a.b(false));
            }
        } catch (Throwable unused) {
        }
        com.aimi.android.common.stat.c.d().e(EventStat.Event.APP_PAUSE, hashMap);
    }

    @Override // com.xunmeng.pinduoduo.ut.track.c
    public void f() {
        if (com.android.efix.d.c(new Object[0], this, p, false, 18106).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "sub_op", "app_stop");
        String e = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        try {
            String b = com.aimi.android.common.f.a.b(NewBaseApplication.getContext());
            String c = com.aimi.android.common.f.a.c(2);
            if (!TextUtils.isEmpty(b)) {
                hashMap.put("boot_time", b);
            }
            if (!TextUtils.isEmpty(c)) {
                hashMap.put("resume_time", c);
            }
            if (!TextUtils.isEmpty(e)) {
                hashMap.put("pdd_id", e);
            }
            if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.ut.util.a.b(false))) {
                hashMap.put(Utils.i("cHJlX2NoYW5uZWw="), com.xunmeng.pinduoduo.ut.util.a.b(false));
            }
        } catch (Throwable unused) {
        }
        com.aimi.android.common.stat.c.d().e(EventStat.Event.APP_STOP, hashMap);
    }

    @Override // com.xunmeng.pinduoduo.ut.track.c
    public void g(boolean z) {
        UTConsts.ACTION action;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, p, false, 18108).f1422a) {
            return;
        }
        if (z) {
            action = UTConsts.ACTION.LOGIN;
        } else {
            action = UTConsts.ACTION.LOGOUT;
        }
        C(false, null, action);
    }

    @Override // com.xunmeng.pinduoduo.ut.track.c
    public void h(String str, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, p, false, 18110).f1422a) {
            return;
        }
        if (z) {
            C(false, null, UTConsts.ACTION.PDDID_CHANGE);
        } else {
            a.c(true, UTConsts.ACTION.PDDID_CHANGE);
        }
    }

    @Override // com.xunmeng.pinduoduo.ut.track.c
    public void i() {
        if (com.android.efix.d.c(new Object[0], this, p, false, 18115).f1422a) {
            return;
        }
        String a2 = com.xunmeng.pinduoduo.sensitive_api.k.b.a(com.xunmeng.pinduoduo.supplier.a.b(), "com.xunmeng.pinduoduo.ut.track.a_0");
        if (!TextUtils.isEmpty(a2) && !l.S(a2, this.x)) {
            this.x = a2;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075xG", "0");
            C(false, null, UTConsts.ACTION.ID_CHANGE);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075xF\u0005\u0007%s\u0005\u0007%s", "0", a2, this.x);
    }

    @Override // com.xunmeng.pinduoduo.ut.track.c
    public void j() {
        if (com.android.efix.d.c(new Object[0], this, p, false, 18123).f1422a) {
            return;
        }
        a.b();
    }

    @Override // com.xunmeng.pinduoduo.ut.track.c
    public void k() {
        if (com.android.efix.d.c(new Object[0], this, p, false, 18173).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075yw", "0");
        a.c(true, UTConsts.ACTION.NOTIFICATION_PERMISSION_CHANGE);
    }

    @Override // com.xunmeng.pinduoduo.ut.track.c
    public void l(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, p, false, 18175).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075yw", "0");
        a.d(true, UTConsts.ACTION.NOTIFICATION_PERMISSION_CHANGE, map);
    }

    @Override // com.xunmeng.pinduoduo.ut.track.c
    public void m(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, p, false, 18179).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075z7", "0");
        a.d(true, UTConsts.ACTION.FLOAT_WINDOW_PERMISSION_CHANGE, map);
    }

    @Override // com.xunmeng.pinduoduo.ut.track.c
    public boolean n() {
        Map<String, Integer> allPermissionStatusWithStep;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, p, false, 18089);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!AbTest.instance().isFlowControl("ab_ut_track_step_permission_new_api_6060", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075ww", "0");
            allPermissionStatusWithStep = com.xunmeng.pinduoduo.device_compat.a.b().getAllPermissionStatus(NewBaseApplication.getContext());
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075wx", "0");
            allPermissionStatusWithStep = com.xunmeng.pinduoduo.device_compat.a.b().getAllPermissionStatusWithStep(NewBaseApplication.getContext(), com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("cs_group.step_permission_track_delay_time_6040", "1000"), 1000L));
        }
        if (allPermissionStatusWithStep != null && !allPermissionStatusWithStep.isEmpty()) {
            try {
                IEventTrack.Builder subOp = ITracker.event().with(NewBaseApplication.getContext()).op(IEventTrack.Op.EVENT).subOp("permission_check");
                for (Map.Entry<String, Integer> entry : allPermissionStatusWithStep.entrySet()) {
                    subOp.append(entry.getKey(), entry.getValue());
                }
                if (m.j().z("ab_check_notification_banner_perm_6320", false)) {
                    String A = A();
                    if (!TextUtils.isEmpty(A)) {
                        subOp.append("notification_banner_enable", A);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00075wC", "0");
                    }
                }
                subOp.track();
                return true;
            } catch (Exception e) {
                Logger.e("UTTrackerImpl", e);
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.ut.track.c
    public void o(Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{map}, this, p, false, 18085).f1422a) {
            return;
        }
        C(false, map, UTConsts.ACTION.MANU_APP_START);
    }

    public void s(Map<String, String> map, String str, long j) {
        if (!com.android.efix.d.c(new Object[]{map, str, new Long(j)}, this, p, false, 18227).f1422a && !TextUtils.isEmpty(str)) {
            l.I(map, "ad_token", str.toLowerCase());
            if (j > 0) {
                l.I(map, "cb_time", String.valueOf(j));
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:7|8|9|(8:(16:63|(15:69|(1:72)(1:71)|12|13|14|15|16|17|18|19|(2:20|(1:22)(1:23))|24|25|(2:28|29)|27)|65|12|13|14|15|16|17|18|19|(3:20|(0)(0)|22)|24|25|(0)|27)|18|19|(3:20|(0)(0)|22)|24|25|(0)|27)|11|12|13|14|15|16|17) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
        if (new java.io.File("/system/xbin/busybox").exists() != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dc, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00dd, code lost:
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00df, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e0, code lost:
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e2, code lost:
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e3, code lost:
        r6 = null;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e5, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e6, code lost:
        r5 = 0;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ef, code lost:
        r6 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0102, code lost:
        r3 = r5;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0103, code lost:
        com.aimi.android.common.util.g.d(r3);
        com.aimi.android.common.util.g.d(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0109, code lost:
        if (r4 != null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010b, code lost:
        r4.destroy();
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010f, code lost:
        throw r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5 A[Catch: Exception -> 0x00da, all -> 0x0101, LOOP:0: B:27:0x009e->B:29:0x00a5, LOOP_END, TryCatch #1 {all -> 0x0101, blocks: (B:26:0x009c, B:27:0x009e, B:29:0x00a5, B:30:0x00a9, B:50:0x00f0), top: B:68:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00a9 A[EDGE_INSN: B:80:0x00a9->B:30:0x00a9 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v22, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String K() {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.ut.track.d.K():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02e2 A[Catch: Exception -> 0x0457, TryCatch #3 {Exception -> 0x0457, blocks: (B:8:0x003d, B:10:0x0053, B:11:0x0058, B:16:0x008b, B:20:0x0099, B:22:0x00ab, B:23:0x00b0, B:25:0x00ba, B:26:0x00bf, B:28:0x00c9, B:29:0x00ce, B:31:0x00d8, B:32:0x00dd, B:34:0x00e7, B:35:0x00ec, B:37:0x00f6, B:38:0x00fb, B:40:0x0105, B:41:0x010a, B:43:0x0114, B:44:0x0119, B:46:0x0126, B:48:0x0133, B:50:0x013f, B:52:0x0159, B:53:0x015e, B:55:0x0186, B:86:0x0257, B:88:0x0260, B:90:0x026f, B:91:0x0278, B:93:0x027e, B:94:0x02a3, B:95:0x02a6, B:97:0x02bd, B:99:0x02cc, B:100:0x02d5, B:102:0x02e2, B:104:0x0308, B:106:0x030f, B:107:0x0314, B:109:0x031a, B:117:0x0329, B:119:0x0342, B:122:0x034f, B:123:0x0358, B:125:0x0360, B:127:0x0364, B:132:0x036c, B:134:0x0376, B:135:0x037b, B:137:0x0381, B:138:0x0386, B:140:0x03aa, B:141:0x03b1, B:143:0x03bb, B:144:0x03c0, B:148:0x03c9, B:150:0x03df, B:151:0x03e8, B:153:0x0406, B:158:0x041f, B:159:0x0424, B:161:0x043b, B:163:0x043f, B:165:0x0443, B:166:0x0446, B:156:0x0415, B:147:0x03c5, B:85:0x0252, B:57:0x0192, B:60:0x019a, B:61:0x01b2, B:63:0x01b8, B:64:0x01d0, B:66:0x01d6), top: B:177:0x003d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0342 A[Catch: Exception -> 0x0457, TryCatch #3 {Exception -> 0x0457, blocks: (B:8:0x003d, B:10:0x0053, B:11:0x0058, B:16:0x008b, B:20:0x0099, B:22:0x00ab, B:23:0x00b0, B:25:0x00ba, B:26:0x00bf, B:28:0x00c9, B:29:0x00ce, B:31:0x00d8, B:32:0x00dd, B:34:0x00e7, B:35:0x00ec, B:37:0x00f6, B:38:0x00fb, B:40:0x0105, B:41:0x010a, B:43:0x0114, B:44:0x0119, B:46:0x0126, B:48:0x0133, B:50:0x013f, B:52:0x0159, B:53:0x015e, B:55:0x0186, B:86:0x0257, B:88:0x0260, B:90:0x026f, B:91:0x0278, B:93:0x027e, B:94:0x02a3, B:95:0x02a6, B:97:0x02bd, B:99:0x02cc, B:100:0x02d5, B:102:0x02e2, B:104:0x0308, B:106:0x030f, B:107:0x0314, B:109:0x031a, B:117:0x0329, B:119:0x0342, B:122:0x034f, B:123:0x0358, B:125:0x0360, B:127:0x0364, B:132:0x036c, B:134:0x0376, B:135:0x037b, B:137:0x0381, B:138:0x0386, B:140:0x03aa, B:141:0x03b1, B:143:0x03bb, B:144:0x03c0, B:148:0x03c9, B:150:0x03df, B:151:0x03e8, B:153:0x0406, B:158:0x041f, B:159:0x0424, B:161:0x043b, B:163:0x043f, B:165:0x0443, B:166:0x0446, B:156:0x0415, B:147:0x03c5, B:85:0x0252, B:57:0x0192, B:60:0x019a, B:61:0x01b2, B:63:0x01b8, B:64:0x01d0, B:66:0x01d6), top: B:177:0x003d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x034f A[Catch: Exception -> 0x0457, TryCatch #3 {Exception -> 0x0457, blocks: (B:8:0x003d, B:10:0x0053, B:11:0x0058, B:16:0x008b, B:20:0x0099, B:22:0x00ab, B:23:0x00b0, B:25:0x00ba, B:26:0x00bf, B:28:0x00c9, B:29:0x00ce, B:31:0x00d8, B:32:0x00dd, B:34:0x00e7, B:35:0x00ec, B:37:0x00f6, B:38:0x00fb, B:40:0x0105, B:41:0x010a, B:43:0x0114, B:44:0x0119, B:46:0x0126, B:48:0x0133, B:50:0x013f, B:52:0x0159, B:53:0x015e, B:55:0x0186, B:86:0x0257, B:88:0x0260, B:90:0x026f, B:91:0x0278, B:93:0x027e, B:94:0x02a3, B:95:0x02a6, B:97:0x02bd, B:99:0x02cc, B:100:0x02d5, B:102:0x02e2, B:104:0x0308, B:106:0x030f, B:107:0x0314, B:109:0x031a, B:117:0x0329, B:119:0x0342, B:122:0x034f, B:123:0x0358, B:125:0x0360, B:127:0x0364, B:132:0x036c, B:134:0x0376, B:135:0x037b, B:137:0x0381, B:138:0x0386, B:140:0x03aa, B:141:0x03b1, B:143:0x03bb, B:144:0x03c0, B:148:0x03c9, B:150:0x03df, B:151:0x03e8, B:153:0x0406, B:158:0x041f, B:159:0x0424, B:161:0x043b, B:163:0x043f, B:165:0x0443, B:166:0x0446, B:156:0x0415, B:147:0x03c5, B:85:0x0252, B:57:0x0192, B:60:0x019a, B:61:0x01b2, B:63:0x01b8, B:64:0x01d0, B:66:0x01d6), top: B:177:0x003d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0376 A[Catch: Exception -> 0x0457, TryCatch #3 {Exception -> 0x0457, blocks: (B:8:0x003d, B:10:0x0053, B:11:0x0058, B:16:0x008b, B:20:0x0099, B:22:0x00ab, B:23:0x00b0, B:25:0x00ba, B:26:0x00bf, B:28:0x00c9, B:29:0x00ce, B:31:0x00d8, B:32:0x00dd, B:34:0x00e7, B:35:0x00ec, B:37:0x00f6, B:38:0x00fb, B:40:0x0105, B:41:0x010a, B:43:0x0114, B:44:0x0119, B:46:0x0126, B:48:0x0133, B:50:0x013f, B:52:0x0159, B:53:0x015e, B:55:0x0186, B:86:0x0257, B:88:0x0260, B:90:0x026f, B:91:0x0278, B:93:0x027e, B:94:0x02a3, B:95:0x02a6, B:97:0x02bd, B:99:0x02cc, B:100:0x02d5, B:102:0x02e2, B:104:0x0308, B:106:0x030f, B:107:0x0314, B:109:0x031a, B:117:0x0329, B:119:0x0342, B:122:0x034f, B:123:0x0358, B:125:0x0360, B:127:0x0364, B:132:0x036c, B:134:0x0376, B:135:0x037b, B:137:0x0381, B:138:0x0386, B:140:0x03aa, B:141:0x03b1, B:143:0x03bb, B:144:0x03c0, B:148:0x03c9, B:150:0x03df, B:151:0x03e8, B:153:0x0406, B:158:0x041f, B:159:0x0424, B:161:0x043b, B:163:0x043f, B:165:0x0443, B:166:0x0446, B:156:0x0415, B:147:0x03c5, B:85:0x0252, B:57:0x0192, B:60:0x019a, B:61:0x01b2, B:63:0x01b8, B:64:0x01d0, B:66:0x01d6), top: B:177:0x003d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0381 A[Catch: Exception -> 0x0457, TryCatch #3 {Exception -> 0x0457, blocks: (B:8:0x003d, B:10:0x0053, B:11:0x0058, B:16:0x008b, B:20:0x0099, B:22:0x00ab, B:23:0x00b0, B:25:0x00ba, B:26:0x00bf, B:28:0x00c9, B:29:0x00ce, B:31:0x00d8, B:32:0x00dd, B:34:0x00e7, B:35:0x00ec, B:37:0x00f6, B:38:0x00fb, B:40:0x0105, B:41:0x010a, B:43:0x0114, B:44:0x0119, B:46:0x0126, B:48:0x0133, B:50:0x013f, B:52:0x0159, B:53:0x015e, B:55:0x0186, B:86:0x0257, B:88:0x0260, B:90:0x026f, B:91:0x0278, B:93:0x027e, B:94:0x02a3, B:95:0x02a6, B:97:0x02bd, B:99:0x02cc, B:100:0x02d5, B:102:0x02e2, B:104:0x0308, B:106:0x030f, B:107:0x0314, B:109:0x031a, B:117:0x0329, B:119:0x0342, B:122:0x034f, B:123:0x0358, B:125:0x0360, B:127:0x0364, B:132:0x036c, B:134:0x0376, B:135:0x037b, B:137:0x0381, B:138:0x0386, B:140:0x03aa, B:141:0x03b1, B:143:0x03bb, B:144:0x03c0, B:148:0x03c9, B:150:0x03df, B:151:0x03e8, B:153:0x0406, B:158:0x041f, B:159:0x0424, B:161:0x043b, B:163:0x043f, B:165:0x0443, B:166:0x0446, B:156:0x0415, B:147:0x03c5, B:85:0x0252, B:57:0x0192, B:60:0x019a, B:61:0x01b2, B:63:0x01b8, B:64:0x01d0, B:66:0x01d6), top: B:177:0x003d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03aa A[Catch: Exception -> 0x0457, TryCatch #3 {Exception -> 0x0457, blocks: (B:8:0x003d, B:10:0x0053, B:11:0x0058, B:16:0x008b, B:20:0x0099, B:22:0x00ab, B:23:0x00b0, B:25:0x00ba, B:26:0x00bf, B:28:0x00c9, B:29:0x00ce, B:31:0x00d8, B:32:0x00dd, B:34:0x00e7, B:35:0x00ec, B:37:0x00f6, B:38:0x00fb, B:40:0x0105, B:41:0x010a, B:43:0x0114, B:44:0x0119, B:46:0x0126, B:48:0x0133, B:50:0x013f, B:52:0x0159, B:53:0x015e, B:55:0x0186, B:86:0x0257, B:88:0x0260, B:90:0x026f, B:91:0x0278, B:93:0x027e, B:94:0x02a3, B:95:0x02a6, B:97:0x02bd, B:99:0x02cc, B:100:0x02d5, B:102:0x02e2, B:104:0x0308, B:106:0x030f, B:107:0x0314, B:109:0x031a, B:117:0x0329, B:119:0x0342, B:122:0x034f, B:123:0x0358, B:125:0x0360, B:127:0x0364, B:132:0x036c, B:134:0x0376, B:135:0x037b, B:137:0x0381, B:138:0x0386, B:140:0x03aa, B:141:0x03b1, B:143:0x03bb, B:144:0x03c0, B:148:0x03c9, B:150:0x03df, B:151:0x03e8, B:153:0x0406, B:158:0x041f, B:159:0x0424, B:161:0x043b, B:163:0x043f, B:165:0x0443, B:166:0x0446, B:156:0x0415, B:147:0x03c5, B:85:0x0252, B:57:0x0192, B:60:0x019a, B:61:0x01b2, B:63:0x01b8, B:64:0x01d0, B:66:0x01d6), top: B:177:0x003d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03bb A[Catch: Exception -> 0x0457, TryCatch #3 {Exception -> 0x0457, blocks: (B:8:0x003d, B:10:0x0053, B:11:0x0058, B:16:0x008b, B:20:0x0099, B:22:0x00ab, B:23:0x00b0, B:25:0x00ba, B:26:0x00bf, B:28:0x00c9, B:29:0x00ce, B:31:0x00d8, B:32:0x00dd, B:34:0x00e7, B:35:0x00ec, B:37:0x00f6, B:38:0x00fb, B:40:0x0105, B:41:0x010a, B:43:0x0114, B:44:0x0119, B:46:0x0126, B:48:0x0133, B:50:0x013f, B:52:0x0159, B:53:0x015e, B:55:0x0186, B:86:0x0257, B:88:0x0260, B:90:0x026f, B:91:0x0278, B:93:0x027e, B:94:0x02a3, B:95:0x02a6, B:97:0x02bd, B:99:0x02cc, B:100:0x02d5, B:102:0x02e2, B:104:0x0308, B:106:0x030f, B:107:0x0314, B:109:0x031a, B:117:0x0329, B:119:0x0342, B:122:0x034f, B:123:0x0358, B:125:0x0360, B:127:0x0364, B:132:0x036c, B:134:0x0376, B:135:0x037b, B:137:0x0381, B:138:0x0386, B:140:0x03aa, B:141:0x03b1, B:143:0x03bb, B:144:0x03c0, B:148:0x03c9, B:150:0x03df, B:151:0x03e8, B:153:0x0406, B:158:0x041f, B:159:0x0424, B:161:0x043b, B:163:0x043f, B:165:0x0443, B:166:0x0446, B:156:0x0415, B:147:0x03c5, B:85:0x0252, B:57:0x0192, B:60:0x019a, B:61:0x01b2, B:63:0x01b8, B:64:0x01d0, B:66:0x01d6), top: B:177:0x003d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03c5 A[Catch: Exception -> 0x0457, TryCatch #3 {Exception -> 0x0457, blocks: (B:8:0x003d, B:10:0x0053, B:11:0x0058, B:16:0x008b, B:20:0x0099, B:22:0x00ab, B:23:0x00b0, B:25:0x00ba, B:26:0x00bf, B:28:0x00c9, B:29:0x00ce, B:31:0x00d8, B:32:0x00dd, B:34:0x00e7, B:35:0x00ec, B:37:0x00f6, B:38:0x00fb, B:40:0x0105, B:41:0x010a, B:43:0x0114, B:44:0x0119, B:46:0x0126, B:48:0x0133, B:50:0x013f, B:52:0x0159, B:53:0x015e, B:55:0x0186, B:86:0x0257, B:88:0x0260, B:90:0x026f, B:91:0x0278, B:93:0x027e, B:94:0x02a3, B:95:0x02a6, B:97:0x02bd, B:99:0x02cc, B:100:0x02d5, B:102:0x02e2, B:104:0x0308, B:106:0x030f, B:107:0x0314, B:109:0x031a, B:117:0x0329, B:119:0x0342, B:122:0x034f, B:123:0x0358, B:125:0x0360, B:127:0x0364, B:132:0x036c, B:134:0x0376, B:135:0x037b, B:137:0x0381, B:138:0x0386, B:140:0x03aa, B:141:0x03b1, B:143:0x03bb, B:144:0x03c0, B:148:0x03c9, B:150:0x03df, B:151:0x03e8, B:153:0x0406, B:158:0x041f, B:159:0x0424, B:161:0x043b, B:163:0x043f, B:165:0x0443, B:166:0x0446, B:156:0x0415, B:147:0x03c5, B:85:0x0252, B:57:0x0192, B:60:0x019a, B:61:0x01b2, B:63:0x01b8, B:64:0x01d0, B:66:0x01d6), top: B:177:0x003d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03df A[Catch: Exception -> 0x0457, TryCatch #3 {Exception -> 0x0457, blocks: (B:8:0x003d, B:10:0x0053, B:11:0x0058, B:16:0x008b, B:20:0x0099, B:22:0x00ab, B:23:0x00b0, B:25:0x00ba, B:26:0x00bf, B:28:0x00c9, B:29:0x00ce, B:31:0x00d8, B:32:0x00dd, B:34:0x00e7, B:35:0x00ec, B:37:0x00f6, B:38:0x00fb, B:40:0x0105, B:41:0x010a, B:43:0x0114, B:44:0x0119, B:46:0x0126, B:48:0x0133, B:50:0x013f, B:52:0x0159, B:53:0x015e, B:55:0x0186, B:86:0x0257, B:88:0x0260, B:90:0x026f, B:91:0x0278, B:93:0x027e, B:94:0x02a3, B:95:0x02a6, B:97:0x02bd, B:99:0x02cc, B:100:0x02d5, B:102:0x02e2, B:104:0x0308, B:106:0x030f, B:107:0x0314, B:109:0x031a, B:117:0x0329, B:119:0x0342, B:122:0x034f, B:123:0x0358, B:125:0x0360, B:127:0x0364, B:132:0x036c, B:134:0x0376, B:135:0x037b, B:137:0x0381, B:138:0x0386, B:140:0x03aa, B:141:0x03b1, B:143:0x03bb, B:144:0x03c0, B:148:0x03c9, B:150:0x03df, B:151:0x03e8, B:153:0x0406, B:158:0x041f, B:159:0x0424, B:161:0x043b, B:163:0x043f, B:165:0x0443, B:166:0x0446, B:156:0x0415, B:147:0x03c5, B:85:0x0252, B:57:0x0192, B:60:0x019a, B:61:0x01b2, B:63:0x01b8, B:64:0x01d0, B:66:0x01d6), top: B:177:0x003d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x043b A[Catch: Exception -> 0x0457, TryCatch #3 {Exception -> 0x0457, blocks: (B:8:0x003d, B:10:0x0053, B:11:0x0058, B:16:0x008b, B:20:0x0099, B:22:0x00ab, B:23:0x00b0, B:25:0x00ba, B:26:0x00bf, B:28:0x00c9, B:29:0x00ce, B:31:0x00d8, B:32:0x00dd, B:34:0x00e7, B:35:0x00ec, B:37:0x00f6, B:38:0x00fb, B:40:0x0105, B:41:0x010a, B:43:0x0114, B:44:0x0119, B:46:0x0126, B:48:0x0133, B:50:0x013f, B:52:0x0159, B:53:0x015e, B:55:0x0186, B:86:0x0257, B:88:0x0260, B:90:0x026f, B:91:0x0278, B:93:0x027e, B:94:0x02a3, B:95:0x02a6, B:97:0x02bd, B:99:0x02cc, B:100:0x02d5, B:102:0x02e2, B:104:0x0308, B:106:0x030f, B:107:0x0314, B:109:0x031a, B:117:0x0329, B:119:0x0342, B:122:0x034f, B:123:0x0358, B:125:0x0360, B:127:0x0364, B:132:0x036c, B:134:0x0376, B:135:0x037b, B:137:0x0381, B:138:0x0386, B:140:0x03aa, B:141:0x03b1, B:143:0x03bb, B:144:0x03c0, B:148:0x03c9, B:150:0x03df, B:151:0x03e8, B:153:0x0406, B:158:0x041f, B:159:0x0424, B:161:0x043b, B:163:0x043f, B:165:0x0443, B:166:0x0446, B:156:0x0415, B:147:0x03c5, B:85:0x0252, B:57:0x0192, B:60:0x019a, B:61:0x01b2, B:63:0x01b8, B:64:0x01d0, B:66:0x01d6), top: B:177:0x003d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0406 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0260 A[Catch: Exception -> 0x0457, TryCatch #3 {Exception -> 0x0457, blocks: (B:8:0x003d, B:10:0x0053, B:11:0x0058, B:16:0x008b, B:20:0x0099, B:22:0x00ab, B:23:0x00b0, B:25:0x00ba, B:26:0x00bf, B:28:0x00c9, B:29:0x00ce, B:31:0x00d8, B:32:0x00dd, B:34:0x00e7, B:35:0x00ec, B:37:0x00f6, B:38:0x00fb, B:40:0x0105, B:41:0x010a, B:43:0x0114, B:44:0x0119, B:46:0x0126, B:48:0x0133, B:50:0x013f, B:52:0x0159, B:53:0x015e, B:55:0x0186, B:86:0x0257, B:88:0x0260, B:90:0x026f, B:91:0x0278, B:93:0x027e, B:94:0x02a3, B:95:0x02a6, B:97:0x02bd, B:99:0x02cc, B:100:0x02d5, B:102:0x02e2, B:104:0x0308, B:106:0x030f, B:107:0x0314, B:109:0x031a, B:117:0x0329, B:119:0x0342, B:122:0x034f, B:123:0x0358, B:125:0x0360, B:127:0x0364, B:132:0x036c, B:134:0x0376, B:135:0x037b, B:137:0x0381, B:138:0x0386, B:140:0x03aa, B:141:0x03b1, B:143:0x03bb, B:144:0x03c0, B:148:0x03c9, B:150:0x03df, B:151:0x03e8, B:153:0x0406, B:158:0x041f, B:159:0x0424, B:161:0x043b, B:163:0x043f, B:165:0x0443, B:166:0x0446, B:156:0x0415, B:147:0x03c5, B:85:0x0252, B:57:0x0192, B:60:0x019a, B:61:0x01b2, B:63:0x01b8, B:64:0x01d0, B:66:0x01d6), top: B:177:0x003d, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02bd A[Catch: Exception -> 0x0457, TryCatch #3 {Exception -> 0x0457, blocks: (B:8:0x003d, B:10:0x0053, B:11:0x0058, B:16:0x008b, B:20:0x0099, B:22:0x00ab, B:23:0x00b0, B:25:0x00ba, B:26:0x00bf, B:28:0x00c9, B:29:0x00ce, B:31:0x00d8, B:32:0x00dd, B:34:0x00e7, B:35:0x00ec, B:37:0x00f6, B:38:0x00fb, B:40:0x0105, B:41:0x010a, B:43:0x0114, B:44:0x0119, B:46:0x0126, B:48:0x0133, B:50:0x013f, B:52:0x0159, B:53:0x015e, B:55:0x0186, B:86:0x0257, B:88:0x0260, B:90:0x026f, B:91:0x0278, B:93:0x027e, B:94:0x02a3, B:95:0x02a6, B:97:0x02bd, B:99:0x02cc, B:100:0x02d5, B:102:0x02e2, B:104:0x0308, B:106:0x030f, B:107:0x0314, B:109:0x031a, B:117:0x0329, B:119:0x0342, B:122:0x034f, B:123:0x0358, B:125:0x0360, B:127:0x0364, B:132:0x036c, B:134:0x0376, B:135:0x037b, B:137:0x0381, B:138:0x0386, B:140:0x03aa, B:141:0x03b1, B:143:0x03bb, B:144:0x03c0, B:148:0x03c9, B:150:0x03df, B:151:0x03e8, B:153:0x0406, B:158:0x041f, B:159:0x0424, B:161:0x043b, B:163:0x043f, B:165:0x0443, B:166:0x0446, B:156:0x0415, B:147:0x03c5, B:85:0x0252, B:57:0x0192, B:60:0x019a, B:61:0x01b2, B:63:0x01b8, B:64:0x01d0, B:66:0x01d6), top: B:177:0x003d, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(java.util.Map<java.lang.String, java.lang.String> r18, com.xunmeng.pinduoduo.ut.util.UTConsts.ACTION r19) {
        /*
            Method dump skipped, instructions count: 1140
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.ut.track.d.r(java.util.Map, com.xunmeng.pinduoduo.ut.util.UTConsts$ACTION):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u() {
        com.xunmeng.pinduoduo.clipboard.f.k(this.q, "com.xunmeng.pinduoduo.ut.track.UTTrackerImpl");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(UTConsts.ACTION action, Map map, boolean z) {
        boolean z2;
        if (action == UTConsts.ACTION.APP_START && Utils.d()) {
            Utils.e("on app start");
        }
        r(map, action);
        if (z) {
            B(map);
        }
        if (action != UTConsts.ACTION.ID_CHANGE) {
            if (action != UTConsts.ACTION.LOGIN && action != UTConsts.ACTION.LOGOUT) {
                z2 = false;
            } else {
                z2 = true;
            }
            a.c(z2, action);
        }
        z();
        com.xunmeng.pinduoduo.ut.util.e.a().b();
    }

    private String J() {
        return null;
    }
}
