package com.xunmeng.pinduoduo.timeline.entity;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TypeModule<T> {
    private T data;
    private int type;

    public String toString() {
        return "TypeModule{data=" + this.data + ", type=" + this.type + '}';
    }

    public TypeModule(T t, int i) {
        this.data = t;
        this.type = i;
    }

    public void setData(T t) {
        this.data = t;
    }

    public void setType(int i) {
        this.type = i;
    }

    public T getData() {
        return this.data;
    }

    public int getType() {
        return this.type;
    }
}
