package com.xunmeng.pinduoduo.web.h;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.ab;
import com.xunmeng.pinduoduo.web.modules.api_pre_request.e;
import com.xunmeng.pinduoduo.web.parallelrequesthtml.d;
import com.xunmeng.pinduoduo.web.prerender.l;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static void a() {
        if (!h.g(m.j().y("mc_init_task_async_pre_init_6320", "false"))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075RI", "0");
        } else {
            ThreadPool.getInstance().computeTask(ThreadBiz.Uno, "PreInitUtil#initTaskAsyncPreInit", b.f25973a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b() {
        try {
            com.xunmeng.pinduoduo.web_url_handler.a.a().b();
            e.c();
            l.g();
            ab.a();
            d.a();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075RT", "0");
        } catch (Exception e) {
            Logger.e("Uno.PreInitUtil", "initTaskAsyncPreInit: error is ", e);
        }
    }
}
