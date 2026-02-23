package com.xunmeng.pinduoduo.app_subjects.scene_group;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_subjects.a.a_1;
import com.xunmeng.pinduoduo.app_subjects.entity.TabEntity;
import com.xunmeng.pinduoduo.app_subjects.entity.TabListApi;
import com.xunmeng.pinduoduo.app_subjects.general.e;
import com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate;
import com.xunmeng.pinduoduo.app_subjects.ui.fragment.SubjectsFragment;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.share.ai;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SceneGroupPageDelegate implements e, PageDelegate, MessageReceiver {
    protected SubjectsFragment fragment;
    private String generalPageUrl;
    private com.xunmeng.pinduoduo.app_search_common.hot.a hotQueryPresenter;
    private String shareUrl;
    protected a_1 subjectsContext;
    private TabListApi tabListApi;
    private com.xunmeng.pinduoduo.app_subjects.c.a tabPresenter;
    public a uiController;
    private long httpRequestStartTime = 0;
    private boolean hasReceivePageLoadedMsg = false;
    private boolean isPageShowing = false;
    private boolean isBrandOnSalePage = false;

    private void doShare() {
        String str;
        HashMap hashMap = new HashMap();
        List<TabEntity> tabList = this.tabListApi.getTabList();
        if (tabList != null && l.u(tabList) != 0) {
            List<AppShareChannel> defaultChannels = AppShareChannel.defaultChannels();
            l.C(defaultChannels, 1, AppShareChannel.T_PDD_CIRCLE);
            TabEntity tabEntity = (TabEntity) l.y(tabList, this.uiController.M());
            long j = tabEntity.tab_id;
            l.I(hashMap, "share_title", this.tabListApi.name);
            l.I(hashMap, "share_desc", tabEntity.desc);
            if (TextUtils.isEmpty(this.shareUrl)) {
                if (this.generalPageUrl.contains("?")) {
                    str = this.generalPageUrl + "&tab_id=" + j;
                } else {
                    str = this.generalPageUrl + "?tab_id=" + j;
                }
            } else {
                str = this.shareUrl;
            }
            l.I(hashMap, "share_url", str);
            l.I(hashMap, "thumb_url", tabEntity.share_image);
            if (hashMap.isEmpty()) {
                PLog.logD(com.pushsdk.a.d, "\u0005\u00072iZ", "0");
                return;
            }
            ShareService.getInstance().showSharePopup(this.fragment.getActivity(), new ai.b().f((String) l.h(hashMap, "share_title")).g((String) l.h(hashMap, "share_desc")).h((String) l.h(hashMap, "thumb_url")).i((String) l.h(hashMap, "share_url")).r(com.xunmeng.pinduoduo.app_subjects.a.l(this.tabListApi.name, tabEntity.desc, str, tabEntity.share_image)).A(), defaultChannels);
        }
    }

    private boolean isTabListChanged(TabListApi tabListApi, TabListApi tabListApi2) {
        if (tabListApi == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072hR", "0");
            return true;
        } else if (tabListApi2 == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072if", "0");
            return true;
        } else {
            List<TabEntity> tabList = tabListApi.getTabList();
            List<TabEntity> tabList2 = tabListApi2.getTabList();
            if (tabList2 != null && tabList != null && l.u(tabList2) > 0 && l.u(tabList) > 0) {
                TabEntity tabEntity = (TabEntity) l.y(tabList, 0);
                TabEntity tabEntity2 = (TabEntity) l.y(tabList2, 0);
                if (tabEntity2.tab_id != tabEntity.tab_id || !TextUtils.equals(tabEntity2.web_url, tabEntity.web_url) || !TextUtils.equals(tabEntity2.lego_url, tabEntity.lego_url)) {
                    return true;
                }
                return false;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072ig", "0");
            return true;
        }
    }

    private void reportApiCMt(int i) {
        PLog.logI("PddHome.SceneGroupPageDelegate", "reportApiCmt code=" + i, "0");
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "tablist_cache_statics_id", i + com.pushsdk.a.d);
        ITracker.cmtKV().K(10078L, hashMap);
    }

    private boolean showSceneGroupBubble() {
        TabListApi tabListApi;
        long j = this.subjectsContext.q;
        if (j == 2 || j == 5 || j == 3 || j == 4 || (tabListApi = this.tabListApi) == null) {
            return false;
        }
        return tabListApi.showDanmu();
    }

    private void showTabsFromTabListApi(TabListApi tabListApi, boolean z) {
        String jsonElement;
        String str;
        PLog.logI("PddHome.SceneGroupPageDelegate", "showTabsFromTabListApi, fromCache: " + z + " tabListApi: " + tabListApi, "0");
        this.tabListApi = tabListApi;
        JsonObject jsonObject = tabListApi.ext;
        if (jsonObject != null) {
            try {
                for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                    String key = entry.getKey();
                    JsonElement value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && value != null && !value.isJsonNull()) {
                        if (value.isJsonPrimitive()) {
                            jsonElement = value.getAsString();
                        } else {
                            jsonElement = value.toString();
                        }
                        this.fragment.k(key, jsonElement);
                        if ("page_sn".equals(key)) {
                            this.subjectsContext.b = jsonElement;
                        } else if ("page_name".equals(key)) {
                            this.subjectsContext.f7908a = jsonElement;
                        } else if ("share_url".equals(key)) {
                            this.shareUrl = jsonElement;
                        }
                    }
                }
            } catch (Exception e) {
                PLog.logE("PddHome.SceneGroupPageDelegate", l.s(e), "0");
            }
        }
        this.uiController.W(tabListApi, z);
        if (!this.isPageShowing) {
            this.fragment.statPV();
            this.fragment.l();
        }
        if (!this.isPageShowing && (this.fragment.getActivity() instanceof BaseActivity) && this.fragment.getForwardProps() != null) {
            BaseActivity baseActivity = (BaseActivity) this.fragment.getActivity();
            ForwardProps forwardProps = this.fragment.getForwardProps();
            if (tabListApi.ext != null && tabListApi.ext.has("page_sn")) {
                str = tabListApi.ext.get("page_sn").getAsString();
            } else {
                str = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.app_subjects.a.j(baseActivity, tabListApi.name, forwardProps.getType(), forwardProps.getUrl(), this.fragment.getPageId(), str);
        }
        if (!this.isPageShowing && showSceneGroupBubble()) {
            this.uiController.K(50);
        }
        this.isPageShowing = true;
    }

    private void statTabClick(int i) {
        TabListApi tabListApi = this.tabListApi;
        if (tabListApi != null && tabListApi.tab_list != null && l.u(this.tabListApi.tab_list) > i) {
            if (this.tabListApi.getTabList() == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072iL", "0");
                return;
            }
            TabEntity tabEntity = (TabEntity) l.y(this.tabListApi.getTabList(), i);
            if (this.isBrandOnSalePage) {
                EventTrackSafetyUtils.with(this.fragment.getContext()).pageElSn(426178).append("p_rec", (Object) tabEntity.getpRec()).append("idx", i).append("tab_id", (Object) Long.valueOf(tabEntity.tab_id)).click().track();
            }
            if (this.subjectsContext.c > 0) {
                HashMap hashMap = new HashMap();
                l.I(hashMap, "page_section", "subject_list");
                l.I(hashMap, "page_element", "subject");
                l.I(hashMap, "subjects_id", this.subjectsContext.c + com.pushsdk.a.d);
                if (tabEntity.tab_id != -1) {
                    l.I(hashMap, "tab_id", tabEntity.tab_id + com.pushsdk.a.d);
                } else {
                    l.I(hashMap, "subject_id", String.valueOf(tabEntity.subject_id));
                }
                EventTrackSafetyUtils.trackEvent(this.fragment.getActivity(), EventStat.Event.SUBJECTS_TAB_CLICK, hashMap);
            }
            NewEventTrackerUtils.with(this.fragment.getContext()).click().pageElSn(99831).append("scene_group", this.tabListApi.id).appendSafely("tab_id", (Object) Long.valueOf(tabEntity.tab_id)).track();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072iK", "0");
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public com.xunmeng.pinduoduo.interfaces.l getCurrentChildTab() {
        return this.uiController.T();
    }

    public BaseFragment getCurrentFragment() {
        return this.uiController.V();
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public int getCurrentTabPosition() {
        TabListApi tabListApi = this.tabListApi;
        if (tabListApi != null && tabListApi.tab_list != null && l.u(this.tabListApi.tab_list) != 0) {
            return this.uiController.M();
        }
        return -2;
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public Fragment getFragment(int i) {
        return this.uiController.S(i);
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.uiController.E(layoutInflater, viewGroup);
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public boolean isMainTab() {
        TabListApi tabListApi = this.tabListApi;
        if (tabListApi == null || tabListApi.tab_list == null || l.u(this.tabListApi.tab_list) == 0) {
            return false;
        }
        int M = this.uiController.M();
        if (this.tabListApi.getTabList() == null || ((TabEntity) l.y(this.tabListApi.getTabList(), M)).is_main != 1) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onBecomeVisible(boolean z, VisibleType visibleType) {
        this.uiController.ad(z, visibleType);
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onConfigurationChanged(Configuration configuration) {
        this.uiController.H();
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onCreate() {
        com.xunmeng.pinduoduo.app_subjects.c.a aVar = new com.xunmeng.pinduoduo.app_subjects.c.a();
        this.tabPresenter = aVar;
        aVar.attachView(this);
        this.isBrandOnSalePage = com.xunmeng.pinduoduo.app_subjects.ui.a.a.a(this.subjectsContext.q);
        this.uiController = new a(this.fragment, this.subjectsContext, this.generalPageUrl);
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onDestroy() {
        com.xunmeng.pinduoduo.app_subjects.c.a aVar = this.tabPresenter;
        if (aVar != null && aVar.h()) {
            reportApiCMt(3);
        }
        this.uiController.ae();
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onPageSelected(int i) {
        List<TabEntity> tabList;
        if (this.tabListApi != null && this.uiController.X() && (tabList = this.tabListApi.getTabList()) != null && l.u(tabList) > i) {
            if (((TabEntity) l.y(tabList, i)).is_main == 1) {
                this.uiController.R(0);
            } else {
                this.uiController.R(this.fragment.getResources().getColor(R.color.pdd_res_0x7f060087));
            }
        }
        this.uiController.N(i);
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        char c;
        String str = message0.name;
        int i = l.i(str);
        if (i != -758488806) {
            if (i == 2069488785 && l.R(str, "MSG_ON_NATIVE_CONTENT_LOADED")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (l.R(str, "onElasticWebMounted")) {
                c = 0;
            }
            c = 65535;
        }
        if ((c == 0 || c == 1) && !this.hasReceivePageLoadedMsg) {
            this.uiController.P();
            this.hasReceivePageLoadedMsg = true;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onResume() {
        com.xunmeng.pinduoduo.app_subjects.searchbar.a.d(this.tabListApi, this.hotQueryPresenter, this.fragment, this.uiController.ab());
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.general.e
    public void showCachedTabs(TabListApi tabListApi) {
        if (!this.fragment.isAdded() || !com.xunmeng.pinduoduo.app_subjects.a.a("subjects.enable_response_cache_4420")) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072in", "0");
        this.fragment.hideLoading();
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis < tabListApi.start_time || currentTimeMillis >= tabListApi.end_time) {
            tabListApi.activity_scene = null;
        }
        showTabsFromTabListApi(tabListApi, true);
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.general.e
    public void showTabs(TabListApi tabListApi) {
        int i;
        if (!this.fragment.isAdded()) {
            reportApiCMt(3);
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long f = com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.apollo.a.l().y("subjects.http_timeout_millis_5930", com.pushsdk.a.d), 500L);
        if (this.isPageShowing && uptimeMillis - this.httpRequestStartTime > f) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072hJ", "0");
            reportApiCMt(0);
            return;
        }
        boolean isTabListChanged = isTabListChanged(this.tabListApi, tabListApi);
        PLog.logI("PddHome.SceneGroupPageDelegate", "tab_list_changed=" + isTabListChanged, "0");
        if (isTabListChanged) {
            i = 2;
        } else {
            i = 1;
        }
        reportApiCMt(i);
        this.fragment.hideLoading();
        this.fragment.dismissErrorStateView();
        showTabsFromTabListApi(tabListApi, false);
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.general.e
    public void showTabsError(int i, HttpError httpError) {
        if (!this.fragment.isAdded()) {
            return;
        }
        reportApiCMt(4);
        if (this.isPageShowing) {
            return;
        }
        this.fragment.hideLoading();
        this.uiController.L(i);
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.general.e
    public void showTabsFailed(Exception exc) {
        if (!this.fragment.isAdded()) {
            return;
        }
        reportApiCMt(4);
        if (this.isPageShowing) {
            return;
        }
        this.fragment.hideLoading();
        this.uiController.L(-1);
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void updateTitleUI(int i) {
        this.uiController.O(i);
    }

    public SceneGroupPageDelegate(SubjectsFragment subjectsFragment, String str, a_1 a_1Var) {
        this.fragment = subjectsFragment;
        this.generalPageUrl = str;
        this.subjectsContext = a_1Var;
    }

    private void loadSceneInfo() {
        this.httpRequestStartTime = SystemClock.uptimeMillis();
        this.fragment.showLoading(com.pushsdk.a.d, new String[0]);
        this.tabPresenter.g(this.fragment, null, this.subjectsContext.q, this.generalPageUrl, this.fragment.c());
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onActivityCreated(Bundle bundle) {
        if (com.xunmeng.pinduoduo.app_subjects.splash.c.a()) {
            this.uiController.I(-1);
            this.uiController.J(0, true);
            ThreadPool.getInstance().uiTask(ThreadBiz.Subjects, "SceneGroupPageDelegate#onActivityCreated", new Runnable() { // from class: com.xunmeng.pinduoduo.app_subjects.scene_group.SceneGroupPageDelegate.1
                @Override // java.lang.Runnable
                public void run() {
                    SceneGroupPageDelegate.this.uiController.G();
                }
            });
        } else {
            this.uiController.I(-1);
            this.uiController.J(-1, true);
        }
        MessageCenter.getInstance().register(this, "onElasticWebMounted");
        MessageCenter.getInstance().register(this, "MSG_ON_NATIVE_CONTENT_LOADED");
        this.tabPresenter.f(this.subjectsContext.q);
        loadSceneInfo();
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public boolean onBackPressed() {
        if (com.xunmeng.pinduoduo.app_subjects.d.a.b()) {
            if (getCurrentFragment() != null) {
                return getCurrentFragment().onBackPressed();
            }
            return false;
        } else if (this.fragment.getActivity() != null) {
            this.fragment.getActivity().onBackPressed();
            return false;
        } else {
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onTabClicked(int i) {
        statTabClick(i);
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onRetry() {
        loadSceneInfo();
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onShare() {
        doShare();
    }
}
