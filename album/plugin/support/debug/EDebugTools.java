package com.xunmeng.pinduoduo.album.plugin.support.debug;

import com.xunmeng.pinduoduo.effect.debug.api.AlbumPerformanceData;
import java.text.SimpleDateFormat;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EDebugTools {
    public static void updateDebugViewData(String str, String str2, String str3, String str4, long j) {
        AlbumPerformanceData albumPerformanceData = new AlbumPerformanceData();
        albumPerformanceData.processType = str;
        albumPerformanceData.playtype = str2;
        albumPerformanceData.status = str3;
        albumPerformanceData.algoType = str4;
        albumPerformanceData.costTime = String.valueOf(j);
        albumPerformanceData.currentTime = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(System.currentTimeMillis()));
        DebugToolManager.getInstance().updateData(albumPerformanceData);
    }
}
