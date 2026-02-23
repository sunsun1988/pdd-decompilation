package com.xunmeng.pinduoduo.search.q;

import android.arch.lifecycle.ViewModelProviders;
import android.net.Uri;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentTransaction;
import android.text.TextUtils;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.search.fragment.SearchConstants;
import com.xunmeng.pinduoduo.search.r.af;
import com.xunmeng.pinduoduo.search.s.u;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends com.xunmeng.pinduoduo.app_search_common.e.b<com.xunmeng.pinduoduo.search.q.a.f> {
    public static com.android.efix.a j;
    private boolean q;
    private h r;
    private a s;
    private MainSearchViewModel t;
    private String u;
    private boolean v;
    private String w;

    @Override // com.xunmeng.pinduoduo.app_search_common.e.b
    public void g(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, j, false, 11676).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "origin_query", str);
        l.I(hashMap, "type", "-1");
        af.c(c(), 8500622, hashMap);
        u.J();
        n(false);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.e.b
    public String h(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, j, false, 11681);
        if (c.f1422a) {
            return (String) c.b;
        }
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "query", Uri.encode(str));
        l.I(hashMap, Consts.PAGE_SOURCE, this.u);
        if (this.v) {
            if (this.w == null) {
                l.I(hashMap, "is_change", "0");
            } else {
                l.I(hashMap, "is_change", "1");
            }
        }
        l.I(hashMap, "goods_id_list", this.t.D());
        if (this.q) {
            l.I(hashMap, "search_source", "mall");
        }
        l.I(hashMap, "search_type", SearchConstants.a(this.t.u().getValue()) + com.pushsdk.a.d);
        l.I(hashMap, "sug_srch_type", this.t.m() + com.pushsdk.a.d);
        if (!TextUtils.isEmpty(this.t.y())) {
            l.I(hashMap, "extra_params", this.t.y());
        }
        String P = this.t.P();
        if (!TextUtils.isEmpty(P)) {
            l.I(hashMap, "keyboard_extension_hash_info", P);
        }
        this.w = str;
        return com.xunmeng.pinduoduo.aj.b.i(ImString.get(R.string.app_search_suggest), hashMap);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.e.b
    /* renamed from: m */
    public void f(int i, String str, com.xunmeng.pinduoduo.search.q.a.f fVar) {
        String str2;
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, fVar}, this, j, false, 11672).f1422a) {
            return;
        }
        this.r.C(str, fVar);
        com.xunmeng.pinduoduo.search.q.a.a e = fVar.e();
        a aVar = this.s;
        if (aVar != null) {
            aVar.b(e, fVar.c());
        }
        MainSearchViewModel mainSearchViewModel = this.t;
        if (mainSearchViewModel != null) {
            String str3 = null;
            if (e != null) {
                str2 = e.d();
            } else {
                str2 = null;
            }
            mainSearchViewModel.Q(str2);
            MainSearchViewModel mainSearchViewModel2 = this.t;
            if (e != null) {
                str3 = e.e();
            }
            mainSearchViewModel2.S(str3);
        }
    }

    public void n(boolean z) {
        BaseFragment c;
        Fragment parentFragment;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, j, false, 11679).f1422a && u.K() && (c = c()) != null && c.isAdded()) {
            if (!z || !c.isVisible()) {
                if ((!z && !c.isVisible()) || (parentFragment = c.getParentFragment()) == null) {
                    return;
                }
                FragmentTransaction beginTransaction = parentFragment.getChildFragmentManager().beginTransaction();
                if (z) {
                    beginTransaction.show(c).commitNowAllowingStateLoss();
                } else {
                    beginTransaction.hide(c).commitNowAllowingStateLoss();
                }
            }
        }
    }

    public g(h hVar, BaseFragment baseFragment) {
        super(baseFragment);
        this.q = false;
        this.v = false;
        this.r = hVar;
        FragmentActivity activity = baseFragment.getActivity();
        if (activity != null) {
            MainSearchViewModel mainSearchViewModel = (MainSearchViewModel) ViewModelProviders.of(activity).get(MainSearchViewModel.class);
            this.t = mainSearchViewModel;
            this.u = mainSearchViewModel.i();
        }
    }

    public void k(boolean z) {
        this.q = z;
    }

    public void o(boolean z) {
        this.v = z;
    }

    public void p(a aVar) {
        this.s = aVar;
    }

    public boolean l() {
        return this.q;
    }
}
