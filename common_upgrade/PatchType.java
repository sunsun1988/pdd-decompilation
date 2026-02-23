package com.xunmeng.pinduoduo.common_upgrade;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public enum PatchType {
    TINKER("tinker", 0),
    EFIX("efix", 3);
    
    public final int code;
    public final String name;

    PatchType(String str, int i) {
        this.name = str;
        this.code = i;
    }
}
