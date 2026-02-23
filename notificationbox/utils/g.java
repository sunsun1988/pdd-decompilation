package com.xunmeng.pinduoduo.notificationbox.utils;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    public static void a(long j, boolean z, CMTCallback cMTCallback) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tag_id", j);
            jSONObject.put("is_close", z);
            jSONObject.put("model", DeviceUtil.getPhoneModel());
            jSONObject.put("manufacture", Build.MANUFACTURER);
            HttpCall.get().method("POST").url(h.e()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
        } catch (JSONException e) {
            PLog.e("MsgHttpCall", "updateTagStatus", e);
        }
    }

    public static void d(List<String> list, CMTCallback cMTCallback) {
        if (list != null && l.u(list) != 0) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                for (String str : list) {
                    jSONArray.put(str);
                }
                jSONObject.put("cid_list", jSONArray);
                HttpCall.Builder method = HttpCall.get().method("POST");
                method.url(h.a() + "/api/winnie/message_box/message/delete/batch").header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(cMTCallback).build().execute();
            } catch (Exception e) {
                PLog.e("MsgHttpCall", "removeMsgOnServer", e);
            }
        }
    }

    public static void b(CMTCallback cMTCallback) {
        HttpCall.get().method("POST").url(h.d()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
    }

    public static void c(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cid", str);
            HttpCall.Builder method = HttpCall.get().method("POST");
            method.url(h.a() + "/api/flow/winnie/message_box/message/delete").params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<Object>() { // from class: com.xunmeng.pinduoduo.notificationbox.utils.g.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                public void onResponseSuccess(int i, Object obj) {
                    if (obj != null) {
                        PLog.logW(com.pushsdk.a.d, "\u0005\u00074dW\u0005\u0007%s\u0005\u0007%s", "0", obj.toString(), str);
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    super.onFailure(exc);
                    PLog.logW(com.pushsdk.a.d, "\u0005\u00074e8\u0005\u0007%s\u0005\u0007%s", "0", Log.getStackTraceString(exc), str);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    super.onResponseError(i, httpError);
                    PLog.logW(com.pushsdk.a.d, "\u0005\u00074e7\u0005\u0007%s", "0", str);
                }
            }).build().execute();
        } catch (Exception e) {
            PLog.e("MsgHttpCall", "removeMsgOnServer", e);
        }
    }

    public static void e(String str, long j, int i, CMTCallback cMTCallback) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mall_id", j);
            jSONObject.put("order_sn", str);
            jSONObject.put("text_type", i);
            jSONObject.put("anti_content", f());
            jSONObject.put("login_app_id", com.xunmeng.pinduoduo.api_login.b.a.a().b().l());
            HttpCall.Builder method = HttpCall.get().method("POST");
            method.url(h.a() + "/api/fission/functions/app-chat/order-receipt").header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(cMTCallback).build().execute();
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    private static String f() {
        try {
            return com.xunmeng.pinduoduo.secure_interface.d.a().g(NewBaseApplication.getContext(), Long.valueOf(TimeStamp.getRealLocalTimeV2()));
        } catch (Throwable unused) {
            return com.pushsdk.a.d;
        }
    }
}
