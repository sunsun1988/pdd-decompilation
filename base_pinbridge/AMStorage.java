package com.xunmeng.pinduoduo.base_pinbridge;

import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.e.a;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.log.LogUtils;
import com.xunmeng.pinduoduo.clipboard.ClipHttpDecryptHelper;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMStorage {
    public final String TAG = "Pdd.AMStorage";
    private final String caller = "com.xunmeng.pinduoduo.base_pinbridge.AMStorage";
    private boolean abAsyncMmkv = AbTest.isTrue("ab_am_storage_async_mmkv_69400", false);

    @JsInterface
    public void get(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        String optString = bridgeRequest.optString("key");
        com.aimi.android.common.e.d a2 = com.aimi.android.common.e.d.a();
        String i = a2.i("jsCommonKey_" + optString, com.pushsdk.a.d);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("value", i);
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void getPasteboardByScene(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) {
        final String optString = bridgeRequest.optString(BaseFragment.EXTRA_KEY_SCENE);
        if (TextUtils.isEmpty(optString)) {
            iCommonCallBack.invoke(60003, null);
        } else {
            com.xunmeng.pinduoduo.clipboard.f.d(com.xunmeng.pinduoduo.clipboard.f.o(), new com.xunmeng.pinduoduo.clipboard.manager.d() { // from class: com.xunmeng.pinduoduo.base_pinbridge.AMStorage.4
                @Override // com.xunmeng.pinduoduo.clipboard.manager.d
                public void c(com.xunmeng.pinduoduo.clipboard.a aVar) {
                    String str;
                    if (aVar != null) {
                        str = aVar.i();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    final JSONObject jSONObject = new JSONObject();
                    if (TextUtils.isEmpty(str)) {
                        try {
                            jSONObject.put(PayChannel.IconContentVO.TYPE_TEXT, com.pushsdk.a.d);
                        } catch (JSONException e) {
                            Logger.i("Pdd.AMStorage", e);
                        }
                        iCommonCallBack.invoke(0, jSONObject);
                        return;
                    }
                    ClipHttpDecryptHelper.a aVar2 = new ClipHttpDecryptHelper.a();
                    aVar2.f13329a = optString;
                    aVar2.b = str;
                    if (!ClipHttpDecryptHelper.a(aVar2, new CommonCallback<ClipHttpDecryptHelper.BaseClipHttpResponseBean>() { // from class: com.xunmeng.pinduoduo.base_pinbridge.AMStorage.4.1
                        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                        /* renamed from: c */
                        public void onResponseSuccess(int i, ClipHttpDecryptHelper.BaseClipHttpResponseBean baseClipHttpResponseBean) {
                            String str2 = com.pushsdk.a.d;
                            if (baseClipHttpResponseBean != null) {
                                String str3 = baseClipHttpResponseBean.decrypt;
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ir\u0005\u0007%s", "0", str3);
                                str2 = str3;
                            }
                            try {
                                jSONObject.put(PayChannel.IconContentVO.TYPE_TEXT, str2);
                            } catch (JSONException e2) {
                                Logger.i("Pdd.AMStorage", e2);
                            }
                            iCommonCallBack.invoke(0, jSONObject);
                        }

                        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                        public void onErrorWithOriginResponse(int i, HttpError httpError, String str2) {
                            super.onErrorWithOriginResponse(i, httpError, str2);
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072J1\u0005\u0007%s", "0", str2);
                            try {
                                jSONObject.put(PayChannel.IconContentVO.TYPE_TEXT, com.pushsdk.a.d);
                            } catch (JSONException e2) {
                                Logger.i("Pdd.AMStorage", e2);
                            }
                            iCommonCallBack.invoke(0, jSONObject);
                        }

                        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                        public void onFailure(Exception exc) {
                            super.onFailure(exc);
                            iCommonCallBack.invoke(60009, null);
                        }
                    })) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072HU\u0005\u0007%s\u0005\u0007%s", "0", str, optString);
                        try {
                            jSONObject.put(PayChannel.IconContentVO.TYPE_TEXT, com.pushsdk.a.d);
                        } catch (JSONException e2) {
                            Logger.i("Pdd.AMStorage", e2);
                        }
                        iCommonCallBack.invoke(0, jSONObject);
                    }
                }
            }, new com.xunmeng.pinduoduo.clipboard.d(), "com.xunmeng.pinduoduo.base_pinbridge.AMStorage");
        }
    }

    @JsInterface
    public void getString(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) throws JSONException {
        final String optString = bridgeRequest.optString("module");
        final String optString2 = bridgeRequest.optString("key");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072HV\u0005\u0007%s\u0005\u0007%s", "0", optString, optString2);
        if (this.abAsyncMmkv) {
            ThreadPool.getInstance().ioTask(ThreadBiz.HX, "AMStorage#getString", new Runnable() { // from class: com.xunmeng.pinduoduo.base_pinbridge.AMStorage.1
                @Override // java.lang.Runnable
                public void run() {
                    String b = b.a(optString).b(optString2);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("value", b);
                    } catch (JSONException e) {
                        Logger.e("Pdd.AMStorage", e);
                    }
                    Logger.logI("Pdd.AMStorage", "getString result = " + b, "0");
                    iCommonCallBack.invoke(0, jSONObject);
                }
            });
            return;
        }
        String b = b.a(optString).b(optString2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("value", b);
        Logger.logI("Pdd.AMStorage", "getString result = " + b, "0");
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void getSync(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws Exception {
        String optString = bridgeRequest.optString("key");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("value", com.aimi.android.common.e.d.a().j(optString));
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void gets(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        JSONArray optJSONArray = bridgeRequest.optJSONArray("keys");
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (int i = 0; optJSONArray != null && i < optJSONArray.length(); i++) {
            String string = optJSONArray.getString(i);
            com.aimi.android.common.e.d a2 = com.aimi.android.common.e.d.a();
            String i2 = a2.i("jsCommonKey_" + string, com.pushsdk.a.d);
            sb.append("\"");
            sb.append(string);
            sb.append("\":");
            sb.append("\"");
            sb.append(i2);
            sb.append("\"");
            if (i != optJSONArray.length() - 1) {
                sb.append(",");
            }
        }
        sb.append("}");
        iCommonCallBack.invoke(0, k.a(sb.toString()));
    }

    @JsInterface
    public void set(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        String optString = bridgeRequest.optString("key");
        String optString2 = bridgeRequest.optString("value");
        if (l.R("true", optString2) || l.R("false", optString2)) {
            optString2 = "\"" + optString2 + "\"";
        }
        com.aimi.android.common.e.d.a().l().putString("jsCommonKey_" + optString, optString2).apply();
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface
    public void setPasteboard(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        com.xunmeng.pinduoduo.clipboard.f.g(bridgeRequest.optString(PayChannel.IconContentVO.TYPE_TEXT), "com.xunmeng.pinduoduo.base_pinbridge.AMStorage");
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface
    public void setString(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) throws JSONException {
        final String optString = bridgeRequest.optString("module");
        final String optString2 = bridgeRequest.optString("key");
        final String optString3 = bridgeRequest.optString("value");
        Logger.logD(com.pushsdk.a.d, "\u0005\u00072Im\u0005\u0007%s\u0005\u0007%s", "0", optString, optString2);
        if (this.abAsyncMmkv) {
            ThreadPool.getInstance().ioTask(ThreadBiz.HX, "AMStorage#setString", new Runnable() { // from class: com.xunmeng.pinduoduo.base_pinbridge.AMStorage.2
                @Override // java.lang.Runnable
                public void run() {
                    b.a(optString).putString(optString2, optString3).apply();
                    iCommonCallBack.invoke(0, null);
                }
            });
            return;
        }
        b.a(optString).putString(optString2, optString3).apply();
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface
    public void setSync(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        com.aimi.android.common.e.d.a().l().putString(bridgeRequest.optString("key"), bridgeRequest.optString("value")).apply();
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface
    public void getEncryptedPasteboard(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) {
        com.xunmeng.pinduoduo.clipboard.f.e(com.xunmeng.pinduoduo.clipboard.f.o(), new com.xunmeng.pinduoduo.clipboard.manager.d() { // from class: com.xunmeng.pinduoduo.base_pinbridge.AMStorage.3
            /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|8|(1:10)|12|13))(1:18)|17|6|7|8|(0)|12|13) */
            /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
                r7 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
                com.xunmeng.core.log.Logger.i("Pdd.AMStorage", r7);
             */
            /* JADX WARN: Removed duplicated region for block: B:12:0x002a A[Catch: JSONException -> 0x0030, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0030, blocks: (B:10:0x001e, B:12:0x002a), top: B:18:0x001e }] */
            @Override // com.xunmeng.pinduoduo.clipboard.manager.d
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void c(com.xunmeng.pinduoduo.clipboard.a r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "ab_am_storage_return_text_count_68500"
                    r1 = 1
                    boolean r0 = com.xunmeng.core.ab.AbTest.isTrue(r0, r1)
                    r1 = 0
                    java.lang.String r2 = ""
                    if (r7 == 0) goto L17
                    java.lang.String r2 = r7.i()
                    java.lang.String r3 = r7.f13330a
                    if (r0 == 0) goto L18
                    int r7 = r7.b
                    goto L19
                L17:
                    r3 = r2
                L18:
                    r7 = 0
                L19:
                    org.json.JSONObject r4 = new org.json.JSONObject
                    r4.<init>()
                    java.lang.String r5 = "result"
                    r4.put(r5, r2)     // Catch: org.json.JSONException -> L30
                    java.lang.String r2 = "md5"
                    r4.put(r2, r3)     // Catch: org.json.JSONException -> L30
                    if (r0 == 0) goto L36
                    java.lang.String r0 = "length"
                    r4.put(r0, r7)     // Catch: org.json.JSONException -> L30
                    goto L36
                L30:
                    r7 = move-exception
                    java.lang.String r0 = "Pdd.AMStorage"
                    com.xunmeng.core.log.Logger.i(r0, r7)
                L36:
                    com.aimi.android.common.callback.ICommonCallBack r7 = r2
                    r7.invoke(r1, r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.base_pinbridge.AMStorage.AnonymousClass3.c(com.xunmeng.pinduoduo.clipboard.a):void");
            }
        }, new com.xunmeng.pinduoduo.clipboard.d(), "com.xunmeng.pinduoduo.base_pinbridge.AMStorage");
    }

    @JsInterface
    public void getPasteboard(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        String str;
        com.xunmeng.pinduoduo.clipboard.a a2;
        com.xunmeng.pinduoduo.clipboard.c p = com.xunmeng.pinduoduo.clipboard.f.p(com.xunmeng.pinduoduo.clipboard.f.o(), "com.xunmeng.pinduoduo.base_pinbridge.AMStorage");
        if (p != null && (a2 = p.a()) != null) {
            str = a2.i();
        } else {
            str = com.pushsdk.a.d;
        }
        Logger.logD("Pdd.AMStorage", "getPasteboard = " + str, "0");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(PayChannel.IconContentVO.TYPE_TEXT, str);
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void sets(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        Iterator<String> keys;
        JSONObject data = bridgeRequest.getData();
        if (data == null) {
            keys = null;
        } else {
            keys = data.keys();
        }
        while (keys != null && keys.hasNext()) {
            String next = keys.next();
            String optString = bridgeRequest.optString(next);
            LogUtils.d("key = " + next + " , value = " + optString);
            a.SharedPreferences$EditorC0067a l = com.aimi.android.common.e.d.a().l();
            StringBuilder sb = new StringBuilder();
            sb.append("jsCommonKey_");
            sb.append(next);
            l.putString(sb.toString(), optString).apply();
        }
        iCommonCallBack.invoke(0, null);
    }
}
