package com.xunmeng.pinduoduo.router.proxy;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.router.TypeRewrite;
import com.xunmeng.pinduoduo.router.preload.IPreloadListener;
import com.xunmeng.pinduoduo.router.preload.g;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements g {
    @Override // com.xunmeng.pinduoduo.router.preload.g
    public void a(Bundle bundle) {
        ForwardProps forwardProps = (ForwardProps) bundle.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
        if (forwardProps == null) {
            return;
        }
        String type = forwardProps.getType();
        IPreloadListener iPreloadListener = null;
        if (!TextUtils.isEmpty(type)) {
            String str = "ms_router_preload_" + type;
            if (Router.hasRoute(str)) {
                iPreloadListener = (IPreloadListener) Router.build(str).getGlobalService(IPreloadListener.class);
            }
        }
        if (iPreloadListener == null) {
            Logger.logD("Router.RadicalPreload", type + " preload listener not register", "0");
        } else if (iPreloadListener.enable() && iPreloadListener.radical()) {
            if (TypeRewrite.c().e(type)) {
                Logger.logE("Router.RadicalPreload", type + " preload radical listener rewrite hasRules", "0");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            bundle.putLong("router_preload_timestamp", SystemClock.elapsedRealtime());
            bundle.putString("route_preload_session_id", SystemClock.elapsedRealtime() + com.pushsdk.a.d);
            bundle.putString("route_preload_id", SystemClock.elapsedRealtime() + com.pushsdk.a.d);
            bundle.putBoolean("route_preload_pre_page", true);
            iPreloadListener.preload(bundle);
            Logger.logI("Router.RadicalPreload", "name: " + type + " preload cost: " + (System.currentTimeMillis() - currentTimeMillis), "0");
            bundle.remove("route_preload_pre_page");
        } else {
            Logger.logD("Router.RadicalPreload", type + " preload radical listener not enable", "0");
        }
    }
}
