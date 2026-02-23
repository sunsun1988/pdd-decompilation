package com.xunmeng.pinduoduo.goods.w.b;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.ArrayDeque;
import java.util.Deque;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public final FragmentManager f16233a;
    public final FragmentActivity b;
    private final Deque<ForwardProps> g = new ArrayDeque();

    public static void c(String str, String str2) {
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073F1\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        com.xunmeng.pinduoduo.goods.m.a.c.a(61299, str, str2);
    }

    public boolean e() {
        if (!this.f16233a.isStateSaved() && !this.f16233a.isDestroyed()) {
            if (this.g.pollLast() == null) {
                c("Fail to goBack, forwardProps = null", null);
                return false;
            }
            this.f16233a.popBackStack();
            return true;
        }
        c("Fail to goBack, fragmentManager is invalid", h.h("isStateSaved = %s, isDestroyed = %s", Boolean.valueOf(this.f16233a.isStateSaved()), Boolean.valueOf(this.f16233a.isDestroyed())));
        return false;
    }

    public Fragment f(String str) {
        return this.f16233a.findFragmentByTag(str);
    }

    public c(FragmentActivity fragmentActivity) {
        this.b = fragmentActivity;
        this.f16233a = fragmentActivity.getSupportFragmentManager();
    }

    private Fragment h(ForwardProps forwardProps, String str) {
        Fragment f = f(str);
        if (f == null) {
            return RouterService.getInstance().createFragment(this.b, forwardProps);
        }
        Bundle arguments = f.getArguments();
        if (arguments != null) {
            arguments.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
            return f;
        } else if (!f.isStateSaved()) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
            f.setArguments(bundle);
            return f;
        } else {
            return f;
        }
    }

    public Fragment d(ForwardProps forwardProps, int i, boolean z) {
        String type = forwardProps.getType();
        if (type == null) {
            c("Fail to create fragment", "forwardProps = " + forwardProps);
            return null;
        }
        Fragment h = h(forwardProps, type);
        if (h == null) {
            c("Fragment created is null", "forwardProps = " + forwardProps);
            return null;
        }
        FragmentTransaction beginTransaction = this.f16233a.beginTransaction();
        if (!h.isAdded()) {
            beginTransaction.add(i, h, type).addToBackStack(type);
        } else {
            beginTransaction.show(h);
        }
        if (z) {
            beginTransaction.commitAllowingStateLoss();
        } else {
            beginTransaction.commit();
        }
        this.g.addLast(forwardProps);
        return h;
    }
}
