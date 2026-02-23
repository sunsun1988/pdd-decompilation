package com.xunmeng.pinduoduo.personal_center.util;

import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    public static com.xunmeng.pinduoduo.app_dynamic_view.e.a a(DynamicViewEntity dynamicViewEntity, com.xunmeng.pinduoduo.app_dynamic_view.e.a aVar) {
        if (dynamicViewEntity != null) {
            return com.xunmeng.pinduoduo.app_dynamic_view.e.d.g(dynamicViewEntity, aVar, ILegoModuleService.Biz.PERSONAL, dynamicViewEntity.getTemplateSn());
        }
        return aVar;
    }
}
