package com.xunmeng.pinduoduo.review.utils;

import android.content.Context;
import com.xunmeng.pinduoduo.api_login.entity.ResultAction;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    public static void a(Context context, ResultAction resultAction) {
        RouterService.getInstance().go(context, "login.html", null);
    }

    public static void b(PDDFragment pDDFragment) {
        RouterService.getInstance().builder(pDDFragment.getContext(), "login.html").x(8001, pDDFragment).r();
    }
}
