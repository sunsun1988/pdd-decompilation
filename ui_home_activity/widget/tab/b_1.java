package com.xunmeng.pinduoduo.ui_home_activity.widget.tab;

import com.aimi.android.common.auth.b;
import com.android.efix.a;
import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.Gson;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_default_home.c.c;
import com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest;
import com.xunmeng.pinduoduo.app_default_home.request.h;
import com.xunmeng.pinduoduo.app_default_home.request.j;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.home.base.entity.HomeTabList;
import com.xunmeng.pinduoduo.home.base.util.HomeDataUtil;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.activity.HomeActivity;
import com.xunmeng.pinduoduo.util.x;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b_1 implements IHomePageRequest.b {
    public static a efixTag;
    private Gson b = new Gson();
    private WeakReference<HomeActivity> c;
    private a_1 d;

    private void a(final HomeTabList homeTabList) {
        if (d.c(new Object[]{homeTabList}, this, efixTag, false, 17940).f1422a) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Home, "HomeTabManager#saveResponse", new Runnable(this, homeTabList) { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.b_1$$Lambda$0
            private final b_1 arg$1;
            private final HomeTabList arg$2;

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$saveResponse$0$b_1(this.arg$2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
                this.arg$2 = homeTabList;
            }
        });
        HomeDataManager.updateHomeTabList(homeTabList);
    }

    private void a(HomeTabList homeTabList, HomeActivity homeActivity) {
        if (!d.c(new Object[]{homeTabList, homeActivity}, this, efixTag, false, 17941).f1422a && HomeDataUtil.checkValid(homeTabList) && homeActivity != null) {
            a(homeTabList);
            e();
            a_1 a_1Var = this.d;
            if (a_1Var != null) {
                a_1Var.a();
            }
        }
    }

    private void e() {
        HomeActivity homeActivity;
        if (!d.c(new Object[0], this, efixTag, false, 17942).f1422a && (homeActivity = this.c.get()) != null) {
            homeActivity.o();
        }
    }

    public void a() {
        a_1 a_1Var;
        if (!d.c(new Object[0], this, efixTag, false, 17937).f1422a && (a_1Var = this.d) != null) {
            a_1Var.a(this.c, this);
        }
    }

    public void a(Object obj, int i) {
        if (d.c(new Object[]{obj, new Integer(i)}, this, efixTag, false, 17945).f1422a) {
            return;
        }
        h.a().loadHomePageData(null, obj, true, i);
    }

    public void b() {
        if (d.c(new Object[0], this, efixTag, false, 17939).f1422a) {
            return;
        }
        HomeTabList copy = HomeDataManager.getHomeTabList().copy();
        copy.refresh();
        if (!HomeDataUtil.checkValid(copy)) {
            return;
        }
        a(copy);
        e();
    }

    public void c() {
        if (d.c(new Object[0], this, efixTag, false, 17943).f1422a) {
            return;
        }
        HomeTabList copy = getLocalTabs().copy();
        if (c.j()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075u6", "0");
            if (b.S()) {
                copy.bottom_tabs = HomeDataUtil.getElderDefaultBottomTabs();
            } else {
                copy.bottom_tabs = HomeDataUtil.getDefaultTabs();
            }
            copy.setSelectedBottomSkin(HomeDataUtil.getDefaultBottomSelectedSkin());
            copy.buffer_bottom_tabs = null;
        }
        if (!c.h()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075u7", "0");
            copy.top_skin = null;
        }
        if (c.i()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075uH", "0");
            copy.setAllTopOpts(HomeDataUtil.getDefaultAllTopTabs());
        }
        if (!HomeDataUtil.checkValid(copy)) {
            return;
        }
        a(copy);
        e();
    }

    public void d() {
        if (d.c(new Object[0], this, efixTag, false, 17946).f1422a) {
            return;
        }
        h.a().removeRequestCallBack(this);
        h.a().reset();
        HomeDataManager.resetHomeTabList();
    }

    public HomeTabList getLocalTabs() {
        e c = d.c(new Object[0], this, efixTag, false, 17938);
        if (c.f1422a) {
            return (HomeTabList) c.b;
        }
        return HomeDataManager.getHomeTabList();
    }

    public void onFailure(String str, Exception exc, String str2) {
        if (d.c(new Object[]{str, exc, str2}, this, efixTag, false, 17947).f1422a) {
            return;
        }
        j.a(this, str, exc, str2);
    }

    public void onResponseError(String str, int i, HttpError httpError, String str2) {
        if (d.c(new Object[]{str, new Integer(i), httpError, str2}, this, efixTag, false, 17948).f1422a) {
            return;
        }
        j.b(this, str, i, httpError, str2);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.request.IHomePageRequest.b
    public void onResponseSuccess(HomeTabList homeTabList) {
        if (d.c(new Object[]{homeTabList}, this, efixTag, false, 17944).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075uI", "0");
        HomeActivity homeActivity = this.c.get();
        if (!x.a(homeActivity)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075uT", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075uU", "0");
        homeTabList.fromRemote = true;
        a(homeTabList, homeActivity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$saveResponse$0$b_1(HomeTabList homeTabList) {
        try {
            com.xunmeng.pinduoduo.home.base.d.d.b(HomeDataUtil.cache_key_main_tabs_and_skin, this.b.toJson(homeTabList.copy()));
        } catch (Exception e) {
            PLog.e("PddHome.HomeTabManager", e);
        }
    }

    public b_1(HomeActivity homeActivity) {
        this.c = new WeakReference<>(homeActivity);
        h.a().addHomeTabCallBack(this);
        if (com.xunmeng.pinduoduo.util_home_activity.c.d()) {
            this.d = new a_1();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075te", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075tM", "0");
    }
}
