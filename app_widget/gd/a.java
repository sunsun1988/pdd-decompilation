package com.xunmeng.pinduoduo.app_widget.gd;

import android.appwidget.AppWidgetManager;
import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.apm.common.utils.g;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_widget.gd.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    private static class C0435a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f8017a = new a();
    }

    public synchronized JSONObject b(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3;
        new JSONObject();
        String f = g.f(com.xunmeng.pinduoduo.app_widget.stub.b.a().n());
        if (f != null && !TextUtils.isEmpty(f)) {
            jSONObject3 = new JSONObject(f);
        } else {
            jSONObject3 = new JSONObject();
        }
        jSONObject3.put("widget_type", str);
        if (jSONObject != null) {
            jSONObject3.put("guide_delivery_ext", jSONObject);
        }
        jSONObject3.put("condition_info", c());
        com.xunmeng.pinduoduo.app_widget.network.b.e(jSONObject3);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072jd", "0");
        return jSONObject3;
    }

    public static JSONObject c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (Build.VERSION.SDK_INT >= 26) {
            jSONObject.put("pin_support", AppWidgetManager.getInstance(NewBaseApplication.getContext()).isRequestPinAppWidgetSupported() ? 1 : 0);
        }
        return jSONObject;
    }

    public static a a() {
        return C0435a.f8017a;
    }
}
