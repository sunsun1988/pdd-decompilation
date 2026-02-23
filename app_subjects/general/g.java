package com.xunmeng.pinduoduo.app_subjects.general;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_subjects.entity.TabListApi;
import com.xunmeng.pinduoduo.app_subjects.entity.TabTopInfo;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g {
    public static boolean c(int i) {
        if (i == 3) {
            return true;
        }
        return false;
    }

    public static TabTopInfo a(TabTopInfo tabTopInfo) {
        if (tabTopInfo == null) {
            tabTopInfo = new TabTopInfo();
        }
        tabTopInfo.tab_height = 40;
        tabTopInfo.text_color = "#151516";
        tabTopInfo.text_selected_color = "#151516";
        tabTopInfo.name_font = 0;
        tabTopInfo.image_url = com.pushsdk.a.d;
        tabTopInfo.image_selected_url = ImString.get(R.string.app_subjects_brand_on_sale_indicator);
        tabTopInfo.theme_color = "#ffffff";
        tabTopInfo.divider_color = "#ffffff";
        tabTopInfo.status_bar_color = 1;
        tabTopInfo.navigation_bar_title_color = "#151516";
        tabTopInfo.item_color = "#58595b";
        return tabTopInfo;
    }

    public static TabTopInfo b() {
        TabTopInfo tabTopInfo = new TabTopInfo();
        tabTopInfo.tab_height = 40;
        tabTopInfo.style_type = -1;
        tabTopInfo.text_color = "#151516";
        tabTopInfo.text_selected_color = "#e02e24";
        tabTopInfo.name_font = 0;
        tabTopInfo.image_url = com.pushsdk.a.d;
        tabTopInfo.image_selected_url = com.pushsdk.a.d;
        tabTopInfo.theme_color = "#ffffff";
        tabTopInfo.divider_color = "#e0e0e0";
        tabTopInfo.status_bar_color = 1;
        tabTopInfo.navigation_bar_title_color = "#151516";
        tabTopInfo.item_color = "#58595b";
        return tabTopInfo;
    }

    public static boolean d(int i) {
        if (i >= 0 && i <= 3) {
            return true;
        }
        return false;
    }

    public static boolean e(TabListApi tabListApi) {
        if (tabListApi != null && tabListApi.tab_list != null && l.u(tabListApi.tab_list) > 0 && tabListApi.getTabList() != null && l.u(tabListApi.getTabList()) > 0) {
            return true;
        }
        return false;
    }

    public static String f(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str)) {
            String str4 = "?";
            if (str.contains("?")) {
                str4 = "&";
            }
            return str + str4 + (str2 + "=" + str3);
        }
        return str;
    }
}
