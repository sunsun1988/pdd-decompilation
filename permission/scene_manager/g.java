package com.xunmeng.pinduoduo.permission.scene_manager;

import android.app.PddActivityThread;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    public static synchronized void a(b bVar) {
        synchronized (g.class) {
            String c = bVar.c();
            List<String> d = bVar.d();
            if (!d.contains("android.permission.READ_CONTACTS")) {
                return;
            }
            String h = com.xunmeng.pinduoduo.aop_defensor.h.h("PermissionCheckBuilder@%s, scene:%s, permissions:%s", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(bVar)), c, d);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074kQ\u0005\u0007%s", "0", h);
            if (TextUtils.isEmpty(c)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074l8\u0005\u0007%s", "0", h);
                return;
            }
            com.xunmeng.pinduoduo.mmkv.a c2 = com.xunmeng.pinduoduo.ag.a.c("pdd.contacts", true, PddActivityThread.currentApplication().getFilesDir().getAbsolutePath() + "/HybridMMKV", "HX");
            List list = (List) com.xunmeng.pinduoduo.arch.config.internal.util.a.b(c2.b("tele_count"), new TypeToken<ArrayList<PermissionRecordInfo>>() { // from class: com.xunmeng.pinduoduo.permission.scene_manager.ScenePermissionRecorder$1
            }.getType());
            if (list == null) {
                list = new ArrayList();
            }
            list.add(new PermissionRecordInfo(c, System.currentTimeMillis() / 1000));
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 1000) {
                list = list.subList(com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1000, com.xunmeng.pinduoduo.aop_defensor.l.u(list));
            }
            c2.putString("tele_count", com.xunmeng.pinduoduo.arch.config.internal.util.a.a(list));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074ln\u0005\u0007%s", "0", h);
        }
    }
}
