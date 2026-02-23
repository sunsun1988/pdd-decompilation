package com.xunmeng.pinduoduo.timeline.moment_list.base;

import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* loaded from: classes6.dex */
public abstract /* synthetic */ class i {
    public static void c(h hVar, LoadingFooterHolder loadingFooterHolder) {
        loadingFooterHolder.setNoMoreViewText(ImString.get(R.string.app_timeline_rank_footer_tip));
        loadingFooterHolder.getNoMoreView().setPadding(0, 0, 0, ScreenUtil.dip2px(8.0f));
    }

    public static void b(h hVar, JSONObject jSONObject) {
    }

    public static int a(h hVar) {
        return 1;
    }

    public static void d(h hVar) {
    }
}
