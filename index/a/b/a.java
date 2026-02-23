package com.xunmeng.pinduoduo.index.a.b;

import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static Boolean e;

    public static boolean a(String str) {
        return l.R("rec", str);
    }

    public static boolean b(String str) {
        return l.R("arec", str);
    }

    public static boolean c(String str) {
        return l.R("brec", str);
    }

    private static boolean f() {
        if (e == null) {
            e = com.xunmeng.pinduoduo.bridge.a.x("almighty.toast_tr");
        }
        return p.g(e);
    }

    public static void d(d dVar, String str) {
        if (NewAppConfig.debuggable() && f() && (dVar instanceof BaseFragment)) {
            ToastUtil.showActivityToast(((BaseFragment) dVar).getActivity(), str);
        }
    }
}
