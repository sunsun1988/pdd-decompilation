package com.xunmeng.pinduoduo.image_search.new_version.localFocus;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.almighty.bean.AlmightyAiCode;
import com.xunmeng.almighty.bean.AlmightyCallback;
import com.xunmeng.almighty.service.ai.config.AiMode;
import com.xunmeng.almighty.service.ai.config.AiModelConfig;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.image_search_mobile.ImageSearchSessionJni;
import com.xunmeng.pinduoduo.image_search_mobile.ImageSearchSimpleSessionJni;
import com.xunmeng.pinduoduo.image_search_mobile.ImageSearchVideoSessionJni;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void o(com.xunmeng.almighty.service.ai.a aVar, com.xunmeng.almighty.service.ai.bean.b bVar, com.xunmeng.almighty.bean.b bVar2) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Jo\u0005\u0007%s", "0", bVar2.f1811a);
        if (bVar2.f1811a != AlmightyAiCode.SUCCESS) {
            aVar.x(NewBaseApplication.getContext(), bVar, h.f16564a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String d(java.lang.String r5) {
        /*
            java.lang.String r0 = "PDD.ImageSearchAlmightConfig"
            java.lang.String r1 = u()
            r2 = 0
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L1e
            r3.<init>(r1)     // Catch: java.lang.Exception -> L1e
            org.json.JSONObject r2 = e()     // Catch: java.lang.Exception -> L1b
            java.lang.String r4 = "task"
            r2.put(r4, r5)     // Catch: java.lang.Exception -> L1b
            java.lang.String r5 = "exp_config"
            r3.put(r5, r2)     // Catch: java.lang.Exception -> L1b
            goto L23
        L1b:
            r5 = move-exception
            r2 = r3
            goto L1f
        L1e:
            r5 = move-exception
        L1f:
            com.xunmeng.core.log.Logger.e(r0, r5)
            r3 = r2
        L23:
            if (r3 != 0) goto L26
            return r1
        L26:
            java.lang.String r5 = r3.toString()
            java.lang.String r1 = "0"
            com.tencent.mars.xlog.PLog.logI(r0, r5, r1)
            java.lang.String r5 = r3.toString()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.image_search.new_version.localFocus.a.d(java.lang.String):java.lang.String");
    }

    public static String f() {
        String str = com.pushsdk.a.d;
        try {
            JSONObject e = e();
            if (e.has("service_mode")) {
                str = (String) m.b.a(e).g(d.f16560a).g(e.f16561a).c(com.pushsdk.a.d);
            }
        } catch (Exception e2) {
            PLog.logI("PDD.ImageSearchAlmightConfig", Log.getStackTraceString(e2), "0");
        }
        if (TextUtils.isEmpty(str)) {
            try {
                str = ((JsonObject) JSONFormatUtils.fromJson(u(), JsonObject.class)).get("service_mode").getAsJsonObject().get(PayChannel.IconContentVO.TYPE_TEXT).getAsString();
            } catch (Exception e3) {
                PLog.e("PDD.ImageSearchAlmightConfig", e3);
            }
        }
        if (TextUtils.isEmpty(str)) {
            return ImString.getString((int) R.string.app_image_search_almight_config_hint);
        }
        return str;
    }

    public static int j(com.xunmeng.almighty.bean.b bVar) {
        AlmightyAiCode almightyAiCode;
        if (bVar == null) {
            almightyAiCode = AlmightyAiCode.UNKNOWN_ERROR;
        } else {
            almightyAiCode = bVar.f1811a;
        }
        return almightyAiCode.getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void n(com.xunmeng.almighty.bean.b bVar) {
        String str = "preload error  status=" + j(bVar);
        PLog.logE("PDD.ImageSearchAlmightConfig", str, "0");
        if (com.xunmeng.pinduoduo.image_search.h.d.k() && j(bVar) != AlmightyAiCode.SUCCESS.getValue()) {
            com.xunmeng.pinduoduo.app_search_common.g.c.a(546661, str);
        }
    }

    private static AiModelConfig v() {
        AiModelConfig aiModelConfig = new AiModelConfig();
        if (com.xunmeng.pinduoduo.image_search.h.k.h()) {
            aiModelConfig.setPrecision(AiModelConfig.Precision.NORMAL);
            aiModelConfig.setDevice(AiModelConfig.Device.CPU);
            return aiModelConfig;
        }
        if (Build.VERSION.SDK_INT > 27) {
            aiModelConfig.setPrecision(AiModelConfig.Precision.LOW);
            aiModelConfig.setDevice(AiModelConfig.Device.GPU);
        } else {
            aiModelConfig.setPrecision(AiModelConfig.Precision.HIGH);
            aiModelConfig.setDevice(AiModelConfig.Device.CPU);
        }
        return aiModelConfig;
    }

    static {
        if (z.a()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073JP\u0005\u0007%s", "0", Boolean.valueOf(com.xunmeng.almighty.service.ai.a.X(h(), ImageSearchSimpleSessionJni.class)));
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073JX\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(com.xunmeng.almighty.service.ai.a.X(g(), ImageSearchSessionJni.class)), Boolean.valueOf(com.xunmeng.almighty.service.ai.a.X(i(), ImageSearchSessionJni.class)), Boolean.valueOf(com.xunmeng.almighty.service.ai.a.X("image_search_mobile_video", ImageSearchVideoSessionJni.class)), Boolean.valueOf(com.xunmeng.almighty.service.ai.a.X("thin_image_search_mobile_video", ImageSearchVideoSessionJni.class)));
        }
    }

    public static com.xunmeng.almighty.service.ai.bean.b a(String str, String str2) {
        com.xunmeng.almighty.service.ai.bean.b m = com.xunmeng.almighty.service.ai.bean.b.m(str, 2, v(), d(str2), 0, AiMode.REALTIME, null, "image_search");
        m.r(Arrays.asList("pxing_android"));
        return m;
    }

    public static com.xunmeng.almighty.service.ai.bean.b b(String str, AiMode aiMode, String str2) {
        com.xunmeng.almighty.service.ai.bean.b m = com.xunmeng.almighty.service.ai.bean.b.m(str, 2, v(), d(str2), 0, aiMode, null, "image_search");
        m.r(Arrays.asList("pxing_android"));
        return m;
    }

    public static long c() {
        return com.xunmeng.pinduoduo.aop_defensor.p.c((Long) m.a.a((JsonObject) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.apollo.a.l().y("search.image_search_wait_load_thin_time_5690", "{\"time\":2000}"), JsonObject.class)).g(b.f16558a).g(c.f16559a).c(2000L));
    }

    public static JSONObject e() throws JSONException {
        String y = com.xunmeng.pinduoduo.arch.config.m.j().y("pinduoduo_Android.image_search_local_scan_test", com.pushsdk.a.d);
        Logger.logI("PDD.ImageSearchAlmightConfig", "local scan monika config=" + y, "0");
        if (TextUtils.isEmpty(y)) {
            return new JSONObject();
        }
        return com.xunmeng.pinduoduo.aop_defensor.k.a(y);
    }

    public static com.xunmeng.almighty.service.ai.a k() {
        com.xunmeng.almighty.service.ai.a V = com.xunmeng.almighty.service.ai.a.V();
        if (V == null) {
            com.xunmeng.pinduoduo.app_search_common.g.c.a(546662, "create detector failed");
        }
        return V;
    }

    public static void l() {
        final com.xunmeng.almighty.service.ai.a V = com.xunmeng.almighty.service.ai.a.V();
        final com.xunmeng.almighty.service.ai.bean.b a2 = a(i(), "search");
        if (V != null) {
            V.C(NewBaseApplication.getContext(), a2, new AlmightyCallback(V, a2) { // from class: com.xunmeng.pinduoduo.image_search.new_version.localFocus.f

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.almighty.service.ai.a f16562a;
                private final com.xunmeng.almighty.service.ai.bean.b b;

                @Override // com.xunmeng.almighty.bean.AlmightyCallback
                public void callback(Object obj) {
                    a.o(this.f16562a, this.b, (com.xunmeng.almighty.bean.b) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16562a = V;
                    this.b = a2;
                }
            });
        }
    }

    public static void m() {
        com.xunmeng.almighty.service.ai.a V = com.xunmeng.almighty.service.ai.a.V();
        if (V != null) {
            String g = g();
            if (z.a()) {
                g = h();
            }
            V.x(NewBaseApplication.getContext(), a(g, "search"), g.f16563a);
        }
    }

    private static String u() {
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("search.image_search_local_scan_config_5490", "{\n\"focus_config_high\": {\n\"moving_step_thr\": 2,\n \"quality_start_thr\": 0.8,\n \"quality_step_num\": 2,\n \"quality_smooth_thr\": 0.2,\n \"model_degrade_time\": 40,\n \"quality_window_size\": 5,\n \"barcode_text_smooth\": 7},\n \"focus_config_low\": {\n\"moving_step_thr\": 2,\n \"quality_start_thr\": 0.8,\n \"quality_step_num\": 2,\n \"quality_smooth_thr\": 0.2,\n \"model_degrade_time\": 40,\n \"quality_window_size\": 5,\n \"barcode_text_smooth\": 7},\n \"service_mode\": {\n\"mode\": 11,\n \"text\": \"对准商品/条形码/二维码\\n自动识别\"}}");
        Logger.logI("PDD.ImageSearchAlmightConfig", "local_scan_config=" + y, "0");
        return y;
    }

    public static String g() {
        return "image_search_mobile";
    }

    public static String h() {
        return "image_search_mobile_simple";
    }

    public static String i() {
        return "thin_image_search_mobile";
    }
}
