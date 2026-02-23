package com.xunmeng.pinduoduo.express.d;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.express.ExpressMapFragmentWithWeb;
import com.xunmeng.pinduoduo.express.entry.NewExpressEntity;
import com.xunmeng.pinduoduo.express.interfaces.d;
import com.xunmeng.pinduoduo.interfaces.RequestCallback;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.express.interfaces.c f14788a;
    public ProductListView b;

    public void e(d dVar, final boolean z, final RequestCallback<NewExpressEntity> requestCallback, int i, int i2, String str, String str2, final int i3, int i4) {
        boolean z2;
        if (requestCallback == null) {
            return;
        }
        if (requestCallback instanceof com.xunmeng.pinduoduo.express.interfaces.a) {
            com.xunmeng.pinduoduo.express.interfaces.a aVar = (com.xunmeng.pinduoduo.express.interfaces.a) requestCallback;
            if ((i3 == 0 || i3 == 2) && i4 == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            aVar.p(z2);
        }
        requestCallback.beforeRequest();
        String str3 = null;
        if (i3 != 0 && i3 != 2) {
            if (i3 == 1) {
                str3 = com.xunmeng.pinduoduo.express.b.a.c(str, str2, i, i2, this.f14788a.getListId());
            }
        } else if (dVar.z()) {
            str3 = com.xunmeng.pinduoduo.express.b.a.b(dVar.w(), dVar.x(), dVar.y(), i4, str, dVar.A());
        } else {
            str3 = com.xunmeng.pinduoduo.express.b.a.a(str, i4);
        }
        final String str4 = str3;
        com.xunmeng.pinduoduo.express.b.b.e(str4, this.f14788a.requestTag(), new CMTCallback<NewExpressEntity>() { // from class: com.xunmeng.pinduoduo.express.d.b.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: f */
            public void onResponseSuccess(int i5, NewExpressEntity newExpressEntity) {
                if (b.this.f14788a != null && b.this.f14788a.isAdded() && newExpressEntity != null) {
                    requestCallback.requestSuccess(i3, newExpressEntity);
                    int i6 = i3;
                    if ((i6 == 0 || i6 == 2) && newExpressEntity.shipping == null && !TextUtils.isEmpty(str4)) {
                        PLog.logE("ExpressModel", "requestOrderExpress(), request = " + str4 + ". shipping is null error, response = " + newExpressEntity, "0");
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if ((b.this.f14788a instanceof ExpressMapFragmentWithWeb) && b.this.f14788a.isAdded() && i3 == 0) {
                    ((ExpressMapFragmentWithWeb) b.this.f14788a).s(true);
                }
                if (!z) {
                    requestCallback.onFailure(exc);
                } else if (b.this.b != null) {
                    b.this.b.stopRefresh();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i5, HttpError httpError) {
                if (b.this.f14788a != null && b.this.f14788a.isAdded() && !z) {
                    requestCallback.requestError(i3, httpError);
                }
            }
        });
    }

    public void c(d dVar, RequestCallback<NewExpressEntity> requestCallback, int i, int i2, String str, String str2, int i3) {
        int i4;
        if (i3 != 0 && i3 != 2) {
            i4 = 0;
        } else {
            i4 = 1;
        }
        e(dVar, false, requestCallback, i, i2, str, str2, i3, i4);
    }

    public void d(d dVar, ProductListView productListView, boolean z, RequestCallback<NewExpressEntity> requestCallback, int i, int i2, String str, String str2, int i3) {
        int i4;
        if (i3 != 0 && i3 != 2) {
            i4 = 0;
        } else {
            i4 = 1;
        }
        this.b = productListView;
        e(dVar, z, requestCallback, i, i2, str, str2, i3, i4);
    }

    public b(com.xunmeng.pinduoduo.express.interfaces.c cVar) {
        this.f14788a = cVar;
    }
}
