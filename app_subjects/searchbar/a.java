package com.xunmeng.pinduoduo.app_subjects.searchbar;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_search_common.hot.HotQueryResponse;
import com.xunmeng.pinduoduo.app_search_common.hot.a;
import com.xunmeng.pinduoduo.app_subjects.d.c;
import com.xunmeng.pinduoduo.app_subjects.entity.TabListApi;
import com.xunmeng.pinduoduo.app_subjects.entity.TabTopInfo;
import com.xunmeng.pinduoduo.app_subjects.general.g;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.router.e;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static int f7942a = h.a("#ededed");

    public static Drawable c(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(ScreenUtil.dip2px(6.0f));
        return gradientDrawable;
    }

    public static void d(TabListApi tabListApi, com.xunmeng.pinduoduo.app_search_common.hot.a aVar, PDDFragment pDDFragment, final SceneGroupSearchEntranceLayout sceneGroupSearchEntranceLayout) {
        if (tabListApi != null && tabListApi.top_info != null) {
            final TabTopInfo tabTopInfo = tabListApi.top_info;
            if (!tabTopInfo.showSearchBar()) {
                return;
            }
            String searchSource = tabTopInfo.getSearchSource();
            if (TextUtils.isEmpty(searchSource)) {
                return;
            }
            HashMap hashMap = new HashMap(2);
            l.I(hashMap, Consts.PAGE_SOURCE, searchSource);
            if (aVar == null) {
                aVar = new com.xunmeng.pinduoduo.app_search_common.hot.a(pDDFragment);
            }
            aVar.a(new a.InterfaceC0424a() { // from class: com.xunmeng.pinduoduo.app_subjects.searchbar.a.1
                @Override // com.xunmeng.pinduoduo.app_search_common.hot.a.InterfaceC0424a
                public void onLoadingComplete(HotQueryResponse hotQueryResponse) {
                    if (hotQueryResponse.getShade() != null) {
                        String query = hotQueryResponse.getShade().getQuery();
                        if (!TextUtils.isEmpty(query)) {
                            TabTopInfo.this.setSearchTip(query);
                            l.O(sceneGroupSearchEntranceLayout.getSearchHintView(), query);
                            a.e(sceneGroupSearchEntranceLayout.getSearchHintView(), query);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.app_search_common.hot.a.InterfaceC0424a
                public void onLoadingFailed() {
                    com.xunmeng.pinduoduo.app_search_common.hot.b.a(this);
                }
            }, hashMap);
        }
    }

    public static void f(TabListApi tabListApi, BaseFragment baseFragment) {
        if (tabListApi != null && tabListApi.top_info != null) {
            TabTopInfo tabTopInfo = tabListApi.top_info;
            String searchJumpUrl = tabTopInfo.getSearchJumpUrl();
            if (!TextUtils.isEmpty(searchJumpUrl)) {
                String searchTip = tabTopInfo.getSearchTip();
                String searchSource = tabTopInfo.getSearchSource();
                if (!TextUtils.isEmpty(searchTip)) {
                    searchJumpUrl = g.f(searchJumpUrl, "search_tip", r.e(searchTip));
                }
                if (!TextUtils.isEmpty(searchSource)) {
                    searchJumpUrl = g.f(searchJumpUrl, Consts.PAGE_SOURCE, searchSource);
                }
                PLog.logI("PddHome.SearchBarUtil", "search jump_url=" + searchJumpUrl, "0");
                e.a(baseFragment.getContext(), RouterService.getInstance().url2ForwardProps(searchJumpUrl), EventTrackSafetyUtils.with(baseFragment).pageElSn(2401906).click().track());
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072hS", "0");
        }
    }

    public static void e(final TextView textView, final String str) {
        if (!c.c()) {
            return;
        }
        textView.post(new Runnable(textView, str) { // from class: com.xunmeng.pinduoduo.app_subjects.searchbar.b

            /* renamed from: a  reason: collision with root package name */
            private final TextView f7944a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                a.g(this.f7944a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7944a = textView;
                this.b = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(TextView textView, String str) {
        int ellipsisStart;
        Layout layout = textView.getLayout();
        if (layout != null && (ellipsisStart = layout.getEllipsisStart(0)) > 0 && ellipsisStart <= l.m(str)) {
            l.O(textView, i.b(str, 0, ellipsisStart) + "…");
        }
    }

    public static int b() {
        return -1;
    }
}
