package com.xunmeng.pinduoduo.market_ad_common.c;

import android.text.TextUtils;
import android.text.format.DateUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.market_ad_common.tracker.f;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static com.xunmeng.pinduoduo.mmkv.a h;

    public static void a(String str, String str2, JSONObject jSONObject, long j) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("resource_type", str);
            jSONObject2.put("ack_id", str2);
            jSONObject2.put("server_time", j);
            jSONObject2.put("ack_info", jSONObject);
            jSONObject2.put("display_time", TimeStamp.getRealLocalTime());
            Logger.logI("MRS.ImprRecordHelper", "put impr record: " + jSONObject2, "0");
            i().putString(str2, jSONObject2.toString());
            f.a().c(str2, str);
        } catch (Exception e) {
            Logger.e("MRS.ImprRecordHelper", e);
        }
    }

    public static void b(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    c(jSONArray.getString(i));
                } catch (Exception e) {
                    Logger.e("MRS.ImprRecordHelper", e);
                }
            }
        }
    }

    public static void c(String str) {
        Logger.logI("MRS.ImprRecordHelper", "remove impr record: " + str, "0");
        i().remove(str);
    }

    public static JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        String[] i = i().i();
        if (i != null && i.length != 0) {
            for (String str : i) {
                try {
                    JSONObject a2 = com.xunmeng.pinduoduo.market_ad_common.util.c.a(i().b(str));
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject optJSONObject = a2.optJSONObject("ack_info");
                    long optLong = a2.optLong("display_time");
                    jSONObject2.put("ack_info", optJSONObject);
                    jSONObject2.put("display_time", optLong);
                    jSONObject.put(str, jSONObject2);
                } catch (Exception e) {
                    Logger.e("MRS.ImprRecordHelper", "getDisplayData exception: ", e);
                }
            }
        }
        return jSONObject;
    }

    public static int[] e() {
        String[] i;
        int[] iArr = {0, 0};
        try {
            i = i().i();
        } catch (Exception e) {
            Logger.e("MRS.ImprRecordHelper", e);
        }
        if (i != null && i.length != 0) {
            for (String str : i) {
                JSONObject a2 = com.xunmeng.pinduoduo.market_ad_common.util.c.a(i().b(str));
                if (DateUtil.isToday(a2.optLong("display_time"))) {
                    if (TextUtils.equals(a2.optString("resource_type"), "ares")) {
                        iArr[0] = iArr[0] + 1;
                    } else if (TextUtils.equals(a2.optString("resource_type"), "bres")) {
                        iArr[1] = iArr[1] + 1;
                    }
                }
            }
            return iArr;
        }
        return iArr;
    }

    public static boolean f(String str) {
        String[] i;
        int i2;
        JSONObject a2;
        int g = g(str);
        Logger.logI("MRS.ImprRecordHelper", "resourceType = " + str + ", quota = " + g, "0");
        if (!com.aimi.android.common.build.a.f883a && !com.xunmeng.pinduoduo.bridge.a.e() && (i = i().i()) != null && i.length != 0) {
            Logger.logI("MRS.ImprRecordHelper", "current system time: " + System.currentTimeMillis(), "0");
            int length = i.length;
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4 = i2 + 1) {
                String str2 = i[i4];
                try {
                    a2 = com.xunmeng.pinduoduo.market_ad_common.util.c.a(i().b(str2));
                    StringBuilder sb = new StringBuilder();
                    sb.append("mmkv key info: ");
                    sb.append(str2);
                    sb.append("#");
                    sb.append(a2.optString("resource_type"));
                    sb.append("#");
                    i2 = i4;
                    try {
                        sb.append(a2.optLong("display_time"));
                        Logger.logI("MRS.ImprRecordHelper", sb.toString(), "0");
                    } catch (Exception e) {
                        e = e;
                        Logger.e("MRS.ImprRecordHelper", "allowToShow exception: ", e);
                    }
                } catch (Exception e2) {
                    e = e2;
                    i2 = i4;
                }
                if (TextUtils.equals(a2.optString("resource_type"), str) && DateUtils.isToday(a2.optLong("display_time")) && (i3 = i3 + 1) >= g) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Wu", "0");
                    return false;
                }
                try {
                    if (TimeStamp.getRealLocalTime().longValue() - a2.optLong("display_time") > 2592000000L) {
                        Logger.logI("MRS.ImprRecordHelper", "remove impr record when quota filter: " + str2, "0");
                        c(str2);
                    }
                } catch (Exception e3) {
                    e = e3;
                    Logger.e("MRS.ImprRecordHelper", "allowToShow exception: ", e);
                }
            }
            return true;
        }
        return true;
    }

    public static int g(String str) {
        try {
            return com.xunmeng.pinduoduo.market_ad_common.util.c.a(com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_lfs_config_resource_a_quota_6620", com.pushsdk.a.d)).optInt(str, 1);
        } catch (Exception e) {
            Logger.e("MRS.ImprRecordHelper", e);
            return 1;
        }
    }

    private static com.xunmeng.pinduoduo.mmkv.a i() {
        if (h == null) {
            h = new MMKVCompat.a(MMKVModuleSource.CS, "IMPR_RECORD_HELPER_MMKV").f();
        }
        return h;
    }
}
