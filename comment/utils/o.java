package com.xunmeng.pinduoduo.comment.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.util.ab;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o {
    public static void a(Context context, int i, int i2, ImageView imageView) {
        Drawable drawable = ContextCompat.getDrawable(context, i);
        if (drawable == null) {
            imageView.setImageResource(i);
            return;
        }
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            Drawable mutate = constantState.newDrawable().mutate();
            mutate.setAlpha(i2);
            imageView.setImageDrawable(ab.f(drawable, mutate));
        }
    }
}
