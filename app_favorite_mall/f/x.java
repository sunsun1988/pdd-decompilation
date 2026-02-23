package com.xunmeng.pinduoduo.app_favorite_mall.f;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.recommend_entrance.RecommendEntranceView;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class x {
    public static boolean a(View view, View view2, View view3, View view4, RecommendEntranceView recommendEntranceView, com.xunmeng.pinduoduo.app_favorite_mall.entity.a.a aVar, com.xunmeng.pinduoduo.app_favorite_mall.entity.v vVar, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        int a2 = com.xunmeng.pinduoduo.app_favorite_mall.widget.d.a(aVar, i2, z2, i);
        boolean z4 = (vVar == null || TextUtils.isEmpty(vVar.a()) || (a2 != 4 && a2 != 3)) ? false : true;
        boolean z5 = (vVar == null || TextUtils.isEmpty(vVar.a()) || a2 != 1) ? false : true;
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(view3, 8);
        if (!z4) {
            z3 = z;
        } else if (i2 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view3, 4);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view3, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
        }
        if (z5) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view3, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view4, 8);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view4, 0);
        }
        if (i2 == 0 && !z4) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view3, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
        if (!z4 && !z5) {
            recommendEntranceView.setVisibility(8);
        } else {
            recommendEntranceView.setVisibility(0);
            recommendEntranceView.d(vVar, aVar, i2, z2, i);
        }
        if ((aVar instanceof com.xunmeng.pinduoduo.app_favorite_mall.entity.a.b) && z4) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view3, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
        }
        if (z5 || z4) {
            return true;
        }
        return false;
    }

    public static void b(View view, View view2, View view3, TextView textView, View view4, String str, com.xunmeng.pinduoduo.app_favorite_mall.entity.a.a aVar, com.xunmeng.pinduoduo.app_favorite_mall.entity.v vVar, int i, int i2, boolean z) {
        int a2 = com.xunmeng.pinduoduo.app_favorite_mall.widget.d.a(aVar, i2, z, i);
        boolean z2 = (vVar == null || TextUtils.isEmpty(vVar.a()) || (a2 != 4 && a2 != 3)) ? false : true;
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view3, 8);
            textView.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view4, 8);
            if (z2) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
            }
        } else {
            textView.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view4, 4);
        }
        if (i2 == 0 && !z2) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view3, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
    }
}
