package com.xunmeng.pinduoduo.app_dynamic_view.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static boolean a(DynamicTemplateEntity dynamicTemplateEntity) {
        if (dynamicTemplateEntity != null) {
            return l.R("v3", dynamicTemplateEntity.getTemplateLegoVersion());
        }
        return false;
    }

    public static boolean b(DynamicTemplateEntity dynamicTemplateEntity) {
        if (dynamicTemplateEntity != null) {
            return l.R("v8", dynamicTemplateEntity.getTemplateLegoVersion());
        }
        return false;
    }
}
