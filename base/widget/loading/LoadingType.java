package com.xunmeng.pinduoduo.base.widget.loading;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public enum LoadingType {
    TRANSPARENT("transparent", b.class),
    BLACK("black", a.class),
    MESSAGE_OVERLAP("message_overlap", e.class),
    MESSAGE("message", d.class),
    MULTILINE_MESSAGE("multiline_message", f.class),
    MEDIA("media", c.class);
    
    public final Class<? extends g> clazz;
    public final String name;

    LoadingType(String str, Class cls) {
        this.name = str;
        this.clazz = cls;
    }

    public static LoadingType fromName(String str) {
        LoadingType[] values;
        for (LoadingType loadingType : values()) {
            if (l.R(loadingType.name, str)) {
                return loadingType;
            }
        }
        return TRANSPARENT;
    }
}
