package com.xunmeng.pinduoduo.wallet.common.plugin.proxy;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.wallet.common.network.Action;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ProxyBizCallback<T> extends com.xunmeng.pinduoduo.wallet.common.network.a<T> {
    @Override // com.xunmeng.pinduoduo.wallet.common.network.i
    public void onResponseErrorWithAction(int i, HttpError httpError, T t, Action action) {
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.network.i
    public void onResponseSuccess(int i, T t) {
    }
}
