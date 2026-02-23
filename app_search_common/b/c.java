package com.xunmeng.pinduoduo.app_search_common.b;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class c {
    public static String a(int i) {
        if (i != 4) {
            if (i != 8) {
                if (i != 16) {
                    if (i != 32) {
                        return "manual";
                    }
                    return "copy_search";
                }
                return "suggestion";
            }
            return "hot";
        }
        return "history";
    }
}
