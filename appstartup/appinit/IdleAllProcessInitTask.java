package com.xunmeng.pinduoduo.appstartup.appinit;

import android.app.PddActivityThread;
import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.build.b;
import com.aimi.android.common.util.d;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.e.e;
import com.xunmeng.pinduoduo.e.i;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class IdleAllProcessInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a {
    private void a() {
        Object obj;
        Object obj2;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        l.I(hashMap, "custom_process_name", b.c);
        l.I(hashMap, "custom_startcomp_type", String.valueOf(b.f));
        l.I(hashMap, "custom_startcomp_name", b.s());
        String str = "true";
        if (com.aimi.android.common.build.a.q) {
            obj = "true";
        } else {
            obj = "false";
        }
        l.I(hashMap, "custom_is_lite", obj);
        if (d.c(NewBaseApplication.getContext())) {
            obj2 = "true";
        } else {
            obj2 = "false";
        }
        l.I(hashMap, "custom_first_open", obj2);
        l.I(hashMap, "patch_version", String.valueOf(com.aimi.android.common.build.a.P));
        if (!ScreenUtil.isScreenOn()) {
            str = "false";
        }
        l.I(hashMap, "custom_screen_on", str);
        ITracker.PMMReport().customReport(new c.a().q(70145L).l(hashMap).n(hashMap2).o(hashMap3).p(hashMap4).v());
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(Context context) {
        PLog.logI("Pdd.IdleAllProcessInitTask", "run", "0");
        a();
        d.a(b.c);
        ThreadPool.getInstance().computeTask(ThreadBiz.Startup, "IdleAllProcessInitTask#updateOnIdle", new Runnable() { // from class: com.xunmeng.pinduoduo.appstartup.appinit.IdleAllProcessInitTask.1
            @Override // java.lang.Runnable
            public void run() {
                e.b();
                i.c();
            }
        });
        AppBaseInitTask.b();
        String currentProcessName = PddActivityThread.currentProcessName();
        if (AbTest.instance().isFlowControl("ab_startup_resident_notification_init_5670", false)) {
            com.xunmeng.pinduoduo.push.refactor.b.b().a();
        } else if (TextUtils.equals(currentProcessName, l.F(context))) {
            com.xunmeng.pinduoduo.push.refactor.b.b().a();
        }
        if (b.k() || b.i()) {
            com.xunmeng.pinduoduo.patch.a.a(context);
        }
    }
}
