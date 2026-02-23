package com.xunmeng.pinduoduo.translink.strategy.api;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.aj.b;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.j.c;
import com.xunmeng.pinduoduo.translink.response.TransLinkResponse;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a implements com.xunmeng.pinduoduo.translink.strategy.a {
    private static final String c = b.a(NewBaseApplication.getContext()) + "/api/aquarius/translink/v1";

    @Override // com.xunmeng.pinduoduo.translink.strategy.a
    public void b(com.xunmeng.pinduoduo.translink.c.a aVar, final com.xunmeng.pinduoduo.translink.b.a aVar2) {
        ApiStrategyRequest apiStrategyRequest = new ApiStrategyRequest();
        apiStrategyRequest.setContext(aVar.a());
        apiStrategyRequest.setOpenUrl(aVar.b());
        apiStrategyRequest.setBizData(aVar.c());
        apiStrategyRequest.setInstallToken(DeviceUtil.getUUID(NewBaseApplication.getContext()));
        String p = c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.translink.strategy.api.ApiStrategy");
        if (TextUtils.isEmpty(p)) {
            p = com.pushsdk.a.d;
        }
        apiStrategyRequest.setAndroidId(p);
        apiStrategyRequest.setLaunchType(j.d().a());
        final TransLinkResponse transLinkResponse = new TransLinkResponse();
        HttpCall.get().method("POST").url(c).requestTimeout(aVar.e()).params(JSONFormatUtils.toJson(apiStrategyRequest)).callback(new CMTCallback<ApiStrategyResponse>() { // from class: com.xunmeng.pinduoduo.translink.strategy.api.a.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, ApiStrategyResponse apiStrategyResponse) {
                if (apiStrategyResponse.isSuccess()) {
                    transLinkResponse.setUrl(apiStrategyResponse.getResult().getUrl());
                    transLinkResponse.setBizData(apiStrategyResponse.getResult().getBizData());
                    aVar2.c(transLinkResponse);
                    return;
                }
                com.xunmeng.pinduoduo.translink.b.a aVar3 = aVar2;
                aVar3.d("error_code:" + apiStrategyResponse.getErrorCode());
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                com.xunmeng.pinduoduo.translink.b.a aVar3 = aVar2;
                aVar3.d("failure with exception: " + l.s(exc));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                com.xunmeng.pinduoduo.translink.b.a aVar3 = aVar2;
                aVar3.d("failure for response error: " + i);
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.translink.strategy.a
    public String a() {
        return "api_strategy";
    }
}
