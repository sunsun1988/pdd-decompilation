package com.xunmeng.pinduoduo.app_subjects.ui.cache;

import android.os.Bundle;
import android.os.Message;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.hybrid.module.AMNotification;
import com.android.efix.d;
import com.android.efix.e;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_subjects.ui.fragment.SubjectsExtFragment;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.fragment.PDDTabChildFragment;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PlaceHolderFragment extends PDDTabChildFragment {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7959a;
    private ViewGroup k;
    private Fragment l;
    private int o;
    private long m = -1;
    private int n = -1;
    private boolean p = false;
    private String q = com.pushsdk.a.d;
    private String r = com.pushsdk.a.d;
    private PddHandler s = ThreadPool.getInstance().newMainHandler(ThreadBiz.Subjects, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.app_subjects.ui.cache.PlaceHolderFragment.1
        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
        public void handleMessage(Message message) {
            if (message.what != 0 || !PlaceHolderFragment.this.isAdded()) {
                return;
            }
            HashMap hashMap = new HashMap();
            l.I(hashMap, "scene_group_ext", PlaceHolderFragment.this.r);
            l.I(hashMap, "scene_group", PlaceHolderFragment.this.q);
            l.I(hashMap, "tab_id", PlaceHolderFragment.this.n + com.pushsdk.a.d);
            com.xunmeng.pinduoduo.app_subjects.d.b.d(10785L, hashMap, null);
            PlaceHolderFragment.this.t();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        if (d.c(new Object[0], this, f7959a, false, 4123).f1422a) {
            return;
        }
        String d = d();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Fragment findFragmentByTag = childFragmentManager.findFragmentByTag(d);
        this.l = findFragmentByTag;
        if (findFragmentByTag != null) {
            PLog.logD("PddHome.PlaceHolderFragment", "addChildFragment by attach tabHash=" + this.n + " child fragment=" + this.l + " fragment=" + this, "0");
            childFragmentManager.beginTransaction().attach(this.l).commitAllowingStateLoss();
            return;
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof c) {
            this.l = ((c) parentFragment).b(this.n);
            PLog.logD("PddHome.PlaceHolderFragment", "addChildFragment by add tabHash=" + this.n + " child fragment=" + this.l + " fragment=" + this, "0");
            if (this.l != null) {
                childFragmentManager.beginTransaction().add(R.id.pdd_res_0x7f0902a9, this.l, d).commitAllowingStateLoss();
                if (AbTest.instance().isFlowControl("ab_test_fix_visible_hint_5610", false)) {
                    this.l.setUserVisibleHint(getUserVisibleHint());
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabChildFragment
    public void E_() {
        if (d.c(new Object[0], this, f7959a, false, 4117).f1422a) {
            return;
        }
        super.E_();
        if (this.s.hasMessages(0)) {
            this.s.removeMessages(0);
            if (this.l == null) {
                t();
            }
        } else if (this.p && this.l == null) {
            t();
        }
    }

    public void b(int i) {
        Fragment fragment;
        if (!d.c(new Object[]{new Integer(i)}, this, f7959a, false, 4116).f1422a && (fragment = this.l) != null && fragment.isAdded() && (this.l instanceof com.xunmeng.pinduoduo.base.a.a)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("index", i);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            AMNotification.get().sendNotification(((com.xunmeng.pinduoduo.base.a.a) this.l).c().p(), "tabContainerClickTab", jSONObject);
        }
    }

    public String d() {
        e c = d.c(new Object[0], this, f7959a, false, 4124);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "pdd_tab_child_fragment_" + this.k.getId() + "_" + this.n;
    }

    public void e() {
        if (d.c(new Object[0], this, f7959a, false, 4128).f1422a) {
            return;
        }
        Fragment fragment = this.l;
        if ((fragment instanceof com.xunmeng.pinduoduo.base.a.a) && fragment.isAdded()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("tab_id", this.m);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            AMNotification.get().sendNotification(((com.xunmeng.pinduoduo.base.a.a) this.l).c().p(), "tabContainerOnPageBack", jSONObject);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.aimi.android.common.interfaces.c
    public Map<String, String> getPageContext() {
        e c = d.c(new Object[0], this, f7959a, false, 4127);
        if (c.f1422a) {
            return (Map) c.b;
        }
        Fragment fragment = this.l;
        if (fragment instanceof BaseFragment) {
            return ((BaseFragment) fragment).getPageContext();
        }
        return super.getPageContext();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        e c = d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f7959a, false, 4119);
        if (c.f1422a) {
            return (View) c.b;
        }
        PLog.logD("PddHome.PlaceHolderFragment", "PlaceHolderFragment initView tabHash=" + this.n, "0");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05c7, viewGroup, false);
        int i = this.o;
        if (i != 0) {
            inflate.setBackgroundColor(i);
        } else {
            inflate.setBackgroundColor(getActivity().getResources().getColor(R.color.pdd_res_0x7f060087));
        }
        this.k = (ViewGroup) inflate.findViewById(R.id.pdd_res_0x7f0902a9);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (d.c(new Object[]{bundle}, this, f7959a, false, 4120).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        long j = 1000;
        if (com.xunmeng.pinduoduo.apollo.a.l().s("enable_config_prelaod_delay_seconds_5130", true)) {
            j = 1000 * com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.apollo.a.l().y("subjects.preload_delay_seconds", com.pushsdk.a.d), 1L);
        }
        if (getUserVisibleHint()) {
            t();
        } else if (!this.p) {
            this.s.sendEmptyMessageDelayed("PlaceHolderFragment#onActivityCreated", 0, j);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        Fragment fragment;
        e c = d.c(new Object[0], this, f7959a, false, 4126);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean onBackPressed = super.onBackPressed();
        PLog.logI("PddHome.PlaceHolderFragment", "onBackPressed result=" + onBackPressed, "0");
        if (!onBackPressed && (fragment = this.l) != null && (fragment instanceof BaseFragment)) {
            return ((BaseFragment) fragment).onBackPressed();
        }
        return onBackPressed;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(final boolean z, final VisibleType visibleType) {
        String str;
        if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), visibleType}, this, f7959a, false, 4122).f1422a) {
            return;
        }
        super.onBecomeVisible(z, visibleType);
        if ((this.l instanceof com.xunmeng.pinduoduo.base.a.a) && (getParentFragment() instanceof SubjectsExtFragment)) {
            if (z) {
                str = "tabContainerOnPageShow";
            } else {
                str = "tabContainerOnPageHide";
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("tab_id", this.m);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            AMNotification.get().sendNotification(((com.xunmeng.pinduoduo.base.a.a) this.l).c().p(), str, jSONObject);
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Subjects, "PlaceHolderFragment#onBecomeVisible", new Runnable() { // from class: com.xunmeng.pinduoduo.app_subjects.ui.cache.PlaceHolderFragment.2
            @Override // java.lang.Runnable
            public void run() {
                if (PlaceHolderFragment.this.isAdded() && (PlaceHolderFragment.this.l instanceof PDDTabChildFragment) && PlaceHolderFragment.this.l.isAdded()) {
                    PLog.logD("PddHome.PlaceHolderFragment", "ChildFragment onBecomeVisible tabId=" + PlaceHolderFragment.this.n, "0");
                    ((PDDTabChildFragment) PlaceHolderFragment.this.l).onBecomeVisible(z, visibleType);
                }
            }
        }, 10L);
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabChildFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (d.c(new Object[]{bundle}, this, f7959a, false, 4115).f1422a) {
            return;
        }
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.m = arguments.getLong("tag_tab_entity_id", -1L);
            this.n = arguments.getInt("tag_tab_entity_hash_code");
            this.o = arguments.getInt("tag_background_color", 0);
            this.p = arguments.getBoolean("tag_disable_tab_preload", false);
            this.q = arguments.getString("tag_scene_group", com.pushsdk.a.d);
            this.r = arguments.getString("tag_scene_group_ext", com.pushsdk.a.d);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDetach() {
        if (d.c(new Object[0], this, f7959a, false, 4118).f1422a) {
            return;
        }
        super.onDetach();
        if (this.s.hasMessages(0)) {
            this.s.removeMessages(0);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7959a, false, 4121).f1422a) {
            return;
        }
        super.setUserVisibleHint(z);
        Fragment fragment = this.l;
        if (fragment != null && fragment.isAdded()) {
            this.l.setUserVisibleHint(z);
            Fragment fragment2 = this.l;
            if (fragment2 instanceof com.xunmeng.pinduoduo.base.a.a) {
                ((com.xunmeng.pinduoduo.base.a.a) fragment2).c().M(z);
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public String toString() {
        e c = d.c(new Object[0], this, f7959a, false, 4125);
        if (c.f1422a) {
            return (String) c.b;
        }
        return super.toString() + " childFragment=" + this.l;
    }
}
