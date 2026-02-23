package com.xunmeng.pinduoduo.util;

import android.content.Context;
import android.content.res.ColorStateList;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ap {
    public static ColorStateList a(Context context, int i, int i2, int i3, int i4) {
        int color = context.getResources().getColor(i);
        int color2 = context.getResources().getColor(i2);
        int color3 = context.getResources().getColor(i3);
        int color4 = context.getResources().getColor(i4);
        return new ColorStateList(new int[][]{new int[]{16842919, 16842910}, new int[]{16842910, 16842908}, new int[]{16842910}, new int[]{16842908}, new int[]{16842909}, new int[0]}, new int[]{color2, color3, color, color3, color4, color4});
    }

    public static ColorStateList b(Context context, int i, int i2) {
        int color = context.getResources().getColor(i);
        return new ColorStateList(new int[][]{new int[]{16842919, 16842910}, new int[]{16842910, 16842908}, new int[]{16842910}, new int[]{16842908}, new int[]{16842909}, new int[0]}, new int[]{context.getResources().getColor(i2), -1, color, -1, -1, color});
    }
}
