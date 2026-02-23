package com.xunmeng.pinduoduo.home.base.util;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.home.base.entity.HomeBottomTab;
import com.xunmeng.pinduoduo.home.base.entity.HomeTabList;
import com.xunmeng.pinduoduo.home.base.entity.HomeTopTab;
import com.xunmeng.pinduoduo.home.base.skin.SkinConfig;
import com.xunmeng.pinduoduo.home.base.skin.SkinHomeBaseListConfig;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16368a;
    private static com.google.gson.k w;

    public static boolean b(List<HomeBottomTab> list, HomeBottomTab homeBottomTab) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, homeBottomTab}, null, f16368a, true, 22063);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            if (c((HomeBottomTab) V.next(), homeBottomTab)) {
                return true;
            }
        }
        return false;
    }

    public static boolean c(HomeBottomTab homeBottomTab, HomeBottomTab homeBottomTab2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homeBottomTab, homeBottomTab2}, null, f16368a, true, 22067);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return TextUtils.equals(homeBottomTab.link, homeBottomTab2.link);
    }

    public static com.google.gson.k d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16368a, true, 22068);
        if (c.f1422a) {
            return (com.google.gson.k) c.b;
        }
        if (w == null) {
            w = new com.google.gson.k();
        }
        return w;
    }

    public static HomeTopTab e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16368a, true, 22069);
        if (c.f1422a) {
            return (HomeTopTab) c.b;
        }
        HomeTopTab homeTopTab = new HomeTopTab();
        homeTopTab.id = "0";
        homeTopTab.opt_name = ImString.getString((int) R.string.app_home_base_default_home_tab_title);
        homeTopTab.setUrl("index.html");
        homeTopTab.setTabId("1");
        return homeTopTab;
    }

    public static List<HomeTopTab> f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f16368a, true, 22070);
        if (c.f1422a) {
            return (List) c.b;
        }
        return HomeDataUtil.getDefaultAllTopTabs();
    }

    public static boolean g(HomeTabList homeTabList, HomeTabList homeTabList2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homeTabList, homeTabList2}, null, f16368a, true, 22071);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (homeTabList != null && homeTabList2 != null) {
            SkinConfig skinConfig = homeTabList.top_skin;
            if (skinConfig == null && homeTabList2.top_skin == null) {
                return false;
            }
            if (skinConfig != null && skinConfig.equals(homeTabList2.top_skin)) {
                return false;
            }
        }
        return true;
    }

    public static boolean h(HomeTabList homeTabList, HomeTabList homeTabList2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homeTabList, homeTabList2}, null, f16368a, true, 22073);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return x(homeTabList, homeTabList2);
    }

    public static int i(List<HomeTopTab> list, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, str}, null, f16368a, true, 22076);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            for (int i = 0; i < u; i++) {
                HomeTopTab homeTopTab = (HomeTopTab) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                if (homeTopTab != null && TextUtils.equals(homeTopTab.id, str)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public static int j(List<HomeTopTab> list, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, str}, null, f16368a, true, 22077);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (list != null && !list.isEmpty() && !TextUtils.isEmpty(str)) {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            for (int i = 0; i < u; i++) {
                HomeTopTab homeTopTab = (HomeTopTab) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                if (homeTopTab != null && TextUtils.equals(homeTopTab.getTabId(), str)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public static boolean k(HomeTabList homeTabList, HomeTabList homeTabList2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homeTabList, homeTabList2}, null, f16368a, true, 22078);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (homeTabList != null && homeTabList2 != null) {
            SkinHomeBaseListConfig skinHomeBaseListConfig = homeTabList.home_screen_skin;
            if (skinHomeBaseListConfig == null && homeTabList2.home_screen_skin == null) {
                return false;
            }
            if (skinHomeBaseListConfig != null && skinHomeBaseListConfig.equals(homeTabList2.home_screen_skin)) {
                return false;
            }
        }
        return true;
    }

    public static boolean l(HomeTabList homeTabList, HomeTabList homeTabList2) {
        List<HomeBottomTab> list;
        int u;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homeTabList, homeTabList2}, null, f16368a, true, 22079);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (homeTabList == null || homeTabList2 == null || (list = homeTabList.bottom_tabs) == null) {
            return true;
        }
        List<HomeBottomTab> list2 = homeTabList2.bottom_tabs;
        if (list2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != com.xunmeng.pinduoduo.aop_defensor.l.u(list2)) {
            return true;
        }
        if (list2 == null) {
            u = 0;
        } else {
            u = com.xunmeng.pinduoduo.aop_defensor.l.u(list2);
        }
        for (int i = 0; i < u; i++) {
            if (!c((HomeBottomTab) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i), (HomeBottomTab) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, i))) {
                return true;
            }
        }
        return false;
    }

    public static boolean m(HomeTabList homeTabList, HomeTabList homeTabList2) {
        List<HomeBottomTab> list;
        int u;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homeTabList, homeTabList2}, null, f16368a, true, 22080);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (homeTabList == null || homeTabList2 == null || (list = homeTabList.bottom_tabs) == null) {
            return true;
        }
        List<HomeBottomTab> list2 = homeTabList2.bottom_tabs;
        if (list2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != com.xunmeng.pinduoduo.aop_defensor.l.u(list2)) {
            return true;
        }
        if (list2 == null) {
            u = 0;
        } else {
            u = com.xunmeng.pinduoduo.aop_defensor.l.u(list2);
        }
        for (int i = 0; i < u; i++) {
            if (((HomeBottomTab) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).group != ((HomeBottomTab) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, i)).group) {
                return true;
            }
        }
        return false;
    }

    public static boolean n(HomeTabList homeTabList) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homeTabList}, null, f16368a, true, 22083);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (homeTabList != null && homeTabList.bottom_tabs != null && com.xunmeng.pinduoduo.aop_defensor.l.u(homeTabList.bottom_tabs) > 0) {
            long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(homeTabList.bottom_tabs);
            while (V.hasNext()) {
                HomeBottomTab homeBottomTab = (HomeBottomTab) V.next();
                if (homeBottomTab.end_time > 0 && realLocalTimeV2 > homeBottomTab.end_time) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073GW\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", homeBottomTab.title, Long.valueOf(realLocalTimeV2), Long.valueOf(homeBottomTab.end_time));
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean o(HomeTabList homeTabList, HomeTabList homeTabList2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homeTabList, homeTabList2}, null, f16368a, true, 22086);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (homeTabList != null && homeTabList2 != null) {
            List<HomeBottomTab> list = homeTabList.bottom_tabs;
            SkinConfig skinConfig = homeTabList.bottom_skin;
            if (list != null && list.equals(homeTabList2.bottom_tabs) && skinConfig != null && skinConfig.equals(homeTabList2.bottom_skin)) {
                return false;
            }
        }
        return true;
    }

    public static boolean p(HomeTabList homeTabList, HomeTabList homeTabList2) {
        return homeTabList == null || homeTabList2 == null || homeTabList.skin_apply_mode != homeTabList2.skin_apply_mode;
    }

    public static boolean q(HomeTabList homeTabList, HomeTabList homeTabList2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homeTabList, homeTabList2}, null, f16368a, true, 22087);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!o(homeTabList, homeTabList2) && !g(homeTabList, homeTabList2) && !k(homeTabList, homeTabList2) && !p(homeTabList, homeTabList2)) {
            return false;
        }
        return true;
    }

    public static boolean r(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, null, f16368a, true, 22089);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (TextUtils.equals(str, str2)) {
                return true;
            }
            String path = r.a(y(str)).getPath();
            String path2 = r.a(y(str2)).getPath();
            if (path != null && path2 != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.R(path, path2);
            }
        }
        return false;
    }

    public static void s(List<HomeBottomTab> list) {
        String str;
        if (com.android.efix.d.c(new Object[]{list}, null, f16368a, true, 22090).f1422a || list == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
        while (V.hasNext()) {
            HomeBottomTab homeBottomTab = (HomeBottomTab) V.next();
            if (homeBottomTab != null && !TextUtils.isEmpty(homeBottomTab.link) && !arrayList.contains(homeBottomTab.link)) {
                arrayList.add(homeBottomTab.link);
            } else {
                if (homeBottomTab == null) {
                    str = "tab null";
                } else {
                    str = "tab " + homeBottomTab.group + homeBottomTab.title;
                }
                com.xunmeng.pinduoduo.home.base.g.a.a(211, "invalid tab", str);
                V.remove();
            }
        }
    }

    public static void t(HomeTabList homeTabList) {
        List<HomeTopTab> allTopOpts;
        String str;
        boolean z = false;
        if (!com.android.efix.d.c(new Object[]{homeTabList}, null, f16368a, true, 22095).f1422a && homeTabList != null && (allTopOpts = homeTabList.getAllTopOpts()) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(allTopOpts);
            while (V.hasNext()) {
                HomeTopTab homeTopTab = (HomeTopTab) V.next();
                if (!u(homeTopTab)) {
                    V.remove();
                    if (homeTopTab == null) {
                        str = "tab null";
                    } else {
                        str = "tab " + homeTopTab.id + homeTopTab.opt_name;
                    }
                    com.xunmeng.pinduoduo.home.base.g.a.a(211, "invalid tab", str);
                } else if (!z && TextUtils.equals(homeTopTab.getUrl(), "index.html")) {
                    z = true;
                }
            }
            if (!z) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073H4", "0");
                com.xunmeng.pinduoduo.home.base.g.a.a(210, "removeInvalidTopTabs", null);
                homeTabList.setAllTopOpts(null);
            }
        }
    }

    public static boolean u(HomeTopTab homeTopTab) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homeTopTab}, null, f16368a, true, 22096);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (homeTopTab == null || TextUtils.isEmpty(homeTopTab.getTabId()) || (TextUtils.isEmpty(homeTopTab.opt_name) && (TextUtils.isEmpty(homeTopTab.getImage()) || TextUtils.isEmpty(homeTopTab.getSelectedImage())))) {
            return false;
        }
        String tabId = homeTopTab.getTabId();
        if (homeTopTab.isExpired()) {
            return false;
        }
        return TextUtils.equals(tabId, "1") ? TextUtils.equals(homeTopTab.getUrl(), "index.html") && TextUtils.equals(homeTopTab.id, "0") : TextUtils.equals(tabId, "2") ? (TextUtils.isEmpty(homeTopTab.id) || TextUtils.isEmpty(homeTopTab.opt_name)) ? false : true : (TextUtils.isEmpty(homeTopTab.opt_name) && TextUtils.isEmpty(homeTopTab.getUrl())) ? false : true;
    }

    public static BitmapDrawable v(Bitmap bitmap) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bitmap}, null, f16368a, true, 22097);
        if (c.f1422a) {
            return (BitmapDrawable) c.b;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = width;
        int displayDensity = (int) ((ScreenUtil.getDisplayDensity() * f) / 3.0f);
        float f2 = height;
        int displayDensity2 = (int) ((ScreenUtil.getDisplayDensity() * f2) / 3.0f);
        if (width > 0 && height > 0 && displayDensity > 0 && displayDensity2 > 0) {
            float f3 = displayDensity / f;
            float f4 = displayDensity2 / f2;
            Matrix matrix = new Matrix();
            matrix.postScale(f3, f4);
            return new BitmapDrawable(NewBaseApplication.getContext().getResources(), Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true));
        }
        return new BitmapDrawable(NewBaseApplication.getContext().getResources(), bitmap);
    }

    private static boolean x(HomeTabList homeTabList, HomeTabList homeTabList2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homeTabList, homeTabList2}, null, f16368a, true, 22075);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (homeTabList == null || homeTabList2 == null) {
            return true;
        }
        List<HomeTopTab> allTopOpts = homeTabList.getAllTopOpts();
        List<HomeTopTab> allTopOpts2 = homeTabList2.getAllTopOpts();
        if (allTopOpts == null) {
            if (allTopOpts2 == null) {
                return false;
            }
            return true;
        }
        return !allTopOpts.equals(allTopOpts2);
    }

    private static String y(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f16368a, true, 22088);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!TextUtils.isEmpty(str) && !com.xunmeng.pinduoduo.api_router.interfaces.c.a(str, "http://") && !com.xunmeng.pinduoduo.api_router.interfaces.c.a(str, "https://")) {
            if (str.startsWith("/")) {
                return "pinduoduo://com.xunmeng.pinduoduo" + str;
            }
            return "pinduoduo://com.xunmeng.pinduoduo/" + str;
        }
        return str;
    }
}
