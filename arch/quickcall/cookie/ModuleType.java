package com.xunmeng.pinduoduo.arch.quickcall.cookie;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public enum ModuleType {
    PURE("PURE"),
    WEB("WEB");
    
    private String type;

    ModuleType(String str) {
        this.type = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.type;
    }
}
