package com.xunmeng.pinduoduo.search.fragment;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchConstants {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface FilterFlag {
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface LoadingSpinShowState {
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface MessageContract {
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface SearchType {
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface SearchTypeInt {
    }

    public static int a(String str) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("mall", str)) {
            return 2;
        }
        return 0;
    }

    public static boolean b(String str) {
        return com.xunmeng.pinduoduo.aop_defensor.l.R("mall", str);
    }

    public static int c(String str) {
        if (TextUtils.isEmpty(str) || !com.xunmeng.pinduoduo.aop_defensor.l.R("mall", str)) {
            return 0;
        }
        return 2;
    }
}
