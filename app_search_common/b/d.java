package com.xunmeng.pinduoduo.app_search_common.b;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class d {
    public static String a(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i != 8) {
                        if (i != 16) {
                            return null;
                        }
                        return "rec_sort";
                    }
                    return "HOT_SORT";
                }
                return "history_sort";
            }
            return "keyboard_sort";
        }
        return "btn_sort";
    }
}
