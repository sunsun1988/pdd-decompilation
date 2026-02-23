package com.xunmeng.pinduoduo.ui_home_activity.widget.tab;

import com.xunmeng.pinduoduo.home.base.d.d;
import com.xunmeng.pinduoduo.home.base.util.HomeDataUtil;

/* loaded from: classes6.dex */
public final /* synthetic */ class HomeDataManager$$Lambda$0 implements Runnable {
    static final Runnable $instance = new HomeDataManager$$Lambda$0();

    private HomeDataManager$$Lambda$0() {
    }

    @Override // java.lang.Runnable
    public void run() {
        d.d(HomeDataUtil.cache_key_main_tabs_and_skin);
    }
}
