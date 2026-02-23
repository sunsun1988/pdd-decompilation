package com.xunmeng.pinduoduo.mall.c;

import android.support.v4.app.Fragment;
import android.widget.FrameLayout;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q {
    public static com.xunmeng.pinduoduo.app_dynamic_view.f.b a(FrameLayout frameLayout, Fragment fragment, JsonElement jsonElement, DynamicTemplateEntity dynamicTemplateEntity, com.xunmeng.pinduoduo.app_dynamic_view.b.d dVar) {
        if (frameLayout == null || fragment == null) {
            return null;
        }
        com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar = new com.xunmeng.pinduoduo.app_dynamic_view.f.b(frameLayout);
        if (fragment.getContext() == null) {
            return null;
        }
        DynamicViewEntity dynamicViewEntity = new DynamicViewEntity();
        dynamicViewEntity.setData(jsonElement);
        dynamicViewEntity.setDynamicTemplateEntity(dynamicTemplateEntity);
        bVar.bindData(dynamicViewEntity);
        bVar.al(dVar);
        return bVar;
    }
}
