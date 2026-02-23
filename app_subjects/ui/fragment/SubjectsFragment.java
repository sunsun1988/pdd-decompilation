package com.xunmeng.pinduoduo.app_subjects.ui.fragment;

import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.app_subjects.a.a_1;
import com.xunmeng.pinduoduo.app_subjects.d.b;
import com.xunmeng.pinduoduo.app_subjects.general.GeneralTabBar;
import com.xunmeng.pinduoduo.app_subjects.interfaces.PageDelegate;
import com.xunmeng.pinduoduo.app_subjects.scene_group.SceneGroupPageDelegate;
import com.xunmeng.pinduoduo.app_subjects.ui.cache.PlaceHolderFragment;
import com.xunmeng.pinduoduo.app_subjects.ui.cache.c;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.fragment.PDDTabFragment;
import com.xunmeng.pinduoduo.interfaces.l;
import com.xunmeng.pinduoduo.popup.interfaces.IPopupManager;
import com.xunmeng.pinduoduo.router.e;
import com.xunmeng.pinduoduo.widget.TextTabBar;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SubjectsFragment extends PDDTabFragment implements View.OnClickListener, com.xunmeng.pinduoduo.app_subjects.b.a, c, com.xunmeng.pinduoduo.app_subjects.widget.c, com.xunmeng.pinduoduo.home.api.a, TextTabBar.b {
    private String q;
    private PageDelegate r;
    private Map<Integer, String> p = new HashMap();
    private boolean s = false;

    private void u(a_1 a_1Var) {
        Map<String, String> x;
        if (a_1Var != null && (x = a_1Var.x()) != null) {
            this.pageContext.putAll(x);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.b.a
    public void a(int i) {
        PageDelegate pageDelegate = this.r;
        if (pageDelegate != null) {
            pageDelegate.updateTitleUI(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.widget.c
    public void a(int i, Object obj, int i2, Object obj2) {
        PageDelegate pageDelegate = this.r;
        if (pageDelegate != null) {
            pageDelegate.onTabClicked(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_subjects.ui.cache.c
    public Fragment b(int i) {
        PageDelegate pageDelegate = this.r;
        if (pageDelegate != null) {
            return pageDelegate.getFragment(i);
        }
        return null;
    }

    public l f() {
        PageDelegate pageDelegate = this.r;
        if (pageDelegate != null) {
            return pageDelegate.getCurrentChildTab();
        }
        return e(this.ad.getCurrentItem());
    }

    public boolean g() {
        PageDelegate pageDelegate = this.r;
        if (pageDelegate != null) {
            return pageDelegate.isMainTab();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabFragment, com.xunmeng.pinduoduo.widget.TextTabBar.b
    public void i(int i, TextView textView) {
        PageDelegate pageDelegate = this.r;
        if (pageDelegate != null) {
            pageDelegate.onTabClicked(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        PageDelegate pageDelegate = this.r;
        if (pageDelegate != null) {
            return pageDelegate.initView(layoutInflater, viewGroup, bundle);
        }
        return null;
    }

    public void k(String str, String str2) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.pageContext, str, str2);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        ForwardProps forwardProps;
        a_1 v;
        List<Fragment> fragments;
        super.onCreate(bundle);
        if (bundle != null && (fragments = getChildFragmentManager().getFragments()) != null) {
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fragments);
            while (V.hasNext()) {
                beginTransaction.remove((Fragment) V.next());
            }
            beginTransaction.commitNow();
        }
        Bundle arguments = getArguments();
        if (arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            this.q = forwardProps.getUrl();
            PLog.logI("PddHome.SubjectsFragment", "page url:" + this.q, "0");
            String props = forwardProps.getProps();
            boolean z = true;
            if (!TextUtils.isEmpty(props)) {
                try {
                    JSONObject a2 = k.a(props);
                    this.s = a2.optBoolean("hide_back_button");
                    long optLong = a2.optLong("scene_group", -1L);
                    if (TextUtils.isEmpty(this.q)) {
                        this.q = a2.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
                    }
                    if (optLong != -1) {
                        m(this.q);
                        if (a2.optLong("subjects_id", -1L) > 0) {
                            v = a_1.u(a2);
                            u(v);
                        } else {
                            v = a_1.v(a2);
                            z = false;
                        }
                        SceneGroupPageDelegate sceneGroupPageDelegate = new SceneGroupPageDelegate(this, this.q, v);
                        this.r = sceneGroupPageDelegate;
                        sceneGroupPageDelegate.onCreate();
                        HashMap hashMap = new HashMap(2);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "subjects");
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "scene_group", optLong + com.pushsdk.a.d);
                        b.a("pv", hashMap);
                        if (z && supportPopup()) {
                            this.popupManager = (IPopupManager) Router.build("PopupManager").getModuleService(IPopupManager.class);
                            this.popupManager.init(this);
                            return;
                        }
                        return;
                    }
                    a2.optLong("subjects_id", -1L);
                    PLog.logE("PddHome.SubjectsFragment", "unsupported url, forward to web " + this.q, "0");
                    setReusePageContext(true);
                    e.j(getActivity(), this.q);
                    getActivity().finish();
                    return;
                } catch (JSONException e) {
                    PLog.e("PddHome.SubjectsFragment", e);
                    return;
                }
            }
            PLog.logE("PddHome.SubjectsFragment", "unsupported url, forward to web " + this.q, "0");
            setReusePageContext(true);
            e.j(getActivity(), this.q);
            getActivity().finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        PageDelegate pageDelegate = this.r;
        if (pageDelegate != null) {
            pageDelegate.onDestroy();
        }
        unRegisterEvent("PDDSubjectsSwitchTabNotification");
        super.onDestroy();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        char c;
        int d;
        String str = message0.name;
        if (com.xunmeng.pinduoduo.aop_defensor.l.i(str) == -1398254123 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDDSubjectsSwitchTabNotification")) {
            c = 0;
        } else {
            c = 65535;
        }
        if (c == 0) {
            long optLong = message0.payload.optLong("tab_id");
            if ((this.ae instanceof com.xunmeng.pinduoduo.app_subjects.interfaces.a) && (d = ((com.xunmeng.pinduoduo.app_subjects.interfaces.a) this.ae).d(optLong)) != -1) {
                View findViewById = this.rootView.findViewById(R.id.pdd_res_0x7f091615);
                if (findViewById instanceof TextTabBar) {
                    ((TextTabBar) findViewById).setSelected(d);
                } else if (findViewById instanceof GeneralTabBar) {
                    ((GeneralTabBar) findViewById).setSelectedTab(d);
                }
            }
        }
    }

    private void t() {
        com.xunmeng.pinduoduo.common.track.a.a().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30039")).d(1).b(true).i(this.q).l();
    }

    @Override // com.xunmeng.pinduoduo.home.api.a
    public int S() {
        return com.xunmeng.pinduoduo.home.api.b.b(this);
    }

    @Override // com.xunmeng.pinduoduo.home.api.a
    public boolean aa() {
        return com.xunmeng.pinduoduo.home.api.b.c(this);
    }

    @Override // com.xunmeng.pinduoduo.home.api.a
    public boolean ab() {
        return com.xunmeng.pinduoduo.home.api.b.d(this);
    }

    @Override // com.xunmeng.pinduoduo.home.api.a
    public boolean ak() {
        return com.xunmeng.pinduoduo.home.api.b.e(this);
    }

    public String c() {
        if (TextUtils.isEmpty(getListId())) {
            generateListId();
            return getListId();
        }
        return getListId();
    }

    public l e(int i) {
        String str;
        if (!isAdded() || (str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, Integer.valueOf(i))) == null) {
            return null;
        }
        Fragment findFragmentByTag = getChildFragmentManager().findFragmentByTag(str);
        if (findFragmentByTag instanceof PlaceHolderFragment) {
            findFragmentByTag = findFragmentByTag.getChildFragmentManager().findFragmentByTag(((PlaceHolderFragment) findFragmentByTag).d());
        }
        if (!(findFragmentByTag instanceof l)) {
            return null;
        }
        return (l) findFragmentByTag;
    }

    public void l() {
        if (supportPopup()) {
            this.popupManager = (IPopupManager) Router.build("PopupManager").getModuleService(IPopupManager.class);
            this.popupManager.init(this);
            checkLoadPopups();
        }
    }

    public void m(String str) {
        Uri a2;
        Set<String> queryParameterNames;
        if (!TextUtils.isEmpty(str) && (queryParameterNames = (a2 = r.a(str)).getQueryParameterNames()) != null && !queryParameterNames.isEmpty()) {
            for (String str2 : queryParameterNames) {
                if (!TextUtils.isEmpty(str2) && !str2.startsWith("refer_")) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.pageContext, str2, q.a(a2, str2));
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        PageDelegate pageDelegate = this.r;
        if (pageDelegate == null) {
            t();
        } else {
            pageDelegate.onActivityCreated(bundle);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        registerEvent("PDDSubjectsSwitchTabNotification");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        PageDelegate pageDelegate;
        if (com.xunmeng.pinduoduo.app_subjects.d.a.b()) {
            boolean onBackPressed = super.onBackPressed();
            PLog.logI("PddHome.SubjectsFragment", "onBackPressed result=" + onBackPressed, "0");
            if (!onBackPressed && (pageDelegate = this.r) != null) {
                return pageDelegate.onBackPressed();
            }
            return onBackPressed;
        }
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z, VisibleType visibleType) {
        super.onBecomeVisible(z, visibleType);
        PageDelegate pageDelegate = this.r;
        if (pageDelegate != null) {
            pageDelegate.onBecomeVisible(z, visibleType);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        PageDelegate pageDelegate = this.r;
        if (pageDelegate != null) {
            if (id == R.id.pdd_res_0x7f090dd7) {
                if (com.xunmeng.pinduoduo.app_subjects.d.a.b()) {
                    if (!onBackPressed() && getActivity() != null) {
                        getActivity().onBackPressed();
                        return;
                    }
                    return;
                }
                this.r.onBackPressed();
            } else if (id == R.id.pdd_res_0x7f090f41) {
                pageDelegate.onShare();
            }
        }
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        PageDelegate pageDelegate = this.r;
        if (pageDelegate != null) {
            pageDelegate.onConfigurationChanged(configuration);
        }
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabFragment, android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        super.onPageSelected(i);
        PageDelegate pageDelegate = this.r;
        if (pageDelegate != null) {
            pageDelegate.onPageSelected(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        PageDelegate pageDelegate = this.r;
        if (pageDelegate != null) {
            pageDelegate.onResume();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        super.onRetry();
        PageDelegate pageDelegate = this.r;
        if (pageDelegate != null) {
            pageDelegate.onRetry();
        }
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabFragment, com.xunmeng.pinduoduo.widget.TextTabBar.b
    public void j(int i) {
    }

    public void n(ViewPager viewPager) {
        this.ad = viewPager;
    }

    public void o(com.xunmeng.pinduoduo.fragment.a aVar) {
        this.ae = aVar;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void showErrorStateView(int i) {
        super.showErrorStateView(i);
    }

    @Override // com.xunmeng.pinduoduo.home.api.a
    public boolean R() {
        return true;
    }

    public boolean d() {
        return this.s;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void dismissErrorStateView() {
        super.dismissErrorStateView();
    }
}
