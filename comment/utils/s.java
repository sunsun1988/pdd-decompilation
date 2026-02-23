package com.xunmeng.pinduoduo.comment.utils;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class s {
    public static String a(Context context) {
        if (context == null) {
            return com.pushsdk.a.d;
        }
        String str = System.currentTimeMillis() + ".mp4";
        File file = new File(StorageApi.p(SceneType.COMMENT), "video_edit_temp");
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            Logger.logI("VideoEditStorageManager", "VideoEditStorageManager.create video_edit_temp. " + com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.comment.utils.m_4#a"), "0");
        }
        return file + File.separator + str;
    }
}
