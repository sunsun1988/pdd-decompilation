package com.xunmeng.pinduoduo.app_favorite_mall.f;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ab {
    public static void a(FavoriteMallInfo favoriteMallInfo, List<FavoriteMallInfo> list) {
        if (list != null && !list.isEmpty()) {
            String str = null;
            if (favoriteMallInfo != null) {
                str = favoriteMallInfo.getStatDate();
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0) != null) {
                ((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).setEnableShowStatDate(!TextUtils.equals(str, ((FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getStatDate()));
            }
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            for (int i = 1; i < u; i++) {
                FavoriteMallInfo favoriteMallInfo2 = (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i - 1);
                FavoriteMallInfo favoriteMallInfo3 = (FavoriteMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                if (favoriteMallInfo2 != null && favoriteMallInfo3 != null) {
                    if (!TextUtils.equals(favoriteMallInfo2.getStatDate(), favoriteMallInfo3.getStatDate())) {
                        favoriteMallInfo3.setEnableShowStatDate(true);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public static void b(Set<String> set, List<FavoriteMallInfo> list) {
        if (set == null) {
            return;
        }
        for (String str : set) {
            c(str, list);
        }
    }

    public static void c(String str, List<FavoriteMallInfo> list) {
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                if (TextUtils.equals(((FavoriteMallInfo) V.next()).getPublisherId(), str)) {
                    V.remove();
                }
            }
        }
    }
}
