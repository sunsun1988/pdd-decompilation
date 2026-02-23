package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends e {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean a(final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, Message message) {
        final String j = com.xunmeng.pinduoduo.basekit.util.l.j(getParams(), BaseFragment.EXTRA_KEY_PUSH_URL);
        if (TextUtils.isEmpty(j)) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00072UB", "0");
            return true;
        }
        JsonObject g = com.xunmeng.pinduoduo.basekit.util.l.g(getParams(), "coupon_params");
        if (g != null && g.entrySet().size() > 0) {
            HttpCall.Builder header = HttpCall.get().header(com.xunmeng.pinduoduo.aj.c.b());
            header.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/promotion/auto_take_merchant_coupon").method("POST").requestTimeout(300L).params(com.xunmeng.pinduoduo.chat.api.foundation.f.e(g)).callback(new CMTCallback<JsonObject>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.d.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, JsonObject jsonObject) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072UV\u0005\u0007%s", "0", jsonObject);
                    RouterService.getInstance().go(bVar.e(), j, null);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    super.onFailure(exc);
                    PLog.i("AutoTakeCouponOrderClickAction", exc);
                    RouterService.getInstance().go(bVar.e(), j, null);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    super.onResponseError(i, httpError);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072UW\u0005\u0007%s", "0", httpError);
                    RouterService.getInstance().go(bVar.e(), j, null);
                }
            }).build().execute();
        }
        return true;
    }
}
