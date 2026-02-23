package com.xunmeng.pinduoduo.w;

import android.app.PddActivityThread;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {
    private static e f;
    private com.xunmeng.pinduoduo.mmkv.a g = com.xunmeng.pinduoduo.ag.a.f("android_db_mark", "STG");

    public static e a() {
        if (f == null) {
            synchronized (e.class) {
                if (f == null) {
                    f = new e();
                }
            }
        }
        return f;
    }

    private void h(String str, String str2) {
        if (this.g != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Logger.logI("MarkedManager", "markDb " + str + " mark " + str2, "0");
            this.g.putString(str, str2);
        }
    }

    private String i(String str) {
        if (this.g != null && !TextUtils.isEmpty(str)) {
            return this.g.b(str);
        }
        return com.pushsdk.a.d;
    }

    public void b(String str) {
        if (this.g != null && !TextUtils.isEmpty(str)) {
            Logger.logI("MarkedManager", "clearMark " + str, "0");
            this.g.remove(str);
        }
    }

    public void c(String str) {
        h(str, "REMOVE");
    }

    public void e(String str) {
        try {
            File databasePath = PddActivityThread.getApplication().getDatabasePath(str);
            if (databasePath != null && databasePath.exists() && databasePath.isFile()) {
                Logger.logI("MarkedManager", "delete " + str, "0");
                StorageApi.a.a(databasePath, "com.xunmeng.pinduoduo.db_server.DbMarkManager");
            }
        } catch (Throwable th) {
            Logger.w("MarkedManager", th);
        }
    }

    private e() {
    }

    public boolean d(String str) {
        return l.R("REMOVE", i(str));
    }
}
