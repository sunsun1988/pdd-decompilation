package com.xunmeng.pinduoduo.goods.j;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.LegoSection;
import com.xunmeng.pinduoduo.goods.helper.f;
import com.xunmeng.pinduoduo.goods.util.j;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.service.ILegoViewService;
import com.xunmeng.pinduoduo.lego.service.m;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15992a;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        void onLegoBindFail(String str);

        void onLegoBindSuccess(m mVar, GoodsDynamicSection goodsDynamicSection, LegoSection legoSection);

        void onLegoRenderWithDataEnd(GoodsDynamicSection goodsDynamicSection);
    }

    public static m b(Context context, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, str}, null, f15992a, true, 7748);
        if (c.f1422a) {
            return (m) c.b;
        }
        if (!x.a(context)) {
            return null;
        }
        return e().ofBusiness(context, ILegoModuleService.Biz.GOODS, str);
    }

    public static boolean c(m mVar, String str, String str2, String str3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{mVar, str, str2, str3}, null, f15992a, true, 7752);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!j.cA()) {
            return false;
        }
        n nVar = new n();
        nVar.i(false);
        nVar.g(str3);
        try {
            mVar.setConfig(nVar);
            mVar.j(str);
            return true;
        } catch (Exception e) {
            Logger.logE("GoodsLegoHelper", "[lego render error]" + e, "0");
            f.d(str2, "GoodsLegoHelper");
            return false;
        }
    }

    public static void d(m mVar, GoodsDynamicSection goodsDynamicSection, LegoSection legoSection, a aVar, String str) {
        if (com.android.efix.d.c(new Object[]{mVar, goodsDynamicSection, legoSection, aVar, str}, null, f15992a, true, 7755).f1422a) {
            return;
        }
        if (mVar != null && legoSection != null && !TextUtils.isEmpty(legoSection.getTemplate())) {
            long currentTimeMillis = System.currentTimeMillis();
            String template = legoSection.getTemplate();
            JsonObject data = legoSection.getData();
            Logger.logD("GoodsLegoHelper", "[lego template]:" + template, "0");
            Logger.logD("GoodsLegoHelper", "[lego data]:" + data, "0");
            try {
                if (j.cA()) {
                    c(mVar, template, legoSection.getTemplateId(), str);
                } else {
                    mVar.i(template, str);
                }
                aVar.onLegoBindSuccess(mVar, goodsDynamicSection, legoSection);
                mVar.l(data);
                aVar.onLegoRenderWithDataEnd(goodsDynamicSection);
            } catch (Exception e) {
                Logger.logE("GoodsLegoHelper", "[lego render error]" + e, "0");
                aVar.onLegoBindFail(String.valueOf(e));
                f.d(legoSection.getTemplateId(), "GoodsLegoHelper");
                f(legoSection);
            }
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            com.xunmeng.pinduoduo.goods.m.a.b.b(str, currentTimeMillis2, legoSection.getSectionId());
            Logger.logD("GoodsLegoHelper", "[lego renderTime]:" + currentTimeMillis2, "0");
            return;
        }
        aVar.onLegoBindFail("Illegal input.");
        f(legoSection);
    }

    private static ILegoViewService e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f15992a, true, 7746);
        if (c.f1422a) {
            return (ILegoViewService) c.b;
        }
        return (ILegoViewService) Router.build("ILegoViewService").getModuleService(ILegoViewService.class);
    }

    private static void f(LegoSection legoSection) {
        if (!com.android.efix.d.c(new Object[]{legoSection}, null, f15992a, true, 7759).f1422a && legoSection != null) {
            Logger.logE("GoodsLegoHelper", "[lego error]" + legoSection.toString(), "0");
            com.xunmeng.pinduoduo.goods.m.a.c.a(50700, "error_render_lego", legoSection.toString());
        }
    }
}
