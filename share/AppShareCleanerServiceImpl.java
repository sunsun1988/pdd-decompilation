package com.xunmeng.pinduoduo.share;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.share.ShareCleaner;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class AppShareCleanerServiceImpl implements ShareCleaner.AppShareCleaner {
    public void deleteFile(File file, long j) {
        File[] listFiles;
        if (file != null && com.xunmeng.pinduoduo.aop_defensor.l.G(file) && file.isDirectory() && (listFiles = file.listFiles()) != null && listFiles.length != 0) {
            for (File file2 : listFiles) {
                if (file2 != null) {
                    if (file2.isDirectory()) {
                        deleteFile(file2, j);
                    } else if (file2.isFile() && TimeStamp.getRealLocalTimeV2() - file2.lastModified() > j) {
                        try {
                            StorageApi.h(file2, "com.xunmeng.pinduoduo.share.AppShareCleanerServiceImpl");
                        } catch (Exception e) {
                            Logger.e("AppShare.CleanerService", e);
                        }
                    }
                }
            }
        }
    }

    private long getReservedTime() {
        try {
            return Long.parseLong(com.xunmeng.pinduoduo.apollo.a.l().y("share.app_share_cache_reserved_time", String.valueOf(43200000L)));
        } catch (Exception unused) {
            return 43200000L;
        }
    }

    private boolean isCleanEnabled() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_qt_app_share_clean_enabled_6200", false);
    }

    @Override // com.xunmeng.pinduoduo.share.ShareCleaner.AppShareCleaner
    public void clean() {
        if (!isCleanEnabled()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Ri", "0");
        } else if (DateUtil.isToday(ShareCleaner.b())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Rj", "0");
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ro", "0");
            ShareCleaner.c(TimeStamp.getRealLocalTimeV2());
            final long reservedTime = getReservedTime();
            ThreadPool.getInstance().ioTask(ThreadBiz.ACT, "AppShareCleanerServiceImpl#clean", new Runnable(this, reservedTime) { // from class: com.xunmeng.pinduoduo.share.f

                /* renamed from: a  reason: collision with root package name */
                private final AppShareCleanerServiceImpl f20751a;
                private final long b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20751a.lambda$clean$0$AppShareCleanerServiceImpl(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20751a = this;
                    this.b = reservedTime;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$clean$0$AppShareCleanerServiceImpl(long j) {
        deleteFile(com.xunmeng.pinduoduo.share.utils.v.a(), j);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074RT", "0");
    }
}
