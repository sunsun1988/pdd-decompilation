package com.xunmeng.pinduoduo.timeline.photo_service.room.database;

import android.arch.persistence.a.b;
import android.arch.persistence.room.RoomDatabase;
import android.arch.persistence.room.a.a;
import android.arch.persistence.room.e;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.timeline.photo_service.room.dao.SocialPhotoDao;
import com.xunmeng.pinduoduo.timeline.photo_service.room.dao.TimelinePhotoDao;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class TimelinePhotoDatabase extends RoomDatabase {
    static final a MIGRATION_1_2 = new a(1, 2) { // from class: com.xunmeng.pinduoduo.timeline.photo_service.room.database.TimelinePhotoDatabase.1
        @Override // android.arch.persistence.room.a.a
        public void c(b bVar) {
            bVar.j("CREATE TABLE IF NOT EXISTS `SOCIAL_PHOTO` (`pid` INTEGER, `path` TEXT, `mood_expose_count` INTEGER NOT NULL, `album_expose_count` INTEGER NOT NULL, PRIMARY KEY(`pid`))");
            bVar.j("CREATE UNIQUE INDEX IF NOT EXISTS `index_SOCIAL_PHOTO_path` ON `SOCIAL_PHOTO` (`path`)");
        }
    };
    private static volatile TimelinePhotoDatabase instance;

    public abstract SocialPhotoDao socialPhotoDao();

    public abstract TimelinePhotoDao timelinePhotoDao();

    public static TimelinePhotoDatabase getInstance() {
        TimelinePhotoDatabase timelinePhotoDatabase = instance;
        if (timelinePhotoDatabase == null) {
            synchronized (TimelinePhotoDatabase.class) {
                timelinePhotoDatabase = instance;
                if (timelinePhotoDatabase == null) {
                    timelinePhotoDatabase = (TimelinePhotoDatabase) e.a(NewBaseApplication.getContext(), TimelinePhotoDatabase.class, "timeline_photo.db").e().b(MIGRATION_1_2).g();
                    instance = timelinePhotoDatabase;
                }
            }
        }
        return timelinePhotoDatabase;
    }

    public void handleDatabaseCorruptException(Exception exc, String str, String str2) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075l7", "0");
        PLog.printErrStackTrace(str, exc, str2, new Object[0]);
        deleteDatabaseWhenCorrupt();
    }

    public void deleteDatabaseWhenCorrupt() {
        try {
            File databasePath = NewBaseApplication.c().getDatabasePath("timeline_photo.db");
            File databasePath2 = NewBaseApplication.c().getDatabasePath("timeline_photo.db-shm");
            File databasePath3 = NewBaseApplication.c().getDatabasePath("timeline_photo.db-wal");
            if (databasePath != null && databasePath.exists() && databasePath.isFile()) {
                StorageApi.h(databasePath, "com.xunmeng.pinduoduo.timeline.photo_service.room.database.TimelinePhotoDatabase");
            }
            if (databasePath2 != null && databasePath2.exists() && databasePath2.isFile()) {
                StorageApi.h(databasePath2, "com.xunmeng.pinduoduo.timeline.photo_service.room.database.TimelinePhotoDatabase");
            }
            if (databasePath3 != null && databasePath3.exists() && databasePath3.isFile()) {
                StorageApi.h(databasePath3, "com.xunmeng.pinduoduo.timeline.photo_service.room.database.TimelinePhotoDatabase");
            }
        } catch (Exception e) {
            PLog.e("TimelinePhotoDatabase", "deleteDatabaseWhenCorrupt", e);
            if (!NewAppConfig.debuggable()) {
                return;
            }
            throw e;
        }
    }

    public b getSupportSQLiteDatabase() {
        return this.mDatabase;
    }
}
