package com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a;

import android.database.sqlite.SQLiteDatabaseCorruptException;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    public static void a(Exception exc) {
        if (exc instanceof SQLiteDatabaseCorruptException) {
            com.xunmeng.pinduoduo.chat.base.db.a.a(new Exception("DatasdkMethod#SQLiteDatabaseCorruptException"), 16);
        } else {
            com.xunmeng.pinduoduo.chat.base.db.a.a(exc, 16);
        }
    }

    public static void b(String str) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_db_corrupt_report_6030", true)) {
            com.xunmeng.pinduoduo.chat.base.db.a.a(new Exception(str), 16);
        }
    }
}
