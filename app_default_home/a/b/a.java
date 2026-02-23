package com.xunmeng.pinduoduo.app_default_home.a.b;

import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity;
import com.xunmeng.pinduoduo.app_default_home.i;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static Boolean c;

    private static boolean d() {
        if (c == null) {
            c = com.xunmeng.pinduoduo.bridge.a.x("almighty.toast_tr");
        }
        return p.g(c);
    }

    public static void a(i iVar, String str) {
        if (NewAppConfig.debuggable() && d() && (iVar instanceof BaseFragment)) {
            ToastUtil.showActivityToast(((BaseFragment) iVar).getActivity(), str);
        }
    }

    public static String b(int i, d dVar) {
        HomeBodyEntity homeBodyEntity;
        List<HomeBodyEntity> a2 = dVar.a();
        if (i >= 0 && i < l.u(a2) && (homeBodyEntity = (HomeBodyEntity) l.y(a2, i)) != null) {
            return homeBodyEntity.getGoodsId();
        }
        return com.pushsdk.a.d;
    }
}
