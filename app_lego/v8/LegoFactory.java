package com.xunmeng.pinduoduo.app_lego.v8;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.util.SparseArray;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.lego.service.ILegoFactory;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class LegoFactory implements ILegoFactory {
    private com.xunmeng.pinduoduo.lego.service.b customAPIInjector;
    private SparseArray<com.xunmeng.pinduoduo.lego.v8.g.b> customAction2s;
    private LegoV8ContainerFragment fragment;
    private FragmentManager fragmentManager;
    private JSONObject initData;
    private com.xunmeng.pinduoduo.lego.service.a.b legoPageListener;
    private boolean notNestedFragment = false;
    private com.aimi.android.common.interfaces.c pageContextUtil;
    private final String trackToken;
    private final com.xunmeng.pinduoduo.lego.v8.utils.d uniTracker;
    private String url;

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoFactory
    public ILegoFactory notNestedFragment() {
        this.notNestedFragment = true;
        getUniTracker().c("LegoV8.LegoFactory", 111403, "notNestedFragment");
        return this;
    }

    private Object callFunc(Object obj, JSONObject jSONObject) throws Exception {
        com.xunmeng.pinduoduo.lego.v8.core.c ab;
        LegoV8ContainerFragment legoV8ContainerFragment = this.fragment;
        if (legoV8ContainerFragment != null && (ab = legoV8ContainerFragment.ab()) != null && ab.cf() != null) {
            return ab.cf().k((Parser.Node) obj, jSONObject);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoFactory
    public ILegoFactory customAction(int i, com.xunmeng.pinduoduo.lego.v8.g.b bVar) {
        if (this.customAction2s == null) {
            this.customAction2s = new SparseArray<>();
        }
        this.customAction2s.put(i, bVar);
        com.xunmeng.pinduoduo.lego.v8.utils.d uniTracker = getUniTracker();
        uniTracker.c("LegoV8.LegoFactory", 111404, "customAction: " + i);
        return this;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoFactory
    public void dismiss() {
        FragmentManager fragmentManager = this.fragmentManager;
        if (fragmentManager != null && this.fragment != null) {
            fragmentManager.beginTransaction().remove(this.fragment).commitNowAllowingStateLoss();
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoFactory
    public com.xunmeng.pinduoduo.lego.service.c getBundleInfo() {
        LegoV8ContainerFragment legoV8ContainerFragment = this.fragment;
        if (legoV8ContainerFragment != null) {
            com.xunmeng.pinduoduo.lego.v8.core.c ab = legoV8ContainerFragment.ab();
            final String at = ab.at();
            final String av = ab.av();
            return new com.xunmeng.pinduoduo.lego.service.c() { // from class: com.xunmeng.pinduoduo.app_lego.v8.LegoFactory.1
                @Override // com.xunmeng.pinduoduo.lego.service.c
                public String d() {
                    return at;
                }
            };
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoFactory
    public ILegoFactory loadInto(Context context, FragmentManager fragmentManager, int i) {
        this.fragmentManager = fragmentManager;
        ForwardProps url2ForwardProps = RouterService.getInstance().url2ForwardProps(this.url);
        if (url2ForwardProps != null) {
            Fragment createFragment = RouterService.getInstance().createFragment(context, url2ForwardProps);
            if (createFragment instanceof LegoV8ContainerFragment) {
                LegoV8ContainerFragment legoV8ContainerFragment = (LegoV8ContainerFragment) createFragment;
                this.fragment = legoV8ContainerFragment;
                legoV8ContainerFragment.W(this.trackToken);
                this.fragment.Y(this.initData, this.pageContextUtil, null, this.customAPIInjector, this.legoPageListener, this.customAction2s, this.notNestedFragment);
                this.fragment.e(true);
                fragmentManager.beginTransaction().add(i, this.fragment).commitNowAllowingStateLoss();
            } else {
                String str = "LegoFactory.loadInto: not LegoV8ContainerFragment, url is " + this.url;
                IllegalStateException illegalStateException = new IllegalStateException(str);
                getUniTracker().b("LegoV8.LegoFactory", 111402, str, illegalStateException);
                com.xunmeng.pinduoduo.lego.dependency.a.g().ac(null, 630303, 100032, new HashMap(), str);
                if (NewAppConfig.debuggable()) {
                    throw illegalStateException;
                }
            }
        }
        return this;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoFactory
    public void sendExprEvent(String str, Object obj) {
        LegoV8ContainerFragment legoV8ContainerFragment = this.fragment;
        if (legoV8ContainerFragment != null) {
            legoV8ContainerFragment.V("native/" + str, obj);
            com.xunmeng.pinduoduo.lego.v8.utils.d uniTracker = getUniTracker();
            uniTracker.c("LegoV8.LegoFactory", 111405, "sendExprEvent " + str);
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d uniTracker2 = getUniTracker();
        uniTracker2.a("LegoV8.LegoFactory", 111403, "sendExprEvent " + str + ": fragment null");
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoFactory
    public void sendNotification(String str, Object obj) {
        LegoV8ContainerFragment legoV8ContainerFragment = this.fragment;
        if (legoV8ContainerFragment != null) {
            legoV8ContainerFragment.M(str, obj);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoFactory
    public ILegoFactory url(String str) {
        this.url = str;
        com.xunmeng.pinduoduo.lego.v8.utils.d uniTracker = getUniTracker();
        uniTracker.c("LegoV8.LegoFactory", 111401, "url: " + str);
        return this;
    }

    public LegoFactory() {
        String h = com.xunmeng.pinduoduo.lego.v8.utils.k.h();
        this.trackToken = h;
        this.uniTracker = new com.xunmeng.pinduoduo.lego.v8.utils.j(h);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoFactory
    public Object callFunctionWithResult(Object obj, JSONObject jSONObject) throws Exception {
        Object callFunc = callFunc(obj, jSONObject);
        if (callFunc instanceof Parser.Node) {
            return com.xunmeng.el.v8.c.a.a((Parser.Node) callFunc);
        }
        getUniTracker().c("LegoV8.LegoFactory", 111406, "callFunctionWithResult result is not Parser.Node");
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoFactory
    public void callFunction(Object obj, JSONObject jSONObject) throws Exception {
        callFunc(obj, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoFactory
    public ILegoFactory customApi(com.xunmeng.pinduoduo.lego.service.b bVar) {
        this.customAPIInjector = bVar;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoFactory
    public ILegoFactory data(JSONObject jSONObject) {
        this.initData = jSONObject;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoFactory
    public ILegoFactory listener(com.xunmeng.pinduoduo.lego.service.a.b bVar) {
        this.legoPageListener = bVar;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoFactory
    public ILegoFactory pageContextDelegate(com.aimi.android.common.interfaces.c cVar) {
        this.pageContextUtil = cVar;
        return this;
    }

    private com.xunmeng.pinduoduo.lego.v8.utils.d getUniTracker() {
        return this.uniTracker;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoFactory
    public Fragment getFragment() {
        return this.fragment;
    }
}
