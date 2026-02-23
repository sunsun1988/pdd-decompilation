package com.xunmeng.pinduoduo.web_util;

import android.app.Activity;
import android.support.v4.app.Fragment;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.track.EpvTracker;
import com.xunmeng.pinduoduo.embedded.WebEmbeddedFragment;
import com.xunmeng.pinduoduo.meepo.core.base.Page;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class r extends EpvTracker {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f26176a;
    private boolean o;

    public void b(Page page) {
        if (com.android.efix.d.c(new Object[]{page}, this, f26176a, false, 18983).f1422a) {
            return;
        }
        if (n(page) && page != null) {
            g();
            Activity n = page.n();
            if ((n instanceof BaseActivity) && ((BaseActivity) n).isInBackground()) {
                PLog.logD(com.pushsdk.a.d, "\u0005\u00076cf", "0");
                return;
            }
            if (!this.o) {
                PLog.logD("Web.WebEpvTracker", "report epv with back sub_op: url=" + page.o(), "0");
                e();
            }
            this.o = false;
            return;
        }
        PLog.logD(com.pushsdk.a.d, "\u0005\u00076ce", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.track.EpvTracker
    public void d(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f26176a, false, 18982).f1422a) {
            return;
        }
        PLog.logD(com.pushsdk.a.d, "\u0005\u00076bF", "0");
        super.d(z);
    }

    public boolean n(Page page) {
        boolean z;
        Fragment l;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{page}, this, f26176a, false, 18984);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_epv_back_refactor_enable_4570", true)) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00076ch", "0");
            return false;
        } else if (!com.xunmeng.pinduoduo.embedded.f.f()) {
            return page != null && this.f != null && (this.f.getActivity() instanceof BaseActivity) && ((BaseActivity) this.f.getActivity()).currentFragment() == page.l();
        } else {
            if (page != null && this.f != null && (this.f.getActivity() instanceof BaseActivity)) {
                z = true;
            } else {
                z = false;
            }
            if (!z || (l = page.l()) == null) {
                return false;
            }
            Fragment currentFragment = ((BaseActivity) this.f.getActivity()).currentFragment();
            return currentFragment instanceof WebEmbeddedFragment ? currentFragment == l.getParentFragment() : currentFragment == l;
        }
    }

    public r(BaseFragment baseFragment) {
        super(baseFragment);
        this.o = true;
    }
}
