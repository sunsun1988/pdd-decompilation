package com.xunmeng.pinduoduo.chat.mall.setting;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.chat.mall.setting.MallSettingResponse;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static final Map<Integer, List<String>> e = new LinkedHashMap();

    public static void d() {
        e.clear();
    }

    private static void f() {
        String str;
        if (AbTest.isTrue("ab_mall_chat_setting_test_6960", false)) {
            str = "{\"105\":[\"拒收商家消息\",\"要拒收该商家消息吗？\",\"拒收消息后，你仍可向商家发送消息，但不会再收到对方的消息\"],\"104\":[\"拒收优惠类消息\",\"要拒收优惠类消息吗？\",\"拒收优惠类消息后，你将不再收到商家促销活动、商品优惠类等消息提醒\"]}";
        } else {
            str = "{\"105\":[\"拒收商家消息\",\"要拒收该商家消息吗？\",\"拒收消息后，你仍可向商家发送消息，但不会再收到对方的消息\"]}";
        }
        String stringValue = AbTest.getStringValue("ab_mall_chat_setting_config_json_6960", str);
        if (!TextUtils.isEmpty(stringValue)) {
            try {
                e.putAll((Map) JSONFormatUtils.c(stringValue, new TypeToken<Map<Integer, List<String>>>() { // from class: com.xunmeng.pinduoduo.chat.mall.setting.MallChatSettingConsts$1
                }));
            } catch (Exception e2) {
                ThrowableExtension.printStackTrace(e2);
            }
        }
        PLog.logI("MallChatSettingConsts", "initData: " + JSONFormatUtils.toJson(e), "0");
    }

    private static void g() {
        if (e.isEmpty()) {
            f();
        }
    }

    public static ArrayList<MallSettingResponse.MallSettingData> a(String str) {
        g();
        Map<Integer, List<String>> map = e;
        ArrayList<MallSettingResponse.MallSettingData> arrayList = new ArrayList<>(com.xunmeng.pinduoduo.aop_defensor.l.M(map));
        for (Map.Entry<Integer, List<String>> entry : map.entrySet()) {
            MallSettingResponse.MallSettingData mallSettingData = new MallSettingResponse.MallSettingData();
            mallSettingData.setStateType(p.b(entry.getKey()));
            mallSettingData.setConvUid(str);
            arrayList.add(mallSettingData);
        }
        return arrayList;
    }

    public static List<String> b(int i) {
        g();
        return (List) com.xunmeng.pinduoduo.aop_defensor.l.h(e, Integer.valueOf(i));
    }

    public static com.google.gson.g c() {
        g();
        com.google.gson.g gVar = new com.google.gson.g();
        for (Integer num : e.keySet()) {
            gVar.b(Integer.valueOf(p.b(num)));
        }
        return gVar;
    }
}
