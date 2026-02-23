package com.xunmeng.pinduoduo.titan_annotations;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public enum TitanPushProcess {
    MAIN("MAIN");
    
    private final String name;

    TitanPushProcess(String str) {
        this.name = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return getName();
    }

    public String getName() {
        return this.name;
    }
}
