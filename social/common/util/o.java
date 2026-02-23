package com.xunmeng.pinduoduo.social.common.util;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.permission.scene_manager.PermissionRequestBuilder;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import com.xunmeng.pinduoduo.permission.scene_manager.j;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o {
    public static void a(com.xunmeng.pinduoduo.permission.scene_manager.c cVar) {
        b(true, cVar);
    }

    public static boolean d() {
        boolean z;
        if (!com.aimi.android.common.build.a.l && com.xunmeng.pinduoduo.i.a.b()) {
            z = false;
        } else {
            z = true;
        }
        PLog.logI("Pdd.SocialContactPermissionUtils", "isExcludeContactMode: " + z, "0");
        return z;
    }

    public static void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.c cVar) {
        int i;
        PermissionRequestBuilder scene = PermissionRequestBuilder.build().scene("pinxiaoquan");
        if (z) {
            i = j.a.c;
        } else {
            i = j.a.f19061a;
        }
        com.xunmeng.pinduoduo.permission.scene_manager.j.c(scene.refuseMode(i).permissions("android.permission.READ_CONTACTS").callback(cVar));
    }

    public static boolean c() {
        int a2 = com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("pinxiaoquan").b("android.permission.READ_CONTACTS"));
        PLog.logI("Pdd.SocialContactPermissionUtils", "needRequestPermission result: " + a2, "0");
        if (a2 != f.a.d) {
            return true;
        }
        return false;
    }
}
