package com.xunmeng.pinduoduo.home.base.util;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i {
    private static Boolean c;

    public static boolean a() {
        if (c == null) {
            c = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_ignore_cache_m1_6920", true));
        }
        return p.g(c);
    }

    public static boolean b(DynamicViewEntity dynamicViewEntity) {
        DynamicTemplateEntity dynamicTemplateEntity;
        if (!a() || dynamicViewEntity == null || (dynamicTemplateEntity = dynamicViewEntity.getDynamicTemplateEntity()) == null || !((ILegoModuleService) Router.build("LegoSDKEngine").getModuleService(ILegoModuleService.class)).isM1Template(dynamicTemplateEntity.getTemplateContent())) {
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073GV\u0005\u0007%s", "0", dynamicTemplateEntity.getTemplateSn());
        g.d(6334, "disk cache has m1", j.a("template_sn", dynamicTemplateEntity.getTemplateSn()), null);
        return true;
    }
}
