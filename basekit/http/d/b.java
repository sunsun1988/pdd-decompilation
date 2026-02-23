package com.xunmeng.pinduoduo.basekit.http.d;

import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static String a(String str, String str2) {
        JSONObject jSONObject;
        Object obj;
        int b;
        String simpleName;
        try {
            jSONObject = new JSONObject(str2);
            obj = jSONObject.get("server_time");
            b = b(obj);
        } catch (JSONException e) {
            PLog.logI("ServerTimeUtils", "url:%s, e:%s", "0", str, e.toString());
        } catch (Exception e2) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072LD\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, Log.getStackTraceString(e2), str2);
        }
        if (-1 == b) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00072KZ\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", str, Integer.valueOf(b), str2);
            return str2;
        }
        TimeStamp.getRealLocalTime();
        long longValue = TimeStamp.getRealLocalTime().longValue();
        long j = 1000;
        if (1 == b) {
            longValue /= 1000;
        } else {
            if (3 != b) {
                if (4 == b) {
                    j = 1000000;
                }
            }
            longValue *= j;
        }
        if (obj instanceof String) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072L0\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", str, Long.valueOf(longValue), (String) obj);
            jSONObject.put("server_time", com.pushsdk.a.d + longValue);
        } else {
            if (!(obj instanceof Long) && !(obj instanceof Integer)) {
                Object[] objArr = new Object[3];
                objArr[0] = str;
                objArr[1] = str2;
                if (obj == null) {
                    simpleName = "null";
                } else {
                    simpleName = obj.getClass().getSimpleName();
                }
                objArr[2] = simpleName;
                PLog.logW(com.pushsdk.a.d, "\u0005\u00072Lw\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Lv\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", str, Long.valueOf(longValue), com.pushsdk.a.d + obj);
            jSONObject.put("server_time", longValue);
        }
        str2 = jSONObject.toString();
        if (str2 == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072LE\u0005\u0007%s", "0", str);
            return com.pushsdk.a.d;
        }
        return str2;
    }

    private static int b(Object obj) {
        int m;
        if (!(obj instanceof Long) && !(obj instanceof Integer)) {
            if (obj instanceof String) {
                m = l.m(l.l((String) obj));
            } else {
                m = -1;
            }
        } else {
            m = l.m(obj.toString());
        }
        if (m > 0 && m < 11) {
            return 1;
        }
        if (11 <= m && m < 14) {
            return 2;
        }
        if (14 <= m && m < 17) {
            return 3;
        }
        if (17 > m || m >= 20) {
            return -1;
        }
        return 4;
    }
}
