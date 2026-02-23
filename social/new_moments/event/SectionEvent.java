package com.xunmeng.pinduoduo.social.new_moments.event;

import java.io.Serializable;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SectionEvent<T> implements Serializable {
    public Map<String, Object> extInfo;
    public int itemPos;
    public String name;
    public T object;

    public static <T> SectionEvent<T> obtain(String str, int i, T t) {
        return new SectionEvent<>(str, i, t, null);
    }

    public static <T> SectionEvent<T> obtain(String str, int i, T t, Map<String, Object> map) {
        return new SectionEvent<>(str, i, t, map);
    }

    public static <T> SectionEvent<T> obtain(String str, T t) {
        return new SectionEvent<>(str, t, null);
    }

    public static <T> SectionEvent<T> obtain(String str, T t, Map<String, Object> map) {
        return new SectionEvent<>(str, t, map);
    }

    public String toString() {
        return "SectionEvent{name='" + this.name + "', itemPos=" + this.itemPos + ", object=" + this.object + ", extInfo=" + this.extInfo + '}';
    }

    private SectionEvent(String str, int i, T t, Map<String, Object> map) {
        this.name = str;
        this.itemPos = i;
        this.object = t;
        this.extInfo = map;
    }

    private SectionEvent(String str, T t, Map<String, Object> map) {
        this.name = str;
        this.object = t;
        this.extInfo = map;
    }
}
