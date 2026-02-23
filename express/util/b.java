package com.xunmeng.pinduoduo.express.util;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.api_widget.interfaces.ICcGdService;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private final ICcGdService c = (ICcGdService) Router.build("cc_gd_service").getGlobalService(ICcGdService.class);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.express.util.b$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.api_widget.interfaces.a {
        final /* synthetic */ Context b;
        final /* synthetic */ JSONObject c;
        final /* synthetic */ JSONObject d;

        AnonymousClass1(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
            this.b = context;
            this.c = jSONObject;
            this.d = jSONObject2;
        }

        @Override // com.xunmeng.pinduoduo.api_widget.interfaces.a
        public void a(int i, JSONObject jSONObject) {
            Logger.logI("ExpressChannelCUtils", "outExtras: " + jSONObject, "0");
            if (i == 0) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073kS", "0");
                String optString = jSONObject.optString("cc_gd_trans_out");
                if (TextUtils.isEmpty(optString)) {
                    b.this.b(this.b, null, this.c, this.d);
                    return;
                }
                try {
                    final JSONObject jSONObject2 = new JSONObject(optString);
                    final int optInt = jSONObject2.optInt("popStyle");
                    jSONObject2.put("hasStart", false);
                    if (optInt == 1) {
                        b.this.b(this.b, jSONObject2, this.c, this.d);
                    } else if (optInt == 2 || optInt == 3) {
                        ThreadPool.getInstance().getMainHandler(ThreadBiz.Order).post("ExpressChannelCUtils#checkAndStart", new Runnable() { // from class: com.xunmeng.pinduoduo.express.util.b.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                String str;
                                String str2;
                                int i2 = optInt;
                                if (i2 == 2) {
                                    str = "express_channel_c.html?lego_minversion=5.75.0&lego_ssr_api=/api/pdd_order_v2/get_config/express_channel_c&lego_type=v8&rp=0";
                                } else {
                                    str = "express_channel_c_cash.html?lego_minversion=5.75.0&lego_ssr_api=/api/pdd_order_v2/get_config/express_channel_c_cash&lego_type=v8&rp=0";
                                }
                                String str3 = str;
                                if (i2 == 2) {
                                    str2 = "ExpressChannelC";
                                } else {
                                    str2 = "ExpressChannelCCash";
                                }
                                d.d(AnonymousClass1.this.b, str3, jSONObject2.toString(), str2, "ExpressChannelC", false, new com.xunmeng.pinduoduo.popup.highlayer.a.a() { // from class: com.xunmeng.pinduoduo.express.util.b.1.1.1
                                    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                                    public void a(JSONObject jSONObject3) {
                                        Logger.logI("ExpressChannelCUtils", "result: " + jSONObject3, "0");
                                        if (jSONObject3.optInt("action_type") == 1) {
                                            b.this.b(AnonymousClass1.this.b, jSONObject2, AnonymousClass1.this.c, AnonymousClass1.this.d);
                                        }
                                    }
                                });
                            }
                        });
                    }
                    return;
                } catch (Exception e) {
                    Logger.logI("ExpressChannelCUtils", "checkAndStart Exception: " + e, "0");
                    return;
                }
            }
            Logger.logI("ExpressChannelCUtils", "check failed, msg == " + jSONObject.optString(Consts.ERROR_MSG), "0");
        }
    }

    public void a(Context context) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("guide_type", "express_popup_guide");
        } catch (Exception e) {
            Logger.logE("ExpressChannelCUtils", "Exception: " + e, "0");
        }
        this.c.check("express_widget", jSONObject, jSONObject2, new AnonymousClass1(context, jSONObject, jSONObject2));
    }

    public void b(final Context context, final JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.c.start("express_widget", jSONObject2, jSONObject3, new com.xunmeng.pinduoduo.api_widget.interfaces.c() { // from class: com.xunmeng.pinduoduo.express.util.b.2
            @Override // com.xunmeng.pinduoduo.api_widget.interfaces.c
            public void a(int i, JSONObject jSONObject4) {
                if (i == 0) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073kP", "0");
                    JSONObject jSONObject5 = jSONObject;
                    if (jSONObject5 != null && jSONObject5.optInt("popStyle") == 3) {
                        ThreadPool.getInstance().getMainHandler(ThreadBiz.Order).post("ExpressChannelCUtils#start", new Runnable() { // from class: com.xunmeng.pinduoduo.express.util.b.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    jSONObject.put("hasStart", true);
                                    d.d(context, "express_channel_c_cash.html?lego_minversion=5.75.0&lego_ssr_api=/api/pdd_order_v2/get_config/express_channel_c_cash&lego_type=v8&rp=0", jSONObject.toString(), "ExpressChannelC", "ExpressChannelC", false, null);
                                } catch (JSONException e) {
                                    Logger.logI("ExpressChannelCUtils", "start Exception: " + e, "0");
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                Logger.logI("ExpressChannelCUtils", "start failed, msg == " + jSONObject4.optString(Consts.ERROR_MSG), "0");
            }
        });
    }
}
