package com.xunmeng.pinduoduo.ui.widget.gnl;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.support.v4.graphics.drawable.a;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ViewPressedStateTintUtil {
    public static Drawable getPressedStateTintDrawable(Context context, Drawable drawable, int i, int i2) {
        return getStateDrawable(drawable, new int[]{ContextCompat.getColor(context, i2), ContextCompat.getColor(context, i)}, new int[][]{new int[]{16842919}, new int[0]});
    }

    private static Drawable getStateDrawable(Drawable drawable, int[] iArr, int[][] iArr2) {
        ColorStateList colorStateList = new ColorStateList(iArr2, iArr);
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            drawable = constantState.newDrawable();
        }
        Drawable mutate = a.o(drawable).mutate();
        a.g(mutate, colorStateList);
        return mutate;
    }

    public static Drawable getPressedStateTintDrawable(Context context, int i, int i2, int i3) {
        return getStateDrawable(context.getResources().getDrawable(i), new int[]{ContextCompat.getColor(context, i3), ContextCompat.getColor(context, i2)}, new int[][]{new int[]{16842919}, new int[0]});
    }
}
