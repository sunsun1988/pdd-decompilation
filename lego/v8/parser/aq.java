package com.xunmeng.pinduoduo.lego.v8.parser;

import android.widget.ImageView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aq {
    public static ImageView.ScaleType a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    return ImageView.ScaleType.CENTER_CROP;
                }
                throw com.xunmeng.el.v8.function.d.c("ObjectFitParser", "Unknown objectFit value: " + i);
            }
            return ImageView.ScaleType.FIT_CENTER;
        }
        return ImageView.ScaleType.FIT_XY;
    }
}
