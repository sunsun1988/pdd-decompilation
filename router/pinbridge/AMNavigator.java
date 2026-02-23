package com.xunmeng.pinduoduo.router.pinbridge;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.hybrid.action.IAMNavigator;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.aimi.android.hybrid.entity.SetupTabbarEntity;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.interfaces.g;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ae;
import com.xunmeng.pinduoduo.web.i;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMNavigator implements MessageReceiver, g, com.xunmeng.pinduoduo.web.o.a {
    private BaseFragment fragment;
    private com.xunmeng.pinduoduo.router.g.a mCurrentForwardCallback;
    private Page page;
    private Map<String, String> pageContext;
    private View rootView;
    private long lastForwardTime = 0;
    private int whatLogin = l.q(this);
    private Map<String, ICommonCallBack> bridgeCallbackMap = new HashMap();

    private void go2ShareComment(String str, ForwardProps forwardProps, Map<String, String> map) {
        Object[] objArr = {forwardProps.getUrl()};
        String str2 = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074LB\u0005\u0007%s", "0", objArr);
        JSONObject jSONObject = null;
        try {
            if (!TextUtils.isEmpty(forwardProps.getProps())) {
                str2 = forwardProps.getProps();
            }
            jSONObject = k.a(str2);
            jSONObject.put("activity_style_", 1);
            jSONObject.put("bg_file_path", str);
        } catch (JSONException e) {
            Logger.e("Router.AMNavigator", e);
        }
        BaseFragment baseFragment = this.fragment;
        if (baseFragment != null && baseFragment.isAdded()) {
            RouterService.getInstance().builder(this.fragment.getContext(), forwardProps.getUrl()).t(map).x(1041, this.fragment).s(jSONObject).r();
        }
    }

    private void handleForwardChat(ForwardProps forwardProps, boolean z, FragmentActivity fragmentActivity, Map<String, String> map) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Jg\u0005\u0007%s", "0", forwardProps);
        appendChatParamsToUrl(forwardProps);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Jh\u0005\u0007%s", "0", forwardProps);
        com.xunmeng.pinduoduo.router.e.g(this.fragment, f.a(forwardProps.getType()), forwardProps, map);
        if (!z) {
            fragmentActivity.overridePendingTransition(0, 0);
        }
    }

    private void handleForwardLiveVideo(ForwardProps forwardProps, ICommonCallBack iCommonCallBack, Map<String, String> map, boolean z) {
        BaseFragment baseFragment;
        FragmentActivity activity;
        try {
            JSONObject a2 = k.a(forwardProps.getProps());
            if (TextUtils.isEmpty(a2.optString("web_url"))) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Lq\u0005\u0007%s", "0", a2);
                iCommonCallBack.invoke(60003, null);
                return;
            }
            com.xunmeng.pinduoduo.router.e.g(this.fragment, f.a(forwardProps.getType()), forwardProps, map);
            if (!z && (baseFragment = this.fragment) != null && (activity = baseFragment.getActivity()) != null) {
                activity.overridePendingTransition(0, 0);
            }
        } catch (JSONException e) {
            Logger.i("Router.AMNavigator", "performForwardLiveVideo fail, exception:", e);
            iCommonCallBack.invoke(60003, null);
        }
    }

    private boolean check(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    private boolean forwardNavigator(ForwardProps forwardProps, ICommonCallBack iCommonCallBack, JSONObject jSONObject, boolean z, boolean z2) throws JSONException {
        BaseFragment baseFragment;
        FragmentActivity activity;
        HashMap hashMap;
        if (forwardProps != null && (baseFragment = this.fragment) != null && (activity = baseFragment.getActivity()) != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.lastForwardTime;
            boolean z3 = true;
            if (forwardProps.getProps() != null && com.xunmeng.pinduoduo.router.utils.a.G()) {
                z3 = true ^ l.R("1", k.a(forwardProps.getProps()).optString("pr_no_interval"));
            }
            if (currentTimeMillis > 0 && currentTimeMillis < 1000 && z3) {
                return false;
            }
            this.lastForwardTime = System.currentTimeMillis();
            l.I(this.bridgeCallbackMap, "am_forward", iCommonCallBack);
            Logger.logI("Router.AMNavigator", "forward pageProps =" + forwardProps, "0");
            HashMap hashMap2 = new HashMap();
            if (jSONObject != null) {
                hashMap = referExtension(JSONFormatUtils.json2Map(jSONObject));
            } else {
                hashMap = hashMap2;
            }
            if (l.R("photo_browse", forwardProps.getType())) {
                handleForwardPhotoBrowse(forwardProps, activity);
            } else if (l.R("pdd_orders", forwardProps.getType())) {
                handleFowardOrder(forwardProps, hashMap);
            } else if (l.R("login", forwardProps.getType())) {
                handleForwardLogin(forwardProps, hashMap, z2, iCommonCallBack);
            } else if (l.R("app_live_video", forwardProps.getType())) {
                handleForwardLiveVideo(forwardProps, iCommonCallBack, hashMap, z);
            } else if (l.R("chat", forwardProps.getType())) {
                handleForwardChat(forwardProps, z, activity, hashMap);
            } else if (l.R("image_edit", forwardProps.getType())) {
                return handleForardImageEdit(forwardProps, iCommonCallBack);
            } else {
                handleForwardOtherType(forwardProps, hashMap, iCommonCallBack, z, activity);
            }
            return false;
        }
        Logger.logI("Router.AMNavigator", "forwardNavigator pageProps:" + forwardProps + " fragment: " + this.fragment, "0");
        return false;
    }

    private void handleFowardOrder(ForwardProps forwardProps, Map<String, String> map) {
        FragmentActivity activity = this.fragment.getActivity();
        if (activity != null) {
            com.xunmeng.pinduoduo.api_login.b.a.a().b().j(activity, forwardProps, map);
        }
    }

    private void jumpPhotoBrowserPage(ForwardProps forwardProps) {
        Bundle bundle = new Bundle();
        String str = "PhotoBrowseActivity";
        try {
            if (k.a(forwardProps.getProps()).optBoolean("hybrid_photo_browser")) {
                str = "HybridPhotoBrowserActivity";
            }
        } catch (JSONException e) {
            Logger.e("Router.AMNavigator", e);
        }
        bundle.putSerializable("photo_browse", forwardProps.getProps());
        if (this.fragment != null) {
            Router.build(str).with(bundle).go(this.fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$routerServiceForwardWithBridgeCallback$2$AMNavigator(ICommonCallBack iCommonCallBack, int i, Intent intent) {
        String f;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result_code", i);
            if (intent != null && (f = j.f(intent, "result")) != null) {
                jSONObject.put("result", k.a(f));
            }
        } catch (JSONException e) {
            Logger.e("Router.AMNavigator", e);
        }
        iCommonCallBack.invoke(0, jSONObject);
    }

    private void maskNavigator(ForwardProps forwardProps, ICommonCallBack iCommonCallBack) {
        BaseFragment baseFragment;
        if (forwardProps == null) {
            return;
        }
        l.I(this.bridgeCallbackMap, "am_forward", iCommonCallBack);
        Logger.logI("Router.AMNavigator", "mask pageProps =" + forwardProps, "0");
        String type = forwardProps.getType();
        if (!TextUtils.isEmpty(type)) {
            if (l.R("newaddress", type)) {
                com.xunmeng.pinduoduo.router.e.B(this.fragment, null, null, 0, null, null);
            } else if (l.R(type, "pdd_comment_share") && (baseFragment = this.fragment) != null) {
                Map<String, String> referPageContext = baseFragment.getReferPageContext();
                l.I(referPageContext, BaseFragment.EXTRA_REUSE_PAGE_CONTEXT, "true");
                go2ShareComment(com.pushsdk.a.d, forwardProps, referPageContext);
            }
        }
    }

    private Map<String, String> referExtension(Map<String, String> map) {
        if (map != null && l.M(map) > 0 && AbTest.instance().isFlowControl("ab_navigator_refer_extension_5190", true)) {
            Set<String> keySet = map.keySet();
            HashMap hashMap = new HashMap(l.M(map));
            for (String str : keySet) {
                l.I(hashMap, "refer_" + str, (String) l.h(map, str));
            }
            return hashMap;
        }
        return map;
    }

    private void replaceNavigator(ForwardProps forwardProps, ICommonCallBack iCommonCallBack, JSONObject jSONObject, boolean z, boolean z2) {
        BaseFragment baseFragment;
        FragmentActivity activity;
        boolean z3;
        if (forwardProps == null || this.page == null || (baseFragment = this.fragment) == null || (activity = baseFragment.getActivity()) == null || System.currentTimeMillis() - this.lastForwardTime < 1000) {
            return;
        }
        this.lastForwardTime = System.currentTimeMillis();
        l.I(this.bridgeCallbackMap, "am_replace", iCommonCallBack);
        Logger.logI("Router.AMNavigator", "replace pageProps =" + forwardProps, "0");
        Map<String, String> hashMap = new HashMap<>();
        if (jSONObject != null) {
            hashMap = referExtension(JSONFormatUtils.json2Map(jSONObject));
        }
        if (l.R("photo_browse", forwardProps.getType())) {
            jumpPhotoBrowserPage(forwardProps);
            activity.finish();
            activity.overridePendingTransition(R.anim.pdd_res_0x7f010028, R.anim.pdd_res_0x7f010029);
            return;
        }
        try {
            List<String> fromJson2List = JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("web.navigation_replace_reload_urls", "[]"), String.class);
            String o = this.page.o();
            if (o != null) {
                int indexOf = o.indexOf(63);
                if (indexOf != -1) {
                    o = o.substring(0, indexOf);
                }
                for (String str : fromJson2List) {
                    if (o.endsWith(str)) {
                        z3 = true;
                        break;
                    }
                }
            }
        } catch (Exception e) {
            Logger.logW("Router.AMNavigator", l.s(e), "0");
        }
        z3 = false;
        if (!z3) {
            com.xunmeng.pinduoduo.router.e.a(activity, forwardProps, hashMap);
            if (!z) {
                activity.overridePendingTransition(0, 0);
            }
            if (z2 && (activity instanceof BaseActivity)) {
                ((BaseActivity) activity).directFinish();
                return;
            } else {
                activity.finish();
                return;
            }
        }
        Page page = this.page;
        page.f(page.o());
    }

    private ForwardProps request2Forwards(BridgeRequest bridgeRequest, JSONObject jSONObject) {
        String str;
        String optString = bridgeRequest.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
        String optString2 = bridgeRequest.optString("type");
        if (!TextUtils.isEmpty(optString2)) {
            ForwardProps forwardProps = new ForwardProps(optString);
            if (jSONObject != null) {
                str = jSONObject.toString();
            } else {
                str = null;
            }
            forwardProps.setProps(str);
            forwardProps.setType(optString2);
            if (com.xunmeng.pinduoduo.router.utils.a.p()) {
                HashMap hashMap = new HashMap();
                l.K(hashMap, "request_param", bridgeRequest.toString());
                l.K(hashMap, "last_page", com.xunmeng.pinduoduo.api_router.a.a.j());
                ITracker.error().e(30509).d(59700).f("forward use type").g(hashMap).l();
                Logger.logE("Router.AMNavigator", "find use type: " + ((String) l.L(hashMap, "request_param")), "0");
                return forwardProps;
            }
            return forwardProps;
        }
        Logger.logI("Router.AMNavigator", "request2Forwards " + optString, "0");
        if (jSONObject != null) {
            String optString3 = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
            if (!TextUtils.isEmpty(optString3)) {
                optString = optString3;
            }
            if (com.xunmeng.pinduoduo.router.utils.a.F()) {
                jSONObject.remove(BaseFragment.EXTRA_KEY_PUSH_URL);
            }
            return RouterService.getInstance().getForwardProps(optString, jSONObject);
        }
        return RouterService.getInstance().url2ForwardProps(optString);
    }

    private boolean shouldReturn(Intent intent) {
        boolean z;
        ForwardProps forwardProps;
        boolean z2 = false;
        if (j.b(intent, "p_direct_return", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z && intent.hasExtra(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) j.i(intent, BaseFragment.EXTRA_KEY_PROPS)) != null) {
            String url = forwardProps.getUrl();
            if (!TextUtils.isEmpty(url) && url.contains("p_direct_return=1")) {
                z2 = true;
            }
            return z2;
        }
        return z;
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void addPageContext(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        Map<String, String> map;
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
        } else if (ae.a(this.fragment)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Is", "0");
            iCommonCallBack.invoke(60000, null);
        } else {
            HashMap<String, String> json2Map = JSONFormatUtils.json2Map(bridgeRequest.getData());
            if (json2Map != null && (map = this.pageContext) != null) {
                map.putAll(json2Map);
            }
            iCommonCallBack.invoke(0, null);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void back(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        if (this.fragment.getActivity() instanceof i) {
            onPayloadBack(bridgeRequest);
        }
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void backToApp(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        Activity n;
        Page page = this.page;
        if (page != null && (n = page.n()) != null && !AppUtils.a(n)) {
            launchApp(n);
        }
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface
    @Deprecated
    public void dismissMask(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (check(this.fragment)) {
            BaseFragment baseFragment = this.fragment;
            if (baseFragment instanceof com.aimi.android.common.interfaces.g) {
                ((com.aimi.android.common.interfaces.g) baseFragment).b();
            }
        }
        iCommonCallBack.invoke(60000, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    @Deprecated
    public void dismissModal(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
        } else {
            iCommonCallBack.invoke(0, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    @com.xunmeng.pinduoduo.fastjs.annotation.JsInterface(threadMode = com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode.UI)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void forward(com.aimi.android.hybrid.bridge.BridgeRequest r12, com.aimi.android.common.callback.ICommonCallBack r13) throws org.json.JSONException {
        /*
            r11 = this;
            java.lang.String r0 = "props"
            org.json.JSONObject r0 = r12.optJSONObject(r0)
            com.aimi.android.common.entity.ForwardProps r2 = r11.request2Forwards(r12, r0)
            if (r2 != 0) goto Ld
            return
        Ld:
            com.xunmeng.core.ab.api.IAbTest r1 = com.xunmeng.core.ab.AbTest.instance()
            java.lang.String r3 = "ab_forward_thumb_load_async_5610"
            r7 = 1
            boolean r1 = r1.isFlowControl(r3, r7)
            r8 = 0
            if (r1 == 0) goto L27
            java.lang.String r1 = r2.getType()
            boolean r1 = com.xunmeng.pinduoduo.router.f.k(r1)
            if (r1 == 0) goto L28
            r3 = 1
            goto L29
        L27:
            r1 = 0
        L28:
            r3 = 0
        L29:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "thumbLoad "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r5 = " , isTypeThumb "
            r4.append(r5)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "Router.AMNavigator"
            java.lang.String r9 = "0"
            com.xunmeng.core.log.Logger.logI(r5, r4, r9)
            java.lang.String r10 = ""
            if (r3 == 0) goto L70
            java.lang.String r3 = "thumb_url"
            java.lang.String r3 = r0.optString(r3)
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L70
            java.lang.String r4 = "\u0005\u00074Hn"
            com.xunmeng.core.log.Logger.logI(r10, r4, r9)
            java.lang.String r4 = "width"
            int r4 = r0.optInt(r4)
            com.xunmeng.pinduoduo.threadpool.ThreadBiz r5 = com.xunmeng.pinduoduo.threadpool.ThreadBiz.Router
            com.xunmeng.pinduoduo.router.pinbridge.a r6 = new com.xunmeng.pinduoduo.router.pinbridge.a
            r6.<init>(r11, r3, r4)
            java.lang.String r3 = "AMNavigator#forward"
            com.xunmeng.pinduoduo.bolts.b.f(r5, r3, r6)
        L70:
            com.xunmeng.core.ab.api.IAbTest r3 = com.xunmeng.core.ab.AbTest.instance()
            java.lang.String r4 = "ab_forward_thumb_report_5600"
            boolean r3 = r3.isFlowControl(r4, r7)
            if (r3 == 0) goto L94
            if (r1 == 0) goto L94
            java.lang.String r1 = r2.getProps()
            if (r1 == 0) goto L94
            org.json.JSONObject r1 = com.xunmeng.pinduoduo.aop_defensor.k.a(r1)
            java.lang.String r3 = "thumb_from_h5"
            r1.put(r3, r7)
            java.lang.String r1 = r1.toString()
            r2.setProps(r1)
        L94:
            java.lang.String r1 = "transient_refer_page_context"
            org.json.JSONObject r4 = r12.optJSONObject(r1)
            java.lang.String r1 = "animated"
            int r1 = r12.optInt(r1, r7)
            if (r1 == 0) goto La4
            r5 = 1
            goto La5
        La4:
            r5 = 0
        La5:
            if (r0 == 0) goto Lbe
            java.lang.String r1 = "complete"
            java.lang.Object r3 = r0.opt(r1)
            if (r3 == 0) goto Lbe
            com.aimi.android.hybrid.b.i r12 = r12.getJsCore()
            com.aimi.android.common.callback.ICommonCallBack r3 = com.aimi.android.hybrid.c.a.k(r12, r0, r1)
            r6 = 0
            r1 = r11
            boolean r12 = r1.forwardNavigator(r2, r3, r4, r5, r6)
            goto Lc5
        Lbe:
            r6 = 0
            r1 = r11
            r3 = r13
            boolean r12 = r1.forwardNavigator(r2, r3, r4, r5, r6)
        Lc5:
            com.xunmeng.core.ab.api.IAbTest r1 = com.xunmeng.core.ab.AbTest.instance()
            java.lang.String r2 = "ab_router_navigation_callback_6370"
            boolean r1 = r1.isFlowControl(r2, r7)
            if (r1 == 0) goto Ld3
            if (r12 != 0) goto Ldd
        Ld3:
            if (r0 == 0) goto Le3
            java.lang.String r12 = "callback"
            int r12 = r0.optInt(r12)
            if (r12 != r7) goto Le3
        Ldd:
            java.lang.String r12 = "\u0005\u00074HI"
            com.xunmeng.core.log.Logger.logI(r10, r12, r9)
            goto Le7
        Le3:
            r12 = 0
            r13.invoke(r8, r12)
        Le7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.router.pinbridge.AMNavigator.forward(com.aimi.android.hybrid.bridge.BridgeRequest, com.aimi.android.common.callback.ICommonCallBack):void");
    }

    @Override // com.xunmeng.pinduoduo.interfaces.g
    public Context getActivityContext() {
        BaseFragment baseFragment = this.fragment;
        if (baseFragment != null) {
            return baseFragment.getContext();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Void lambda$forward$0$AMNavigator(String str, int i) throws Exception {
        GlideUtils.preloadImageIntoMemoryCache(NewBaseApplication.getContext(), str, com.xunmeng.pinduoduo.fastjs.utils.i.a((FastJsWebView) this.page.i(), str), i);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$uirouterForwardWithoutBridgeCallback$1$AMNavigator(int i, Intent intent) {
        new d(this).onResult(-1, i, intent);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void mask(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject optJSONObject = bridgeRequest.optJSONObject(BaseFragment.EXTRA_KEY_PROPS);
        ForwardProps request2Forwards = request2Forwards(bridgeRequest, optJSONObject);
        if (optJSONObject != null && optJSONObject.opt("complete") != null) {
            maskNavigator(request2Forwards, com.aimi.android.hybrid.c.a.k(bridgeRequest.getJsCore(), optJSONObject, "complete"));
        } else {
            maskNavigator(request2Forwards, iCommonCallBack);
        }
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void modal(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        boolean z;
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject optJSONObject = bridgeRequest.optJSONObject(BaseFragment.EXTRA_KEY_PROPS);
        ForwardProps request2Forwards = request2Forwards(bridgeRequest, optJSONObject);
        if (bridgeRequest.optInt("animated", 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (optJSONObject != null && optJSONObject.opt("complete") != null) {
            forwardNavigator(request2Forwards, com.aimi.android.hybrid.c.a.k(bridgeRequest.getJsCore(), optJSONObject, "complete"), null, z, true);
        } else {
            forwardNavigator(request2Forwards, iCommonCallBack, null, z, true);
        }
        iCommonCallBack.invoke(0, null);
    }

    public void onPayloadBack(BridgeRequest bridgeRequest) {
        FragmentActivity fragmentActivity;
        Intent intent = new Intent();
        intent.putExtra("pay_load", bridgeRequest.toString());
        BaseFragment baseFragment = this.fragment;
        if (baseFragment != null) {
            fragmentActivity = baseFragment.getActivity();
        } else {
            fragmentActivity = null;
        }
        boolean z = fragmentActivity instanceof BaseActivity;
        if (z) {
            ((BaseActivity) fragmentActivity).showKeyboard(false);
        }
        if (fragmentActivity != null) {
            Intent intent2 = fragmentActivity.getIntent();
            if (intent2 != null && shouldReturn(intent2)) {
                fragmentActivity.setResult(-1, intent);
                fragmentActivity.finish();
                if (!com.xunmeng.pinduoduo.util.a.f().k(fragmentActivity)) {
                    fragmentActivity.moveTaskToBack(true);
                    return;
                }
                return;
            }
            fragmentActivity.setResult(-1, intent);
            if (bridgeRequest.optInt("direct_finish") == 1 && z) {
                ((BaseActivity) fragmentActivity).directFinish();
            } else {
                fragmentActivity.finish();
            }
            if (com.xunmeng.pinduoduo.router.utils.a.H() && bridgeRequest.optInt("animated", 1) != 1) {
                fragmentActivity.overridePendingTransition(0, 0);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        char c;
        String str = message0.name;
        int i = l.i(str);
        if (i != -1503970949) {
            if (i != -630930416) {
                if (i == 997811965 && l.R(str, BotMessageConstants.LOGIN_STATUS_CHANGED)) {
                    c = 1;
                }
                c = 65535;
            } else {
                if (l.R(str, BotMessageConstants.LOGIN_CANCEL)) {
                    c = 2;
                }
                c = 65535;
            }
        } else {
            if (l.R(str, "token_refreshed_after_login")) {
                c = 0;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                if (c == 2) {
                    e eVar = new e(this);
                    Intent intent = new Intent();
                    intent.putExtra("login_status", false);
                    eVar.onResult(1004, -1, intent);
                    MessageCenter.getInstance().unregister(this, Arrays.asList("token_refreshed_after_login", BotMessageConstants.LOGIN_STATUS_CHANGED, BotMessageConstants.LOGIN_CANCEL));
                }
            } else if (message0.payload.optInt("type", -2) == 0) {
                JSONObject optJSONObject = message0.payload.optJSONObject("login_info");
                e eVar2 = new e(this);
                Intent intent2 = new Intent();
                intent2.putExtra("login_status", true);
                if (optJSONObject != null) {
                    intent2.putExtra("login_info", optJSONObject.toString());
                }
                eVar2.onResult(1004, -1, intent2);
                MessageCenter.getInstance().unregister(this, Arrays.asList("token_refreshed_after_login", BotMessageConstants.LOGIN_STATUS_CHANGED, BotMessageConstants.LOGIN_CANCEL));
            }
        } else if (message0.payload.optInt("type", -2) == 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("access_token", com.aimi.android.common.auth.b.f());
            } catch (JSONException e) {
                Logger.logI("Router.AMNavigator", "access_token error " + e, "0");
            }
            e eVar3 = new e(this);
            Intent intent3 = new Intent();
            intent3.putExtra("login_status", true);
            intent3.putExtra("login_info", jSONObject.toString());
            eVar3.onResult(1004, -1, intent3);
            MessageCenter.getInstance().unregister(this, Arrays.asList("token_refreshed_after_login", BotMessageConstants.LOGIN_STATUS_CHANGED, BotMessageConstants.LOGIN_CANCEL));
        }
    }

    @Override // com.xunmeng.pinduoduo.web.o.a
    public void onResult(int i, int i2, Intent intent) {
        if (i != 1004) {
            if (i != 1010) {
                if (i != 1017) {
                    if (i != 1041) {
                        if (i == 2000) {
                            com.xunmeng.pinduoduo.router.g.a aVar = this.mCurrentForwardCallback;
                            if (aVar == null) {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00074IY", "0");
                                return;
                            } else {
                                aVar.b(i2, intent, (ICommonCallBack) l.h(this.bridgeCallbackMap, "am_forward"));
                                return;
                            }
                        }
                        return;
                    }
                    ICommonCallBack iCommonCallBack = (ICommonCallBack) l.h(this.bridgeCallbackMap, "am_forward");
                    if (iCommonCallBack != null) {
                        iCommonCallBack.invoke(0, null);
                        return;
                    }
                    return;
                }
                new d(this).onResult(i, i2, intent);
                return;
            }
            new d(this).onResult(i, i2, intent);
            return;
        }
        new e(this).onResult(i, i2, intent);
    }

    @JsInterface
    public void pageContext(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        boolean a2;
        JSONObject jSONObject;
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
        } else if (com.xunmeng.pinduoduo.router.utils.a.w() && this.page != null && com.android.uno_api.e.a().b().isPageCanSetContext(this.page)) {
            try {
                JSONObject jSONObject2 = new JSONObject(this.pageContext);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074IM\u0005\u0007%s", "0", this.pageContext);
                iCommonCallBack.invoke(0, jSONObject2);
            } catch (Exception e) {
                Logger.e("Router.AMNavigator", "pageContext exception", e);
                iCommonCallBack.invoke(60000, null);
            }
        } else {
            try {
                if (com.xunmeng.pinduoduo.router.utils.a.O()) {
                    a2 = this.fragment.isNestedFragment(true);
                } else {
                    a2 = ae.a(this.fragment);
                }
                if (a2) {
                    Map<String, String> pageContext = ae.b(this.fragment).getPageContext();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074IN\u0005\u0007%s", "0", pageContext);
                    iCommonCallBack.invoke(0, new JSONObject(pageContext));
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074IO\u0005\u0007%s", "0", this.pageContext);
                if (this.pageContext != null) {
                    jSONObject = new JSONObject(this.pageContext);
                } else {
                    jSONObject = null;
                }
                iCommonCallBack.invoke(0, jSONObject);
            } catch (Throwable th) {
                Logger.e("Router.AMNavigator", "pageContext exception", th);
                iCommonCallBack.invoke(60000, null);
            }
        }
    }

    @JsInterface
    public void referPageContext(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        Map<String, String> map;
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
        } else if (com.xunmeng.pinduoduo.router.utils.a.w() && this.page != null) {
            if (com.android.uno_api.e.a().b().isPageCanSetContext(this.page)) {
                map = this.fragment.getReferPageContext();
            } else {
                FragmentActivity activity = this.fragment.getActivity();
                if (activity instanceof com.aimi.android.common.interfaces.c) {
                    map = ((com.aimi.android.common.interfaces.c) activity).getReferPageContext();
                } else {
                    map = null;
                }
            }
            if (map == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074IP", "0");
                iCommonCallBack.invoke(60000, null);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(map);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074IQ\u0005\u0007%s", "0", jSONObject);
                iCommonCallBack.invoke(0, jSONObject);
            } catch (Exception e) {
                Logger.e("Router.AMNavigator", e);
                iCommonCallBack.invoke(60000, null);
            }
        } else {
            try {
                Map<String, String> referPageContext = this.fragment.getReferPageContext();
                if (iCommonCallBack != null) {
                    iCommonCallBack.invoke(0, new JSONObject(referPageContext));
                }
            } catch (Exception e2) {
                Logger.e("Router.AMNavigator", e2);
                iCommonCallBack.invoke(60000, null);
            }
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void replace(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        boolean z;
        boolean z2;
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject optJSONObject = bridgeRequest.optJSONObject(BaseFragment.EXTRA_KEY_PROPS);
        ForwardProps request2Forwards = request2Forwards(bridgeRequest, optJSONObject);
        JSONObject optJSONObject2 = bridgeRequest.optJSONObject("transient_refer_page_context");
        if (bridgeRequest.optInt("animated", 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (bridgeRequest.optInt("direct_finish", com.xunmeng.pinduoduo.router.utils.a.z() ? 1 : 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (optJSONObject != null && optJSONObject.opt("complete") != null) {
            replaceNavigator(request2Forwards, com.aimi.android.hybrid.c.a.k(bridgeRequest.getJsCore(), optJSONObject, "complete"), optJSONObject2, z, z2);
        } else {
            replaceNavigator(request2Forwards, iCommonCallBack, optJSONObject2, z, z2);
        }
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void reset(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        Router.build("MainFrameActivity").with(new Bundle()).addFlags(603979776).go(this.fragment);
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void selectTab(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        int optInt = bridgeRequest.optInt("tab_index");
        FragmentActivity activity = this.fragment.getActivity();
        if (activity instanceof IAMNavigator) {
            ((IAMNavigator) activity).backToHome(optInt);
            iCommonCallBack.invoke(0, null);
            return;
        }
        iCommonCallBack.invoke(60000, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void setPageContext(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        Object obj;
        if (!check(this.fragment)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074HQ\u0005\u0007%s", "0", this.fragment);
            iCommonCallBack.invoke(60000, null);
        } else if (this.page != null && !com.android.uno_api.e.a().b().isPageCanSetContext(this.page)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ih", "0");
            iCommonCallBack.invoke(60100, null);
        } else {
            JSONObject data = bridgeRequest.getData();
            if (data != null) {
                obj = data.remove("__bundleContext");
            } else {
                obj = null;
            }
            HashMap<String, String> json2Map = JSONFormatUtils.json2Map(data);
            if (obj != null) {
                data.put("__bundleContext", obj);
            }
            if (json2Map != null && this.pageContext != null) {
                Object h = l.h(json2Map, "page_sn");
                if (h != null) {
                    FragmentActivity activity = this.fragment.getActivity();
                    if (activity instanceof BaseActivity) {
                        BaseActivity baseActivity = (BaseActivity) activity;
                        if (TextUtils.isEmpty((String) l.h(baseActivity.getPageContext(), "page_sn"))) {
                            baseActivity.updatePageStack(6, h.toString());
                        }
                    }
                }
                this.pageContext.clear();
                this.pageContext.putAll(json2Map);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ii\u0005\u0007%s", "0", json2Map.toString());
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ij", "0");
            }
            iCommonCallBack.invoke(0, null);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    @Deprecated
    public void setTabBar(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        List<SetupTabbarEntity> fromJson2List = JSONFormatUtils.fromJson2List(bridgeRequest.optString("items"), SetupTabbarEntity.class);
        FragmentActivity activity = this.fragment.getActivity();
        if (activity instanceof IAMNavigator) {
            ((IAMNavigator) activity).setTabBar(fromJson2List);
        }
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    @Deprecated
    public void setup(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
        } else {
            iCommonCallBack.invoke(0, null);
        }
    }

    public AMNavigator(BaseFragment baseFragment, View view, Map<String, String> map) {
        this.fragment = baseFragment;
        this.rootView = view;
        this.pageContext = map;
    }

    public AMNavigator(Page page) {
        this.page = page;
        this.fragment = (BaseFragment) page.l();
        this.rootView = page.u().i();
        BaseFragment baseFragment = this.fragment;
        if (baseFragment != null) {
            this.pageContext = baseFragment.getPageContext();
        }
    }

    private void appendChatParamsToUrl(ForwardProps forwardProps) {
        JSONObject optJSONObject;
        try {
            String url = forwardProps.getUrl();
            if (TextUtils.isEmpty(url)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Kz", "0");
                return;
            }
            Uri parse = Uri.parse(url);
            if (parse == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074KV", "0");
                return;
            }
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = new JSONObject(forwardProps.getProps());
            if (jSONObject.length() == 0) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074KW", "0");
                return;
            }
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!TextUtils.equals(next, BaseFragment.EXTRA_KEY_PUSH_URL) && !TextUtils.equals(next, "chat")) {
                    hashMap.put(next, String.valueOf(jSONObject.opt(next)));
                }
            }
            if (jSONObject.has("chat") && (optJSONObject = jSONObject.optJSONObject("chat")) != null && optJSONObject.length() > 0) {
                Iterator<String> keys2 = optJSONObject.keys();
                while (keys2.hasNext()) {
                    String next2 = keys2.next();
                    if (!TextUtils.equals(next2, "access_token")) {
                        hashMap.put(next2, String.valueOf(optJSONObject.opt(next2)));
                    }
                }
            }
            Set<String> queryParameterNames = parse.getQueryParameterNames();
            if (queryParameterNames != null && queryParameterNames.size() > 0) {
                for (String str : queryParameterNames) {
                    if (hashMap.containsKey(str)) {
                        hashMap.remove(str);
                    }
                }
            }
            if (hashMap.size() > 0) {
                Uri.Builder buildUpon = parse.buildUpon();
                for (Map.Entry entry : hashMap.entrySet()) {
                    buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                String uri = buildUpon.build().toString();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074L7\u0005\u0007%s", "0", uri);
                if (!TextUtils.isEmpty(uri)) {
                    forwardProps.setUrl(uri);
                    if (jSONObject.has(BaseFragment.EXTRA_KEY_PUSH_URL)) {
                        jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, uri);
                        forwardProps.setProps(jSONObject.toString());
                    }
                }
            }
        } catch (Throwable th) {
            Logger.e("Router.AMNavigator", "appendChatParamsToUrl exception", th);
        }
    }

    private boolean forceShowLogin(ForwardProps forwardProps) {
        String url = forwardProps.getUrl();
        if (TextUtils.isEmpty(url)) {
            return true;
        }
        Uri a2 = r.a(com.xunmeng.pinduoduo.router.utils.b.a(url));
        String path = a2.getPath();
        if (!TextUtils.isEmpty(path) && a2.isHierarchical()) {
            if (path.startsWith("/")) {
                path = com.xunmeng.pinduoduo.aop_defensor.i.a(path, 1);
            }
            if (com.xunmeng.pinduoduo.router.utils.a.u()) {
                if (com.aimi.android.common.auth.b.K()) {
                    if (path.startsWith("native_login.html")) {
                        HashMap hashMap = new HashMap();
                        l.K(hashMap, BaseFragment.EXTRA_KEY_PROPS, forwardProps.toString());
                        l.K(hashMap, "last_page", com.xunmeng.pinduoduo.api_router.a.a.j());
                        ITracker.error().e(30509).d(59900).f("use native login").g(hashMap).l();
                        if (!a2.getBooleanQueryParameter("force_show", false)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074JO", "0");
                            return false;
                        }
                    } else if (path.startsWith("login.html") && !a2.getBooleanQueryParameter("force_show", true)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074JY", "0");
                        return false;
                    }
                }
            } else if (com.aimi.android.common.auth.b.K() && path.startsWith("native_login.html") && !a2.getBooleanQueryParameter("force_show", false)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ko", "0");
                return false;
            }
        }
        return true;
    }

    private boolean handleForardImageEdit(ForwardProps forwardProps, ICommonCallBack iCommonCallBack) throws JSONException {
        JSONObject jSONObject;
        if (NewAppConfig.e()) {
            iCommonCallBack.invoke(60000, null);
            return true;
        }
        if (this.mCurrentForwardCallback == null) {
            this.mCurrentForwardCallback = (com.xunmeng.pinduoduo.router.g.a) Router.build("ms_forward_callback_image_edit").getModuleService(com.xunmeng.pinduoduo.router.g.a.class);
        }
        if (forwardProps.getProps() != null) {
            jSONObject = k.a(forwardProps.getProps());
        } else {
            jSONObject = new JSONObject();
        }
        com.xunmeng.pinduoduo.router.g.a aVar = this.mCurrentForwardCallback;
        if (aVar != null) {
            aVar.a(this.fragment, jSONObject, iCommonCallBack, VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS);
        }
        return true;
    }

    private void handleForwardLogin(ForwardProps forwardProps, Map<String, String> map, boolean z, ICommonCallBack iCommonCallBack) throws JSONException {
        if (forceShowLogin(forwardProps)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("login_type");
            arrayList.add("login_style");
            arrayList.add("login_channel");
            arrayList.add("success_route_url");
            arrayList.add("fail_route_url");
            arrayList.add("login_page");
            arrayList.add("login_scene");
            String url = forwardProps.getUrl();
            if (TextUtils.isEmpty(url)) {
                url = "login.html";
            }
            if (!TextUtils.isEmpty(forwardProps.getProps())) {
                JSONObject a2 = k.a(forwardProps.getProps());
                Iterator<String> keys = a2.keys();
                Uri a3 = r.a(url);
                Uri.Builder buildUpon = a3.buildUpon();
                while (keys.hasNext()) {
                    String next = keys.next();
                    String a4 = q.a(a3, next);
                    if (arrayList.contains(next) && a4 == null) {
                        buildUpon.appendQueryParameter(next, a2.optString(next));
                    }
                }
                url = buildUpon.toString();
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Jq\u0005\u0007%s\u0005\u0007%s", "0", forwardProps, url);
            RouterService.getInstance().go(this.fragment.getContext(), url, map);
            if (z && com.xunmeng.pinduoduo.router.utils.a.V()) {
                MessageCenter.getInstance().register(this, Arrays.asList("token_refreshed_after_login", BotMessageConstants.LOGIN_CANCEL));
                return;
            } else {
                MessageCenter.getInstance().register(this, Arrays.asList(BotMessageConstants.LOGIN_STATUS_CHANGED, BotMessageConstants.LOGIN_CANCEL));
                return;
            }
        }
        Logger.logI("Router.AMNavigator", "performNewLogin forceShowLogin false, props: " + forwardProps, "0");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("access_token", com.aimi.android.common.auth.b.f());
        iCommonCallBack.invoke(0, jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void handleForwardOtherType(com.aimi.android.common.entity.ForwardProps r4, java.util.Map<java.lang.String, java.lang.String> r5, com.aimi.android.common.callback.ICommonCallBack r6, boolean r7, android.support.v4.app.FragmentActivity r8) throws org.json.JSONException {
        /*
            r3 = this;
            java.lang.String r0 = r4.getProps()
            r1 = 1
            if (r0 == 0) goto L1d
            java.lang.String r0 = r4.getProps()
            org.json.JSONObject r0 = com.xunmeng.pinduoduo.aop_defensor.k.a(r0)
            if (r0 == 0) goto L1e
            java.lang.String r2 = "callback"
            int r2 = r0.optInt(r2)
            if (r2 != r1) goto L1e
            r3.routerServiceForwardWithBridgeCallback(r4, r0, r5, r6)
            goto L6b
        L1d:
            r0 = 0
        L1e:
            com.xunmeng.core.ab.api.IAbTest r6 = com.xunmeng.core.ab.AbTest.instance()
            java.lang.String r2 = "ab_forward_callback_5760"
            boolean r6 = r6.isFlowControl(r2, r1)
            if (r6 == 0) goto L68
            java.lang.String r6 = r4.getType()
            java.lang.String r1 = "pdd_live_play_room"
            boolean r6 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r6)
            if (r6 == 0) goto L68
            java.lang.String r6 = r4.getProps()
            if (r6 == 0) goto L68
            com.xunmeng.pinduoduo.api_router.interfaces.RouterService r6 = com.xunmeng.pinduoduo.api_router.interfaces.RouterService.getInstance()
            com.xunmeng.pinduoduo.base.fragment.BaseFragment r1 = r3.fragment
            android.content.Context r1 = r1.getContext()
            java.lang.String r2 = r4.getUrl()
            com.xunmeng.pinduoduo.api_router.interfaces.d r6 = r6.builder(r1, r2)
            com.xunmeng.pinduoduo.api_router.interfaces.d r6 = r6.s(r0)
            com.xunmeng.pinduoduo.api_router.interfaces.d r5 = r6.t(r5)
            java.lang.String r4 = r4.getType()
            int r4 = com.xunmeng.pinduoduo.router.pinbridge.f.a(r4)
            com.xunmeng.pinduoduo.base.fragment.BaseFragment r6 = r3.fragment
            com.xunmeng.pinduoduo.api_router.interfaces.d r4 = r5.x(r4, r6)
            r4.r()
            goto L6b
        L68:
            r3.uirouterForwardWithoutBridgeCallback(r4, r5)
        L6b:
            if (r7 != 0) goto L71
            r4 = 0
            r8.overridePendingTransition(r4, r4)
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.router.pinbridge.AMNavigator.handleForwardOtherType(com.aimi.android.common.entity.ForwardProps, java.util.Map, com.aimi.android.common.callback.ICommonCallBack, boolean, android.support.v4.app.FragmentActivity):void");
    }

    private void handleForwardPhotoBrowse(ForwardProps forwardProps, FragmentActivity fragmentActivity) {
        jumpPhotoBrowserPage(forwardProps);
        fragmentActivity.overridePendingTransition(R.anim.pdd_res_0x7f010028, R.anim.pdd_res_0x7f010029);
    }

    private void launchApp(Context context) {
        String str;
        Intent d = com.xunmeng.pinduoduo.sensitive_api.d.d(context.getPackageManager(), l.F(context), "com.xunmeng.pinduoduo.router.pinbridge.AMNavigator");
        if (d == null) {
            d = new Intent("android.intent.action.MAIN");
            d.addCategory("android.intent.category.LAUNCHER");
            d.setPackage(l.F(context));
            List<ResolveInfo> c = com.xunmeng.pinduoduo.sensitive_api.d.c(context.getPackageManager(), d, 0, "com.xunmeng.pinduoduo.router.pinbridge.AMNavigator");
            if (c != null && l.u(c) > 0 && ((ResolveInfo) l.y(c, 0)).activityInfo != null) {
                str = ((ResolveInfo) l.y(c, 0)).activityInfo.name;
            } else {
                str = "com.xunmeng.pinduoduo.ui.activity.MainFrameActivity";
            }
            d.setClassName(l.F(context), str);
        }
        try {
            com.xunmeng.pinduoduo.sa.aop.b.a(context, d, "com.xunmeng.pinduoduo.router.pinbridge.AMNavigator#launchApp");
        } catch (Throwable th) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074LU\u0005\u0007%s", "0", Log.getStackTraceString(th));
        }
    }

    private void routerServiceForwardWithBridgeCallback(ForwardProps forwardProps, JSONObject jSONObject, Map<String, String> map, final ICommonCallBack iCommonCallBack) {
        RouterService.getInstance().builder(this.fragment.getContext(), forwardProps.getUrl()).s(jSONObject).t(map).y(new RouterService.a(iCommonCallBack) { // from class: com.xunmeng.pinduoduo.router.pinbridge.c
            private final ICommonCallBack b;

            @Override // com.xunmeng.pinduoduo.api_router.interfaces.RouterService.a
            public void a(int i, Intent intent) {
                AMNavigator.lambda$routerServiceForwardWithBridgeCallback$2$AMNavigator(this.b, i, intent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = iCommonCallBack;
            }
        }).r();
    }

    private void uirouterForwardWithoutBridgeCallback(ForwardProps forwardProps, Map<String, String> map) {
        if ((l.R("address", forwardProps.getType()) || l.R("address_new", forwardProps.getType())) && com.xunmeng.pinduoduo.router.utils.a.X()) {
            com.xunmeng.pinduoduo.router.e.i(this.fragment, new RouterService.a(this) { // from class: com.xunmeng.pinduoduo.router.pinbridge.b
                private final AMNavigator b;

                @Override // com.xunmeng.pinduoduo.api_router.interfaces.RouterService.a
                public void a(int i, Intent intent) {
                    this.b.lambda$uirouterForwardWithoutBridgeCallback$1$AMNavigator(i, intent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }, forwardProps, map, null, -1, -1);
            return;
        }
        com.xunmeng.pinduoduo.router.e.g(this.fragment, f.a(forwardProps.getType()), forwardProps, map);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.g
    public ICommonCallBack getCallbackFromKey(String str) {
        Map<String, ICommonCallBack> map;
        if (!TextUtils.isEmpty(str) && (map = this.bridgeCallbackMap) != null) {
            return (ICommonCallBack) l.h(map, str);
        }
        return null;
    }
}
