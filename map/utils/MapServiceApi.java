package com.xunmeng.pinduoduo.map.utils;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MapServiceApi {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface IMapCallback {
        void onFailure(Exception exc);

        void onResponseError(int i, HttpError httpError);

        void onResponseSuccess(int i, String str);
    }

    public static void requestMap(String str, JSONObject jSONObject, final IMapCallback iMapCallback) {
        HttpCall.get().header(c.b()).method("POST").params(jSONObject.toString()).callbackOnMain(true).url(com.xunmeng.pinduoduo.aj.b.i(str, null)).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.map.utils.MapServiceApi.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, String str2) {
                IMapCallback.this.onResponseSuccess(i, str2);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                IMapCallback.this.onFailure(exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                IMapCallback.this.onResponseError(i, httpError);
            }
        }).build().execute();
    }
}
