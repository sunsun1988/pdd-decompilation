package com.xunmeng.pinduoduo.market_ad_common.b;

import android.text.TextUtils;
import android.text.format.DateUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static String c = "MRS.AdEventRecord";
    private static com.xunmeng.pinduoduo.mmkv.a d;

    public static boolean a() {
        return AbTest.isTrue("ab_ls_new_event_record_6960", true);
    }

    public static void b(int i, boolean z) {
        String str = com.xunmeng.pinduoduo.market_ad_common.c.c.f18049a;
        Logger.logI(str, "event cnt try record  ,  occasion:" + i + " is internel call " + z, "0");
        if (!z) {
            com.xunmeng.pinduoduo.market_ad_common.tracker.a.m("1");
        }
        JSONObject g = g();
        long currentTimeMillis = System.currentTimeMillis();
        if (g == null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("ls_card_event_last_ts", currentTimeMillis);
                jSONObject.put(String.valueOf(i), 1);
            } catch (JSONException e) {
                Logger.e(com.xunmeng.pinduoduo.market_ad_common.c.c.f18049a, e);
            }
            f(jSONObject);
        } else if (DateUtils.isToday(g.optLong("ls_card_event_last_ts"))) {
            int optInt = g.optInt(String.valueOf(i), 0);
            try {
                g.put("ls_card_event_last_ts", currentTimeMillis);
                g.put(String.valueOf(i), optInt + 1);
            } catch (JSONException e2) {
                ThrowableExtension.printStackTrace(e2);
            }
            f(g);
        } else {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("ls_card_event_last_ts", currentTimeMillis);
                jSONObject2.put(String.valueOf(i), 1);
            } catch (JSONException e3) {
                Logger.e(com.xunmeng.pinduoduo.market_ad_common.c.c.f18049a, e3);
            }
            f(jSONObject2);
        }
    }

    private static com.xunmeng.pinduoduo.mmkv.a e() {
        if (d == null) {
            d = new MMKVCompat.a(MMKVModuleSource.CS, "red_pack_lock_screen").e().a(MMKVCompat.ProcessMode.multiProcess).f();
        }
        return d;
    }

    private static void f(JSONObject jSONObject) {
        String str = com.xunmeng.pinduoduo.market_ad_common.c.c.f18049a;
        Logger.logI(str, "event cnt save ,  jsonObject:" + jSONObject, "0");
        e().putString("ls_card_event_record", jSONObject.toString());
    }

    private static JSONObject g() {
        String string = e().getString("ls_card_event_record", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(string)) {
            try {
                String str = com.xunmeng.pinduoduo.market_ad_common.c.c.f18049a;
                Logger.logI(str, "get event cnt records,  json:" + string, "0");
                return new JSONObject(string);
            } catch (Throwable th) {
                Logger.e(com.xunmeng.pinduoduo.market_ad_common.c.c.f18049a, th);
            }
        }
        return null;
    }
}
