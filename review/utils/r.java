package com.xunmeng.pinduoduo.review.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.support.v7.widget.StaggeredGridLayoutManager;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r {
    public static Activity c(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void d(Context context, Bitmap bitmap, String str) {
        if (bitmap != null) {
            ByteBuffer allocate = ByteBuffer.allocate(bitmap.getByteCount());
            bitmap.copyPixelsToBuffer(allocate);
            com.xunmeng.pinduoduo.image_search.api.a.c.b(context, allocate, com.xunmeng.pinduoduo.image_search.api.a.c.a().setImageDimension(bitmap.getWidth(), bitmap.getHeight()).setSearchMet("comment_pic").setGoodsId(str).setSource("10179"));
        }
    }

    public static Object e(PDDFragment pDDFragment) {
        if (pDDFragment != null) {
            return pDDFragment.requestTag();
        }
        return null;
    }

    public static <T> void f(List<T> list, int i, T t) {
        if (list == null) {
            return;
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        if (i < 0) {
            i = 0;
        } else if (i > u) {
            i = u;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.C(list, i, t);
    }

    public static int a(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        int spanCount = staggeredGridLayoutManager.getSpanCount();
        int[] iArr = new int[spanCount];
        staggeredGridLayoutManager.v(iArr);
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0);
        for (int i = 0; i < spanCount; i++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i);
            if (b2 > b) {
                b = b2;
            }
        }
        return b;
    }

    public static int b(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        int spanCount = staggeredGridLayoutManager.getSpanCount();
        int[] iArr = new int[spanCount];
        staggeredGridLayoutManager.t(iArr);
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0);
        for (int i = 0; i < spanCount; i++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i);
            if (b2 < b) {
                b = b2;
            }
        }
        return b;
    }
}
