package com.xunmeng.pinduoduo.category.e;

import android.app.Activity;
import com.xunmeng.android_ui.tablayout.TabLayout;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.OperationInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    public static int a(TabLayout tabLayout, List<OperationInfo> list, Activity activity) {
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            OperationInfo operationInfo = (OperationInfo) V.next();
            if (operationInfo != null) {
                arrayList.add(operationInfo.opt_name);
            }
        }
        int calculateTitlesWidth = tabLayout.calculateTitlesWidth(arrayList);
        int i = 15;
        int u = l.u(list);
        while (i >= 10 && (ScreenUtil.dip2px(i * 2) * u) + calculateTitlesWidth > ScreenUtil.getDisplayWidthV2(activity)) {
            i--;
        }
        return i;
    }
}
