package com.xunmeng.pinduoduo.effect_plgx;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public final class EHttpCall {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface HttpCallback {
        void onFailure(Exception exc);

        void onResponseError(int i, String str);

        void onResponseSuccess(int i, String str);
    }

    public void requestServerData(String str, String str2, boolean z, long j, final HttpCallback httpCallback) {
        HttpCall.get().method("POST").url(str2).params(str).callbackOnMain(z).requestTimeout(j).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.effect_plgx.EHttpCall.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                HttpCallback httpCallback2 = httpCallback;
                if (httpCallback2 != null) {
                    httpCallback2.onFailure(exc);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String str3;
                if (httpError != null) {
                    i = httpError.getError_code();
                }
                if (httpError != null) {
                    str3 = httpError.getError_msg();
                } else {
                    str3 = a.d;
                }
                HttpCallback httpCallback2 = httpCallback;
                if (httpCallback2 != null) {
                    httpCallback2.onResponseError(i, str3);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            public void onResponseSuccess(int i, String str3) {
                HttpCallback httpCallback2 = httpCallback;
                if (httpCallback2 != null) {
                    httpCallback2.onResponseSuccess(i, str3);
                }
            }
        }).build().execute();
    }

    public void requestServerData(HashMap<String, String> hashMap, String str, boolean z, final HttpCallback httpCallback) {
        HttpCall.get().method("POST").url(str).params(hashMap).callbackOnMain(z).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.effect_plgx.EHttpCall.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                HttpCallback httpCallback2 = httpCallback;
                if (httpCallback2 != null) {
                    httpCallback2.onFailure(exc);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String str2;
                if (httpError != null) {
                    i = httpError.getError_code();
                }
                if (httpError != null) {
                    str2 = httpError.getError_msg();
                } else {
                    str2 = a.d;
                }
                HttpCallback httpCallback2 = httpCallback;
                if (httpCallback2 != null) {
                    httpCallback2.onResponseError(i, str2);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            public void onResponseSuccess(int i, String str2) {
                HttpCallback httpCallback2 = httpCallback;
                if (httpCallback2 != null) {
                    httpCallback2.onResponseSuccess(i, str2);
                }
            }
        }).build().execute();
    }
}
