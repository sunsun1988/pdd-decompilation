package com.xunmeng.pinduoduo.login.helper;

import android.app.Activity;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.Window;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.api_login.interfaces.e;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.login.c.a;
import com.xunmeng.pinduoduo.number.api.PhoneNumberService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class LoginMethodsImpl implements android.arch.lifecycle.f, com.xunmeng.pinduoduo.api_login.interfaces.e, a.InterfaceC0707a {
    private e.a callbackListener;
    private Activity mActivity;
    private String mLoginScene;
    private Fragment mPddFragment;
    private com.xunmeng.pinduoduo.login.c.d presenter;
    private final String classPath = "com.xunmeng.pinduoduo.login.helper.LoginMethodsImpl";
    private long createTime = 0;
    private String mobileDes = com.pushsdk.a.d;
    private String mobileId = com.pushsdk.a.d;
    private final List<String> eventList = new ArrayList();
    private boolean hasRegisteredReceiver = false;
    private boolean disableAutoHandleResponseError = false;
    private boolean disableAutoHandleFailure = false;
    private List<Object> requestTags = new ArrayList();
    private final PhoneNumberService phoneNumberService = (PhoneNumberService) Router.build("PhoneNumberService").getModuleService(PhoneNumberService.class);
    boolean isNewUser = false;
    private String mLoginReferPageSn = com.pushsdk.a.d;
    private MessageReceiver receiver = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.login.helper.LoginMethodsImpl.1
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            LoginMethodsImpl.this.onReceive(message0);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void onReceive(Message0 message0) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073RA\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", this.mLoginScene, message0.name, com.xunmeng.pinduoduo.login.util.b.i(message0.payload.toString()));
        if (TextUtils.equals(message0.name, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
            if (message0.payload.optInt("type") == 0) {
                finish();
            }
        } else if (TextUtils.equals(this.mLoginScene, this.presenter.aC())) {
            this.presenter.ar(message0, com.pushsdk.a.d);
        }
    }

    private synchronized void registerReceiver() {
        if (this.hasRegisteredReceiver) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073R5\u0005\u0007%s", "0", this.mLoginScene);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073R6\u0005\u0007%s", "0", this.mLoginScene);
        this.mPddFragment.getLifecycle().a(this);
        registerEvent("login_message", "PDD_ID_CONFIRM_4540", BotMessageConstants.LOGIN_VERIFY_RES, BotMessageConstants.LOGIN_STATUS_CHANGED, "unbind_login", "loginForceBindMobile");
        this.hasRegisteredReceiver = true;
    }

    private synchronized void unRegisterReceiver() {
        if (!this.hasRegisteredReceiver) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Re\u0005\u0007%s", "0", this.mLoginScene);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Rf\u0005\u0007%s", "0", this.mLoginScene);
        HttpCall.cancel(this.requestTags);
        if (AbTest.instance().isFlowControl("ab_login_requestTags_6090", true)) {
            this.requestTags = new ArrayList();
        }
        this.mPddFragment.getLifecycle().b(this);
        MessageCenter.getInstance().unregister(this.receiver);
        this.hasRegisteredReceiver = false;
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public com.xunmeng.pinduoduo.api_login.interfaces.e disableAutoHandleFailure() {
        this.disableAutoHandleFailure = true;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public com.xunmeng.pinduoduo.api_login.interfaces.e disableAutoHandleResponseError() {
        this.disableAutoHandleResponseError = true;
        return this;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073QG\u0005\u0007%s", "0", this.mLoginScene);
        finish();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073QF\u0005\u0007%s", "0", this.mLoginScene);
        if (!this.presenter.i) {
            this.presenter.aP();
        }
    }

    @Override // com.aimi.android.common.interfaces.TagFactory
    public synchronized Object requestTag() {
        String str;
        str = StringUtil.get32UUID();
        this.requestTags.add(str);
        return str;
    }

    private void goToPhonePage(final long j) {
        boolean z;
        String str;
        this.presenter.W(com.pushsdk.a.d, LoadingType.BLACK.name);
        com.xunmeng.pinduoduo.number.api.c fuzzyNumber = this.phoneNumberService.getFuzzyNumber(1001);
        if (fuzzyNumber != null && fuzzyNumber.c && !TextUtils.isEmpty(fuzzyNumber.f18595a)) {
            z = true;
        } else {
            z = false;
        }
        if (j >= 100 && !z) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Login, "LoginMethodsImpl#goToPhonePage", new Runnable(this, j) { // from class: com.xunmeng.pinduoduo.login.helper.a

                /* renamed from: a  reason: collision with root package name */
                private final LoginMethodsImpl f17113a;
                private final long b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17113a.lambda$goToPhonePage$0$LoginMethodsImpl(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17113a = this;
                    this.b = j;
                }
            }, 100L);
            return;
        }
        if (fuzzyNumber != null) {
            str = fuzzyNumber.f18595a;
        } else {
            str = com.pushsdk.a.d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073RK\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), str);
        this.presenter.aP();
        goToPhonePageImpl(z);
    }

    private void goToPhonePageImpl(boolean z) {
        if (z) {
            this.presenter.aN(new Bundle(), true);
            return;
        }
        boolean z2 = this.presenter.k;
        Logger.logI("Pdd.LoginMethodsImpl", "is show international fragment,service ab:" + z2, "0");
        this.presenter.aL(new Bundle());
    }

    private void handleUrl(String str) {
        if (this.isNewUser) {
            new f(this.mActivity).b();
        } else if (str.contains("link_url")) {
            try {
                String optString = k.a(str).optString("link_url");
                String y = com.xunmeng.pinduoduo.apollo.a.l().y("personal.phone_binding_match", "psnl_phone_binding");
                if (!TextUtils.isEmpty(optString) && optString.contains(y)) {
                    Uri.Builder buildUpon = r.a(optString).buildUpon();
                    Uri.Builder appendQueryParameter = buildUpon.appendQueryParameter(Consts.STATUS_CODE, com.pushsdk.a.d + this.phoneNumberService.getStatus(1001).ordinal());
                    optString = appendQueryParameter.appendQueryParameter(GestureAction.ACTION_START, com.pushsdk.a.d + this.createTime).toString();
                }
                RouterService.getInstance().go(this.mActivity, optString, null);
            } catch (JSONException e) {
                Logger.logI("Pdd.LoginMethodsImpl", "Response JSONException:" + e, "0");
            }
        } else {
            try {
                JSONObject optJSONObject = k.a(str).optJSONObject("result");
                if (optJSONObject != null && !TextUtils.isEmpty(optJSONObject.optString("bind_url"))) {
                    RouterService.getInstance().go(this.mActivity, optJSONObject.optString("bind_url"), null);
                }
            } catch (JSONException e2) {
                Logger.i("Pdd.LoginMethodsImpl", e2);
            }
        }
    }

    private void registerEvent(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            synchronized (this.eventList) {
                for (String str : strArr) {
                    if (!this.eventList.contains(str)) {
                        this.eventList.add(str);
                    }
                }
                MessageCenter.getInstance().register(this.receiver, this.eventList);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public com.xunmeng.pinduoduo.api_login.interfaces.e disableAutoShowLoading() {
        this.presenter.V(true);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public void finish() {
        com.xunmeng.pinduoduo.login.c.d dVar = this.presenter;
        if (dVar != null) {
            dVar.aP();
        }
        unRegisterReceiver();
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public Activity getActivity() {
        return this.mPddFragment.getActivity();
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public Context getContext() {
        return this.mPddFragment.getContext();
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public PDDFragment getFragment() {
        Fragment fragment = this.mPddFragment;
        if (fragment instanceof PDDFragment) {
            return (PDDFragment) fragment;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public void gotoTermsListPage() {
        this.presenter.O();
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public void init() {
        if (this.presenter == null) {
            com.xunmeng.pinduoduo.login.c.d dVar = new com.xunmeng.pinduoduo.login.c.d();
            this.presenter = dVar;
            dVar.attachView(this);
            FragmentActivity activity = this.mPddFragment.getActivity();
            this.mActivity = activity;
            if (activity != null && (activity instanceof BaseFragmentActivity)) {
                String str = (String) l.h(((BaseFragmentActivity) activity).getPageContext(), "page_sn");
                this.mLoginReferPageSn = str;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Pu\u0005\u0007%s", "0", str);
            }
            if (!TextUtils.isEmpty(this.mLoginScene)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073PV\u0005\u0007%s\u0005\u0007%s", "0", this.mLoginScene, this.mLoginReferPageSn);
                this.presenter.aB(this.mLoginScene, this.mLoginReferPageSn);
            }
            this.presenter.aD();
            Window window = null;
            Activity activity2 = this.mActivity;
            if (activity2 != null) {
                window = activity2.getWindow();
            }
            if (window != null) {
                this.presenter.Q(window.getDecorView());
            }
            this.presenter.B(true);
            this.createTime = System.currentTimeMillis();
        }
        registerReceiver();
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public boolean isAdded() {
        return this.mPddFragment.isAdded();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$goToPhonePage$0$LoginMethodsImpl(long j) {
        goToPhonePage(j - 100);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onFailure$1$LoginMethodsImpl() {
        this.presenter.at();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onResponseError$2$LoginMethodsImpl(HttpError httpError, JSONObject jSONObject) {
        this.presenter.au(httpError, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onFailure(Exception exc) {
        this.presenter.aP();
        if (!this.disableAutoHandleFailure) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Login, "LoginMethodsImplOnFailure", new Runnable(this) { // from class: com.xunmeng.pinduoduo.login.helper.b

                /* renamed from: a  reason: collision with root package name */
                private final LoginMethodsImpl f17114a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17114a.lambda$onFailure$1$LoginMethodsImpl();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17114a = this;
                }
            }, 1000L);
        }
        e.a aVar = this.callbackListener;
        if (aVar != null) {
            aVar.onFailure(new JSONObject());
        }
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onResponseError(final HttpError httpError, final JSONObject jSONObject) {
        JSONObject a2;
        this.presenter.aP();
        if (!this.disableAutoHandleResponseError) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Login, "LoginMethodsImpl#onResponseError", new Runnable(this, httpError, jSONObject) { // from class: com.xunmeng.pinduoduo.login.helper.c

                /* renamed from: a  reason: collision with root package name */
                private final LoginMethodsImpl f17115a;
                private final HttpError b;
                private final JSONObject c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17115a.lambda$onResponseError$2$LoginMethodsImpl(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17115a = this;
                    this.b = httpError;
                    this.c = jSONObject;
                }
            }, 1000L);
        }
        JSONObject jSONObject2 = null;
        try {
            if (jSONObject == null) {
                a2 = new JSONObject();
            } else {
                a2 = k.a(jSONObject.toString());
            }
            jSONObject2 = a2;
            if (httpError != null) {
                jSONObject2.put(Consts.ERRPR_CODE, httpError.getError_code());
                if (com.xunmeng.pinduoduo.login.a.a.Y()) {
                    jSONObject2.putOpt(Consts.ERROR_MSG, httpError.getError_msg());
                }
            }
        } catch (JSONException e) {
            Logger.i("Pdd.LoginMethodsImpl", e);
        }
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        e.a aVar = this.callbackListener;
        if (aVar != null) {
            aVar.onResponseError(jSONObject2);
        }
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onResponseSuccess(String str) {
        JSONObject jSONObject;
        this.presenter.aP();
        handleUrl(str);
        try {
            jSONObject = k.a(str);
        } catch (JSONException e) {
            Logger.i("Pdd.LoginMethodsImpl", e);
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        e.a aVar = this.callbackListener;
        if (aVar != null) {
            aVar.onResponseSuccess(jSONObject);
        }
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onSendsmsCodeSuccess(JSONObject jSONObject) {
        long j;
        if (jSONObject != null) {
            j = jSONObject.optLong("count_down_remaining_time");
        } else {
            j = 0;
        }
        Bundle bundle = new Bundle();
        bundle.putString("mobile_id", this.mobileId);
        bundle.putString("phone_number", this.mobileDes);
        bundle.putBoolean("init_status_bar", false);
        if (!com.xunmeng.pinduoduo.login.a.a.U()) {
            bundle.putLong("count_down_remaining_time", j);
        }
        this.presenter.aM(bundle);
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public void setCondition(com.xunmeng.pinduoduo.arch.foundation.a.e<Boolean> eVar) {
        this.presenter.aI(eVar);
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public void startLoginByLoginCredit(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("fuzzy_mobile", str);
            jSONObject.put("ticket", str2);
            jSONObject.put("device_id", MD5Utils.digest(com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.login.helper.LoginMethodsImpl")));
        } catch (JSONException e) {
            Logger.i("Pdd.LoginMethodsImpl", e);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Q4\u0005\u0007%s", "0", jSONObject);
        com.xunmeng.pinduoduo.login.util.a.o(LoginInfo.LoginType.Phone.app_id);
        this.presenter.w(jSONObject, com.xunmeng.pinduoduo.login.a.a.r());
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public void startLoginByMobileAndCode(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mobile", str);
            jSONObject.put("code", str2);
            jSONObject.put("login_app_id", LoginInfo.LoginType.Phone.app_id);
            if (str3 != null && str4 != null && com.xunmeng.pinduoduo.login.a.a.Y()) {
                jSONObject.putOpt("tel_code", str3);
                jSONObject.putOpt("country_id", str4);
            }
        } catch (JSONException e) {
            Logger.i("Pdd.LoginMethodsImpl", e);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Q4\u0005\u0007%s", "0", jSONObject);
        com.xunmeng.pinduoduo.login.util.a.o(LoginInfo.LoginType.Phone.app_id);
        this.presenter.w(jSONObject, com.xunmeng.pinduoduo.login.a.a.i());
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public void startLoginByMobileIdAndMobileDesAndCode(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mobile_id", str);
            jSONObject.put("mobile_des", str2);
            jSONObject.put("code", str3);
            jSONObject.put("login_app_id", LoginInfo.LoginType.Phone.app_id);
        } catch (JSONException e) {
            Logger.i("Pdd.LoginMethodsImpl", e);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Q4\u0005\u0007%s", "0", jSONObject);
        com.xunmeng.pinduoduo.login.util.a.o(LoginInfo.LoginType.Phone.app_id);
        this.presenter.w(jSONObject, com.xunmeng.pinduoduo.login.a.a.i());
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public void startQQLogin() {
        this.presenter.E();
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public void startWeiBoLogin() {
        this.presenter.K();
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public void startWxLogin() {
        this.presenter.A(false);
        this.presenter.G();
    }

    public LoginMethodsImpl(Fragment fragment, String str) {
        this.mPddFragment = fragment;
        this.mLoginScene = str;
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public List<com.xunmeng.pinduoduo.api_login.entity.b> getAllLoginSavedAccountItems() {
        return com.xunmeng.pinduoduo.api_login.b.a.a().b().s();
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public void goToPhoneLoginPage() {
        goToPhonePage(com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.apollo.a.l().y("auth.to_phone_page_delay_new", "600"), 600L));
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public void startLoginByVirtualCode(String str, String str2) {
        String t = com.xunmeng.pinduoduo.login.a.a.t();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("virtual_code", str);
            jSONObject.put("code", str2);
        } catch (JSONException e) {
            Logger.logE("Pdd.LoginMethodsImpl", e.getMessage(), "0");
        }
        com.xunmeng.pinduoduo.login.util.a.o(LoginInfo.LoginType.WX.app_id);
        this.presenter.W(ImString.getString((int) R.string.app_login_login_loading), LoadingType.BLACK.name);
        this.presenter.w(jSONObject, t);
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public void startLoginSavedAccountByLastLoginType(com.xunmeng.pinduoduo.api_login.entity.b bVar) {
        this.mobileDes = bVar.r();
        this.mobileId = bVar.p();
        this.presenter.aJ(bVar);
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public void startLoginSavedAccountByLocalSavedToken(com.xunmeng.pinduoduo.api_login.entity.b bVar, String str) {
        this.mobileDes = bVar.r();
        this.mobileId = bVar.p();
        this.presenter.aH(bVar, str);
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.b
    public void onLoginCallback(boolean z, String str, boolean z2) {
    }

    public void onRespSucErrCode(String str, JSONObject jSONObject) {
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onPddIdChange() {
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void a(com.xunmeng.pinduoduo.login.entity.a aVar) {
        com.xunmeng.pinduoduo.login.c.c.a(this, aVar);
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public boolean onAcceptPhoneService(String str) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.login.c.a.InterfaceC0707a
    public void onLoadSwitchAccountInfo(String str) {
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e
    public com.xunmeng.pinduoduo.api_login.interfaces.e setCallbackListener(e.a aVar) {
        this.callbackListener = aVar;
        return this;
    }
}
