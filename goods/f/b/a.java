package com.xunmeng.pinduoduo.goods.f.b;

import android.content.Context;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.xunmeng.core.log.Logger;
import java.lang.reflect.Field;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static Field e;
    private static Field f;

    public static View c(com.xunmeng.pinduoduo.goods.f.b bVar, LayoutInflater layoutInflater, ViewGroup viewGroup, String str, int i) {
        if (bVar == null) {
            Logger.logI("GoodsDetail.CreateViewHelper", "Fail to get preload result, manager=null, resName=" + str, "0");
            return layoutInflater.inflate(i, viewGroup, false);
        }
        com.xunmeng.pinduoduo.goods.f.a.b k = com.xunmeng.pinduoduo.goods.f.b.k(str);
        if (k == null) {
            Logger.logI("GoodsDetail.CreateViewHelper", "Fail to get preload result, creator=null, resName=" + str, "0");
            return layoutInflater.inflate(i, viewGroup, false);
        }
        return bVar.j(k, layoutInflater, viewGroup);
    }

    public static void d(View view, Context context) throws NoSuchFieldException, IllegalAccessException {
        LayoutInflater layoutInflater;
        if (view == null) {
            return;
        }
        g().set(view, context);
        if (view instanceof ViewStub) {
            if (Build.VERSION.SDK_INT >= 16 && (layoutInflater = ((ViewStub) view).getLayoutInflater()) != null) {
                h().set(layoutInflater, context);
            }
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                d(viewGroup.getChildAt(i), context);
            }
        }
    }

    private static Field g() throws NoSuchFieldException {
        if (e == null) {
            Field declaredField = View.class.getDeclaredField("mContext");
            e = declaredField;
            declaredField.setAccessible(true);
        }
        return e;
    }

    private static Field h() throws NoSuchFieldException {
        if (f == null) {
            Field declaredField = LayoutInflater.class.getDeclaredField("mContext");
            f = declaredField;
            declaredField.setAccessible(true);
        }
        return f;
    }

    public static View a(LayoutInflater layoutInflater, ViewGroup viewGroup, String str, b bVar) {
        com.xunmeng.pinduoduo.goods.f.b d = com.xunmeng.pinduoduo.goods.f.a.d(layoutInflater.getContext());
        if (d == null) {
            Logger.logI("GoodsDetail.CreateViewHelper", "Fail to get preload result, manager=null, resName=" + str, "0");
            return bVar.a();
        }
        com.xunmeng.pinduoduo.goods.f.a.b k = com.xunmeng.pinduoduo.goods.f.b.k(str);
        if (k == null) {
            Logger.logI("GoodsDetail.CreateViewHelper", "Fail to get preload result, creator=null, resName=" + str, "0");
            return bVar.a();
        }
        return d.j(k, layoutInflater, viewGroup);
    }

    public static View b(LayoutInflater layoutInflater, ViewGroup viewGroup, String str, int i) {
        return c(com.xunmeng.pinduoduo.goods.f.a.d(layoutInflater.getContext()), layoutInflater, viewGroup, str, i);
    }
}
