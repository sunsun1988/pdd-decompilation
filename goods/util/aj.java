package com.xunmeng.pinduoduo.goods.util;

import android.content.Context;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aj {
    public static int a(Context context) {
        GoodsViewModel fromContext = GoodsViewModel.fromContext(context);
        if (fromContext == null) {
            return ScreenUtil.getDisplayWidth();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(fromContext.getDisplayWidthData().e());
    }
}
