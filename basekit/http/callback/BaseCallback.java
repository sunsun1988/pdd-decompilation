package com.xunmeng.pinduoduo.basekit.http.callback;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class BaseCallback {
    public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
        onResponseError(i, httpError);
    }

    @Deprecated
    public void onResponseError(int i, HttpError httpError) {
    }

    public void onFailure(Exception exc) {
    }

    public void onEndCall() {
    }

    public void onPreCall() {
    }
}
