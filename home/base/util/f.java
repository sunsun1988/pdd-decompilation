package com.xunmeng.pinduoduo.home.base.util;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.pinduoduo.entity.Goods;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static int f16369a;
    private static Paint e;

    public static String[] c(Goods goods) {
        String str;
        if (TextUtils.isEmpty(goods.hd_url)) {
            str = goods.hd_thumb_url;
        } else {
            str = goods.hd_url;
        }
        String str2 = goods.hd_thumb_wm;
        if (TextUtils.isEmpty(str)) {
            str = goods.thumb_url;
            str2 = goods.thumb_wm;
        }
        return new String[]{str, str2};
    }

    public static void d(View view, boolean z) {
        if (view == null) {
            return;
        }
        if (z && e == null) {
            f();
        }
        if (z) {
            view.setLayerType(2, e);
        } else {
            view.setLayerType(2, null);
        }
    }

    private static void f() {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        Paint paint = new Paint();
        e = paint;
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public static void b(int i) {
        f16369a = i;
    }
}
