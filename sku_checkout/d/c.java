package com.xunmeng.pinduoduo.sku_checkout.d;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.sku_checkout.entity.FavMallResponse;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends b {

    /* renamed from: a  reason: collision with root package name */
    public boolean f21578a;

    @Deprecated
    public void b(String str, String str2, String str3, String str4) {
        if (this.f21578a) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074WY", "0");
            return;
        }
        this.f21578a = true;
        this.d.aa(new CMTCallback<FavMallResponse>() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.c.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, FavMallResponse favMallResponse) {
                if (!com.xunmeng.pinduoduo.util.x.a(c.this.e)) {
                    return;
                }
                c.this.c.cf(favMallResponse);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                super.onEndCall();
                c.this.f21578a = false;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074Xq\u0005\u0007%d", "0", Integer.valueOf(i));
                if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
                    c.this.c.aD(httpError.getError_msg());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
            }
        }, str, str2, str3, str4);
    }

    public void f(com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar) {
        if (bVar == null) {
            return;
        }
        b(bVar.e, "101003", com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.al(bVar.b), "50");
    }

    public c(d dVar, com.xunmeng.pinduoduo.sku_checkout.g.a aVar, Context context) {
        super(dVar, aVar, context);
        this.f21578a = false;
    }
}
