package com.xunmeng.pinduoduo.app_subjects.scene_group_ext;

import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.callback.ICommonCallBack;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.app_subjects.a.a_1;
import com.xunmeng.pinduoduo.app_subjects.d.e;
import com.xunmeng.pinduoduo.app_subjects.general.g;
import com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate;
import com.xunmeng.pinduoduo.app_subjects.ui.cache.PlaceHolderFragment;
import com.xunmeng.pinduoduo.app_subjects.ui.fragment.SubjectsExtFragment;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.interfaces.l;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SceneGroupExtPageDelegate implements PageDelegate {
    protected SubjectsExtFragment fragment;
    private final String generalPageUrl;
    private boolean isTabCreated = false;
    protected a_1 subjectsContext;
    private com.xunmeng.pinduoduo.app_subjects.entity.c tabExtListApi;
    public d uiController;

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public l getCurrentChildTab() {
        return this.uiController.A();
    }

    public BaseFragment getCurrentFragment() {
        d dVar = this.uiController;
        if (dVar != null) {
            return dVar.o();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public int getCurrentTabPosition() {
        com.xunmeng.pinduoduo.app_subjects.entity.c cVar = this.tabExtListApi;
        if (cVar != null && cVar.h() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.tabExtListApi.h()) != 0) {
            return this.uiController.z();
        }
        return -2;
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public Fragment getFragment(int i) {
        return this.uiController.r(i);
    }

    public void hideTabView() {
        this.uiController.w();
    }

    public com.xunmeng.pinduoduo.app_subjects.entity.c initTabExtListApi() {
        long parseLong;
        ArrayList arrayList = new ArrayList();
        com.xunmeng.pinduoduo.app_subjects.entity.b bVar = new com.xunmeng.pinduoduo.app_subjects.entity.b();
        try {
            bVar.k = getPreLoadUrl(this.generalPageUrl, "web_url");
            String urlParam = getUrlParam(this.generalPageUrl, "id");
            if (TextUtils.isEmpty(urlParam)) {
                parseLong = 8888;
            } else {
                parseLong = Long.parseLong(urlParam);
            }
            bVar.f7916a = parseLong;
        } catch (Exception unused) {
        }
        arrayList.add(bVar);
        com.xunmeng.pinduoduo.app_subjects.entity.c cVar = new com.xunmeng.pinduoduo.app_subjects.entity.c();
        this.tabExtListApi = cVar;
        cVar.g(arrayList);
        return this.tabExtListApi;
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View k = this.uiController.k(layoutInflater, viewGroup);
        this.uiController.s(initTabExtListApi());
        return k;
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onCreate() {
        this.uiController = new d(this.fragment, this.subjectsContext, this.generalPageUrl);
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onTabClicked(int i) {
        this.uiController.u(i);
        this.uiController.l(i);
    }

    public void selectTab(JSONObject jSONObject, ICommonCallBack iCommonCallBack) {
        d dVar;
        if (this.isTabCreated && (dVar = this.uiController) != null) {
            dVar.y(jSONObject, iCommonCallBack);
        } else {
            iCommonCallBack.invoke(60000, null);
        }
    }

    public void setBadge(JSONObject jSONObject, ICommonCallBack iCommonCallBack) {
        d dVar;
        if (this.isTabCreated && (dVar = this.uiController) != null) {
            dVar.x(jSONObject, iCommonCallBack);
        } else {
            iCommonCallBack.invoke(60000, null);
        }
    }

    public boolean showTabView() {
        if (this.isTabCreated) {
            this.uiController.v();
            return true;
        }
        return false;
    }

    public void showTabs(com.xunmeng.pinduoduo.app_subjects.entity.c cVar) {
        boolean z;
        StringBuilder sb = new StringBuilder();
        sb.append("tabExtListApi == null : ");
        if (cVar == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        PLog.logI("PddHome.SceneGroupExtPageDelegate", sb.toString(), "0");
        if (this.fragment.isAdded() && cVar != null) {
            if (this.isTabCreated) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072i3", "0");
                return;
            }
            this.uiController.t(cVar);
            HashMap hashMap = new HashMap(2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "subjects_ext");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "scene_group_ext", this.subjectsContext.r);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, this.generalPageUrl);
            com.xunmeng.pinduoduo.app_subjects.d.b.a("pv", hashMap);
            this.isTabCreated = true;
        }
    }

    public void showTabsLoadImage(com.xunmeng.pinduoduo.app_subjects.entity.c cVar, final ICommonCallBack iCommonCallBack) {
        new e().a(cVar, new ICommonCallBack<com.xunmeng.pinduoduo.app_subjects.entity.c>() { // from class: com.xunmeng.pinduoduo.app_subjects.scene_group_ext.SceneGroupExtPageDelegate.2
            @Override // com.aimi.android.common.callback.ICommonCallBack
            /* renamed from: c */
            public void invoke(final int i, final com.xunmeng.pinduoduo.app_subjects.entity.c cVar2) {
                if (i != 0) {
                    com.xunmeng.pinduoduo.app_subjects.d.b.c(i);
                    iCommonCallBack.invoke(i, null);
                    return;
                }
                ThreadPool.getInstance().uiTask(ThreadBiz.Subjects, "SceneGroupExtPageDelegate$3#showTabsLoadImage", new Runnable() { // from class: com.xunmeng.pinduoduo.app_subjects.scene_group_ext.SceneGroupExtPageDelegate.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SceneGroupExtPageDelegate.this.showTabs(cVar2);
                        iCommonCallBack.invoke(i, null);
                    }
                });
            }
        });
    }

    public SceneGroupExtPageDelegate(SubjectsExtFragment subjectsExtFragment, String str, a_1 a_1Var) {
        this.fragment = subjectsExtFragment;
        this.generalPageUrl = str;
        this.subjectsContext = a_1Var;
    }

    public String getPreLoadUrl(String str, String str2) {
        Uri a2;
        Set<String> queryParameterNames;
        String a3;
        if (TextUtils.isEmpty(str) || (queryParameterNames = (a2 = r.a(str)).getQueryParameterNames()) == null || queryParameterNames.isEmpty() || !queryParameterNames.contains(str2) || (a3 = q.a(a2, str2)) == null) {
            return com.pushsdk.a.d;
        }
        for (String str3 : queryParameterNames) {
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R(str3, str2) && !a3.contains(str3)) {
                a3 = g.f(a3, str3, q.a(a2, str3));
            }
        }
        return a3;
    }

    public String getUrlParam(String str, String str2) {
        return q.a(r.a(str), str2);
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onActivityCreated(Bundle bundle) {
        if (com.xunmeng.pinduoduo.app_subjects.splash.c.a()) {
            this.uiController.q(0, true);
            ThreadPool.getInstance().uiTask(ThreadBiz.Subjects, "SceneGroupExtPageDelegate#onActivityCreated", new Runnable() { // from class: com.xunmeng.pinduoduo.app_subjects.scene_group_ext.SceneGroupExtPageDelegate.1
                @Override // java.lang.Runnable
                public void run() {
                    SceneGroupExtPageDelegate.this.uiController.p();
                }
            });
            return;
        }
        this.uiController.q(-1, true);
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public boolean onBackPressed() {
        if (com.xunmeng.pinduoduo.app_subjects.d.a.b() && getCurrentFragment() != null) {
            return getCurrentFragment().onBackPressed();
        }
        return false;
    }

    public void onPageBack() {
        if (getCurrentFragment() instanceof PlaceHolderFragment) {
            ((PlaceHolderFragment) getCurrentFragment()).e();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onBecomeVisible(boolean z, VisibleType visibleType) {
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onPageSelected(int i) {
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void updateTitleUI(int i) {
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public boolean isMainTab() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onDestroy() {
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onResume() {
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onRetry() {
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate
    public void onShare() {
    }
}
