package com.xunmeng.pinduoduo.router.intercept.impl;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.router.AptHub;
import com.xunmeng.router.RouteRequest;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g implements com.xunmeng.pinduoduo.router.intercept.a {
    private WeakReference<Context> b;

    private com.xunmeng.pinduoduo.router.a.a c(ForwardProps forwardProps) {
        String str;
        com.xunmeng.pinduoduo.router.a.a aVar = new com.xunmeng.pinduoduo.router.a.a();
        String type = forwardProps.getType();
        String url = forwardProps.getUrl();
        if (!TextUtils.isEmpty(url)) {
            str = r.a(url).getPath();
        } else {
            str = com.pushsdk.a.d;
        }
        aVar.i(str);
        aVar.h(type);
        aVar.j(url);
        aVar.k(false);
        if (TextUtils.isEmpty(aVar.b)) {
            ForwardProps url2ForwardProps = RouterService.getInstance().url2ForwardProps(aVar.c);
            if (url2ForwardProps != null) {
                aVar.b = url2ForwardProps.getType();
            }
        } else if (TextUtils.isEmpty(aVar.d)) {
            aVar.d = AptHub.getRouterUrl(aVar.b);
        }
        if (!TextUtils.isEmpty(url) && url.contains("pr_page_strategy")) {
            try {
                String queryParameter = Uri.parse(url).getQueryParameter("pr_page_strategy");
                if (queryParameter == null || queryParameter.isEmpty()) {
                    aVar.g(0);
                }
                aVar.g(com.xunmeng.pinduoduo.basekit.commonutil.b.e(queryParameter, 0));
            } catch (Exception e) {
                Logger.i("Router.PageStrategyInterceptor", e);
                aVar.g(0);
            }
            return aVar;
        }
        aVar.g(0);
        return aVar;
    }

    private boolean e(com.xunmeng.pinduoduo.router.a.a aVar, Bundle bundle) {
        Logger.logI("Router.PageStrategyInterceptor", "handlePageStrategy: " + aVar.f20003a, "0");
        int i = aVar.f20003a;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return h(aVar, bundle);
                }
                return g(aVar, bundle);
            }
            return f(aVar);
        }
        return false;
    }

    private boolean f(com.xunmeng.pinduoduo.router.a.a aVar) {
        PageStack p;
        boolean checkPageStrategy;
        List<String> c;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ha", "0");
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(com.xunmeng.pinduoduo.api_router.a.a.b()) == 0 || (p = com.xunmeng.pinduoduo.api_router.a.a.a().p()) == null) {
            return false;
        }
        if (!TextUtils.isEmpty(aVar.e)) {
            checkPageStrategy = p.checkPageStrategyPath(aVar.e);
        } else if (aVar.f) {
            if (com.xunmeng.pinduoduo.router.utils.a.h() && (c = com.xunmeng.pinduoduo.router.a.b.a().c(aVar.b)) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(c) > 0) {
                checkPageStrategy = com.xunmeng.pinduoduo.router.a.b.a().c(aVar.b).contains(p.page_type);
            } else {
                checkPageStrategy = p.checkPageStrategy(aVar.b);
            }
        } else {
            checkPageStrategy = p.checkPageStrategy(aVar.b, aVar.d, com.xunmeng.pinduoduo.router.a.b.a().d(aVar.b));
        }
        if (checkPageStrategy) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Hb", "0");
            i(p);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00b7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean g(com.xunmeng.pinduoduo.router.a.a r14, android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.router.intercept.impl.g.g(com.xunmeng.pinduoduo.router.a.a, android.os.Bundle):boolean");
    }

    private void i(PageStack pageStack) {
        if (pageStack == null) {
            return;
        }
        Logger.logI("Router.PageStrategyInterceptor", "finishPage " + pageStack.page_type + " " + pageStack.page_url + " " + pageStack.page_hash, "0");
        Message0 message0 = new Message0(BotMessageConstants.PAGE_REMOVE_MESSAGE);
        message0.put("page_hash", Integer.valueOf(pageStack.page_hash));
        message0.put("page_remove_direct", true);
        MessageCenter.getInstance().send(message0);
    }

    private boolean d(String str, Bundle bundle) {
        int b = com.xunmeng.pinduoduo.router.a.b.a().b(str);
        if (b < 0) {
            return false;
        }
        com.xunmeng.pinduoduo.router.a.a aVar = new com.xunmeng.pinduoduo.router.a.a();
        aVar.l(str);
        if (b != 2) {
            if (b != 3) {
                return false;
            }
            return g(aVar, bundle);
        }
        return f(aVar);
    }

    private boolean h(com.xunmeng.pinduoduo.router.a.a aVar, Bundle bundle) {
        int i;
        if (com.xunmeng.pinduoduo.router.a.b.a().e(aVar.b) && !com.xunmeng.pinduoduo.router.a.b.a().d(aVar.b)) {
            i = com.xunmeng.pinduoduo.router.a.b.a().f(aVar.b);
            aVar.k(true);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Hs\u0005\u0007%s\u0005\u0007%s", "0", aVar.b, Integer.valueOf(i));
        } else if (com.xunmeng.pinduoduo.router.a.b.a().g(aVar.d)) {
            i = com.xunmeng.pinduoduo.router.a.b.a().h(aVar.d);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074HE\u0005\u0007%s\u0005\u0007%s", "0", aVar.d, Integer.valueOf(i));
        } else {
            i = -1;
        }
        if (i == 2) {
            return f(aVar);
        }
        if (i != 3) {
            return false;
        }
        return g(aVar, bundle);
    }

    public ForwardProps a(RouteRequest routeRequest) {
        return com.xunmeng.pinduoduo.router.intercept.b.a(this, routeRequest);
    }

    @Override // com.xunmeng.pinduoduo.router.intercept.a
    public boolean intercept(Context context, RouteRequest routeRequest) {
        String uri = routeRequest.getUri().toString();
        ForwardProps a2 = a(routeRequest);
        Bundle extras = routeRequest.getExtras();
        this.b = new WeakReference<>(context);
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R("NewPageActivity", uri)) {
            return d(uri, extras);
        }
        if (a2 != null) {
            return e(c(a2), extras);
        }
        ITracker.error().e(30509).b(true).d(52800).f("forwardProps null").l();
        return false;
    }
}
