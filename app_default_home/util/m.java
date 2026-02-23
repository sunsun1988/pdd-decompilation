package com.xunmeng.pinduoduo.app_default_home.util;

import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class m {
    public static void a(DynamicViewEntity dynamicViewEntity) {
        if (dynamicViewEntity != null) {
            com.xunmeng.pinduoduo.app_dynamic_view.e.d.j(dynamicViewEntity, ILegoModuleService.Biz.HOME, dynamicViewEntity.getTemplateSn());
        }
    }

    public static com.xunmeng.pinduoduo.app_dynamic_view.e.a b(DynamicViewEntity dynamicViewEntity, com.xunmeng.pinduoduo.app_dynamic_view.e.a aVar) {
        if (dynamicViewEntity != null) {
            return com.xunmeng.pinduoduo.app_dynamic_view.e.d.g(dynamicViewEntity, aVar, ILegoModuleService.Biz.HOME, dynamicViewEntity.getTemplateSn());
        }
        return aVar;
    }

    public static com.xunmeng.pinduoduo.app_dynamic_view.e.a c(DynamicViewEntity dynamicViewEntity, com.xunmeng.pinduoduo.app_dynamic_view.e.a aVar) {
        if (dynamicViewEntity != null) {
            return com.xunmeng.pinduoduo.app_dynamic_view.e.d.h(dynamicViewEntity, aVar, ILegoModuleService.Biz.HOME, dynamicViewEntity.getTemplateSn());
        }
        return aVar;
    }
}
