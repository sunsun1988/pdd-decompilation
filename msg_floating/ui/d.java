package com.xunmeng.pinduoduo.msg_floating.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.service.l;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.lego.service.o;
import com.xunmeng.pinduoduo.msg_floating.ui.CoreViewContext;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.router.Router;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements c {
    public CoreViewContext c;
    private Context i;
    private String j;
    private l k;

    @Override // com.xunmeng.pinduoduo.msg_floating.ui.c
    public void b() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745G", "0", this.k);
        l lVar = this.k;
        if (lVar != null) {
            lVar.l();
        }
    }

    @Override // com.xunmeng.pinduoduo.msg_floating.ui.c
    public void a() {
        CoreViewContext coreViewContext = this.c;
        if (coreViewContext == null) {
            return;
        }
        final CoreViewContext.StartParam a2 = coreViewContext.a();
        if (a2 != null && (!TextUtils.isEmpty(a2.templateUrl) || !TextUtils.isEmpty(a2.templateContent))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007443\u0005\u0007%s", "0", a2);
            ILegoModuleService iLegoModuleService = (ILegoModuleService) Router.build("LegoSDKEngine").getModuleService(ILegoModuleService.class);
            if (iLegoModuleService == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000744B", "0");
                this.c.n();
                return;
            }
            Context context = NewBaseApplication.getContext();
            if (this.c.g() != null) {
                context = this.c.g();
                Logger.logI("LFS.LegoCoreView", "use custom create lego context: " + context, "0");
            }
            if (context == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000744N", "0");
                return;
            }
            l ofBusiness = iLegoModuleService.ofBusiness(context, ILegoModuleService.Biz.PUSH, "push_a");
            this.k = ofBusiness;
            if (ofBusiness == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000744O", "0");
                this.c.n();
                return;
            }
            n nVar = new n();
            nVar.i(true);
            nVar.g(this.j);
            this.k.c(nVar);
            if (com.xunmeng.pinduoduo.msg_floating.biz.c.m() || this.c.f()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000744P", "0");
                this.k.d(new j(this.c.h()));
            }
            this.k.k(new o() { // from class: com.xunmeng.pinduoduo.msg_floating.ui.d.1
                @Override // com.xunmeng.pinduoduo.lego.service.o
                public void c(int i, String str, Exception exc) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000744u\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str, exc);
                    if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.msg_floating.data.a.j(a2.templateUrl))) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000744v", "0");
                        com.xunmeng.pinduoduo.msg_floating.data.a.l();
                    }
                    d.this.c.p(i, str, exc);
                }

                @Override // com.xunmeng.pinduoduo.lego.service.o
                public void b(View view) {
                    boolean z;
                    if (d.this.f() && d.this.c.c()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Logger.logI("LFS.LegoCoreView", "render success, useSoftLayer: " + z, "0");
                    if (z) {
                        view.setLayerType(1, null);
                    }
                    d.this.c.o(view);
                }
            });
            this.k.a(2050, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.msg_floating.ui.d.2
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u0007457", "0");
                    d.this.c.t(null);
                    return null;
                }
            });
            this.k.a(2051, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.msg_floating.ui.d.3
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    d.this.h(list, false);
                    return null;
                }
            });
            this.k.a(2060, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.msg_floating.ui.d.4
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    d.this.g(list, "close");
                    return null;
                }
            });
            this.k.a(2061, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.msg_floating.ui.d.5
                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List<Object> list, Context context2) throws Exception {
                    d.this.h(list, true);
                    return null;
                }
            });
            Logger.logI(com.pushsdk.a.d, "\u0005\u000744Q\u0005\u0007%s", "0", a2.templateUrl);
            if (!TextUtils.isEmpty(a2.templateContent)) {
                if (d(a2.templateContent)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000745l", "0");
                    e();
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000745m", "0");
                this.k.e(a2.templateContent);
                this.k.g(a2.templateJsonData);
                this.c.q(a2.templateContent, true);
                return;
            }
            String j = com.xunmeng.pinduoduo.msg_floating.data.a.j(a2.templateUrl);
            if (!TextUtils.isEmpty(j)) {
                if (d(a2.templateContent)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000745n", "0");
                    e();
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000745o\u0005\u0007%s", "0", j);
                this.k.e(j);
                this.k.g(a2.templateJsonData);
                this.c.q(j, true);
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000745p", "0");
            l(this.k, a2);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007442\u0005\u0007%s", "0", a2);
        this.c.n();
    }

    public boolean d(String str) {
        if (!AbTest.isTrue("ab_mrs_clear_lego_m1_cache_6950", true)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000745q", "0");
            return false;
        } else if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000745E", "0");
            return false;
        } else {
            return ((ILegoModuleService) Router.build("LegoSDKEngine").getModuleService(ILegoModuleService.class)).isM1Template(str);
        }
    }

    public void e() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745F", "0");
        this.c.r();
    }

    public void g(List<Object> list, String str) {
        JSONObject jSONObject = null;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000746o\u0005\u0007%s", "0", y);
            try {
                if (y instanceof JSONObject) {
                    jSONObject = (JSONObject) y;
                } else {
                    jSONObject = new JSONObject((String) y);
                }
            } catch (Exception unused) {
            }
            if (TextUtils.equals(str, "close")) {
                this.c.t(jSONObject);
                return;
            } else if (TextUtils.equals(str, "special_biz")) {
                this.c.m(jSONObject);
                return;
            } else {
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007467", "0");
        if (TextUtils.equals(str, "close")) {
            this.c.t(null);
        } else if (TextUtils.equals(str, "special_biz")) {
            this.c.m(null);
        }
    }

    public void h(List<Object> list, boolean z) {
        JSONObject jSONObject = null;
        r2 = null;
        String str = null;
        jSONObject = null;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000746o\u0005\u0007%s", "0", y);
            if (y instanceof String) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000746Z\u0005\u0007%s", "0", y);
                if (!z) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) >= 2 && (com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1) instanceof String)) {
                        str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1);
                    }
                    this.c.k((String) y, str);
                    return;
                }
                try {
                    if (list.size() >= 2) {
                        if (list.get(1) instanceof JSONObject) {
                            jSONObject = (JSONObject) list.get(1);
                        } else {
                            jSONObject = new JSONObject((String) list.get(1));
                        }
                    }
                } catch (Exception unused) {
                }
                this.c.l((String) y, jSONObject);
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000747w", "0");
            this.c.k(null, null);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007467", "0");
        this.c.k(null, null);
    }

    public d(Context context, CoreViewContext coreViewContext, String str) {
        this.c = coreViewContext;
        this.i = context;
        this.j = str;
    }

    private void l(final l lVar, final CoreViewContext.StartParam startParam) {
        HttpCall.get().method("GET").url(startParam.templateUrl).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.msg_floating.ui.d.6
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, String str) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000744Y\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str);
                if (!TextUtils.isEmpty(str)) {
                    if (d.this.d(str)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000744Z", "0");
                        d.this.e();
                        return;
                    }
                    lVar.e(str);
                    lVar.g(startParam.templateJsonData);
                    d.this.c.q(str, false);
                    return;
                }
                d.this.c.s();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000745f\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), httpError);
                d.this.c.s();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                Logger.i("LFS.LegoCoreView", "template request onFailure: ", exc);
                d.this.c.s();
            }
        }).build().execute();
    }

    public boolean f() {
        return com.xunmeng.pinduoduo.msg_floating.biz.c.s();
    }
}
