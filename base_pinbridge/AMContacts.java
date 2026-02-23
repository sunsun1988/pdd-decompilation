package com.xunmeng.pinduoduo.base_pinbridge;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.a;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMContacts implements com.xunmeng.pinduoduo.interfaces.g, com.xunmeng.pinduoduo.web.o.a {
    public static String businessType = "";
    private static boolean hasUploadContact;
    private Map<String, ICommonCallBack> bridgeCallbackMap = new HashMap();
    private final String classPath = "com.xunmeng.pinduoduo.base_pinbridge.AMContacts";
    private BaseFragment fragment;
    private Page page;

    @JsInterface
    public void searchContacts(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        searchContactsImpl(bridgeRequest, iCommonCallBack, false);
    }

    @JsInterface
    public void searchContactsPrefix(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        searchContactsImpl(bridgeRequest, iCommonCallBack, true);
    }

    private boolean check(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    private static String getHtmlString(String str) {
        if (h.b) {
            return getHtmlStringV2(str);
        }
        if (l.R("deposit", str)) {
            return getDeposit();
        }
        return getDefault();
    }

    private static String getHtmlStringV2(String str) {
        if (l.R("deposit", str)) {
            return Configuration.getInstance().getConfiguration("permission.deposit_h5_contact_65600", "请前往\"设置-拼多多\"，打开通讯录权限，为您匹配充值手机号");
        }
        return Configuration.getInstance().getConfiguration("permission.default_h5_contact_65600", "请前往\"设置-拼多多\"，打开通讯录权限，为您查找通讯录好友");
    }

    private void trackErrorEvent(String str) {
        String str2;
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_url", this.page.o());
        if (!TextUtils.isEmpty(this.page.o())) {
            str2 = r.a(this.page.o()).getPath();
        } else {
            str2 = com.pushsdk.a.d;
        }
        l.I(hashMap, "page_path", str2);
        l.I(hashMap, "method", str);
        a.C0599a g = com.xunmeng.pinduoduo.common.track.a.a().e(30522).g(hashMap);
        if (g != null) {
            g.l();
        }
    }

    private void uploadMd5(String str, final ICommonCallBack<JSONObject> iCommonCallBack) {
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "md5", str);
        HttpCall.Builder header = HttpCall.get().method("POST").header(com.xunmeng.pinduoduo.aj.c.b());
        header.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/market/jurassic/check_md5").params(hashMap).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.base_pinbridge.AMContacts.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, String str2) {
                try {
                    int i2 = 0;
                    if (!TextUtils.isEmpty(str2)) {
                        JSONObject jSONObject = new JSONObject(str2);
                        iCommonCallBack.invoke(0, jSONObject);
                        PLog.logD("Pdd.PDDContacts", "onResponseSuccess " + jSONObject, "0");
                    } else {
                        ICommonCallBack iCommonCallBack2 = iCommonCallBack;
                        if (i != 200) {
                            i2 = 60000;
                        }
                        iCommonCallBack2.invoke(i2, null);
                    }
                } catch (Exception e) {
                    iCommonCallBack.invoke(60000, null);
                    PLog.logE("Pdd.PDDContacts", "onResponseSuccess[Exception]" + l.s(e), "0");
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                iCommonCallBack.invoke(60000, null);
                PLog.logE("Pdd.PDDContacts", "onFailure[Exception]=" + l.s(exc), "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", i);
                    jSONObject.put(Consts.ERRPR_CODE, httpError.getError_code());
                    jSONObject.put("error_message", httpError.getError_msg());
                    iCommonCallBack.invoke(60000, jSONObject);
                } catch (Exception e) {
                    iCommonCallBack.invoke(60000, null);
                    PLog.logE("Pdd.PDDContacts", "onResponseError[Exception]" + l.s(e), "0");
                }
            }
        }).build().execute();
        g.a("2");
    }

    public void callbackRequirePermission() {
        ICommonCallBack remove = this.bridgeCallbackMap.remove("require_permission");
        if (remove == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072IF", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072IO", "0");
        try {
            check(null, remove);
        } catch (JSONException e) {
            Logger.e("Pdd.PDDContacts", "invoke: check permission failed", e);
            if (remove != null) {
                remove.invoke(60000, null);
            }
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void check(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        String str;
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        if (data != null) {
            str = data.optString(BaseFragment.EXTRA_KEY_SCENE);
        } else {
            str = com.pushsdk.a.d;
        }
        int w = h.w(str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", w);
        } catch (JSONException unused) {
        }
        iCommonCallBack.invoke(0, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.g
    public Context getActivityContext() {
        return this.fragment.getContext();
    }

    @Override // com.xunmeng.pinduoduo.web.o.a
    public void onResult(int i, int i2, Intent intent) {
        if (i == 10021) {
            new h(this).onResult(i, i2, intent);
        } else if (i == 10024) {
            callbackRequirePermission();
        }
    }

    public void searchContactsImpl(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack, boolean z) throws JSONException {
        String str;
        ArrayList arrayList;
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject data = bridgeRequest.getData();
        if (iCommonCallBack != null && data != null) {
            boolean optBoolean = data.optBoolean("silent");
            JSONArray optJSONArray = data.optJSONArray("mobiles");
            String optString = data.optString("business_type");
            data.optString("tip_type");
            boolean optBoolean2 = data.optBoolean("is_auto_upload", false);
            String optString2 = data.optString(BaseFragment.EXTRA_KEY_SCENE, "common_h5");
            if (!optBoolean2 && TextUtils.isEmpty(optString)) {
                trackErrorEvent("searchContacts");
            }
            setBusinessType(optString);
            if (z) {
                str = data.optString("phone_number");
                if (TextUtils.isEmpty(str)) {
                    iCommonCallBack.invoke(60000, null);
                    return;
                }
            } else {
                str = com.pushsdk.a.d;
            }
            if (optJSONArray != null) {
                arrayList = new ArrayList();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    try {
                        Object obj = optJSONArray.get(i);
                        if (obj != null && (obj instanceof String)) {
                            arrayList.add((String) obj);
                        }
                    } catch (JSONException e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
            } else {
                arrayList = null;
            }
            if (optBoolean) {
                if (h.w(optString2) == 1) {
                    new h(this).e(arrayList, str, iCommonCallBack, z);
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ih\u0005\u0007%s", "0", optString2);
                    iCommonCallBack.invoke(60000, null);
                }
            } else {
                new h(this).e(arrayList, str, iCommonCallBack, z);
            }
            if (!optBoolean2) {
                hasUploadContact = true;
            }
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void selectContact(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        String str = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072I0", "0");
        JSONObject data = bridgeRequest.getData();
        String str2 = "common_h5";
        if (iCommonCallBack != null && data != null) {
            String optString = data.optString("business_type");
            if (TextUtils.isEmpty(optString)) {
                trackErrorEvent("selectContact");
            }
            String optString2 = data.optString("tip_type");
            str2 = data.optString(BaseFragment.EXTRA_KEY_SCENE, "common_h5");
            setBusinessType(optString);
            str = optString2;
        }
        l.I(this.bridgeCallbackMap, "am_contacts", iCommonCallBack);
        h.h(this.fragment, iCommonCallBack, getHtmlString(str), str2);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void sendSms(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        try {
            JSONArray optJSONArray = bridgeRequest.optJSONArray("recipients");
            StringBuilder sb = new StringBuilder();
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    if (i > 0) {
                        sb.append(";");
                    }
                    sb.append(optJSONArray.optString(i).trim());
                }
            }
            String optString = bridgeRequest.optString(LiveChatRichSpan.CONTENT_TYPE_CONTENT);
            if (TextUtils.isEmpty(optString)) {
                iCommonCallBack.invoke(60003, null);
                return;
            }
            Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + sb.toString()));
            intent.putExtra("sms_body", optString);
            FragmentActivity activity = this.fragment.getActivity();
            if (activity != null) {
                com.xunmeng.pinduoduo.sa.aop.b.a(activity, intent, "com.xunmeng.pinduoduo.base_pinbridge.AMContacts#sendSms");
            }
            iCommonCallBack.invoke(0, null);
            g.a("5");
        } catch (Exception e) {
            PLog.logE("Pdd.PDDContacts", "open sms app error[Exception]" + l.s(e), "0");
            iCommonCallBack.invoke(60000, null);
        }
    }

    @JsInterface
    public void upload(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) throws JSONException {
        String str;
        if (abUnusedContacts()) {
            iCommonCallBack.invoke(60000, null);
        } else if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
        } else {
            JSONObject data = bridgeRequest.getData();
            if (data != null) {
                String optString = data.optString("business_type");
                str = data.optString("tip_type");
                if (TextUtils.isEmpty(optString)) {
                    trackErrorEvent("upload");
                }
                setBusinessType(optString);
            } else {
                str = com.pushsdk.a.d;
            }
            try {
                boolean z = false;
                h.l(this.fragment, (bridgeRequest.optBoolean("showAuth", false) || "1".equals(bridgeRequest.optString("showAuth", "0"))) ? true : true, bridgeRequest.optInt("limit", Integer.MAX_VALUE), iCommonCallBack, getHtmlString(str));
                g.a("1");
            } catch (Exception e) {
                PLog.logE("Pdd.PDDContacts", "upload[Exception]" + l.s(e), "0");
            }
        }
    }

    public AMContacts(Page page) {
        this.page = page;
        this.fragment = (BaseFragment) page.l();
    }

    public static boolean abUnusedContacts() {
        return AbTest.instance().isFlowControl("ab_closed_unused_contacts_6540", true);
    }

    private static String getDefault() {
        return Configuration.getInstance().getConfiguration("permission.default_h5_contact_5070", "请前往\"<font color=\"#e02e24\">设置-拼多多</font>\"，打开通讯录权限，为您查找通讯录好友");
    }

    private static String getDeposit() {
        return Configuration.getInstance().getConfiguration("permission.deposit_h5_contact_5070", "请前往\"<font color=\"#e02e24\">设置-拼多多</font>\"，打开通讯录权限，为您匹配充值手机号");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$getPhone$0$AMContacts(List list, int i, ICommonCallBack iCommonCallBack) {
        String md5;
        try {
            List<Contact> p = h.p(list, i);
            if (p == null) {
                p = new ArrayList();
            }
            JSONObject jSONObject = new JSONObject();
            for (Contact contact : p) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("name", contact.name);
                jSONObject2.put("phone", contact.mobile);
                if (i == 2) {
                    md5 = contact.name;
                } else {
                    md5 = contact.getMd5();
                }
                jSONObject.put(md5, jSONObject2);
            }
            iCommonCallBack.invoke(0, jSONObject);
        } catch (Exception e) {
            PLog.logE("Pdd.PDDContacts", "get phone [Exception]" + l.s(e), "0");
            iCommonCallBack.invoke(60000, null);
        }
    }

    @JsInterface(threadMode = JsThreadMode.DEFAULT)
    public void checkMD5(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) throws JSONException {
        if (abUnusedContacts()) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        try {
            int optInt = bridgeRequest.optInt("limit", Integer.MAX_VALUE);
            boolean z = true;
            if (h.x() && com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_record_contact_md5_4750", true) && optInt == h.r()) {
                String o = h.o();
                if (!TextUtils.isEmpty(o)) {
                    uploadMd5(o, iCommonCallBack);
                    return;
                }
            }
            if (h.w("err") != 1) {
                z = false;
            }
            if (!z) {
                iCommonCallBack.invoke(60005, null);
            } else {
                uploadMd5(com.xunmeng.pinduoduo.web_util.d.c(JSONFormatUtils.toJson(h.d(optInt))), iCommonCallBack);
            }
        } catch (Exception e) {
            iCommonCallBack.invoke(60000, null);
            PLog.logE("Pdd.PDDContacts", "checkMD5[Exception]" + l.s(e), "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.g
    public ICommonCallBack getCallbackFromKey(String str) {
        Map<String, ICommonCallBack> map;
        if (!TextUtils.isEmpty(str) && (map = this.bridgeCallbackMap) != null) {
            return (ICommonCallBack) l.h(map, str);
        }
        return null;
    }

    @JsInterface
    public void getMD5(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) throws JSONException {
        if (abUnusedContacts()) {
            iCommonCallBack.invoke(60000, null);
        } else if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
        } else {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("md5", h.o());
                iCommonCallBack.invoke(0, jSONObject);
            } catch (Exception e) {
                PLog.logE("Pdd.PDDContacts", "get last md5[Exception]" + l.s(e), "0");
                iCommonCallBack.invoke(60000, null);
            }
        }
    }

    @JsInterface
    public void getPhone(BridgeRequest bridgeRequest, final ICommonCallBack<JSONObject> iCommonCallBack) throws JSONException {
        if (abUnusedContacts()) {
            iCommonCallBack.invoke(60000, null);
        } else if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
        } else if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_hybrid_contact_get_4470", true)) {
            iCommonCallBack.invoke(60002, null);
        } else if (!h.q()) {
            iCommonCallBack.invoke(70001, null);
        } else {
            JSONArray optJSONArray = bridgeRequest.optJSONArray("keys");
            if (optJSONArray == null) {
                iCommonCallBack.invoke(60000, null);
                return;
            }
            final ArrayList arrayList = new ArrayList();
            for (int i = 0; i < optJSONArray.length(); i++) {
                String optString = optJSONArray.optString(i, null);
                if (!TextUtils.isEmpty(optString)) {
                    arrayList.add(optString);
                }
            }
            if (l.u(arrayList) == 0) {
                iCommonCallBack.invoke(60003, null);
            }
            final int optInt = bridgeRequest.optInt("type", 1);
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.HX).post("AMContacts#getPhone", new Runnable(arrayList, optInt, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.base_pinbridge.a

                /* renamed from: a  reason: collision with root package name */
                private final List f8703a;
                private final int b;
                private final ICommonCallBack c;

                @Override // java.lang.Runnable
                public void run() {
                    AMContacts.lambda$getPhone$0$AMContacts(this.f8703a, this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8703a = arrayList;
                    this.b = optInt;
                    this.c = iCommonCallBack;
                }
            });
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void requirePermission(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (abUnusedContacts()) {
            iCommonCallBack.invoke(60000, null);
        } else if (!check(this.fragment)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072IE", "0");
            iCommonCallBack.invoke(60000, null);
        } else {
            l.I(this.bridgeCallbackMap, "require_permission", iCommonCallBack);
            h.i(this.fragment, new ICommonCallBack() { // from class: com.xunmeng.pinduoduo.base_pinbridge.AMContacts.2
                @Override // com.aimi.android.common.callback.ICommonCallBack
                public void invoke(int i, Object obj) {
                    AMContacts.this.callbackRequirePermission();
                }
            }, com.pushsdk.a.d);
        }
    }

    public static void setBusinessType(String str) {
        businessType = str;
    }
}
