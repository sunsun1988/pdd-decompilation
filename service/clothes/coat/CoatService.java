package com.xunmeng.pinduoduo.service.clothes.coat;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.pushsdk.a;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CoatService extends JobService {
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        Logger.logI(a.d, "\u0005\u00074P2", "0");
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        Logger.logI(a.d, "\u0005\u00074P3", "0");
        return false;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        Logger.logI(a.d, "\u0005\u00074P8", "0");
        return false;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Logger.logI(a.d, "\u0005\u00074OB", "0");
    }
}
