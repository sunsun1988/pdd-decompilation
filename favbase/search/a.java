package com.xunmeng.pinduoduo.favbase.search;

import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.favbase.model.FavViewModel;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static Map<String, FavListModel> c = new HashMap();
    private static Map<String, FavViewModel> d = new HashMap();

    public static void a(String str, FavListModel favListModel) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(c, str, favListModel);
    }

    public static void b(String str, FavViewModel favViewModel) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(d, str, favViewModel);
    }
}
