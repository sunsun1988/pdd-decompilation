package com.xunmeng.pinduoduo.network_bridge.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.auth.b;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.hybrid.action.IAMNetwork;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.ModuleService;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class AMNetworkImpl implements IAMNetwork, ModuleService {
    private static AtomicLong logIndex = new AtomicLong(1);

    private void callbackToJSWithResponse(int i, ICommonCallBack iCommonCallBack, String str, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("response_encoded", z);
        jSONObject.put("status", i);
        jSONObject.put("response", str);
        iCommonCallBack.invoke(0, jSONObject);
        PLog.logD("AMNetworkImpl", "callbackToJS " + jSONObject, "0");
    }

    private boolean isLegoRequest(Map<String, String> map) {
        if (map != null) {
            return TextUtils.equals("1", (CharSequence) l.h(map, "p-lego"));
        }
        return false;
    }

    public void callbackToJS(final int i, final String str, final ICommonCallBack iCommonCallBack, boolean z) throws JSONException {
        if (iCommonCallBack == null) {
            return;
        }
        int i2 = 0;
        if (!TextUtils.isEmpty(str)) {
            if (getNeedEncodeResponse(z)) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00074dF", "0");
                ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("AMNetworkImpl#callbackToJS", new Runnable(this, i, iCommonCallBack, str) { // from class: com.xunmeng.pinduoduo.network_bridge.impl.a

                    /* renamed from: a  reason: collision with root package name */
                    private final AMNetworkImpl f18338a;
                    private final int b;
                    private final ICommonCallBack c;
                    private final String d;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f18338a.lambda$callbackToJS$0$AMNetworkImpl(this.b, this.c, this.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f18338a = this;
                        this.b = i;
                        this.c = iCommonCallBack;
                        this.d = str;
                    }
                });
                return;
            }
            callbackToJSWithResponse(i, iCommonCallBack, str, false);
            return;
        }
        iCommonCallBack.invoke((i < 200 || i >= 300) ? 60000 : 60000, null);
    }

    @Override // com.aimi.android.hybrid.action.IAMNetwork
    public void request(JSONObject jSONObject, final ICommonCallBack iCommonCallBack) throws JSONException {
        String str;
        String str2;
        final String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL, com.pushsdk.a.d);
        if (TextUtils.isEmpty(optString)) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00074c1", "0");
            iCommonCallBack.invoke(-40002, null);
            return;
        }
        if (com.xunmeng.pinduoduo.web.j.a.f25981a.b(optString)) {
            com.xunmeng.pinduoduo.web.j.a.f25981a.d(jSONObject, null);
            if (com.xunmeng.pinduoduo.web.j.a.f25981a.c()) {
                PLog.logW(com.pushsdk.a.d, "\u0005\u00074ci\u0005\u0007%d\u0005\u0007%s", "0", -40003, optString);
                iCommonCallBack.invoke(-40003, null);
                return;
            }
        }
        String optString2 = jSONObject.optString("method", com.pushsdk.a.d);
        if (TextUtils.isEmpty(optString2)) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00074cx\u0005\u0007%d\u0005\u0007%s", "0", -40001, optString);
            iCommonCallBack.invoke(-40001, null);
            return;
        }
        long optLong = jSONObject.optLong("timeout", 0L);
        if (optLong < 0) {
            optLong = 0;
        }
        String optString3 = jSONObject.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
        boolean optBoolean = jSONObject.optBoolean("force_anti_token");
        final boolean optBoolean2 = jSONObject.optBoolean("encode_resp", true);
        HashMap<String, String> hashMap = new HashMap<>();
        JSONObject optJSONObject = jSONObject.optJSONObject("headers");
        if (optJSONObject != null && (hashMap = JSONFormatUtils.json2Map(optJSONObject)) == null) {
            hashMap = new HashMap<>();
        }
        boolean optBoolean3 = jSONObject.optBoolean("isApiRequest", false);
        String optString4 = jSONObject.optString("customShardKey", com.pushsdk.a.d);
        String optString5 = jSONObject.optString("customShardValue", com.pushsdk.a.d);
        if (optBoolean3) {
            if (!hashMap.containsKey("AccessToken") && !hashMap.containsKey("accesstoken") && !hashMap.containsKey("ACCESSTOKEN")) {
                String f = b.f();
                if (!TextUtils.isEmpty(f)) {
                    l.K(hashMap, "AccessToken", f);
                    str = optString5;
                    str2 = optString4;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074cT\u0005\u0007%s", "0", com.xunmeng.pinduoduo.net_base.hera.a.b.a(f));
                } else {
                    str = optString5;
                    str2 = optString4;
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00074d8", "0");
                }
            } else {
                str = optString5;
                str2 = optString4;
            }
            if (isUrlWithoutSchemeAndHost(optString)) {
                optString = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.b) + optString;
            }
        } else {
            str = optString5;
            str2 = optString4;
        }
        l.K(hashMap, "ETag", com.xunmeng.pinduoduo.basekit.a.b.b().e());
        if (NewAppConfig.d()) {
            l.K(hashMap, "X-Canary-Staging", "1");
        }
        if (isLegoRequest(hashMap)) {
            if (isUrlWithoutSchemeAndHost(optString)) {
                optString = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.b) + optString;
            }
            if (isPDDRequest(optString)) {
                l.K(hashMap, "AccessToken", b.f());
            }
        }
        long m = l.m(optString3);
        if (m > 10240) {
            PLog.logI("AMNetworkImpl", "request:url:%s, headers:%s, body length:%d, timeout:%d, forceAntiToken:%s, isApiRequest:%s, encodeResp:%s ,notAutoFillCommonHeaders:%s", "0", optString, com.xunmeng.pinduoduo.net_base.hera.a.b.b(hashMap), Long.valueOf(m), Long.valueOf(optLong), Boolean.valueOf(optBoolean), Boolean.valueOf(optBoolean3), Boolean.valueOf(optBoolean2), true);
        } else {
            PLog.logI("AMNetworkImpl", "request: url:%s, header:%s, body:%s, timeout:%d, forceAntiToken:%s, isApiRequest:%s, encodeResp:%s ,notAutoFillCommonHeaders:%s", "0", optString, com.xunmeng.pinduoduo.net_base.hera.a.b.b(hashMap), optString3, Long.valueOf(optLong), Boolean.valueOf(optBoolean), Boolean.valueOf(optBoolean3), Boolean.valueOf(optBoolean2), true);
        }
        long incrementAndGet = logIndex.incrementAndGet();
        HashMap<String, String> c = c.c();
        if (c != null && c.size() > 0) {
            if (hashMap == null) {
                hashMap = new HashMap<>(c);
            } else {
                for (Map.Entry<String, String> entry : c.entrySet()) {
                    if (entry != null && entry.getKey() != null && entry.getValue() != null && !hashMap.containsKey(entry.getKey())) {
                        l.K(hashMap, entry.getKey(), entry.getValue());
                    }
                }
            }
            if (incrementAndGet % 10 == 0) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074dn\u0005\u0007%s", "0", c);
            }
        }
        HttpCall.get().method(optString2).url(optString).header(hashMap).requestTimeout(optLong).params(optString3).autoAddCommonHeader(false).forceAntiToken(optBoolean).addCustomShardInfo(str2, str).addExtension("apiPlatform", "android_h5").callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.network_bridge.impl.AMNetworkImpl.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, String str3) {
                try {
                    PLog.logD("AMNetworkImpl", "onResponseSuccess  " + optString, "0");
                    AMNetworkImpl.this.callbackToJS(i, str3, iCommonCallBack, optBoolean2);
                } catch (Exception e) {
                    iCommonCallBack.invoke(-40059, null);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074bZ\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", -40059, optString, l.s(e));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str3) {
                if (str3 == null) {
                    try {
                        str3 = JSONFormatUtils.getGson().toJson(httpError);
                    } catch (Exception e) {
                        ICommonCallBack iCommonCallBack2 = iCommonCallBack;
                        if (iCommonCallBack2 != null) {
                            iCommonCallBack2.invoke(-40059, null);
                        }
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074bZ\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", -40059, optString, l.s(e));
                        return;
                    }
                }
                AMNetworkImpl.this.callbackToJS(i, str3, iCommonCallBack, optBoolean2);
                PLog.logE("AMNetworkImpl", "callbackToJS response=" + str3, "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                int a2 = com.xunmeng.pinduoduo.network_bridge.a.a(exc);
                ICommonCallBack iCommonCallBack2 = iCommonCallBack;
                if (iCommonCallBack2 != null) {
                    iCommonCallBack2.invoke(a2, null);
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074cv\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(a2), optString, l.s(exc));
            }
        }).build().execute();
    }

    private boolean getNeedEncodeResponse(boolean z) {
        if (AbTest.instance().isFlowControl("ab_disable_encode_resp_param_4760", false)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074dU", "0");
            return true;
        }
        PLog.logI("AMNetworkImpl", "getNeedEncodeResponse: " + z, "0");
        return z;
    }

    private boolean isPDDRequest(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String host = r.a(str).getHost();
        if (TextUtils.isEmpty(host)) {
            return false;
        }
        if (!host.endsWith(".yangkeduo.com") && !host.endsWith(".pinduoduo.com") && !host.endsWith("hutaojie.com")) {
            return false;
        }
        return true;
    }

    private boolean isUrlWithoutSchemeAndHost(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse == null) {
                return true;
            }
            String host = parse.getHost();
            String scheme = parse.getScheme();
            if (TextUtils.isEmpty(host)) {
                if (TextUtils.isEmpty(scheme)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00074eb\u0005\u0007%s", "0", Log.getStackTraceString(e));
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$callbackToJS$0$AMNetworkImpl(int i, ICommonCallBack iCommonCallBack, String str) {
        try {
            callbackToJSWithResponse(i, iCommonCallBack, Uri.encode(str), true);
        } catch (JSONException e) {
            Logger.e("AMNetworkImpl", "callbackToJS: callbac failed", e);
            iCommonCallBack.invoke(-40059, null);
        }
    }
}
