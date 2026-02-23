package com.xunmeng.pinduoduo.api_login.interfaces;

import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface e {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void onFailure(JSONObject jSONObject);

        void onResponseError(JSONObject jSONObject);

        void onResponseSuccess(JSONObject jSONObject);
    }

    e disableAutoHandleFailure();

    e disableAutoHandleResponseError();

    e disableAutoShowLoading();

    void finish();

    List<com.xunmeng.pinduoduo.api_login.entity.b> getAllLoginSavedAccountItems();

    void goToPhoneLoginPage();

    void gotoTermsListPage();

    void init();

    e setCallbackListener(a aVar);

    void setCondition(com.xunmeng.pinduoduo.arch.foundation.a.e<Boolean> eVar);

    void startLoginByLoginCredit(String str, String str2);

    void startLoginByMobileAndCode(String str, String str2, String str3, String str4);

    void startLoginByMobileIdAndMobileDesAndCode(String str, String str2, String str3);

    void startLoginByVirtualCode(String str, String str2);

    void startLoginSavedAccountByLastLoginType(com.xunmeng.pinduoduo.api_login.entity.b bVar);

    void startLoginSavedAccountByLocalSavedToken(com.xunmeng.pinduoduo.api_login.entity.b bVar, String str);

    void startQQLogin();

    void startWeiBoLogin();

    void startWxLogin();
}
