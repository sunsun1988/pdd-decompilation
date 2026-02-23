package com.xunmeng.pinduoduo.lego.v8.parser;

import android.widget.ImageView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    public static ImageView.ScaleType a(int i) {
        switch (i) {
            case 0:
                return ImageView.ScaleType.MATRIX;
            case 1:
                return ImageView.ScaleType.FIT_XY;
            case 2:
                return ImageView.ScaleType.FIT_START;
            case 3:
                return ImageView.ScaleType.FIT_CENTER;
            case 4:
                return ImageView.ScaleType.FIT_END;
            case 5:
                return ImageView.ScaleType.CENTER;
            case 6:
                return ImageView.ScaleType.CENTER_CROP;
            case 7:
                return ImageView.ScaleType.CENTER_INSIDE;
            default:
                throw com.xunmeng.el.v8.function.d.c("ScaleTypeParser", "Unknown enum value: " + i);
        }
    }
}
