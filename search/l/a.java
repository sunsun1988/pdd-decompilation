package com.xunmeng.pinduoduo.search.l;

import android.support.v4.app.FragmentActivity;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_search_common.g.i;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.search.entity.SearchDynamicViewEntity;
import com.xunmeng.pinduoduo.search.fragment.SearchRequestController;
import com.xunmeng.pinduoduo.search.s.u;
import com.xunmeng.pinduoduo.threadpool.MainIdleTask;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends MainIdleTask {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20344a;
    public static volatile boolean b;

    private void d() {
        if (d.c(new Object[0], this, f20344a, false, 11578).f1422a) {
            return;
        }
        u.R();
        u.l();
        u.k();
        u.z();
        u.u();
        com.xunmeng.pinduoduo.app_search_common.g.a.c();
        u.i();
        i.k();
        SearchRequestController.i = com.xunmeng.pinduoduo.basekit.commonutil.b.a(m.j().y("ab_search_user_close_remote_address_filter_duration_org_1", "86400"));
        u.n();
        u.C();
        u.Q();
    }

    private void e() {
        if (d.c(new Object[0], this, f20344a, false, 22814).f1422a || b || !u.V()) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Search, "Search.SIFIT#preDeserializeSomeEntity", b.f20345a);
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        e c = d.c(new Object[0], this, f20344a, false, 11575);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ls", "0");
        d();
        e();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c() {
        JSONFormatUtils.fromJson("{\"goods_model\":{}}", com.xunmeng.pinduoduo.search.entity.b.b.class);
        JSONFormatUtils.fromJson("{}", SearchDynamicViewEntity.class);
        b = true;
    }

    public a(FragmentActivity fragmentActivity, ThreadBiz threadBiz, String str) {
        super(threadBiz, str);
    }
}
