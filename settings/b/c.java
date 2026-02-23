package com.xunmeng.pinduoduo.settings.b;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.settings.entity.SettingData;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private static String d = "enable_activity_message";
    private static String e = "app_viewed_version_code";
    private static String f = "setting_item_cache";

    public static void a() {
        com.xunmeng.pinduoduo.ag.a.f("app_setting", "Personal").remove(e);
    }

    public static void c(SettingData settingData) {
        if (settingData != null && com.aimi.android.common.auth.b.K() && l.v(settingData.getItemDataList()) > 0) {
            com.xunmeng.pinduoduo.ag.a.f("app_setting", "Personal").putString(f + "_" + com.aimi.android.common.auth.b.g(), JSONFormatUtils.toJson(settingData));
        }
    }

    public static SettingData b() {
        if (com.aimi.android.common.auth.b.K()) {
            String b = com.xunmeng.pinduoduo.ag.a.f("app_setting", "Personal").b(f + "_" + com.aimi.android.common.auth.b.g());
            if (!TextUtils.isEmpty(b)) {
                return (SettingData) JSONFormatUtils.fromJson(b, SettingData.class);
            }
            return null;
        }
        return null;
    }
}
