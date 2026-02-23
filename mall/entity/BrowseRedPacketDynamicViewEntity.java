package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class BrowseRedPacketDynamicViewEntity extends DynamicViewEntity {
    public BrowseRedPacketDynamicViewEntity(JsonElement jsonElement, DynamicTemplateEntity dynamicTemplateEntity) {
        if (jsonElement != null && dynamicTemplateEntity != null) {
            setData(jsonElement);
            setDynamicTemplateEntity(dynamicTemplateEntity);
        }
    }
}
