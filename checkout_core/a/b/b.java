package com.xunmeng.pinduoduo.checkout_core.a.b;

import android.app.Activity;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.adapter_sdk.BotLog;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.checkout_core.a.b.b;
import com.xunmeng.pinduoduo.checkout_core.a.d;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.pay_core.error.h;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private final String g = "UnpaidOrderDialogManager";

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.checkout_core.a.b.b$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 extends h<com.xunmeng.pinduoduo.checkout_core.a.b.a> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f13164a;

        AnonymousClass1(a aVar) {
            this.f13164a = aVar;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: c */
        public void onResponseSuccess(int i, com.xunmeng.pinduoduo.checkout_core.a.b.a aVar) {
            JsonElement jsonElement;
            if (this.f13164a.a() && aVar != null && (jsonElement = aVar.c) != null && !jsonElement.isJsonNull()) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("viewObject", JSONFormatUtils.jsonElementToJSONObject(jsonElement));
                    jSONObject.put("leftTime", this.f13164a.b());
                } catch (Exception e) {
                    BotLog.e("UnpaidOrderDialogManager", e);
                }
                Activity e2 = this.f13164a.e();
                if (e2 == null) {
                    return;
                }
                com.xunmeng.pinduoduo.popup.highlayer.a.b e3 = j.w().b(b.d()).c("guide_after_pay_cancel").e(jSONObject);
                final a aVar2 = this.f13164a;
                e3.r(new com.xunmeng.pinduoduo.popup.highlayer.a.a(this, aVar2) { // from class: com.xunmeng.pinduoduo.checkout_core.a.b.c
                    private final b.AnonymousClass1 b;
                    private final b.a c;

                    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                    public void a(JSONObject jSONObject2) {
                        this.b.d(this.c, jSONObject2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = aVar2;
                    }
                }).l().k(true).A(e2);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006a  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final /* synthetic */ void d(com.xunmeng.pinduoduo.checkout_core.a.b.b.a r7, org.json.JSONObject r8) {
            /*
                r6 = this;
                java.lang.String r0 = "UnpaidOrderDialogManager"
                r1 = -1
                r2 = 0
                java.lang.String r3 = "actionType"
                org.json.JSONObject r8 = r8.optJSONObject(r3)     // Catch: java.lang.Exception -> L3e
                if (r8 == 0) goto L3c
                java.lang.String r3 = "type"
                int r3 = r8.optInt(r3)     // Catch: java.lang.Exception -> L3e
                java.lang.String r4 = "param"
                org.json.JSONObject r8 = r8.optJSONObject(r4)     // Catch: java.lang.Exception -> L39
                if (r8 == 0) goto L37
                java.lang.String r4 = "app_id"
                int r1 = r8.optInt(r4)     // Catch: java.lang.Exception -> L39
                java.lang.String r4 = "pay_vo"
                java.lang.String r8 = r8.optString(r4)     // Catch: java.lang.Exception -> L32
                java.lang.Class<com.xunmeng.pinduoduo.checkout_core.data.pay.j> r4 = com.xunmeng.pinduoduo.checkout_core.data.pay.j.class
                java.lang.Object r8 = com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils.fromJson(r8, r4)     // Catch: java.lang.Exception -> L32
                com.xunmeng.pinduoduo.checkout_core.data.pay.j r8 = (com.xunmeng.pinduoduo.checkout_core.data.pay.j) r8     // Catch: java.lang.Exception -> L32
                r2 = r8
                r8 = r1
                r1 = r3
                goto L46
            L32:
                r8 = move-exception
                r5 = r3
                r3 = r1
                r1 = r5
                goto L40
            L37:
                r1 = r3
                goto L3c
            L39:
                r8 = move-exception
                r1 = r3
                goto L3f
            L3c:
                r8 = -1
                goto L46
            L3e:
                r8 = move-exception
            L3f:
                r3 = -1
            L40:
                java.lang.String r4 = "guide_after_pay_cancel get closeType failed "
                com.xunmeng.pinduoduo.adapter_sdk.BotLog.e(r0, r4, r8)
                r8 = r3
            L46:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r4 = "[tryPop] completeCallback type:"
                r3.append(r4)
                r3.append(r1)
                java.lang.String r4 = " appId:"
                r3.append(r4)
                r3.append(r8)
                java.lang.String r3 = r3.toString()
                com.xunmeng.pinduoduo.adapter_sdk.BotLog.i(r0, r3)
                com.xunmeng.pinduoduo.checkout_core.a.b.b r0 = com.xunmeng.pinduoduo.checkout_core.a.b.b.this
                boolean r0 = r0.c(r1)
                if (r0 == 0) goto L6d
                r7.c(r8, r2)
            L6d:
                com.xunmeng.pinduoduo.checkout_core.a.b.b r8 = com.xunmeng.pinduoduo.checkout_core.a.b.b.this
                boolean r8 = r8.b(r1)
                if (r8 == 0) goto L78
                r7.d()
            L78:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.checkout_core.a.b.b.AnonymousClass1.d(com.xunmeng.pinduoduo.checkout_core.a.b.b$a, org.json.JSONObject):void");
        }

        @Override // com.xunmeng.pinduoduo.pay_core.error.h
        public void e(int i, HttpError httpError, ErrorPayload errorPayload) {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("请求创单未支付弹窗返券接口失败：");
            if (httpError != null) {
                str = httpError.toString();
            } else {
                str = "httpError is null";
            }
            sb.append(str);
            BotLog.e("UnpaidOrderDialogManager", sb.toString());
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        boolean a();

        long b();

        void c(int i, com.xunmeng.pinduoduo.checkout_core.data.pay.j jVar);

        void d();

        Activity e();
    }

    public static String e() {
        return f() + "/api/order_growth/cancel_pay";
    }

    private boolean h(int i) {
        if (i > 0) {
            return true;
        }
        return false;
    }

    public void a(String str, String str2, a aVar) {
        i(str, str2, new AnonymousClass1(aVar));
    }

    public static String f() {
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext());
    }

    private void i(String str, String str2, h<com.xunmeng.pinduoduo.checkout_core.a.b.a> hVar) {
        String str3;
        String e = e();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("order_page_type", "8");
        jsonObject.addProperty("order_sn", str2);
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("current_pay_app_id", str);
        if (d.c("com.tencent.mm")) {
            str3 = "1";
        } else {
            str3 = "0";
        }
        jsonObject2.addProperty("is_install_wx", str3);
        jsonObject.add("extend_map", jsonObject2);
        HttpCall.get().method("post").params(jsonObject.toString()).url(e).header(com.xunmeng.pinduoduo.aj.c.b()).callback(hVar).build().execute();
    }

    public boolean b(int i) {
        if (h(i) && (i & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean c(int i) {
        if (h(i) && (i & 4) != 0) {
            return true;
        }
        return false;
    }

    public static String d() {
        return "wallet_popup_lego.html?lego_type=v8&lego_minversion=5.54.0&minversion=5.54.0&lego_ssr_api=%2Fapi%2Fwallet_popup_lego%2Fget_config%2Fguide_after_pay_cancel";
    }
}
