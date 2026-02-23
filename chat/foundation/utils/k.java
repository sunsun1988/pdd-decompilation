package com.xunmeng.pinduoduo.chat.foundation.utils;

import android.util.Log;
import com.tencent.mars.xlog.PLog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k {
    public static List<String> a() {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray c = com.xunmeng.pinduoduo.aop_defensor.k.c(com.xunmeng.pinduoduo.apollo.a.l().y("chat.host_whitelist_v2", "[\"yangkeduo.com\",\"pinduoduo.com\", \"consumer.huawei.com/cn/support\"]"));
            if (c.length() > 0) {
                for (int i = 0; i < c.length(); i++) {
                    arrayList.add(c.get(i).toString());
                }
            }
        } catch (JSONException e) {
            PLog.logE("PDD.ChatConfigCenterHelper", "getHostList json error: " + Log.getStackTraceString(e), "0");
        }
        return arrayList;
    }

    public static List<String> b() {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray c = com.xunmeng.pinduoduo.aop_defensor.k.c(com.xunmeng.pinduoduo.apollo.a.l().y("chat.link_host_white_list", "[\"yangkeduo.com\", \"pinduoduo.com\", \"hutaojie.com\"]"));
            if (c.length() > 0) {
                for (int i = 0; i < c.length(); i++) {
                    arrayList.add(c.get(i).toString());
                }
            }
        } catch (JSONException e) {
            PLog.logE("PDD.ChatConfigCenterHelper", "get white host list json error: " + Log.getStackTraceString(e), "0");
        }
        return arrayList;
    }
}
