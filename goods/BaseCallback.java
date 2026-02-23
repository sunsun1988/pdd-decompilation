package com.xunmeng.pinduoduo.goods;

import com.aimi.android.common.cmt.CMTCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.goods.model.ac;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class BaseCallback<T> extends CMTCallback<T> {
    private ac refresher;
    private final int requestId;

    /* JADX INFO: Access modifiers changed from: protected */
    public void onRes() {
        ac acVar = this.refresher;
        if (acVar != null) {
            acVar.u(this.requestId);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BaseCallback(int i, ac acVar) {
        this.requestId = i;
        this.refresher = acVar;
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
    public void onFailure(Exception exc) {
        onRes();
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
    public void onResponseError(int i, HttpError httpError) {
        onRes();
    }
}
