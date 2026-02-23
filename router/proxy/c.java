package com.xunmeng.pinduoduo.router.proxy;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.interceptor.IRouterFragmentFactory;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.router.f;
import com.xunmeng.pinduoduo.router.intercept.impl.o;
import com.xunmeng.pinduoduo.router.intercept.impl.q;
import com.xunmeng.pinduoduo.util.aq;
import com.xunmeng.router.AptHub;
import com.xunmeng.router.RouteRequest;
import com.xunmeng.router.Router;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private List<com.xunmeng.pinduoduo.router.intercept.a> d;

    public Fragment b(Context context, ForwardProps forwardProps) {
        if (context == null) {
            return null;
        }
        if (forwardProps != null && forwardProps.getProps() != null) {
            try {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                jSONObject.put("fragment_create", SystemClock.elapsedRealtime() + com.pushsdk.a.d);
                forwardProps.setProps(jSONObject.toString());
            } catch (Exception e) {
                Logger.e("Router.FragmentFactory", e);
            }
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
        if (this.d == null) {
            this.d = Arrays.asList(new com.xunmeng.pinduoduo.router.intercept.impl.d(), new o(), new q());
        }
        RouteRequest routeRequest = new RouteRequest(r.a("ROUTER_URI_FRAGMENT"));
        routeRequest.setExtras(bundle);
        Iterator V = l.V(this.d);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.router.intercept.a aVar = (com.xunmeng.pinduoduo.router.intercept.a) V.next();
            if (aVar.intercept(context, routeRequest)) {
                Logger.logI("Router.FragmentFactory", aVar + " intercept", "0");
                return null;
            }
        }
        Fragment c = c(context, forwardProps);
        if (c != null) {
            c.setArguments(bundle);
        }
        return c;
    }

    public Fragment c(Context context, ForwardProps forwardProps) {
        Object fragment;
        boolean z;
        if (forwardProps == null) {
            forwardProps = new ForwardProps(com.pushsdk.a.d);
        }
        e(forwardProps);
        f(forwardProps);
        String type = forwardProps.getType();
        if (type != null && com.xunmeng.pinduoduo.router.utils.a.i()) {
            type = f.j(type);
            forwardProps.setType(type);
        }
        BaseFragment baseFragment = null;
        if (type == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074HN", "0");
            return null;
        }
        String routerUrl = AptHub.getRouterUrl(type);
        Logger.logI("Router.FragmentFactory", "createFragment type: " + type + " , isLite: " + NewAppConfig.e(), "0");
        if (AbTest.instance().isFlowControl("ab_router_fragment_factory_6550", true) && com.xunmeng.pinduoduo.router.intercept.impl.l.a(type) && Router.hasRoute("ms_tag_fragment_factory_plugin") && (fragment = ((IRouterFragmentFactory) Router.build("ms_tag_fragment_factory_plugin").getGlobalService(IRouterFragmentFactory.class)).create(context, type)) != null) {
            Logger.logI("Router.FragmentFactory", "createFragment by  IRouterFragmentFactory " + fragment, "0");
        } else {
            fragment = Router.build(type).getFragment(context);
        }
        if (fragment == null) {
            BaseFragment baseFragment2 = (BaseFragment) Router.build("web").getFragment(context);
            Logger.logI("Router.FragmentFactory", type + " type not hit, change to web , isLite: " + NewAppConfig.e(), "0");
            HashMap hashMap = new HashMap();
            l.K(hashMap, "forward", forwardProps.toString());
            l.K(hashMap, "type", type);
            l.K(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, forwardProps.getUrl());
            l.K(hashMap, "is_lite", String.valueOf(com.aimi.android.common.build.a.q));
            l.K(hashMap, "commit_id", com.aimi.android.common.build.a.o);
            l.K(hashMap, "last_page", com.xunmeng.pinduoduo.api_router.a.a.a().o());
            ITracker.error().e(30509).b(true).d(48800).f("downgrade web type").g(hashMap).l();
            if (baseFragment2 != null) {
                baseFragment2.setTypeName(type);
            }
            if (TextUtils.isEmpty(forwardProps.getUrl()) && !TextUtils.isEmpty(forwardProps.getProps())) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                try {
                    JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                    if (TextUtils.isEmpty(jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL))) {
                        HashMap<String, String> json2Map = JSONFormatUtils.json2Map(jSONObject);
                        if (json2Map != null && !json2Map.isEmpty()) {
                            routerUrl = routerUrl + "?" + aq.a(json2Map);
                        }
                        jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, routerUrl);
                        forwardProps.setUrl(routerUrl);
                        forwardProps.setProps(jSONObject.toString());
                        ITracker.error().e(30509).b(true).d(50400).f("forward format url").g(hashMap).l();
                    }
                } catch (Exception e) {
                    Logger.logE("Router.FragmentFactory", l.s(e), "0");
                }
            }
            if (forwardProps.getProps() != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject(forwardProps.getProps());
                    if (jSONObject2.optInt("activity_style_") == 2) {
                        jSONObject2.put("activity_style_", 0);
                        forwardProps.setProps(jSONObject2.toString());
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Il", "0");
                    }
                } catch (Exception e2) {
                    Logger.logE("Router.FragmentFactory", l.s(e2), "0");
                }
            }
            Logger.logI("Router.FragmentFactory", "no type match , jump to web, isLite: " + NewAppConfig.e(), "0");
            baseFragment = baseFragment2;
        } else if (fragment instanceof BaseFragment) {
            BaseFragment baseFragment3 = (BaseFragment) fragment;
            baseFragment3.setTypeName(type);
            baseFragment = baseFragment3;
        } else if (fragment instanceof Fragment) {
            baseFragment = fragment;
        }
        if (baseFragment != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
            baseFragment.setArguments(bundle);
        }
        return baseFragment;
    }

    private void e(ForwardProps forwardProps) {
        if (TextUtils.isEmpty(forwardProps.getUrl()) && AbTest.instance().isFlowControl("ab_report_empty_url_4890", true)) {
            HashMap hashMap = new HashMap();
            l.K(hashMap, "last_page", com.xunmeng.pinduoduo.api_router.a.a.j());
            l.K(hashMap, BaseFragment.EXTRA_KEY_PROPS, forwardProps.toString());
            l.K(hashMap, "commit_id", com.aimi.android.common.build.a.o);
            l.K(hashMap, "type", forwardProps.getType());
            l.K(hashMap, "createFragment", "true");
            com.xunmeng.core.track.api.b c = ITracker.error().e(30509).d(47700).c(NewBaseApplication.getContext());
            c.f("empty url " + forwardProps.getType()).g(hashMap).l();
            if (NewAppConfig.debuggable()) {
                Context context = NewBaseApplication.getContext();
                ToastUtil.showLongToast(context, forwardProps.getType() + " ForwardProps's url is empty, please fill with h5Url");
                Logger.logE("Router.FragmentFactory", "illegal props " + forwardProps, "0");
            }
        }
    }

    private void f(ForwardProps forwardProps) {
        JSONObject jSONObject;
        if (com.xunmeng.pinduoduo.router.utils.a.s() && forwardProps.getProps() != null) {
            try {
                jSONObject = k.a(forwardProps.getProps());
            } catch (JSONException e) {
                Logger.e("Router.FragmentFactory", e);
                jSONObject = new JSONObject();
            }
            String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
            if (!TextUtils.isEmpty(optString) && !l.R(optString, forwardProps.getUrl())) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074Iq", "0");
                HashMap hashMap = new HashMap();
                l.K(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, forwardProps.getUrl());
                l.K(hashMap, "inner_url", optString);
                l.K(hashMap, "last_page", com.xunmeng.pinduoduo.api_router.a.a.j());
                ITracker.error().e(30509).d(59500).f("url different").g(hashMap).l();
            }
        }
    }

    public Fragment a(Context context, String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        ForwardProps forwardProps = RouterService.getInstance().getForwardProps(str, jSONObject);
        if (context != null && forwardProps != null && forwardProps.getType() != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
            if (com.xunmeng.pinduoduo.router.utils.a.J()) {
                try {
                    if (forwardProps.getProps() != null) {
                        jSONObject2 = new JSONObject(forwardProps.getProps());
                    } else {
                        jSONObject2 = new JSONObject();
                    }
                    jSONObject2.put("fragment_create", SystemClock.elapsedRealtime() + com.pushsdk.a.d);
                    forwardProps.setProps(jSONObject2.toString());
                } catch (Exception e) {
                    Logger.e("Router.FragmentFactory", e);
                }
                this.d = Arrays.asList(new com.xunmeng.pinduoduo.router.intercept.impl.d(), new o());
                RouteRequest routeRequest = new RouteRequest(r.a("ROUTER_URI_FRAGMENT"));
                routeRequest.setExtras(bundle);
                Iterator V = l.V(this.d);
                while (V.hasNext()) {
                    com.xunmeng.pinduoduo.router.intercept.a aVar = (com.xunmeng.pinduoduo.router.intercept.a) V.next();
                    if (aVar.intercept(context, routeRequest)) {
                        Logger.logI("Router.FragmentFactory", aVar + " intercept", "0");
                        return null;
                    }
                }
            }
            String type = forwardProps.getType();
            Logger.logI("Router.FragmentFactory", "getFragment type: " + type + " , isLite: " + NewAppConfig.e(), "0");
            Object fragment = Router.build(type).with(bundle).getFragment(context);
            if (fragment == null) {
                Logger.logI("Router.FragmentFactory", "getFragment null change to web: " + type, "0");
                fragment = Router.build("web").with(bundle).getFragment(context);
            }
            if (fragment instanceof BaseFragment) {
                BaseFragment baseFragment = (BaseFragment) fragment;
                baseFragment.setTypeName(type);
                return baseFragment;
            } else if (!(fragment instanceof Fragment)) {
                return null;
            } else {
                return (Fragment) fragment;
            }
        }
        Logger.logE("Router.FragmentFactory", "forwardProps: " + forwardProps + " context:" + context, "0");
        return null;
    }
}
