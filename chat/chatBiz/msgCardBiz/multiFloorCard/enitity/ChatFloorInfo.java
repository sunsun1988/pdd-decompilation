package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.enitity;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ChatFloorInfo {
    private static final Map<String, Class<? extends BaseFloor>> elementModelMap = new HashMap<String, Class<? extends BaseFloor>>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.multiFloorCard.enitity.ChatFloorInfo.1
        {
            put("divider", BaseFloor.class);
            put("space", SpaceFloor.class);
        }
    };
    private JsonObject element;
    private String template;

    public BaseFloor getElementModel() {
        Class cls = (Class) l.h(elementModelMap, getTemplate());
        if (cls == null) {
            return null;
        }
        return (BaseFloor) f.d(getElement(), cls);
    }

    public ChatFloorInfo(String str, JsonObject jsonObject) {
        this.element = jsonObject;
        this.template = str;
    }

    public void setElement(JsonObject jsonObject) {
        this.element = jsonObject;
    }

    public JsonObject getElement() {
        return this.element;
    }

    public String getTemplate() {
        return this.template;
    }
}
