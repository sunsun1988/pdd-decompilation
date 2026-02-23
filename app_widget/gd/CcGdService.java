package com.xunmeng.pinduoduo.app_widget.gd;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.api_widget.interfaces.ICcGdService;
import com.xunmeng.pinduoduo.api_widget.interfaces.ICcOpenService;
import com.xunmeng.pinduoduo.app_widget.gd.entity.CcGdEntity;
import com.xunmeng.pinduoduo.app_widget.j;
import com.xunmeng.pinduoduo.app_widget.network.Response;
import com.xunmeng.pinduoduo.app_widget.utils.l;
import com.xunmeng.pinduoduo.app_widget.utils.m;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CcGdService implements ICcGdService {
    public JSONObject getRequestParams(String str, JSONObject jSONObject, JSONObject jSONObject2, com.xunmeng.pinduoduo.api_widget.interfaces.a aVar) {
        Logger.logI("CcGdService", "getRequestParams call, bus = " + str + ", extra = " + jSONObject + ", listener = " + aVar, "0");
        if (!l.U("CcGdService")) {
            giveCheckResult(aVar, com.pushsdk.a.d, "ab close");
            return null;
        } else if (aVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072jC", "0");
            return null;
        } else if (str != null && !TextUtils.isEmpty(str)) {
            return com.xunmeng.pinduoduo.app_widget.network.b.e(a.a().b(str, jSONObject, jSONObject2));
        } else {
            giveCheckResult(aVar, com.pushsdk.a.d, "business cant empty");
            return null;
        }
    }

    public void giveCheckResult(com.xunmeng.pinduoduo.api_widget.interfaces.a aVar, String str, String str2) {
        Logger.logI("CcGdService", "giveCheckResult " + str2, "0");
        if (aVar == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Consts.ERROR_MSG, str2);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("cc_gd_trans_out", str);
            }
        } catch (JSONException e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072jc", "0");
            Logger.e("CcGdService", e);
        }
        aVar.a(1, jSONObject);
    }

    public void giveStartResult(com.xunmeng.pinduoduo.api_widget.interfaces.c cVar, String str, String str2) {
        Logger.logI("CcGdService", "giveStartResult " + str2, "0");
        if (cVar == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Consts.ERROR_MSG, str2);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("cc_gd_trans_out", str);
            }
        } catch (JSONException e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072jA", "0");
            Logger.e("CcGdService", e);
        }
        cVar.a(1, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.api_widget.interfaces.ICcGdService
    public void check(final String str, final JSONObject jSONObject, final JSONObject jSONObject2, final com.xunmeng.pinduoduo.api_widget.interfaces.a aVar) {
        ThreadPool.getInstance().computeTask(ThreadBiz.CS, "CcGdService#check", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.gd.CcGdService.1
            @Override // java.lang.Runnable
            public void run() {
                Logger.logI("CcGdService", "check call, bus = " + str + ", extra = " + jSONObject + ", listener = " + aVar, "0");
                if (!l.U("CcGdService")) {
                    CcGdService.this.giveCheckResult(aVar, com.pushsdk.a.d, "ab close");
                } else if (aVar == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00072jz", "0");
                } else {
                    String str2 = str;
                    if (str2 != null && !TextUtils.isEmpty(str2)) {
                        com.xunmeng.pinduoduo.app_widget.network.b.c("/api/blinken/channel_c/check/guide", a.a().b(str, jSONObject, jSONObject2), com.pushsdk.a.d, new com.xunmeng.pinduoduo.app_widget.network.a<Response<CcGdEntity>>() { // from class: com.xunmeng.pinduoduo.app_widget.gd.CcGdService.1.1
                            @Override // com.xunmeng.pinduoduo.app_widget.network.a
                            public void b(int i, Response<CcGdEntity> response) {
                                CcGdService.this.onCheckSuccess(response.getResult(), aVar);
                            }

                            @Override // com.xunmeng.pinduoduo.app_widget.network.a
                            public void c(int i, HttpError httpError) {
                                Logger.logI("CcGdService", "check onResponseError " + httpError, "0");
                                CcGdService.this.giveCheckResult(aVar, com.pushsdk.a.d, "server error");
                            }
                        });
                    } else {
                        CcGdService.this.giveCheckResult(aVar, com.pushsdk.a.d, "business cant empty");
                    }
                }
            }
        });
    }

    public void onCheckSuccess(final CcGdEntity ccGdEntity, final com.xunmeng.pinduoduo.api_widget.interfaces.a aVar) {
        ThreadPool.getInstance().computeTask(ThreadBiz.CS, "CcGdService#onCheckSuccess", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.gd.CcGdService.2
            @Override // java.lang.Runnable
            public void run() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072jx", "0");
                CcGdEntity ccGdEntity2 = ccGdEntity;
                if (ccGdEntity2 == null) {
                    CcGdService.this.giveCheckResult(aVar, com.pushsdk.a.d, "server data empty");
                    return;
                }
                String transData = ccGdEntity2.getTransData();
                if (!ccGdEntity.isEnable()) {
                    CcGdService.this.giveCheckResult(aVar, transData, "server un enable");
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072jF", "0");
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(transData)) {
                    try {
                        jSONObject.put("cc_gd_trans_out", transData);
                    } catch (Exception e) {
                        Logger.e("CcGdService", e);
                    }
                }
                aVar.a(0, jSONObject);
            }
        });
    }

    public void onStartResponseSuccess(final Response<CcGdEntity> response, final com.xunmeng.pinduoduo.api_widget.interfaces.c cVar) {
        ThreadPool.getInstance().computeTask(ThreadBiz.CS, "CcGdService#onStartResponseSuccess", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.gd.CcGdService.4
            @Override // java.lang.Runnable
            public void run() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072jv", "0");
                CcGdEntity ccGdEntity = (CcGdEntity) response.getResult();
                if (ccGdEntity == null) {
                    CcGdService.this.giveStartResult(cVar, com.pushsdk.a.d, "result is null");
                    return;
                }
                final String transData = ccGdEntity.getTransData();
                if (!ccGdEntity.isEnable()) {
                    CcGdService.this.giveStartResult(cVar, transData, "server un enable");
                    return;
                }
                String ccId = ccGdEntity.getCcId();
                if (TextUtils.isEmpty(ccId)) {
                    CcGdService.this.giveStartResult(cVar, transData, "server id empty");
                } else if (!j.a().l(ccId)) {
                    CcGdService.this.giveStartResult(cVar, transData, "server id error");
                } else {
                    JsonObject infoTrace = ccGdEntity.getInfoTrace();
                    if (infoTrace != null) {
                        m.b().q(ccGdEntity.getCcId(), infoTrace.toString());
                    }
                    ICcOpenService iCcOpenService = (ICcOpenService) Router.build("cc_open_service").getGlobalService(ICcOpenService.class);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("cc_id", ccId);
                    } catch (JSONException e) {
                        Logger.i("CcGdService", e);
                    }
                    iCcOpenService.open(jSONObject, new com.xunmeng.pinduoduo.api_widget.interfaces.b() { // from class: com.xunmeng.pinduoduo.app_widget.gd.CcGdService.4.1
                        @Override // com.xunmeng.pinduoduo.api_widget.interfaces.b
                        public void a(int i, JSONObject jSONObject2) {
                            Logger.logI("CcGdService", "open result == " + i, "0");
                            if (i == 0) {
                                com.xunmeng.pinduoduo.app_widget.stub.b.a().c();
                                if (cVar != null) {
                                    if (jSONObject2 == null) {
                                        jSONObject2 = new JSONObject();
                                    }
                                    if (!TextUtils.isEmpty(transData)) {
                                        try {
                                            jSONObject2.put("cc_gd_trans_out", transData);
                                        } catch (Exception e2) {
                                            Logger.e("CcGdService", e2);
                                        }
                                    }
                                    cVar.a(0, jSONObject2);
                                    return;
                                }
                                return;
                            }
                            String str = null;
                            if (jSONObject2 != null) {
                                str = jSONObject2.toString();
                            }
                            CcGdService ccGdService = CcGdService.this;
                            com.xunmeng.pinduoduo.api_widget.interfaces.c cVar2 = cVar;
                            String str2 = transData;
                            ccGdService.giveStartResult(cVar2, str2, "result failed ;" + str);
                        }
                    });
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.api_widget.interfaces.ICcGdService
    public void start(final String str, final JSONObject jSONObject, final JSONObject jSONObject2, final com.xunmeng.pinduoduo.api_widget.interfaces.c cVar) {
        ThreadPool.getInstance().computeTask(ThreadBiz.CS, "CcGdService #start", new Runnable() { // from class: com.xunmeng.pinduoduo.app_widget.gd.CcGdService.3
            @Override // java.lang.Runnable
            public void run() {
                Logger.logI("CcGdService", "start call, bus = " + str + ", extra = " + jSONObject + ", listener = " + cVar, "0");
                if (!l.U("CcGdService")) {
                    CcGdService.this.giveStartResult(cVar, com.pushsdk.a.d, "ab close");
                    return;
                }
                String str2 = str;
                if (str2 != null && !TextUtils.isEmpty(str2)) {
                    com.xunmeng.pinduoduo.app_widget.network.b.c("/api/blinken/channel_c/start/guide", a.a().b(str, jSONObject, jSONObject2), com.pushsdk.a.d, new com.xunmeng.pinduoduo.app_widget.network.a<Response<CcGdEntity>>() { // from class: com.xunmeng.pinduoduo.app_widget.gd.CcGdService.3.1
                        @Override // com.xunmeng.pinduoduo.app_widget.network.a
                        public void b(int i, Response<CcGdEntity> response) {
                            CcGdService.this.onStartResponseSuccess(response, cVar);
                        }

                        @Override // com.xunmeng.pinduoduo.app_widget.network.a
                        public void c(int i, HttpError httpError) {
                            CcGdService.this.giveStartResult(cVar, com.pushsdk.a.d, "server error");
                        }
                    });
                } else {
                    CcGdService.this.giveStartResult(cVar, com.pushsdk.a.d, "business cant empty");
                }
            }
        });
    }
}
