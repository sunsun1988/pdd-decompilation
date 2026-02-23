package com.xunmeng.pinduoduo.sku.d;

import com.aimi.android.common.cmt.CMTCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a<T> extends CMTCallback<T> {
    public abstract void a(int i, HttpError httpError, c cVar);

    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
    public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
        c cVar;
        b bVar = (b) JSONFormatUtils.fromJson(str, b.class);
        if (bVar == null) {
            cVar = null;
        } else {
            cVar = bVar.f20917a;
        }
        a(i, httpError, cVar);
    }
}
