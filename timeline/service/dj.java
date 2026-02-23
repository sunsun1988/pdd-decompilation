package com.xunmeng.pinduoduo.timeline.service;

import android.database.sqlite.SQLiteDatabaseCorruptException;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.timeline.extension.constant.timelinealbum.PhotoSceneId;
import com.xunmeng.pinduoduo.timeline.photo_service.room.database.TimelinePhotoDatabase;
import com.xunmeng.pinduoduo.timeline.photo_service.room.entity.TimelinePhoto;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class dj {
    public static void a(String str, PhotoSceneId photoSceneId) {
        try {
            if (com.xunmeng.pinduoduo.timeline.videoalbum.b.a.b()) {
                str = com.xunmeng.pinduoduo.sensitive_api.c.x(str);
            }
            if (!b(str)) {
                TimelinePhoto timelinePhoto = new TimelinePhoto();
                timelinePhoto.setPath(str);
                timelinePhoto.setScene(photoSceneId.getName());
                timelinePhoto.setTs(System.currentTimeMillis());
                TimelinePhotoDatabase.getInstance().timelinePhotoDao().markPhotoPublishedWithLocalPath(timelinePhoto);
            }
        } catch (SQLiteDatabaseCorruptException e) {
            TimelinePhotoDatabase.getInstance().handleDatabaseCorruptException(e, "TimelinePhotoDelegate", "markPhotoPublishedWithLocalPath");
        } catch (Exception e2) {
            PLog.e("TimelinePhotoDelegate", "markPhotoPublishedWithLocalPath", e2);
            if (NewAppConfig.debuggable()) {
                throw e2;
            }
        }
    }

    public static boolean b(String str) {
        try {
            if (com.xunmeng.pinduoduo.timeline.videoalbum.b.a.b()) {
                str = com.xunmeng.pinduoduo.sensitive_api.c.x(str);
            }
            return TimelinePhotoDatabase.getInstance().timelinePhotoDao().checkPhotoPublishedWithLocalPath(str);
        } catch (SQLiteDatabaseCorruptException e) {
            TimelinePhotoDatabase.getInstance().handleDatabaseCorruptException(e, "TimelinePhotoDelegate", "checkPhotoPublishedWithLocalPath");
            return false;
        } catch (Exception e2) {
            PLog.e("TimelinePhotoDelegate", "checkPhotoPublishedWithLocalPath", e2);
            if (NewAppConfig.debuggable()) {
                throw e2;
            }
            return false;
        }
    }

    public static List<String> c() {
        try {
            return TimelinePhotoDatabase.getInstance().timelinePhotoDao().getImagePathList();
        } catch (SQLiteDatabaseCorruptException e) {
            TimelinePhotoDatabase.getInstance().handleDatabaseCorruptException(e, "TimelinePhotoDelegate", "getImagePathList");
            return null;
        } catch (Exception e2) {
            PLog.e("TimelinePhotoDelegate", "getImagePathList", e2);
            if (NewAppConfig.debuggable()) {
                throw e2;
            }
            return null;
        }
    }
}
