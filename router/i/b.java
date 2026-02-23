package com.xunmeng.pinduoduo.router.i;

import android.app.Application;
import android.app.PddActivityThread;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final String f20024a;
    private final long b;

    private void c() {
        HashMap hashMap = new HashMap(16);
        l.K(hashMap, "sdk_int", String.valueOf(Build.VERSION.SDK_INT));
        l.K(hashMap, "manufacturer", Build.MANUFACTURER.toLowerCase());
        HashMap hashMap2 = new HashMap(16);
        l.K(hashMap2, "app_version", com.aimi.android.common.build.a.h);
        l.K(hashMap2, "activity_name", this.f20024a);
        l.K(hashMap2, "internal_no", String.valueOf(com.xunmeng.pinduoduo.arch.foundation.c.c().e().d()));
        l.K(hashMap2, "version_change", com.xunmeng.pinduoduo.f.a.c.b(com.aimi.android.common.build.a.n));
        l.K(hashMap2, "market_model", com.xunmeng.pinduoduo.basekit.commonutil.c.b());
        l.K(hashMap2, "channel", com.xunmeng.pinduoduo.basekit.a.b.b().c());
        l.K(hashMap2, "last_report_time", DateUtil.getOrderTime(this.b));
        l.K(hashMap2, "local_time", DateUtil.getOrderTime(System.currentTimeMillis()));
        l.K(hashMap2, "build_tags", Build.TAGS);
        l.K(hashMap2, "first_api_level", String.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.c.f()));
        String s = com.aimi.android.common.build.b.s();
        if (!TextUtils.isEmpty(s)) {
            l.K(hashMap2, "start_component", s);
        }
        Application currentApplication = PddActivityThread.currentApplication();
        l.K(hashMap2, "install_token", DeviceUtil.getUUID(currentApplication));
        l.K(hashMap2, "rom_version", RomOsUtil.k());
        l.K(hashMap2, "boot_time", String.valueOf(SystemClock.elapsedRealtime()));
        if (Build.VERSION.SDK_INT >= 24) {
            try {
                hashMap2.put("boot_count", String.valueOf(Settings.Global.getInt(currentApplication.getContentResolver(), "boot_count")));
            } catch (Exception e) {
                l.K(hashMap2, "boot_count", l.s(e));
            }
        }
        l.K(hashMap2, "build_type", Build.TYPE);
        ApplicationInfo applicationInfo = currentApplication.getApplicationInfo();
        l.K(hashMap2, "info_sourceDir", applicationInfo.sourceDir);
        l.K(hashMap2, "info_nativeLibraryDir", applicationInfo.nativeLibraryDir);
        if (applicationInfo.sourceDir.startsWith(applicationInfo.dataDir)) {
            l.K(hashMap2, "app_hook_or_changed", "true");
        }
        if (Build.VERSION.SDK_INT >= 28) {
            l.K(hashMap2, "info_factory", applicationInfo.appComponentFactory);
        }
        PackageManager packageManager = currentApplication.getPackageManager();
        try {
            PackageInfo a2 = com.xunmeng.pinduoduo.aop_defensor.d.a(packageManager, currentApplication.getPackageName(), 0);
            hashMap2.put("first_install_time", DateUtil.getOrderTime(a2.firstInstallTime));
            hashMap2.put("last_update_time", DateUtil.getOrderTime(a2.lastUpdateTime));
            String installerPackageName = packageManager.getInstallerPackageName(currentApplication.getPackageName());
            if (!TextUtils.isEmpty(installerPackageName)) {
                hashMap2.put("installer_name", installerPackageName);
            } else {
                hashMap2.put("installer_name", "unknown");
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Ie\u0005\u0007%s\u0005\u0007%s", "0", DateUtil.getOrderTime(a2.firstInstallTime), DateUtil.getOrderTime(a2.lastUpdateTime));
        } catch (Exception e2) {
            l.K(hashMap2, "package_info", l.s(e2));
        }
        HashMap hashMap3 = new HashMap();
        l.I(hashMap3, "l_sdk", Long.valueOf(Build.VERSION.SDK_INT));
        l.I(hashMap3, "l_code", Long.valueOf(com.aimi.android.common.build.a.g));
        ITracker.PMMReport().customReport(new c.a().q(20016L).l(hashMap).n(hashMap2).o(hashMap3).v());
    }

    public b(String str, long j) {
        this.f20024a = str;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        c();
    }
}
