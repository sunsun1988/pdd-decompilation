package com.xunmeng.pinduoduo.apm.crash.a;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static String a(int i) {
        if (i == 1) {
            return "crash";
        }
        if (i == 2) {
            return "anr";
        }
        if (i == 3) {
            return "wrong";
        }
        if (i == 4) {
            return "xlog";
        }
        return com.pushsdk.a.d;
    }

    public static String e(String str) {
        String[] strArr = {"ant", "titan", "support", "damon", "dexopt", "lifecycle"};
        for (int i = 0; i < 6; i++) {
            String str2 = strArr[i];
            if (str.contains(str2)) {
                return str2;
            }
        }
        return "main";
    }

    public static boolean c(int i, long j, long j2, int i2, String str) {
        long j3;
        String a2 = a(i);
        SharedPreferences x = com.xunmeng.pinduoduo.apm.common.c.h().x();
        long j4 = x.getLong("last_" + a2 + "_time_562", 0L);
        String Q = l.Q(x, "last_" + a2 + "_md5_570", com.pushsdk.a.d);
        if (l.R(Q, str)) {
            j3 = 20 * j2;
        } else {
            j3 = j2;
        }
        if (j - j4 < j3) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Extra.Utils", "canUploadFrequent upload too frequent.");
            return false;
        }
        String Q2 = l.Q(x, "previous_" + a2 + "_count_570", com.pushsdk.a.d);
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Extra.Utils", i + " : happenTime: " + j + " lastHappenTime: " + j4 + " md5: " + str + " lastMd5: " + Q + " previousCount: " + Q2);
        if (TextUtils.isEmpty(Q2)) {
            return true;
        }
        try {
            JSONObject a3 = k.a(Q2);
            if (a3 == null) {
                return true;
            }
            String a4 = com.xunmeng.pinduoduo.apm.common.utils.b.a();
            if (!a3.has(a4)) {
                return true;
            }
            if (a3.getInt(a4) >= i2) {
                return false;
            }
            return true;
        } catch (JSONException e) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Extra.Utils", com.pushsdk.a.d, e);
            return true;
        }
    }

    public static void d(int i, long j, String str) {
        String a2 = a(i);
        try {
            SharedPreferences x = com.xunmeng.pinduoduo.apm.common.c.h().x();
            SharedPreferences.Editor edit = x.edit();
            edit.putLong("last_" + a2 + "_time_562", j);
            edit.putString("last_" + a2 + "_md5_570", str);
            String str2 = "previous_" + a2 + "_count_570";
            String string = x.getString(str2, com.pushsdk.a.d);
            JSONObject jSONObject = null;
            if (!TextUtils.isEmpty(string)) {
                jSONObject = new JSONObject(string);
            }
            String a3 = com.xunmeng.pinduoduo.apm.common.utils.b.a();
            if (jSONObject != null && jSONObject.has(a3)) {
                jSONObject.put(a3, jSONObject.getInt(a3) + 1);
            } else {
                jSONObject = new JSONObject();
                jSONObject.put(a3, 1);
            }
            edit.putString(str2, jSONObject.toString()).commit();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Extra.Utils", com.pushsdk.a.d, e);
        }
    }

    public static boolean b(int i, long j, String str) {
        return c(i, j, com.xunmeng.pinduoduo.apm.crash.core.a.l().p().b(i), com.xunmeng.pinduoduo.apm.crash.core.a.l().p().a(i), str);
    }
}
