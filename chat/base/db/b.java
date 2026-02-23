package com.xunmeng.pinduoduo.chat.base.db;

import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static void b(String str) {
        if (!l.S(str, ":memory:") && l.m(l.l(str)) != 0) {
            PLog.logE("DatabaseCorruptDeleteUtil", "deleting the database file: " + str, "0");
            try {
                if (Build.VERSION.SDK_INT >= 16) {
                    SQLiteDatabase.deleteDatabase(new File(str));
                }
            } catch (Exception e) {
                PLog.e("DatabaseCorruptDeleteUtil", "delete failed: ", e);
            }
        }
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072QI", "0");
            return;
        }
        File databasePath = NewBaseApplication.c().getDatabasePath(str);
        if (databasePath == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072QT", "0");
        } else {
            b(l.H(databasePath));
        }
    }
}
