package com.xunmeng.pinduoduo.infostat;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.o;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ut.util.UTConsts;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class AppInfoInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a {
    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(Context context) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Mi\u0005\u0007%s", "0", com.aimi.android.common.build.b.c);
        if (o.b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073MC", "0");
            return;
        }
        if (com.aimi.android.common.build.b.i()) {
            Logger.logI("Pdd.AppInfoInitTask", "checkReportC " + com.xunmeng.pinduoduo.basekit.commonutil.c.b(), "0");
            a();
        }
        if (com.aimi.android.common.build.b.k()) {
            ThreadPool.getInstance().newWorkerHandler(ThreadBiz.Tool).postDelayed("AppInfoInitTask#run", new Runnable() { // from class: com.xunmeng.pinduoduo.infostat.AppInfoInitTask.1
                @Override // java.lang.Runnable
                public void run() {
                    if (AbTest.instance().isFlowControl("ab_stat_pkginfo_receive_6460", true)) {
                        d.a();
                    }
                }
            }, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
        }
    }

    private void a() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (!AbTest.instance().isFlowControl("ab_init_21_stat_5740", true)) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073MR\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Build.BRAND, Build.MODEL, Integer.valueOf(Build.VERSION.SDK_INT), Build.VERSION.RELEASE);
        if (Build.VERSION.SDK_INT >= 26 && RomOsUtil.c()) {
            z = true;
        } else {
            z = false;
        }
        if (Build.VERSION.SDK_INT >= 23 && (RomOsUtil.d() || RomOsUtil.b() || RomOsUtil.a())) {
            z = true;
        }
        Iterator V = l.V(JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("report.check_permission_whitelist", com.pushsdk.a.d), String.class));
        while (true) {
            if (!V.hasNext()) {
                break;
            }
            String str = (String) V.next();
            if (str.contains(Build.BRAND) && str.contains(Build.MODEL) && str.contains(Build.VERSION.RELEASE)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073N7\u0005\u0007%s", "0", str);
                z = true;
                break;
            }
        }
        Iterator V2 = l.V(JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("report.check_permission_blacklist", com.pushsdk.a.d), String.class));
        while (true) {
            if (!V2.hasNext()) {
                break;
            }
            String str2 = (String) V2.next();
            if (str2.contains(Build.BRAND) && str2.contains(Build.MODEL) && str2.contains(Build.VERSION.RELEASE)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Nk\u0005\u0007%s", "0", str2);
                z = false;
                break;
            }
        }
        if (z) {
            Context context = NewBaseApplication.getContext();
            z3 = a.a(context, "android.permission.READ_CONTACTS");
            if (PermissionManager.hasReadStoragePermission(context, "xunmeng.permission.READ_EXTERNAL_ALL") && PermissionManager.hasWriteStoragePermission(context)) {
                z4 = true;
            } else {
                z4 = false;
            }
            z2 = a.a(context, "android.permission.ACCESS_FINE_LOCATION");
        } else {
            z2 = false;
            z3 = false;
            z4 = false;
        }
        String b = com.xunmeng.pinduoduo.ag.a.d("permission", true, "CS").b("is_ct_enabled");
        String b2 = com.xunmeng.pinduoduo.ag.a.d("permission", true, "CS").b("is_stg_enabled");
        String b3 = com.xunmeng.pinduoduo.ag.a.d("permission", true, "CS").b("is_loc_enabled");
        String updateContactPermission = PermissionManager.updateContactPermission(z, z3);
        String updateStgPermission = PermissionManager.updateStgPermission(z, z4);
        String updateLocPermission = PermissionManager.updateLocPermission(z, z2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073NE\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), updateContactPermission, updateStgPermission);
        if (!TextUtils.isEmpty(updateContactPermission) && !l.R(updateContactPermission, b)) {
            com.xunmeng.pinduoduo.ut.track.a.c(false, UTConsts.ACTION.PERM_CHANGE_CT);
        } else if (!TextUtils.isEmpty(updateStgPermission) && !l.R(updateStgPermission, b2)) {
            com.xunmeng.pinduoduo.ut.track.a.c(false, UTConsts.ACTION.PERM_CHANGE_STG);
        } else if (!TextUtils.isEmpty(updateLocPermission) && !l.R(updateLocPermission, b3)) {
            com.xunmeng.pinduoduo.ut.track.a.c(false, UTConsts.ACTION.PERM_CHANGE_LOC);
        }
    }
}
