package com.xunmeng.pinduoduo.aop_defensor;

import android.support.v7.widget.RecyclerView;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {
    public static String a(String str, int i) {
        if (str == null) {
            com.xunmeng.pinduoduo.aop_defensor.report.a.a(101, "String.substring(str,beginIndex) throw NullPointerException", new IllegalArgumentException("String.substring(\"" + str + "\"," + i + ") throw NullPointerException"));
            return com.pushsdk.a.d;
        }
        int f = f(str);
        if (i >= 0 && i <= f) {
            return str.substring(i);
        }
        com.xunmeng.pinduoduo.aop_defensor.report.a.a(102, "String.substring(str,beginIndex) throw IndexOutOfBoundsException", new IllegalArgumentException("String.substring(\"" + str + "\"," + i + ") throw IndexOutOfBoundsException"));
        return str;
    }

    public static String b(String str, int i, int i2) {
        if (str == null) {
            g(str, i, i2);
            return com.pushsdk.a.d;
        } else if (i < 0) {
            g(str, i, i2);
            return str;
        } else if (i2 > str.length()) {
            g(str, i, i2);
            return str;
        } else if (i2 - i < 0) {
            g(str, i, i2);
            return str;
        } else {
            return str.substring(i, i2);
        }
    }

    public static CharSequence c(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            h(charSequence, i, i2);
            return com.pushsdk.a.d;
        } else if (i < 0) {
            h(charSequence, i, i2);
            return charSequence;
        } else if (i2 > charSequence.length()) {
            h(charSequence, i, i2);
            return charSequence;
        } else if (i2 - i < 0) {
            h(charSequence, i, i2);
            return charSequence;
        } else {
            return charSequence.subSequence(i, i2);
        }
    }

    private static int f(String str) {
        if (str == null) {
            return 0;
        }
        return str.length();
    }

    private static void g(String str, int i, int i2) {
        com.xunmeng.pinduoduo.aop_defensor.report.a.a(102, "String.substring(str ,beginIndex,endIndex) throw IndexOutOfBoundsException", new IllegalArgumentException("String.substring(\"" + str + "\"," + i + "," + i2 + ") throw IndexOutOfBoundsException"));
    }

    private static void h(CharSequence charSequence, int i, int i2) {
        com.xunmeng.pinduoduo.aop_defensor.report.a.a(102, "CharSequence.subSequence() throw IndexOutOfBoundsException", new IllegalArgumentException("CharSequence.subSequence(\"" + ((Object) charSequence) + "\"," + i + "," + i2 + ") throw IndexOutOfBoundsException"));
    }

    public static View d(RecyclerView.k kVar, int i) {
        try {
            return kVar.m(i);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.aop_defensor.report.a.a(102, "RecyclerView$Recycler.getViewForPosition() throw IndexOutOfBoundsException", e);
            return null;
        }
    }

    public static int e(RecyclerView.k kVar, int i) {
        try {
            return kVar.l(i);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.aop_defensor.report.a.a(102, "RecyclerView$Recycler.convertPreLayoutPositionToPostLayout() throw IndexOutOfBoundsException", e);
            return 0;
        }
    }
}
