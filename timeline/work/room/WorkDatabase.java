package com.xunmeng.pinduoduo.timeline.work.room;

import android.arch.persistence.room.RoomDatabase;
import android.arch.persistence.room.e;
import android.content.Context;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class WorkDatabase extends RoomDatabase {

    /* renamed from: a  reason: collision with root package name */
    public static final String f25073a;
    private static final String f;
    private static final String g;
    private static final android.arch.persistence.room.a.a h = new android.arch.persistence.room.a.a(1, 2) { // from class: com.xunmeng.pinduoduo.timeline.work.room.WorkDatabase.1
        @Override // android.arch.persistence.room.a.a
        public void c(android.arch.persistence.a.b bVar) {
            bVar.j("ALTER TABLE workspec ADD COLUMN comment TEXT");
        }
    };

    public static void d(Exception exc, String str, String str2) {
        PLog.printErrStackTrace(str, exc, str2, new Object[0]);
        if (AbTest.instance().isFlowControl("ab_social_comment_handle_db_corrupt_5780", true)) {
            e();
        }
    }

    public abstract a b();

    static {
        String str = "timeline_database_name_" + com.aimi.android.common.auth.b.N() + ".db";
        f25073a = str;
        f = str + "-shm";
        g = str + "-wal";
    }

    public static WorkDatabase c() {
        Context context = NewBaseApplication.getContext();
        return (WorkDatabase) e.a(context, WorkDatabase.class, "timeline_database_name_" + com.aimi.android.common.auth.b.N()).b(h).c().g();
    }

    public static void e() {
        try {
            File databasePath = NewBaseApplication.c().getDatabasePath(f25073a);
            File databasePath2 = NewBaseApplication.c().getDatabasePath(f);
            File databasePath3 = NewBaseApplication.c().getDatabasePath(g);
            if (databasePath != null && databasePath.exists()) {
                databasePath.isFile();
            }
            if (databasePath2 != null && databasePath2.exists()) {
                databasePath2.isFile();
            }
            if (databasePath3 != null && databasePath3.exists()) {
                databasePath3.isFile();
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }
}
