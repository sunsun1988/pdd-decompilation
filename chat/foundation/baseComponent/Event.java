package com.xunmeng.pinduoduo.chat.foundation.baseComponent;

import java.io.Serializable;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Event<T> implements Serializable {
    public Map<String, Object> extInfo;
    public String name;
    public T object;

    public static <T> Event<T> obtain(String str, T t) {
        return new Event<>(str, t, null);
    }

    public static <T> Event<T> obtain(String str, T t, Map<String, Object> map) {
        return new Event<>(str, t, map);
    }

    private Event(String str, T t, Map<String, Object> map) {
        this.name = str;
        this.object = t;
        this.extInfo = map;
    }
}
