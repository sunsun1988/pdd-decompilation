package com.xunmeng.pinduoduo.login.module;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.pushsdk.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.d;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.api_login.interfaces.e;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.login.login_saved_account.c;
import com.xunmeng.pinduoduo.login.module.AMLogin;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.number.api.PhoneNumberService;
import com.xunmeng.pinduoduo.number.api.b;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMLogin {
    public BaseFragment fragment;
    private int typePhone = 1;
    private int typeWx = 3;
    private int typeQQ = 4;
    private int phoneInfoIndex = 1;
    public int loginNumberAuthScene = 1001;
    public final PhoneNumberService phoneNumberService = (PhoneNumberService) Router.build("PhoneNumberService").getModuleService(PhoneNumberService.class);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.login.module.AMLogin$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 implements b<Map<String, String>> {
        final /* synthetic */ ICommonCallBack val$callback;

        AnonymousClass3(ICommonCallBack iCommonCallBack) {
            this.val$callback = iCommonCallBack;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void lambda$accept$0$AMLogin$3(ICommonCallBack iCommonCallBack, Map map) {
            AMLogin aMLogin = AMLogin.this;
            if (!aMLogin.check(aMLogin.fragment)) {
                iCommonCallBack.invoke(60000, null);
            } else if (map != null && !map.isEmpty()) {
                Logger.logI(a.d, "\u0005\u00073Q8\u0005\u0007%s", "0", map.toString());
                String str = (String) l.h(map, "login_credit");
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        jSONObject.put("login_credit", str);
                    } catch (JSONException e) {
                        Logger.i("Pdd.AMLogin", e);
                    }
                    iCommonCallBack.invoke(0, jSONObject);
                    return;
                }
                iCommonCallBack.invoke(60000, jSONObject);
            } else {
                Logger.logI(a.d, "\u0005\u00073Q7", "0");
                iCommonCallBack.invoke(60000, null);
            }
        }

        @Override // com.xunmeng.pinduoduo.number.api.b
        public void accept(final Map<String, String> map) {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.Login;
            final ICommonCallBack iCommonCallBack = this.val$callback;
            threadPool.uiTask(threadBiz, "AMLoginPhoneInfo2", new Runnable(this, iCommonCallBack, map) { // from class: com.xunmeng.pinduoduo.login.module.AMLogin$3$$Lambda$0
                private final AMLogin.AnonymousClass3 arg$1;
                private final ICommonCallBack arg$2;
                private final Map arg$3;

                @Override // java.lang.Runnable
                public void run() {
                    this.arg$1.lambda$accept$0$AMLogin$3(this.arg$2, this.arg$3);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.arg$1 = this;
                    this.arg$2 = iCommonCallBack;
                    this.arg$3 = map;
                }
            });
        }
    }

    private String encryptByMd5(String str) {
        try {
            StringBuilder sb = new StringBuilder(new BigInteger(1, MessageDigest.getInstance("MD5").digest(str.getBytes())).toString(16));
            while (sb.length() < 32) {
                sb.insert(0, "0");
            }
            return sb.toString();
        } catch (Exception e) {
            Logger.i("Pdd.AMLogin", e);
            return a.d;
        }
    }

    @JsInterface
    public void accounts(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        int i;
        int i2;
        JSONArray jSONArray = new JSONArray();
        List<com.xunmeng.pinduoduo.api_login.entity.b> e = c.d().e();
        for (int i3 = 0; i3 < l.u(e); i3++) {
            com.xunmeng.pinduoduo.api_login.entity.b bVar = (com.xunmeng.pinduoduo.api_login.entity.b) l.y(e, i3);
            JSONObject jSONObject = new JSONObject();
            try {
                if (TextUtils.equals(com.aimi.android.common.auth.b.g(), bVar.e())) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put("is_current", i);
                jSONObject.put("avatar", bVar.h());
                jSONObject.put("nick_name", bVar.j());
                jSONObject.put("mobile_id", bVar.p());
                jSONObject.put("fuzzy_mobile", bVar.r());
                int m = bVar.m();
                if (m == LoginInfo.LoginType.Phone.app_id) {
                    i2 = this.typePhone;
                } else if (m == LoginInfo.LoginType.WX.app_id) {
                    i2 = this.typeWx;
                } else if (m == LoginInfo.LoginType.QQ.app_id) {
                    i2 = this.typeQQ;
                } else {
                    i2 = 0;
                }
                jSONObject.put("type", i2);
                jSONObject.put(GroupMemberFTSPO.UID, encryptByMd5(bVar.e()));
                jSONObject.put("uin", bVar.f());
                jSONObject.put("access_token", bVar.k());
            } catch (JSONException e2) {
                Logger.i("Pdd.AMLogin", e2);
            }
            jSONArray.put(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("account_list", jSONArray);
        } catch (JSONException e3) {
            Logger.i("Pdd.AMLogin", e3);
        }
        iCommonCallBack.invoke(0, jSONObject2);
    }

    @JsInterface
    public void authorize(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        new AuthPresenter(this.fragment).authorize(bridgeRequest.optInt("type"), iCommonCallBack);
    }

    public boolean check(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    @JsInterface
    public void exchange(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        com.xunmeng.pinduoduo.api_login.entity.b bVar;
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        final ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("complete");
        if (data != null && optBridgeCallback != null) {
            String optString = data.optString(GroupMemberFTSPO.UID);
            String optString2 = data.optString("login_scene");
            String optString3 = data.optString("exchange_scene");
            final e a2 = com.xunmeng.pinduoduo.api_login.b.a.a().b().q().a(this.fragment, optString2);
            Iterator V = l.V(c.d().e());
            while (true) {
                if (V.hasNext()) {
                    bVar = (com.xunmeng.pinduoduo.api_login.entity.b) V.next();
                    if (TextUtils.equals(optString, encryptByMd5(bVar.e()))) {
                        break;
                    }
                } else {
                    bVar = null;
                    break;
                }
            }
            if (bVar == null) {
                iCommonCallBack.invoke(60000, null);
                return;
            }
            a2.init();
            a2.disableAutoHandleResponseError().disableAutoHandleFailure().disableAutoShowLoading().setCallbackListener(new e.a() { // from class: com.xunmeng.pinduoduo.login.module.AMLogin.2
                @Override // com.xunmeng.pinduoduo.api_login.interfaces.e.a
                public void onFailure(JSONObject jSONObject) {
                    a2.finish();
                    optBridgeCallback.invoke(60000, null);
                }

                @Override // com.xunmeng.pinduoduo.api_login.interfaces.e.a
                public void onResponseError(JSONObject jSONObject) {
                    a2.finish();
                    optBridgeCallback.invoke(60000, null);
                }

                @Override // com.xunmeng.pinduoduo.api_login.interfaces.e.a
                public void onResponseSuccess(JSONObject jSONObject) {
                    a2.finish();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("access_token", jSONObject.opt("access_token"));
                        jSONObject2.put(GroupMemberFTSPO.UID, jSONObject.opt(GroupMemberFTSPO.UID));
                        jSONObject2.put("uin", jSONObject.opt("uin"));
                    } catch (JSONException e) {
                        Logger.i("Pdd.AMLogin", e);
                    }
                    optBridgeCallback.invoke(0, jSONObject2);
                }
            });
            a2.startLoginSavedAccountByLocalSavedToken(bVar, optString3);
            iCommonCallBack.invoke(0, null);
            return;
        }
        iCommonCallBack.invoke(60003, null);
    }

    @JsInterface
    public void login(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        final ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("complete");
        if (data != null && optBridgeCallback != null) {
            int optInt = data.optInt("provider_type");
            if (optInt != this.typeWx && optInt != this.typeQQ) {
                iCommonCallBack.invoke(60003, null);
                return;
            } else if (data.optInt("is_exchange") == 0 && com.aimi.android.common.auth.b.K()) {
                iCommonCallBack.invoke(60000, null);
                return;
            } else {
                final e a2 = com.xunmeng.pinduoduo.api_login.b.a.a().b().q().a(this.fragment, data.optString("login_scene"));
                a2.init();
                if (data.optInt("is_show_loading", 0) == 0) {
                    a2.disableAutoShowLoading();
                }
                a2.disableAutoHandleResponseError().disableAutoHandleFailure().setCallbackListener(new e.a() { // from class: com.xunmeng.pinduoduo.login.module.AMLogin.1
                    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e.a
                    public void onFailure(JSONObject jSONObject) {
                        a2.finish();
                        optBridgeCallback.invoke(60000, null);
                    }

                    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e.a
                    public void onResponseError(JSONObject jSONObject) {
                        a2.finish();
                        optBridgeCallback.invoke(60000, null);
                    }

                    @Override // com.xunmeng.pinduoduo.api_login.interfaces.e.a
                    public void onResponseSuccess(JSONObject jSONObject) {
                        a2.finish();
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("access_token", jSONObject.opt("access_token"));
                            jSONObject2.put(GroupMemberFTSPO.UID, jSONObject.opt(GroupMemberFTSPO.UID));
                            jSONObject2.put("uin", jSONObject.opt("uin"));
                        } catch (JSONException e) {
                            Logger.i("Pdd.AMLogin", e);
                        }
                        optBridgeCallback.invoke(0, jSONObject2);
                    }
                });
                if (optInt == this.typeWx) {
                    a2.startWxLogin();
                } else if (optInt == this.typeQQ) {
                    a2.startQQLogin();
                } else {
                    Logger.logE(a.d, "\u0005\u00073Qp", "0");
                    a2.finish();
                    iCommonCallBack.invoke(60000, null);
                    return;
                }
                iCommonCallBack.invoke(0, null);
                return;
            }
        }
        iCommonCallBack.invoke(60003, null);
    }

    @JsInterface
    public void phoneInfo(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        boolean z;
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        if (data != null) {
            this.loginNumberAuthScene = data.optInt(BaseFragment.EXTRA_KEY_SCENE, 1001);
        }
        com.xunmeng.pinduoduo.number.api.c fuzzyNumber = this.phoneNumberService.getFuzzyNumber(this.loginNumberAuthScene);
        JSONObject jSONObject = new JSONObject();
        if (fuzzyNumber != null && fuzzyNumber.c && !TextUtils.isEmpty(fuzzyNumber.f18595a)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                jSONObject.put("fuzzy_mobile", fuzzyNumber.f18595a);
                jSONObject.put("operator", fuzzyNumber.b);
                jSONObject.put("index", this.phoneInfoIndex);
            } catch (JSONException e) {
                Logger.i("Pdd.AMLogin", e);
            }
        }
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void phoneInfo2(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        if (data == null) {
            data = new JSONObject();
        }
        int optInt = data.optInt("index", -1);
        int i = this.phoneInfoIndex;
        if (optInt != i) {
            iCommonCallBack.invoke(60003, null);
            return;
        }
        this.phoneInfoIndex = i + 1;
        this.phoneNumberService.oneKeyLogin(this.loginNumberAuthScene, 10001, new AnonymousClass3(iCommonCallBack));
    }

    @JsInterface
    public void phoneLogin(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        final boolean z;
        com.xunmeng.pinduoduo.api_login.entity.b bVar;
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        if (data == null) {
            iCommonCallBack.invoke(60003, null);
            return;
        }
        final ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("complete");
        if (optBridgeCallback == null) {
            iCommonCallBack.invoke(60003, null);
            return;
        }
        String optString = data.optString("fuzzy_mobile");
        String optString2 = data.optString("ticket");
        String optString3 = data.optString("code");
        String optString4 = data.optString("mobile");
        String optString5 = data.optString(GroupMemberFTSPO.UID);
        String optString6 = data.optString("virtual_code");
        String optString7 = data.optString("country_id");
        String optString8 = data.optString("tel_code");
        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
            z = true;
        } else {
            z = false;
        }
        final e a2 = com.xunmeng.pinduoduo.api_login.b.a.a().b().q().a(this.fragment, a.d);
        a2.init();
        a2.disableAutoShowLoading().disableAutoHandleResponseError().disableAutoHandleFailure().setCallbackListener(new e.a() { // from class: com.xunmeng.pinduoduo.login.module.AMLogin.4
            @Override // com.xunmeng.pinduoduo.api_login.interfaces.e.a
            public void onFailure(JSONObject jSONObject) {
                a2.finish();
                if (z) {
                    AMLogin.this.phoneNumberService.init(AMLogin.this.loginNumberAuthScene);
                }
                optBridgeCallback.invoke(60000, null);
            }

            @Override // com.xunmeng.pinduoduo.api_login.interfaces.e.a
            public void onResponseError(JSONObject jSONObject) {
                a2.finish();
                if (z) {
                    AMLogin.this.phoneNumberService.init(AMLogin.this.loginNumberAuthScene);
                }
                if (!com.xunmeng.pinduoduo.login.a.a.Y()) {
                    try {
                        new JSONObject().put(Consts.ERRPR_CODE, jSONObject.opt(Consts.ERRPR_CODE));
                    } catch (JSONException e) {
                        Logger.i("Pdd.AMLogin", e);
                    }
                }
                optBridgeCallback.invoke(60000, jSONObject);
            }

            @Override // com.xunmeng.pinduoduo.api_login.interfaces.e.a
            public void onResponseSuccess(JSONObject jSONObject) {
                a2.finish();
                if (z) {
                    AMLogin.this.phoneNumberService.init(AMLogin.this.loginNumberAuthScene);
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("access_token", jSONObject.opt("access_token"));
                    jSONObject2.put(GroupMemberFTSPO.UID, jSONObject.opt(GroupMemberFTSPO.UID));
                    jSONObject2.put("uin", jSONObject.opt("uin"));
                } catch (JSONException e) {
                    Logger.i("Pdd.AMLogin", e);
                }
                optBridgeCallback.invoke(0, jSONObject2);
            }
        });
        if (z) {
            a2.startLoginByLoginCredit(optString, optString2);
        } else if (!TextUtils.isEmpty(optString4) && !TextUtils.isEmpty(optString3)) {
            a2.startLoginByMobileAndCode(optString4, optString3, optString8, optString7);
        } else if (!TextUtils.isEmpty(optString5) && !TextUtils.isEmpty(optString3)) {
            Iterator V = l.V(c.d().e());
            while (true) {
                if (V.hasNext()) {
                    bVar = (com.xunmeng.pinduoduo.api_login.entity.b) V.next();
                    if (TextUtils.equals(optString5, encryptByMd5(bVar.e()))) {
                        break;
                    }
                } else {
                    bVar = null;
                    break;
                }
            }
            if (bVar == null) {
                iCommonCallBack.invoke(60000, null);
                return;
            }
            a2.startLoginByMobileIdAndMobileDesAndCode(bVar.p(), bVar.r(), optString3);
        } else if (!TextUtils.isEmpty(optString6) && !TextUtils.isEmpty(optString3)) {
            a2.startLoginByVirtualCode(optString6, optString3);
        } else {
            iCommonCallBack.invoke(60003, null);
            return;
        }
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface
    public void wxInstalled(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        boolean z = true;
        try {
            jSONObject.put("is_installed", 1);
            jSONObject2.put("is_installed", 0);
        } catch (JSONException e) {
            Logger.i("Pdd.AMLogin", e);
        }
        try {
            PackageInfo a2 = d.a(NewBaseApplication.getContext().getPackageManager(), "com.tencent.mm", 64);
            if (a2 == null) {
                iCommonCallBack.invoke(0, jSONObject2);
                return;
            }
            Signature[] signatureArr = a2.signatures;
            int i = 0;
            while (true) {
                if (i < signatureArr.length) {
                    String lowerCase = signatureArr[i].toCharsString().toLowerCase();
                    Logger.logI(a.d, "\u0005\u00073Qb\u0005\u0007%s", "0", lowerCase);
                    if (l.R(lowerCase, "308202eb30820254a00302010202044d36f7a4300d06092a864886f70d01010505003081b9310b300906035504061302383631123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e31353033060355040a132c54656e63656e7420546563686e6f6c6f6779285368656e7a68656e2920436f6d70616e79204c696d69746564313a3038060355040b133154656e63656e74204775616e677a686f7520526573656172636820616e6420446576656c6f706d656e742043656e7465723110300e0603550403130754656e63656e74301e170d3131303131393134333933325a170d3431303131313134333933325a3081b9310b300906035504061302383631123010060355040813094775616e67646f6e673111300f060355040713085368656e7a68656e31353033060355040a132c54656e63656e7420546563686e6f6c6f6779285368656e7a68656e2920436f6d70616e79204c696d69746564313a3038060355040b133154656e63656e74204775616e677a686f7520526573656172636820616e6420446576656c6f706d656e742043656e7465723110300e0603550403130754656e63656e7430819f300d06092a864886f70d010101050003818d0030818902818100c05f34b231b083fb1323670bfbe7bdab40c0c0a6efc87ef2072a1ff0d60cc67c8edb0d0847f210bea6cbfaa241be70c86daf56be08b723c859e52428a064555d80db448cdcacc1aea2501eba06f8bad12a4fa49d85cacd7abeb68945a5cb5e061629b52e3254c373550ee4e40cb7c8ae6f7a8151ccd8df582d446f39ae0c5e930203010001300d06092a864886f70d0101050500038181009c8d9d7f2f908c42081b4c764c377109a8b2c70582422125ce545842d5f520aea69550b6bd8bfd94e987b75a3077eb04ad341f481aac266e89d3864456e69fba13df018acdc168b9a19dfd7ad9d9cc6f6ace57c746515f71234df3a053e33ba93ece5cd0fc15f3e389a3f365588a9fcb439e069d3629cd7732a13fff7b891499")) {
                        Logger.logI("Pdd.AMLogin", "pass", "0");
                        break;
                    }
                    i++;
                } else {
                    z = false;
                    break;
                }
            }
            if (z) {
                iCommonCallBack.invoke(0, jSONObject);
            } else {
                iCommonCallBack.invoke(0, jSONObject2);
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Logger.i("Pdd.AMLogin", e2);
            iCommonCallBack.invoke(0, jSONObject2);
        }
    }

    public AMLogin(Page page) {
        this.fragment = (BaseFragment) page.l();
    }

    @JsInterface
    @Deprecated
    public void logout(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        iCommonCallBack.invoke(60000, null);
    }
}
