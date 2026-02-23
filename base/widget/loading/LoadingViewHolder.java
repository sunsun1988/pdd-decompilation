package com.xunmeng.pinduoduo.base.widget.loading;

import android.support.constraint.ConstraintLayout;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.log.LogUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class LoadingViewHolder {
    public static com.android.efix.a efixTag;
    private g loadingView;

    private boolean enableBanClickEvents() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 21237);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_base_ui_enable_ban_click_events_4790", true);
    }

    private g newLoadingView(Class<? extends g> cls, ViewGroup viewGroup, String str) {
        g bVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{cls, viewGroup, str}, this, efixTag, false, 21239);
        if (c.f1422a) {
            return (g) c.b;
        }
        try {
            bVar = cls.newInstance();
        } catch (Exception unused) {
            bVar = new b();
        }
        bVar.d(viewGroup, str);
        return bVar;
    }

    private boolean transBanClickAb() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 21236);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_base_ui_trans_ban_click_5630", true);
    }

    public void hideLoading() {
        g gVar;
        if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 21238).f1422a && (gVar = this.loadingView) != null) {
            gVar.j();
            this.loadingView = null;
        }
    }

    public void showLoading(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, efixTag, false, 21224).f1422a) {
            return;
        }
        showLoading(view, null);
    }

    public void showLoading(View view, String str) {
        if (com.android.efix.d.c(new Object[]{view, str}, this, efixTag, false, 21227).f1422a) {
            return;
        }
        showLoading(view, str, LoadingType.TRANSPARENT);
    }

    public void showLoading(View view, String str, int i, int i2, LoadingType loadingType, boolean z) {
        if (com.android.efix.d.c(new Object[]{view, str, new Integer(i), new Integer(i2), loadingType, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 21235).f1422a || this.loadingView != null) {
            return;
        }
        if (loadingType == null) {
            loadingType = LoadingType.TRANSPARENT;
        }
        if (view != null && view.getContext() != null) {
            if (!(view instanceof FrameLayout) && !(view instanceof RelativeLayout) && !(view instanceof ConstraintLayout)) {
                LogUtils.e("container view should be FrameLayout");
            } else if (view instanceof ScrollView) {
                LogUtils.e("container view should not be ScrollView");
            } else {
                g newLoadingView = newLoadingView(loadingType.clazz, (ViewGroup) view, str);
                this.loadingView = newLoadingView;
                if (i > 0 || i2 > 0) {
                    newLoadingView.k(i, i2);
                }
                if (z && enableBanClickEvents()) {
                    this.loadingView.e.setClickable(true);
                }
                this.loadingView.i();
            }
        }
    }

    public void showLoading(View view, String str, LoadingType loadingType) {
        if (com.android.efix.d.c(new Object[]{view, str, loadingType}, this, efixTag, false, 21233).f1422a) {
            return;
        }
        showLoading(view, str, loadingType, false);
    }

    public void showLoading(View view, String str, LoadingType loadingType, boolean z) {
        if (com.android.efix.d.c(new Object[]{view, str, loadingType, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 21234).f1422a) {
            return;
        }
        if (transBanClickAb()) {
            showLoading(view, str, 0, 0, loadingType, z);
        } else {
            showLoading(view, str, 0, 0, loadingType, false);
        }
    }

    public void showLoading(View view, String str, boolean z, int i, int i2, String... strArr) {
        String str2;
        if (com.android.efix.d.c(new Object[]{view, str, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Integer(i2), strArr}, this, efixTag, false, 21232).f1422a) {
            return;
        }
        if (strArr != null && strArr.length != 0) {
            str2 = strArr[0];
        } else {
            str2 = LoadingType.TRANSPARENT.name;
        }
        showLoading(view, str, i, i2, LoadingType.fromName(str2), z);
    }

    public void showLoading(View view, String str, boolean z, String... strArr) {
        String str2;
        if (com.android.efix.d.c(new Object[]{view, str, new Byte(z ? (byte) 1 : (byte) 0), strArr}, this, efixTag, false, 21229).f1422a) {
            return;
        }
        if (strArr != null && strArr.length != 0) {
            str2 = strArr[0];
        } else {
            str2 = LoadingType.TRANSPARENT.name;
        }
        showLoading(view, str, LoadingType.fromName(str2), z);
    }

    public void showLoading(View view, String str, String... strArr) {
        if (com.android.efix.d.c(new Object[]{view, str, strArr}, this, efixTag, false, 21228).f1422a) {
            return;
        }
        showLoading(view, str, false, strArr);
    }
}
