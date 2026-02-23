package com.xunmeng.pinduoduo.secure;

import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20551a = null;
    private static String e = "";

    private static String f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20551a, true, 11873);
        if (c.f1422a) {
            return (String) c.b;
        }
        String b = s.d().b("pref_key_uuid");
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        String uuid = UUID.randomUUID().toString();
        s.d().putString("pref_key_uuid", uuid);
        return uuid;
    }

    private static void g(JSONArray jSONArray, String str, String str2) {
        if (com.android.efix.d.c(new Object[]{jSONArray, str, str2}, null, f20551a, true, 11877).f1422a) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.xunmeng.pdd_av_foundation.pddimagekit_android.utils.k.f4219a, str);
            jSONObject.put("v", str2);
            jSONObject.put("t", TimeStamp.getRealLocalTimeV2() / 1000);
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x019f A[Catch: Exception -> 0x0206, TRY_ENTER, TryCatch #1 {Exception -> 0x0206, blocks: (B:8:0x0035, B:10:0x0051, B:15:0x00cb, B:17:0x00d5, B:19:0x00e4, B:21:0x00e9, B:23:0x00ef, B:25:0x0105, B:29:0x015b, B:31:0x016a, B:36:0x0174, B:38:0x018f, B:40:0x0195, B:41:0x0197, B:44:0x019f, B:46:0x01ae, B:48:0x01ba, B:49:0x01cc, B:51:0x01d8, B:52:0x01e1, B:45:0x01a3, B:24:0x0103, B:18:0x00dc), top: B:58:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01a3 A[Catch: Exception -> 0x0206, TryCatch #1 {Exception -> 0x0206, blocks: (B:8:0x0035, B:10:0x0051, B:15:0x00cb, B:17:0x00d5, B:19:0x00e4, B:21:0x00e9, B:23:0x00ef, B:25:0x0105, B:29:0x015b, B:31:0x016a, B:36:0x0174, B:38:0x018f, B:40:0x0195, B:41:0x0197, B:44:0x019f, B:46:0x01ae, B:48:0x01ba, B:49:0x01cc, B:51:0x01d8, B:52:0x01e1, B:45:0x01a3, B:24:0x0103, B:18:0x00dc), top: B:58:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ba A[Catch: Exception -> 0x0206, TryCatch #1 {Exception -> 0x0206, blocks: (B:8:0x0035, B:10:0x0051, B:15:0x00cb, B:17:0x00d5, B:19:0x00e4, B:21:0x00e9, B:23:0x00ef, B:25:0x0105, B:29:0x015b, B:31:0x016a, B:36:0x0174, B:38:0x018f, B:40:0x0195, B:41:0x0197, B:44:0x019f, B:46:0x01ae, B:48:0x01ba, B:49:0x01cc, B:51:0x01d8, B:52:0x01e1, B:45:0x01a3, B:24:0x0103, B:18:0x00dc), top: B:58:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d8 A[Catch: Exception -> 0x0206, TryCatch #1 {Exception -> 0x0206, blocks: (B:8:0x0035, B:10:0x0051, B:15:0x00cb, B:17:0x00d5, B:19:0x00e4, B:21:0x00e9, B:23:0x00ef, B:25:0x0105, B:29:0x015b, B:31:0x016a, B:36:0x0174, B:38:0x018f, B:40:0x0195, B:41:0x0197, B:44:0x019f, B:46:0x01ae, B:48:0x01ba, B:49:0x01cc, B:51:0x01d8, B:52:0x01e1, B:45:0x01a3, B:24:0x0103, B:18:0x00dc), top: B:58:0x0035 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map<java.lang.String, java.lang.String> b(int r12, boolean r13, java.util.Map<java.lang.String, java.lang.String> r14) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.secure.p.b(int, boolean, java.util.Map):java.util.Map");
    }

    public static void c() {
        if (com.android.efix.d.c(new Object[0], null, f20551a, true, 11875).f1422a || AbTest.instance().isFlowControl("ab_close_stat_personal_6560", false)) {
            return;
        }
        String b = s.f().b("device_count");
        try {
            JSONArray jSONArray = new JSONArray();
            if (!TextUtils.isEmpty(b)) {
                jSONArray = new JSONArray(b);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074N7\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(jSONArray.length()), Integer.valueOf(b.length()));
            if (jSONArray.length() > 1000) {
                if (Build.VERSION.SDK_INT >= 19) {
                    for (int i = 0; i < 7; i++) {
                        jSONArray.remove(0);
                    }
                } else {
                    jSONArray = new JSONArray();
                }
            }
            g(jSONArray, "brand", com.pushsdk.a.d + Build.BRAND);
            g(jSONArray, "model", com.pushsdk.a.d + Build.MODEL);
            g(jSONArray, "system_version", com.pushsdk.a.d + Build.VERSION.RELEASE);
            DisplayMetrics displayMetrics = NewBaseApplication.getContext().getResources().getDisplayMetrics();
            g(jSONArray, "screen_size", String.format("%s*%s", Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels)));
            TelephonyManager telephonyManager = (TelephonyManager) NewBaseApplication.getContext().getSystemService("phone");
            if (telephonyManager != null) {
                g(jSONArray, "carrier", telephonyManager.getSimOperatorName());
            }
            g(jSONArray, "network", com.pushsdk.a.d + com.xunmeng.basiccomponent.connectivity.a.f.w());
            g(jSONArray, "oaid", e);
            String jSONArray2 = jSONArray.toString();
            s.f().o("device_count", jSONArray2);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074N8\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(jSONArray.length()), Integer.valueOf(jSONArray2.length()));
        } catch (Exception e2) {
            Logger.logE("Pdd.InfoCollect.LocalInfoCollect", "err:" + e2, "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(long[] jArr) {
        if (jArr != null && jArr.length == 3) {
            String h = com.xunmeng.pinduoduo.aop_defensor.h.h("%s:%s:%s", Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.c(jArr, 0)), Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.c(jArr, 1)), Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.c(jArr, 2)));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074NA\u0005\u0007%s", "0", h);
            com.xunmeng.pinduoduo.secure.d.d.c("app_size_info", h);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Nr", "0");
    }
}
