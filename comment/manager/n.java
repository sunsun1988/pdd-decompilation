package com.xunmeng.pinduoduo.comment.manager;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n extends com.xunmeng.pinduoduo.comment_base.a.a {
    private int c;

    public void b(String str, int i, final CMTCallback<com.xunmeng.pinduoduo.comment.model.e> cMTCallback) {
        HashMap<String, String> hashMap = new HashMap<>(4);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "tab_id", str);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "sdk_version", String.valueOf(this.c));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "offset", String.valueOf(i));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "page_size", GalerieService.APPID_OTHERS);
        HttpCall.get().url(com.xunmeng.pinduoduo.comment.g.b.a()).params(hashMap).method("POST").tag(o()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<com.xunmeng.pinduoduo.comment.model.e>() { // from class: com.xunmeng.pinduoduo.comment.manager.n.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, com.xunmeng.pinduoduo.comment.model.e eVar) {
                CMTCallback cMTCallback2 = cMTCallback;
                if (cMTCallback2 != null) {
                    cMTCallback2.onResponseSuccess(i2, eVar);
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public com.xunmeng.pinduoduo.comment.model.e parseResponseString(String str2) throws Throwable {
                Logger.logI("LiveDynamicEffectDataSource", "requestDynamicEffectTabDetail.parseResponseString:" + str2, "0");
                return (com.xunmeng.pinduoduo.comment.model.e) JSONFormatUtils.fromJson(new JSONObject(str2).optString("result"), com.xunmeng.pinduoduo.comment.model.e.class);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                CMTCallback cMTCallback2 = cMTCallback;
                if (cMTCallback2 != null) {
                    cMTCallback2.onFailure(exc);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                super.onResponseError(i2, httpError);
                CMTCallback cMTCallback2 = cMTCallback;
                if (cMTCallback2 != null) {
                    cMTCallback2.onResponseError(i2, httpError);
                }
            }
        }).build().execute();
    }

    public void a(int i) {
        this.c = i;
    }
}
