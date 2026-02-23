package com.xunmeng.pinduoduo.timeline.e;

import android.os.SystemClock;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.entity.MomentListData;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class h {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        JSONFormatUtils.fromJson("{}", MomentListData.class);
        PLog.logI("GsonObjectBoostTask", "run: MomentListData cost time = " + (SystemClock.elapsedRealtime() - elapsedRealtime), "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        JSONFormatUtils.fromJson("{}", Moment.class);
        PLog.logI("GsonObjectBoostTask", "run: Moment cost time = " + (SystemClock.elapsedRealtime() - elapsedRealtime), "0");
    }

    public void a() {
        if (com.xunmeng.pinduoduo.social.common.n.a.d().n()) {
            ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "GsonObjectBoostTask#run", i.f23104a);
            ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "GsonObjectBoostTask#run", j.f23105a);
        }
    }
}
