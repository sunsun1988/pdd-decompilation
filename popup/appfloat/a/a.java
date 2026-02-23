package com.xunmeng.pinduoduo.popup.appfloat.a;

import android.app.Activity;
import android.support.v4.app.Fragment;
import com.aimi.android.common.interfaces.g;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.interfaces.o;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a implements e {

    /* renamed from: a  reason: collision with root package name */
    protected PopupEntity f19373a;

    public boolean b(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (activity instanceof o) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074pV", "0");
            return false;
        } else if (activity instanceof com.aimi.android.common.interfaces.a) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074pW", "0");
            return false;
        } else if (activity instanceof BaseFragmentActivity) {
            return !f(this.f19373a, String.valueOf(l.q(activity)));
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074qd", "0");
            return false;
        }
    }

    private BaseFragment e(Activity activity) {
        if (activity instanceof BaseActivity) {
            BaseActivity baseActivity = (BaseActivity) activity;
            if (baseActivity.currentFragment() != null) {
                Fragment currentFragment = baseActivity.currentFragment();
                if (currentFragment instanceof BaseFragment) {
                    return (BaseFragment) currentFragment;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public a(PopupEntity popupEntity) {
        this.f19373a = popupEntity;
    }

    private boolean f(PopupEntity popupEntity, String str) {
        List<PopupEntity> c = com.xunmeng.pinduoduo.popup.appfloat.a.a().c(str);
        if (c != null) {
            Iterator V = l.V(c);
            while (V.hasNext()) {
                PopupEntity popupEntity2 = (PopupEntity) V.next();
                if (popupEntity2 != null && popupEntity2.equals(popupEntity)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean c(Activity activity) {
        BaseFragment e = e(activity);
        if (e instanceof o) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074qE", "0");
            return true;
        } else if (e instanceof g) {
            return true;
        } else {
            return false;
        }
    }
}
