package com.xunmeng.pinduoduo.web.modules.api_pre_request;

import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.b.j;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.web_util.p;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b implements com.aimi.android.hybrid.b.j {
    public Page b;
    private boolean d = c.a();

    private void e(int i, ICommonCallBack iCommonCallBack, String str, boolean z, h hVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("response_encoded", z);
            jSONObject.put("status", i);
            jSONObject.put("_prerequest_metrics_", hVar.n());
            jSONObject.put("response", str);
            iCommonCallBack.invoke(0, jSONObject);
            Logger.logI("Web.JSNetworkInterceptor", "callbackToJS " + jSONObject, "0");
        } catch (JSONException e) {
            Logger.i("Web.JSNetworkInterceptor", "callbackToJSWithResponse: ", e);
            iCommonCallBack.invoke(60000, e.getMessage());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aimi.android.hybrid.b.j
    public j.a a(BridgeRequest bridgeRequest, final com.aimi.android.hybrid.b.h hVar) {
        Map map;
        HashMap<String, String> hashMap;
        int i;
        String moduleName = bridgeRequest.getModuleName();
        String methodName = bridgeRequest.getMethodName();
        if (!this.d) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075YL", "0");
            return null;
        } else if (!TextUtils.equals("JSNetwork", moduleName) && !TextUtils.equals("AMNetwork", moduleName)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Zb", "0");
            return null;
        } else if (!TextUtils.equals("request", methodName)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Zc", "0");
            return null;
        } else {
            try {
                JSONObject data = bridgeRequest.getData();
                if (data == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Zd", "0");
                    return null;
                }
                String string = data.getString(BaseFragment.EXTRA_KEY_PUSH_URL);
                String string2 = data.getString("method");
                String optString = data.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
                HashMap<String, String> hashMap2 = new HashMap<>();
                Map hashMap3 = new HashMap();
                JSONObject optJSONObject = data.optJSONObject("headers");
                if (!TextUtils.isEmpty(optString)) {
                    map = p.a(new JSONObject(optString));
                } else {
                    map = hashMap3;
                }
                final boolean optBoolean = data.optBoolean("encode_resp", true);
                if (optJSONObject != null) {
                    hashMap = JSONFormatUtils.json2Map(optJSONObject);
                } else {
                    hashMap = hashMap2;
                }
                if (e.c().g(this.b, string2, string, hashMap, map, System.currentTimeMillis(), new d() { // from class: com.xunmeng.pinduoduo.web.modules.api_pre_request.b.1
                    @Override // com.xunmeng.pinduoduo.web.modules.api_pre_request.d
                    public void d(j jVar) {
                        if (jVar != null) {
                            h B = jVar.B();
                            B.g = Math.min(B.l(), B.k()) - B.j();
                            B.f = System.currentTimeMillis();
                            B.h = Math.min(B.l() - B.m(), B.k() - B.j());
                            b.this.c(jVar.A(), jVar.r(), hVar, optBoolean, jVar.B());
                            l.I(b.this.b.v().x(), jVar.z(), jVar.B().toString());
                            com.xunmeng.pinduoduo.web.j.h.a().d(b.this.b);
                            e.c().j(jVar.B(), b.this.b.o(), jVar.F(), jVar.C());
                            b.this.b.O().b(0);
                            return;
                        }
                        hVar.invoke(60000, null);
                    }
                })) {
                    i = 0;
                } else {
                    i = 2;
                }
                return new j.a(i, 5000);
            } catch (Exception unused) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Zj", "0");
                return null;
            }
        }
    }

    public void c(int i, String str, ICommonCallBack iCommonCallBack, boolean z, h hVar) {
        int i2;
        if (iCommonCallBack != null) {
            if (!TextUtils.isEmpty(str)) {
                if (z) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075ZJ", "0");
                    e(i, iCommonCallBack, Uri.encode(str), true, hVar);
                    return;
                }
                e(i, iCommonCallBack, str, false, hVar);
                return;
            }
            if (i >= 200 && i < 300) {
                i2 = 0;
            } else {
                i2 = 60000;
            }
            iCommonCallBack.invoke(i2, null);
        }
    }

    public b(Page page) {
        this.b = page;
    }
}
