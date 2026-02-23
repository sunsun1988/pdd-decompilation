package com.xunmeng.pinduoduo.chat.messagebox.service.convDb;

import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private void b(String str) {
        if (!com.xunmeng.pinduoduo.aop_defensor.l.S(str, ":memory:") && com.xunmeng.pinduoduo.aop_defensor.l.m(com.xunmeng.pinduoduo.aop_defensor.l.l(str)) != 0) {
            PLog.logE("DatabaseCorruptUtil", "deleting the database file: " + str, "0");
            try {
                if (Build.VERSION.SDK_INT >= 16) {
                    SQLiteDatabase.deleteDatabase(new File(str));
                } else {
                    try {
                        if (!StorageApi.h(new File(str), "com.xunmeng.pinduoduo.chat.messagebox.service.convDb.DatabaseCorruptUtil")) {
                            PLog.logE("DatabaseCorruptUtil", "Could not delete the database file " + str, "0");
                        }
                    } catch (Exception e) {
                        PLog.e("DatabaseCorruptUtil", "error while deleting corrupted database file", e);
                    }
                }
            } catch (Exception e2) {
                PLog.e("DatabaseCorruptUtil", "delete failed: ", e2);
            }
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072ZR", "0");
            return;
        }
        File databasePath = NewBaseApplication.c().getDatabasePath(str);
        if (databasePath == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072ZS", "0");
        } else {
            b(com.xunmeng.pinduoduo.aop_defensor.l.H(databasePath));
        }
    }
}
