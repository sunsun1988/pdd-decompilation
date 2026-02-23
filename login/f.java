package com.xunmeng.pinduoduo.login;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.Log;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.api_login.entity.RelayAction;
import com.xunmeng.pinduoduo.api_login.entity.ResultAction;
import com.xunmeng.pinduoduo.api_login.interfaces.ILoginAction;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.common.track.a;
import com.xunmeng.pinduoduo.entity.UserEntity;
import com.xunmeng.pinduoduo.entity.UserProfileEntity;
import com.xunmeng.pinduoduo.helper.NotificationHelper;
import com.xunmeng.pinduoduo.interfaces.IRegionService;
import com.xunmeng.pinduoduo.login.module.AuthPresenter;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;
import okhttp3.af;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f implements com.xunmeng.pinduoduo.api_login.interfaces.c {
    public final List<Integer> u;
    public String x;
    public boolean y;
    private final List<String> K = new ArrayList();
    public String v = com.pushsdk.a.d;
    public String w = com.pushsdk.a.d;
    private final String L = "KEY_LAST_REPORT_UIN_TIME";
    private final String M = "com.xunmeng.pinduoduo.login.LoginServiceImpl";
    private long N = 0;
    private long O = 0;
    private final List<WeakReference<com.xunmeng.pinduoduo.api_login.interfaces.f>> P = new CopyOnWriteArrayList();
    private MessageReceiver Q = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.login.f.3
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            if (message0 != null) {
                f.this.z(message0);
            }
        }
    };

    private String U(Bundle bundle) {
        Intent a2;
        Bundle n;
        ForwardProps forwardProps;
        if (bundle == null) {
            return null;
        }
        ILoginAction iLoginAction = (ILoginAction) bundle.getParcelable(BaseFragment.EXTRA_ACTION);
        if (!(iLoginAction instanceof RelayAction) || (a2 = ((RelayAction) iLoginAction).a()) == null || (n = com.xunmeng.pinduoduo.aop_defensor.j.n(a2)) == null || (forwardProps = (ForwardProps) n.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) == null) {
            return null;
        }
        return forwardProps.getUrl();
    }

    public void D(String str) {
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073OC\u0005\u0007%s", "0", str);
        if (com.aimi.android.common.auth.b.K()) {
            af(com.aimi.android.common.auth.b.f());
        }
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public void a(Context context) {
        b(context, 0, null);
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public void e(boolean z, String str) {
        String str2;
        boolean z2 = false;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073P7\u0005\u0007%s", "0", Boolean.valueOf(com.aimi.android.common.auth.b.K()));
        if (com.aimi.android.common.auth.b.K()) {
            final String str3 = "LAST_REFRESH_TOKEN_4690" + com.aimi.android.common.auth.b.g();
            final long l = com.xunmeng.pinduoduo.login.util.a.l(str3);
            long currentTimeMillis = System.currentTimeMillis() - l;
            z2 = (currentTimeMillis < 0 || currentTimeMillis > 86400000) ? true : true;
            Logger.logI("Pdd.LoginServiceImpl", "refreshToken request " + z2, "0");
            if (com.xunmeng.pinduoduo.login.a.a.V()) {
                long m = com.xunmeng.pinduoduo.login.util.a.m();
                if (m > 0) {
                    com.xunmeng.pinduoduo.login.util.a.n(0L);
                    HashMap hashMap = new HashMap(2);
                    l.I(hashMap, "last_time", DateUtil.getOrderTime(m));
                    l.I(hashMap, GroupMemberFTSPO.UID, com.aimi.android.common.auth.b.g());
                    ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30019).o(63200).B(hashMap).p("login refresh token failed").F());
                }
            }
            JSONObject jSONObject = new JSONObject();
            if (com.xunmeng.pinduoduo.login.a.a.ah()) {
                if (z) {
                    z2 = true;
                }
                try {
                    jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, str);
                } catch (JSONException e) {
                    Logger.logE("Pdd.LoginServiceImpl", Log.getStackTraceString(e), "0");
                }
                str2 = "POST";
            } else {
                str2 = "GET";
            }
            if (z2) {
                com.xunmeng.pinduoduo.login.util.a.n(System.currentTimeMillis());
                com.xunmeng.pinduoduo.login.util.a.k(str3, System.currentTimeMillis());
                HttpCall.get().method(str2).url(com.xunmeng.pinduoduo.login.a.a.l()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.login.a.a.g()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.login.f.4
                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                    /* renamed from: d */
                    public void onResponseSuccess(int i, JSONObject jSONObject2) {
                        String str4;
                        Object[] objArr = new Object[2];
                        objArr[0] = Integer.valueOf(i);
                        if (jSONObject2 != null) {
                            str4 = jSONObject2.toString();
                        } else {
                            str4 = null;
                        }
                        objArr[1] = com.xunmeng.pinduoduo.login.util.b.i(str4);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Oy\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                        if (jSONObject2 != null && com.aimi.android.common.auth.b.K() && str3.contains(com.aimi.android.common.auth.b.g())) {
                            f.this.E(jSONObject2);
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onFailure(Exception exc) {
                        super.onFailure(exc);
                        Logger.i("Pdd.LoginServiceImpl", "onFailure:%s", exc);
                        com.xunmeng.pinduoduo.login.util.a.k(str3, l);
                    }

                    @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                    public void onResponseError(int i, HttpError httpError) {
                        super.onResponseError(i, httpError);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073OF\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), httpError);
                    }
                }).build().execute();
                ag();
            }
        }
        ag();
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public boolean g(Context context, ILoginAction iLoginAction) {
        if (context == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(BaseFragment.EXTRA_ACTION, iLoginAction);
        boolean z = context instanceof com.aimi.android.common.interfaces.c;
        if (z) {
            bundle.putSerializable(BaseFragment.EXTRA_KEY_REFERER, new HashMap(((com.aimi.android.common.interfaces.c) context).getPageContext()));
        }
        if (z) {
            HashMap hashMap = new HashMap(4);
            Map<String, String> passThroughContext = ((com.aimi.android.common.interfaces.c) context).getPassThroughContext();
            if (passThroughContext != null) {
                hashMap.putAll(passThroughContext);
            }
            if (!hashMap.isEmpty()) {
                bundle.putSerializable("_x_", hashMap);
            }
        }
        long currentTimeMillis = System.currentTimeMillis() - this.O;
        long f = com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.apollo.a.l().y("auth.pull_login_page_time_threshold_6130", "1000"), 1000L);
        if (AbTest.instance().isFlowControl("ab_login_duplicate_pull_login_page_6130", true) && currentTimeMillis > 0 && currentTimeMillis <= f) {
            HashMap hashMap2 = new HashMap();
            l.I(hashMap2, "time_gap", String.valueOf(currentTimeMillis));
            l.I(hashMap2, "stack_track", Log.getStackTraceString(new Throwable()));
            com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(61300).c(NewBaseApplication.getContext()).f("pull login page too frequently").g(hashMap2).l();
        }
        if (!(context instanceof Activity)) {
            Message0 message0 = new Message0(BotMessageConstants.LOGIN_REQUEST);
            message0.put(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, iLoginAction);
            MessageCenter.getInstance().send(message0);
        } else if (T((Activity) context, bundle)) {
            this.O = System.currentTimeMillis();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Qi", "0");
        } else {
            long currentTimeMillis2 = System.currentTimeMillis();
            long j = currentTimeMillis2 - this.N;
            long f2 = com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.apollo.a.l().y("auth.pull_native_login_page_time_threshold_6130", "200"), 200L);
            this.N = currentTimeMillis2;
            this.O = currentTimeMillis2;
            if (j > 0 && j <= f2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Qk\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), Long.valueOf(f2));
                Router.build("LoginActivity").addFlags(67108864).with(bundle).go(context);
            } else {
                Router.build("LoginActivity").with(bundle).go(context);
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public boolean h(Context context, Intent intent) {
        if (context == null) {
            return false;
        }
        if (intent == null) {
            intent = new Intent();
        }
        if (com.aimi.android.common.auth.b.K()) {
            ForwardProps forwardProps = (ForwardProps) com.xunmeng.pinduoduo.aop_defensor.j.i(intent, BaseFragment.EXTRA_KEY_PROPS);
            String str = null;
            if (forwardProps != null) {
                str = forwardProps.getUrl();
            }
            if (str == null) {
                str = com.pushsdk.a.d;
            }
            RouterService.getInstance().builder(context, str).A(com.xunmeng.pinduoduo.aop_defensor.j.n(intent)).r();
            return false;
        }
        return g(context, new RelayAction(intent));
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public void i(Context context, ForwardProps forwardProps) {
        j(context, forwardProps, null);
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public void m(JSONObject jSONObject) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073To\u0005\u0007%s", "0", jSONObject);
        String optString = jSONObject.optString(GroupMemberFTSPO.UID);
        String optString2 = jSONObject.optString("uin");
        String optString3 = jSONObject.optString("access_token");
        String optString4 = jSONObject.optString("login_type");
        this.v = jSONObject.optString("mobile_id");
        this.w = jSONObject.optString("mobile_des");
        com.xunmeng.pinduoduo.api_login.b.a.a().b().n(optString, optString2, optString3, optString4);
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public void n(String str, String str2, String str3, String str4) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Tp\u0005\u0007%s", "0", str4);
        com.xunmeng.pinduoduo.login.util.a.o(LoginInfo.getAppId(com.xunmeng.pinduoduo.basekit.commonutil.b.a(str4)));
        aa(NewBaseApplication.getContext(), str, str2, str3);
        Message0 message0 = new Message0(BotMessageConstants.USER_TOKEN_CHANGED);
        message0.put("status", 0);
        MessageCenter.getInstance().send(message0, true);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("access_token", str3);
        } catch (JSONException e) {
            Logger.i("Pdd.LoginServiceImpl", e);
        }
        Message0 message02 = new Message0(BotMessageConstants.LOGIN_STATUS_CHANGED);
        message02.put("type", 0);
        message02.put("login_info", jSONObject);
        MessageCenter.getInstance().send(message02, true);
        h.a();
    }

    public static void F() {
        MessageCenter.getInstance().send(new Message0(BotMessageConstants.LOGIN_USER_INFO));
    }

    private void R(LoginInfo loginInfo) {
        ICommonCallBack iCommonCallBack = AuthPresenter.callback;
        if (iCommonCallBack == null) {
            return;
        }
        int i = loginInfo.result;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        iCommonCallBack.invoke(60000, null);
                        return;
                    } else {
                        iCommonCallBack.invoke(60005, null);
                        return;
                    }
                }
                iCommonCallBack.invoke(60006, null);
                return;
            }
            iCommonCallBack.invoke(60000, null);
            return;
        }
        iCommonCallBack.invoke(0, loginInfo.authInfo);
    }

    private void S(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("old_access_token", str);
            jSONObject.put("new_access_token", str2);
        } catch (JSONException e) {
            Logger.e("Pdd.LoginServiceImpl", e);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073PI", "0");
        HttpCall.get().method("POST").params(jSONObject.toString()).url(com.xunmeng.pinduoduo.login.a.a.m()).header(com.xunmeng.pinduoduo.login.a.a.g()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.login.f.5
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                Logger.logI("Pdd.LoginServiceImpl", "reportTokenChangeSuccess.onResponseSuccess" + jSONObject2, "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                Logger.e("Pdd.LoginServiceImpl", exc);
            }
        }).build().execute();
    }

    private boolean T(Activity activity, Bundle bundle) {
        if (com.aimi.android.common.build.a.q) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ql", "0");
            return false;
        }
        String U = U(bundle);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073QS\u0005\u0007%s", "0", U);
        if (TextUtils.isEmpty(U)) {
            return false;
        }
        Uri a2 = r.a(U);
        if (!TextUtils.equals(q.a(a2, "login_entry"), "1")) {
            return false;
        }
        String a3 = q.a(a2, "login_scene");
        if (TextUtils.isEmpty(a3)) {
            return false;
        }
        if (!TextUtils.isEmpty(q.a(a2, "login_style"))) {
            Uri.Builder buildUpon = r.a("login.html?lego_minversion=5.71.0&lego_type=v8&lego_ssr_api=%2Fapi%2Flogin_lego_scene%2Fget_config%2Flogin_pages_index&pr_skip_native=1").buildUpon();
            for (String str : a2.getQueryParameterNames()) {
                buildUpon.appendQueryParameter(str, q.a(a2, str));
            }
            buildUpon.appendQueryParameter("success_route_url", U);
            String builder = buildUpon.toString();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073QU\u0005\u0007%s", "0", builder);
            RouterService.getInstance().builder(activity, builder).r();
        } else {
            V(activity, bundle, a3);
        }
        return true;
    }

    private com.xunmeng.pinduoduo.popup.highlayer.a V(final Activity activity, final Bundle bundle, final String str) {
        JSONObject jSONObject = new JSONObject();
        String U = U(bundle);
        if (!TextUtils.isEmpty(U)) {
            Uri a2 = r.a(U);
            for (String str2 : a2.getQueryParameterNames()) {
                try {
                    jSONObject.put(str2, q.a(a2, str2));
                } catch (JSONException e) {
                    Logger.i("Pdd.LoginServiceImpl", e);
                }
            }
        }
        try {
            jSONObject.put("login_scene", str);
        } catch (JSONException e2) {
            Logger.i("Pdd.LoginServiceImpl", e2);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Rp\u0005\u0007%s", "0", jSONObject.toString());
        return com.xunmeng.pinduoduo.popup.j.w().b("legofe_login_entry_one.html?lego_minversion=5.71.0&lego_type=v8&lego_ssr_api=%2Fapi%2Flogin_lego_scene%2Fget_config").c("login_entry_one").e(jSONObject).s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.login.f.7
            @Override // com.xunmeng.pinduoduo.popup.highlayer.e
            public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar, int i, String str3) {
                super.b(aVar, i, str3);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073On\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str3);
                com.xunmeng.pinduoduo.api_router.interfaces.d builder = RouterService.getInstance().builder(activity, r.a("login.html").buildUpon().appendQueryParameter("login_scene", str).toString());
                Bundle bundle2 = bundle;
                if (bundle2 != null) {
                    builder.A(bundle2);
                }
                builder.r();
            }
        }).r(new com.xunmeng.pinduoduo.popup.highlayer.a.a() { // from class: com.xunmeng.pinduoduo.login.f.6
            @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
            public void a(JSONObject jSONObject2) {
                JSONObject optJSONObject;
                ILoginAction iLoginAction;
                if (jSONObject2 == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ov", "0");
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ow\u0005\u0007%s", "0", jSONObject2.toString());
                if (jSONObject2.optInt("confirmed", 0) != 1 || (optJSONObject = jSONObject2.optJSONObject("user_info")) == null) {
                    return;
                }
                String optString = optJSONObject.optString("access_token");
                Bundle bundle2 = bundle;
                if (bundle2 != null && (iLoginAction = (ILoginAction) bundle2.getParcelable(BaseFragment.EXTRA_ACTION)) != null) {
                    iLoginAction.c(activity, true, optString);
                }
            }
        }).o(500).l().A(activity);
    }

    private Intent W(Context context, ForwardProps forwardProps, Map<String, String> map) {
        Intent intent = new Intent("com.xunmeng.pinduoduo.ACTION_NEW_PAGE_ACTIVITY");
        com.xunmeng.pinduoduo.aop_defensor.j.o(intent, BaseFragment.EXTRA_KEY_PROPS, forwardProps);
        if (context instanceof BaseFragmentActivity) {
            BaseFragmentActivity baseFragmentActivity = (BaseFragmentActivity) context;
            HashMap hashMap = new HashMap(baseFragmentActivity.getPageContext());
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!hashMap.containsKey(entry.getKey())) {
                        l.I(hashMap, entry.getKey(), entry.getValue());
                    }
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.j.o(intent, BaseFragment.EXTRA_KEY_REFERER, hashMap);
            Map<String, String> passThroughContext = baseFragmentActivity.getPassThroughContext();
            if (passThroughContext != null) {
                com.xunmeng.pinduoduo.aop_defensor.j.o(intent, "_x_", (Serializable) passThroughContext);
            }
        } else {
            com.xunmeng.pinduoduo.aop_defensor.j.o(intent, BaseFragment.EXTRA_KEY_REFERER, (Serializable) map);
        }
        return intent;
    }

    private void Y() {
        this.v = com.pushsdk.a.d;
        this.w = com.pushsdk.a.d;
    }

    private void ac() {
        if (AbTest.isTrue("ab_login_report_login_66600", true)) {
            long V = com.aimi.android.common.auth.b.V();
            if (TimeStamp.getRealLocalTimeV2() - V < com.xunmeng.pinduoduo.aop_defensor.h.d(Configuration.getInstance().getConfiguration("login.repeat_login_duration", "120000"))) {
                ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30019).o(66600).p("Repeated login in a short period of time").F());
            }
        }
    }

    private void af(final String str) {
        HttpCall.get().method("get").url(com.xunmeng.pinduoduo.login.a.a.n() + "?short_profile=1").header(com.xunmeng.pinduoduo.login.a.a.g()).callback(new CMTCallback<UserEntity>() { // from class: com.xunmeng.pinduoduo.login.f.9
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, UserEntity userEntity) {
                if (userEntity != null && com.aimi.android.common.auth.b.K() && TextUtils.equals(str, com.aimi.android.common.auth.b.f())) {
                    f.this.I(userEntity);
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073Oj", "0");
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Oh", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Oi", "0");
            }
        }).build().execute();
    }

    public void E(JSONObject jSONObject) {
        int i;
        String str;
        String optString = jSONObject.optString("access_token");
        String optString2 = jSONObject.optString("uin");
        String optString3 = jSONObject.optString(GroupMemberFTSPO.UID);
        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3)) {
            com.xunmeng.pinduoduo.login.util.a.n(0L);
            boolean R = l.R(com.aimi.android.common.auth.b.g(), optString3);
            boolean R2 = l.R(com.aimi.android.common.auth.b.N(), optString2);
            if (!R || !R2) {
                if (!R && !R2) {
                    i = 48801;
                    str = "uid and uin neither match";
                } else if (!R) {
                    i = 48802;
                    str = "uid not match";
                } else if (TextUtils.isEmpty(com.aimi.android.common.auth.b.N())) {
                    i = 48804;
                    str = "uin is empty";
                } else {
                    i = 48803;
                    str = "uin not match";
                }
                HashMap hashMap = new HashMap();
                String g = com.aimi.android.common.auth.b.g();
                l.K(hashMap, "old_uid_uin", "uid_" + g + "_uin_" + com.aimi.android.common.auth.b.N());
                StringBuilder sb = new StringBuilder();
                sb.append(com.aimi.android.common.auth.b.o());
                sb.append("_token_");
                sb.append(com.aimi.android.common.auth.b.n());
                l.K(hashMap, "last_uid_token", sb.toString());
                l.K(hashMap, "version_changed", com.xunmeng.pinduoduo.util.l.d(com.pushsdk.a.d));
                l.K(hashMap, "commit_id", com.aimi.android.common.build.a.o);
                com.aimi.android.common.auth.b.j(optString, optString3, optString2);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073P9", "0");
                if (!R) {
                    Message0 message0 = new Message0("UID_CHANGED_4680");
                    message0.put("old_uid", g);
                    message0.put("new_uid", optString3);
                    MessageCenter.getInstance().send(message0);
                }
                com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(i).c(NewBaseApplication.getContext()).f(str).g(hashMap).l();
            }
            if (!l.R(com.aimi.android.common.auth.b.f(), optString)) {
                String f = com.aimi.android.common.auth.b.f();
                com.aimi.android.common.auth.b.l(optString, optString3, optString2);
                Message0 message02 = new Message0("LOGIN_TOKEN_CHANGED_4150");
                Message0 message03 = new Message0(BotMessageConstants.USER_TOKEN_CHANGED);
                message03.put("status", 2);
                if (com.xunmeng.pinduoduo.login.a.a.ak()) {
                    MessageCenter.getInstance().send(message02, false);
                    MessageCenter.getInstance().send(message03, false);
                    Message0 message04 = new Message0("LOGIN_REFRESH_TOKEN_SUCCEED_66000");
                    message04.put("new_uid", optString3);
                    message04.put("new_token", optString);
                    message04.put("new_uin", optString2);
                    MessageCenter.getInstance().send(message04, true);
                } else {
                    MessageCenter.getInstance().send(message02, true);
                    MessageCenter.getInstance().send(message03, true);
                }
                if (com.xunmeng.pinduoduo.login.a.a.af()) {
                    if (!com.xunmeng.pinduoduo.login.a.a.ag()) {
                        f = com.aimi.android.common.auth.b.n();
                    }
                    S(f, optString);
                }
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073PG", "0");
                com.aimi.android.common.auth.b.j(optString, optString3, optString2);
            }
            try {
                Logger.logI("Pdd.LoginServiceImpl", jSONObject.toString(4), "0");
                return;
            } catch (JSONException e) {
                Logger.i("Pdd.LoginServiceImpl", e);
                return;
            }
        }
        if (!NetworkDowngradeManager.e().h()) {
            com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(48800).c(NewBaseApplication.getContext()).f("invalid refresh token ").l();
        }
        Logger.logI("Pdd.LoginServiceImpl", "invalid refresh token ", "0");
    }

    public void G(String str, int i, String str2, String str3) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Sn\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, Integer.valueOf(i), str2, str3);
        com.xunmeng.pinduoduo.api_login.entity.b bVar = new com.xunmeng.pinduoduo.api_login.entity.b(str, com.aimi.android.common.auth.b.N(), com.aimi.android.common.auth.b.p(), com.aimi.android.common.auth.b.v(), com.aimi.android.common.auth.b.f(), TimeStamp.getRealLocalTimeV2(), i);
        if (bVar.m() != LoginInfo.LoginType.WX.app_id && bVar.m() != LoginInfo.LoginType.QQ.app_id) {
            if (bVar.m() == LoginInfo.LoginType.Phone.app_id) {
                if (!TextUtils.isEmpty(str3) && str3.startsWith("1") && l.m(str3) == 11 && !TextUtils.isEmpty(str2)) {
                    bVar.q(str3);
                    bVar.o(str2);
                    com.xunmeng.pinduoduo.login.login_saved_account.c.d().h(bVar);
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073SQ", "0");
                }
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073SR\u0005\u0007%s", "0", Integer.valueOf(bVar.m()));
            }
        } else {
            com.xunmeng.pinduoduo.login.login_saved_account.c.d().h(bVar);
        }
        Y();
    }

    public void J(int i, int i2) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "version_change", com.xunmeng.pinduoduo.util.l.d(com.pushsdk.a.d));
        l.I(hashMap, "login_history", com.xunmeng.pinduoduo.login.util.a.h());
        l.I(hashMap, "commit_id", com.aimi.android.common.build.a.o);
        l.I(hashMap, "use_mmkv", String.valueOf(com.xunmeng.pinduoduo.login.util.a.q()));
        l.I(hashMap, "error_app_id", String.valueOf(i2));
        l.I(hashMap, "app_id", String.valueOf(i));
        com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(51300).c(NewBaseApplication.getContext()).f("login appId illegal").g(hashMap).l();
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public boolean p(boolean z) {
        JsonObject jsonObject = new JsonObject();
        String f = com.aimi.android.common.auth.b.f();
        jsonObject.addProperty("active_logout", Boolean.valueOf(z));
        jsonObject.addProperty("access_token", f);
        jsonObject.addProperty("remove_account", (Boolean) false);
        Logger.logI("Pdd.LoginServiceImpl", "sendLogoutService active_logout:" + z + " access_token:" + f, "0");
        HttpCall.get().method("post").url(com.xunmeng.pinduoduo.login.a.a.y()).header(com.xunmeng.pinduoduo.login.a.a.g()).params(jsonObject.toString()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.login.f.10
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                f.this.y = true;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                f.this.y = false;
                super.onFailure(exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                f.this.y = false;
                super.onResponseError(i, httpError);
            }
        }).build().execute();
        StringBuilder sb = new StringBuilder();
        sb.append("send Logout Service Result:");
        sb.append(this.y);
        Logger.logI("Pdd.LoginServiceImpl", sb.toString(), "0");
        return this.y;
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public com.xunmeng.pinduoduo.api_login.interfaces.d q() {
        return new com.xunmeng.pinduoduo.login.helper.d();
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public void r(Context context, String str, boolean z) {
        String str2 = "1";
        Uri.Builder appendQueryParameter = r.a("login.html").buildUpon().appendQueryParameter("login_scene", str).appendQueryParameter("is_switch_account_tab", "1");
        if (!z) {
            str2 = "0";
        }
        RouterService.getInstance().builder(context, appendQueryParameter.appendQueryParameter("back_to_previous_page_when_finish_login", str2).toString()).r();
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public void t(Context context, com.xunmeng.pinduoduo.api_login.entity.a aVar) {
        String str;
        if (context == null) {
            return;
        }
        if (aVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Rr", "0");
            return;
        }
        WeakReference<com.xunmeng.pinduoduo.api_login.interfaces.f> l = aVar.l();
        if (l != null) {
            this.P.add(l);
        }
        if (TextUtils.equals((TextUtils.isEmpty(aVar.h()) || com.aimi.android.common.build.a.q) ? "0" : "0", "1")) {
            str = "login.html?lego_minversion=5.71.0&lego_type=v8&lego_ssr_api=%2Fapi%2Flogin_lego_scene%2Fget_config%2Flogin_pages_index&pr_skip_native=1";
        } else {
            str = "login.html";
        }
        Uri.Builder buildUpon = r.a(str).buildUpon();
        if (!TextUtils.isEmpty(aVar.h())) {
            buildUpon.appendQueryParameter("login_entry", aVar.h());
        }
        if (!TextUtils.isEmpty(aVar.g())) {
            buildUpon.appendQueryParameter("login_style", aVar.g());
        }
        if (!TextUtils.isEmpty(aVar.i())) {
            buildUpon.appendQueryParameter("login_scene", aVar.i());
        }
        if (!TextUtils.isEmpty(aVar.j())) {
            buildUpon.appendQueryParameter("login_type", aVar.j());
        }
        String builder = buildUpon.toString();
        Logger.logI("Pdd.LoginServiceImpl", "final url : " + builder, "0");
        com.xunmeng.pinduoduo.api_router.interfaces.d builder2 = RouterService.getInstance().builder(context, builder);
        int k = aVar.k();
        if (k > 0) {
            builder2.w(k);
        }
        builder2.r();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r1, com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants.LOGIN_TOKEN_EXPIRED) != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(final com.xunmeng.pinduoduo.basekit.message.Message0 r12) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.login.f.z(com.xunmeng.pinduoduo.basekit.message.Message0):void");
    }

    public f() {
        ArrayList arrayList = new ArrayList(4);
        this.u = arrayList;
        arrayList.add(Integer.valueOf(LoginInfo.LoginType.WX.app_id));
        arrayList.add(Integer.valueOf(LoginInfo.LoginType.Phone.app_id));
        arrayList.add(Integer.valueOf(LoginInfo.LoginType.SINA.app_id));
        arrayList.add(Integer.valueOf(LoginInfo.LoginType.QQ.app_id));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("login_exchange");
        arrayList2.add("login_message");
        arrayList2.add(BotMessageConstants.LOGIN_TOKEN_EXPIRED);
        arrayList2.add(BotMessageConstants.APP_RETURN_FROM_BACKGROUND);
        com.aimi.android.common.g.c.h(new com.aimi.android.common.g.a() { // from class: com.xunmeng.pinduoduo.login.f.1
            @Override // com.aimi.android.common.g.a
            public void onAppFront() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Oz", "0");
                f.this.B();
            }

            @Override // com.aimi.android.common.g.a
            public void onAppBackground() {
            }

            @Override // com.aimi.android.common.g.a
            public void onAppExit() {
            }

            @Override // com.aimi.android.common.g.a
            public void onAppStart() {
            }
        });
        arrayList2.add(BotMessageConstants.NETWORK_STATUS_CHANGE);
        arrayList2.add(BotMessageConstants.LOGIN_STATUS_CHANGED);
        arrayList2.add(BotMessageConstants.LOGIN_CANCEL);
        MessageCenter.getInstance().register(this.Q, arrayList2);
        HandlerBuilder.shareHandler(ThreadBiz.Login).post("LoginServiceImpl#loginServiceImpl", new Runnable() { // from class: com.xunmeng.pinduoduo.login.f.12
            @Override // java.lang.Runnable
            public void run() {
                com.tencent.open.utils.d.a(NewBaseApplication.getContext());
            }
        });
    }

    private static void X(boolean z) {
        if (!com.aimi.android.common.auth.b.K()) {
            com.aimi.android.common.auth.b.L();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073RT", "0");
            return;
        }
        try {
            com.aimi.android.common.auth.b.L();
            com.aimi.android.common.e.d.a().l().g().apply();
            NotificationHelper.a();
            ((IRegionService) Router.build("region_service").getGlobalService(IRegionService.class)).clearAddressCacheModel();
            com.xunmeng.pinduoduo.timeline.extension.b.b.d();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073RV\u0005\u0007%s\u0005\u0007%s", "0", com.aimi.android.common.auth.b.f(), com.aimi.android.common.auth.b.n());
            if (z) {
                com.xunmeng.pinduoduo.ut.a.b().g(false);
            }
            com.xunmeng.pinduoduo.login.util.a.o(0);
            Message0 message0 = new Message0(BotMessageConstants.USER_TOKEN_CHANGED);
            message0.put("status", 1);
            MessageCenter.getInstance().send(message0, true);
            Message0 message02 = new Message0(BotMessageConstants.LOGIN_STATUS_CHANGED);
            message02.put("type", 1);
            MessageCenter.getInstance().send(message02, true);
        } catch (Exception e) {
            HashMap hashMap = new HashMap();
            l.K(hashMap, "exception", e.getClass().getName());
            l.K(hashMap, "exception_stack", Log.getStackTraceString(e));
            a.C0599a c = com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(3).c(NewBaseApplication.getContext());
            c.f("logout error" + l.s(e)).g(hashMap).l();
        }
    }

    private void Z(String str, String str2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073SX", "0");
            return;
        }
        com.xunmeng.pinduoduo.api_login.entity.b g = com.xunmeng.pinduoduo.login.login_saved_account.c.d().g(str);
        if (g == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073SY\u0005\u0007%s", "0", str);
            return;
        }
        g.g(str3);
        g.i(str4);
        g.b(str5);
        g.a(TimeStamp.getRealLocalTimeV2());
        com.xunmeng.pinduoduo.login.login_saved_account.c.d().h(g);
    }

    private void aa(Context context, String str, String str2, String str3) {
        if (com.xunmeng.pinduoduo.login.a.a.al()) {
            com.aimi.android.common.auth.b.i(str3, str, str2, TimeStamp.getRealLocalTimeV2());
        } else {
            com.aimi.android.common.auth.b.h(str3, str, str2);
            com.aimi.android.common.auth.b.U(TimeStamp.getRealLocalTimeV2());
        }
        ab();
        k(context);
    }

    private void ab() {
        if (AbTest.instance().isFlowControl("ab_login_check_login_time_65900", true) && com.aimi.android.common.auth.b.V() <= 0) {
            ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30019).o(65900).p("login time write failed").F());
        }
    }

    private void ad(Message0 message0) {
        LinkedHashMap linkedHashMap;
        boolean z;
        ac();
        int optInt = message0.payload.optInt("code");
        int optInt2 = message0.payload.optInt("statusCode");
        com.xunmeng.pinduoduo.api_login.b.a.a().b().c(true);
        Object opt = message0.payload.opt("request");
        if (opt instanceof af) {
            af afVar = (af) opt;
            HttpUrl j = afVar.j();
            String path = j.e().getPath();
            linkedHashMap = new LinkedHashMap();
            l.I(linkedHashMap, "url_host", j.j());
            l.I(linkedHashMap, "url_path", path);
            l.I(linkedHashMap, BaseFragment.EXTRA_KEY_PUSH_URL, j.toString());
            l.I(linkedHashMap, "token", afVar.n("AccessToken"));
            z = ae(path);
        } else {
            linkedHashMap = null;
            z = false;
        }
        if (optInt == 406001) {
            z = true;
        }
        String o = com.xunmeng.pinduoduo.api_router.a.a.a().o();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Tw\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", o, Integer.valueOf(optInt), Boolean.valueOf(z));
        if (linkedHashMap != null) {
            l.I(linkedHashMap, "jump_2_login", String.valueOf(z));
            l.I(linkedHashMap, "last_page", o);
            l.I(linkedHashMap, "activity_number", String.valueOf(com.xunmeng.pinduoduo.util.a.f().i()));
            com.xunmeng.pinduoduo.common.track.a.a().e(30019).f("need login or token invalid").d(optInt).c(NewBaseApplication.getContext()).g(linkedHashMap).l();
        }
        if (AbTest.instance().isFlowControl("ab_login_stop_duplicate_expired_6150", true) && !TextUtils.isEmpty(o) && o.startsWith("login.html")) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073U0", "0");
        } else if (optInt == 406001) {
            com.xunmeng.pinduoduo.api_login.b.a.a().b().a(NewBaseApplication.getContext());
        } else if (optInt == 40001 && z) {
            if (optInt2 == 424) {
                com.xunmeng.pinduoduo.login.util.b.d(true);
            }
            com.xunmeng.pinduoduo.api_login.b.a.a().b().a(NewBaseApplication.getContext());
        }
    }

    private boolean ae(String str) {
        com.xunmeng.pinduoduo.login.entity.c cVar;
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("base.force_login_config_4450", com.pushsdk.a.d);
        if (TextUtils.isEmpty(y) || (cVar = (com.xunmeng.pinduoduo.login.entity.c) JSONFormatUtils.fromJson(y, com.xunmeng.pinduoduo.login.entity.c.class)) == null) {
            return true;
        }
        boolean contains = cVar.a().contains(str);
        List<String> b = cVar.b();
        if (!contains && l.u(b) > 0) {
            Iterator V = l.V(cVar.b());
            while (V.hasNext()) {
                String str2 = (String) V.next();
                if (!TextUtils.isEmpty(str2) && (contains = Pattern.matches(str2, str))) {
                    break;
                }
            }
        }
        return contains;
    }

    private void ag() {
        if (!com.aimi.android.common.auth.b.K()) {
            return;
        }
        final int l = l();
        if (this.u.contains(Integer.valueOf(l))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Uy\u0005\u0007%d", "0", Integer.valueOf(l));
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Uz", "0");
        long currentTimeMillis = System.currentTimeMillis() - com.xunmeng.pinduoduo.login.util.a.s();
        if (currentTimeMillis > 3600000 || currentTimeMillis < 0) {
            com.xunmeng.pinduoduo.login.util.a.r(System.currentTimeMillis());
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073UY", "0");
            final String g = com.aimi.android.common.auth.b.g();
            HttpCall.get().method("get").url(com.xunmeng.pinduoduo.login.a.a.f() + "/api/apollo/logintype").header(com.xunmeng.pinduoduo.login.a.a.g()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.login.f.11
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, String str) {
                    if (l.R(g, com.aimi.android.common.auth.b.g()) && !TextUtils.isEmpty(str)) {
                        Logger.logI("Pdd.LoginServiceImpl", str, "0");
                        if (f.this.u.contains(Integer.valueOf(f.this.l()))) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073OP\u0005\u0007%d", "0", Integer.valueOf(f.this.l()));
                            return;
                        }
                        try {
                            int appId = LoginInfo.getAppId(com.xunmeng.pinduoduo.aop_defensor.k.a(str).optInt("login_type", 0));
                            Logger.logI("Pdd.LoginServiceImpl", "appId %d ", "0", Integer.valueOf(appId));
                            com.xunmeng.pinduoduo.login.util.a.o(appId);
                            f.this.J(appId, l);
                        } catch (JSONException e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                    }
                }
            }).build().execute();
        }
    }

    public void A() {
        if (com.aimi.android.common.auth.b.K() && TextUtils.isEmpty(com.aimi.android.common.auth.b.v())) {
            com.xunmeng.pinduoduo.api_login.b.a.a().b().k(NewBaseApplication.getContext());
        }
    }

    public void B() {
        final boolean X = com.xunmeng.pinduoduo.login.a.a.X();
        if (!X) {
            com.xunmeng.pinduoduo.api_login.b.a.a().b().e(false, "daily");
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Login).postDelayed("LoginServiceImpl#requestRefreshTokenAndUin", new Runnable() { // from class: com.xunmeng.pinduoduo.login.f.2
            @Override // java.lang.Runnable
            public void run() {
                if (X) {
                    com.xunmeng.pinduoduo.api_login.b.a.a().b().e(false, "daily");
                }
                com.xunmeng.pinduoduo.api_login.b.a.a().b().f();
                f.this.C();
            }
        }, 500L);
    }

    public void C() {
        if (com.aimi.android.common.auth.b.K() && TextUtils.isEmpty(com.aimi.android.common.auth.b.N()) && !DateUtils.isToday(MMKVCompat.o(MMKVModuleSource.Login, "app_login").getLong("KEY_LAST_REPORT_UIN_TIME", 0L))) {
            MMKVCompat.o(MMKVModuleSource.Login, "app_login").putLong("KEY_LAST_REPORT_UIN_TIME", System.currentTimeMillis());
            com.xunmeng.pinduoduo.common.track.a.a().e(30010).d(46900).f("uin is empty").c(NewBaseApplication.getContext()).l();
        }
    }

    public String H() {
        return com.xunmeng.pinduoduo.login.util.a.h();
    }

    public void I(UserEntity userEntity) {
        int i;
        String str;
        if (!TextUtils.isEmpty(userEntity.getUid()) && !TextUtils.isEmpty(userEntity.getUin())) {
            String g = com.aimi.android.common.auth.b.g();
            String N = com.aimi.android.common.auth.b.N();
            boolean equals = TextUtils.equals(userEntity.getUid(), g);
            boolean equals2 = TextUtils.equals(userEntity.getUin(), N);
            if (equals && equals2) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ut", "0");
                return;
            }
            HashMap hashMap = new HashMap();
            l.K(hashMap, "old_uid_uin", g + "_uin_" + N);
            l.K(hashMap, "entity_uid_uin", userEntity.getUid() + "_uin_" + userEntity.getUin());
            l.K(hashMap, "version_changed", com.xunmeng.pinduoduo.util.l.d(com.pushsdk.a.d));
            l.K(hashMap, "login_history", H());
            l.K(hashMap, "is_lite", String.valueOf(com.aimi.android.common.build.a.q));
            if (!equals && !equals2) {
                i = 50700;
                str = "uid and uin neither match";
            } else if (!equals) {
                i = 50701;
                str = "uid not match";
            } else if (TextUtils.isEmpty(N)) {
                i = 50703;
                str = "uin is empty";
            } else {
                i = 50702;
                str = "uin not match";
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073U4\u0005\u0007%s", "0", str);
            com.xunmeng.pinduoduo.common.track.a.a().e(30019).d(i).c(NewBaseApplication.getContext()).f(str).g(hashMap).l();
            com.aimi.android.common.auth.b.j(com.aimi.android.common.auth.b.f(), userEntity.getUid(), userEntity.getUin());
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073Uu", "0");
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public void b(Context context, int i, Bundle bundle) {
        if (com.aimi.android.common.auth.b.K()) {
            if (i > 0 || bundle != null) {
                Message0 message0 = new Message0(BotMessageConstants.LOGIN_STATUS_CHANGED);
                message0.put("type", -1);
                message0.put("what", Integer.valueOf(i));
                message0.put("extra", bundle);
                MessageCenter.getInstance().send(message0);
                return;
            }
            return;
        }
        g(context, new ResultAction(i, bundle));
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public void c(boolean z) {
        Z(com.aimi.android.common.auth.b.g(), com.aimi.android.common.auth.b.N(), com.aimi.android.common.auth.b.p(), com.aimi.android.common.auth.b.v(), com.aimi.android.common.auth.b.f());
        X(true);
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public JSONObject d(Context context, String str) {
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
            String optString = a2.optString("access_token");
            String optString2 = a2.optString(GroupMemberFTSPO.UID);
            String optString3 = a2.optString("uin");
            this.v = a2.optString("mobile_id");
            this.w = a2.optString("mobile_des");
            aa(context, optString2, optString3, optString);
            return a2;
        } catch (JSONException e) {
            Logger.i("Pdd.LoginServiceImpl", e);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public void f() {
        if (com.aimi.android.common.auth.b.K() && TextUtils.isEmpty(com.aimi.android.common.auth.b.N())) {
            D("refreshUin");
        }
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public void j(Context context, ForwardProps forwardProps, Map<String, String> map) {
        h(context, W(context, forwardProps, map));
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public void k(Context context) {
        String n = com.xunmeng.pinduoduo.login.a.a.n();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Sl\u0005\u0007%s", "0", n);
        HttpCall.get().method("get").url(n).header(com.xunmeng.pinduoduo.login.a.a.g()).callback(new CMTCallback<UserProfileEntity>() { // from class: com.xunmeng.pinduoduo.login.f.8
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public UserProfileEntity parseResponseString(String str) throws Throwable {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ok\u0005\u0007%s", "0", str);
                return (UserProfileEntity) super.parseResponseString(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, UserProfileEntity userProfileEntity) {
                Uri a2;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ol\u0005\u0007%s", "0", userProfileEntity);
                if (userProfileEntity == null) {
                    return;
                }
                String str = null;
                if (userProfileEntity.getAvatar() != null && (a2 = r.a(userProfileEntity.getAvatar())) != null) {
                    str = a2.toString();
                }
                if (TextUtils.isEmpty(str)) {
                    str = com.xunmeng.pinduoduo.util.l.a();
                }
                if (!l.R(com.aimi.android.common.auth.b.p(), str) || !l.R(com.aimi.android.common.auth.b.v(), userProfileEntity.getNickname()) || !l.R(com.aimi.android.common.auth.b.A(), userProfileEntity.getGender())) {
                    com.aimi.android.common.auth.b.q(str);
                    com.aimi.android.common.auth.b.w(userProfileEntity.getNickname());
                    com.aimi.android.common.auth.b.z(userProfileEntity.getGender());
                }
                com.aimi.android.common.auth.b.s(userProfileEntity.getUia());
                com.aimi.android.common.auth.b.u(userProfileEntity.getSuh());
                com.aimi.android.common.auth.b.D(userProfileEntity.getBirthday());
                com.aimi.android.common.auth.b.E(userProfileEntity.getPersonalized_signature());
                UserProfileEntity.Address address = userProfileEntity.getAddress();
                if (address != null) {
                    com.aimi.android.common.auth.b.H(address.getCountry(), address.getProvince(), address.getCity(), address.getDistrict(), userProfileEntity.isUse_open_address());
                }
                f.F();
                f.this.G(com.aimi.android.common.auth.b.g(), com.xunmeng.pinduoduo.login.util.a.p(), f.this.v, f.this.w);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.logI("Pdd.LoginServiceImpl", "fetchUserInformation getUserInformation onFailure: " + exc.toString(), "0");
                f.F();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String str;
                StringBuilder sb = new StringBuilder();
                sb.append("fetchUserInformation getUserInformation  onResponseError: ");
                if (httpError != null) {
                    str = httpError.getError_msg();
                } else {
                    str = com.pushsdk.a.d;
                }
                sb.append(str);
                Logger.logI("Pdd.LoginServiceImpl", sb.toString(), "0");
                f.F();
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public int l() {
        if (com.aimi.android.common.auth.b.K()) {
            return com.xunmeng.pinduoduo.login.util.a.p();
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public List<com.xunmeng.pinduoduo.api_login.entity.b> s() {
        return com.xunmeng.pinduoduo.login.login_saved_account.c.d().e();
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.c
    public void o(Message0 message0) {
        ad(message0);
    }
}
