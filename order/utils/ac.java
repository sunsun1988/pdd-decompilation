package com.xunmeng.pinduoduo.order.utils;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.service.ILegoViewService;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import com.xunmeng.router.Router;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ac {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18827a;

    public static void b(Context context, String str, String str2, String str3, final String str4) {
        if (com.android.efix.d.c(new Object[]{context, str, str2, str3, str4}, null, f18827a, true, 10346).f1422a) {
            return;
        }
        Logger.logI("OrderHighLayerUtils", "url: " + str, "0");
        Activity a2 = x.a(context);
        if (a2 != null) {
            com.xunmeng.pinduoduo.popup.j.w().b(str).c(str3).d(str2).s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.order.utils.ac.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f18828a;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar, int i, String str5) {
                    if (com.android.efix.d.c(new Object[]{aVar, new Integer(i), str5}, this, f18828a, false, 10345).f1422a) {
                        return;
                    }
                    super.b(aVar, i, str5);
                    Logger.logE("OrderHighLayerUtils", "errorMsg: " + str5, "0");
                    HashMap hashMap = new HashMap();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "errorCode", String.valueOf(i));
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "errorMsg", str5);
                    ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30024")).d(40001).f(str4).g(hashMap).l();
                }
            }).A(a2);
        }
    }

    public static LegoView c(Context context, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, str}, null, f18827a, true, 10348);
        if (c.f1422a) {
            return (LegoView) c.b;
        }
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = new com.xunmeng.pinduoduo.lego.v8.core.c(context);
        cVar.cd();
        com.xunmeng.pinduoduo.lego.service.n nVar = new com.xunmeng.pinduoduo.lego.service.n();
        nVar.i(false);
        cVar.bt(nVar);
        LegoView legoView = new LegoView(context, ILegoModuleService.Biz.ORDER, str);
        legoView.setLegoContext(cVar);
        return legoView;
    }

    public static LegoView d(Context context, String str) {
        LegoView legoView;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, str}, null, f18827a, true, 10350);
        if (c.f1422a) {
            return (LegoView) c.b;
        }
        com.xunmeng.pinduoduo.lego.service.m ofBusiness = ((ILegoViewService) Router.build("ILegoViewService").getModuleService(ILegoViewService.class)).ofBusiness(context, ILegoModuleService.Biz.ORDER, str);
        if (ofBusiness instanceof LegoView) {
            legoView = (LegoView) ofBusiness;
        } else {
            legoView = new LegoView(context, ILegoModuleService.Biz.ORDER, str);
        }
        com.xunmeng.pinduoduo.lego.service.n nVar = new com.xunmeng.pinduoduo.lego.service.n();
        nVar.i(false);
        legoView.setConfig(nVar);
        return legoView;
    }

    public static boolean e(String str, com.xunmeng.pinduoduo.order.entity.g gVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, gVar}, null, f18827a, true, 10351);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!c.J()) {
            return true;
        }
        Logger.logI("OrderHighLayerUtils", "oldHash:" + gVar.b + " ,newHash: " + str, "0");
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(gVar.b, str)) {
            gVar.b = str;
            return true;
        }
        return !gVar.f18758a;
    }

    public static String f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18827a, true, 10352);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "order_list_price_suffix.html?lego_minversion=5.75.0&lego_ssr_api=" + Uri.encode("/api/pdd_order_v2/get_config/order_list_price_suffix") + "&lego_type=v8&rp=0";
    }

    public static void g(View view) {
        if (com.android.efix.d.c(new Object[]{view}, null, f18827a, true, 10354).f1422a) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = 0;
        layoutParams.width = 0;
        view.setLayoutParams(layoutParams);
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
    }
}
