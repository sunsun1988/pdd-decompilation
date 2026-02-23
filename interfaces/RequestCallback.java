package com.xunmeng.pinduoduo.interfaces;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface RequestCallback<T> {
    void beforeRequest();

    void onFailure(Exception exc);

    void requestError(int i, HttpError httpError);

    void requestSuccess(int i, T t);
}
