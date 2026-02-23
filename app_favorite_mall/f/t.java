package com.xunmeng.pinduoduo.app_favorite_mall.f;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.PaintDrawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.widget.RecPinHeadView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class t {
    public static void a(TextView[] textViewArr, List<FavoriteMallInfo.g> list) {
        PaintDrawable paintDrawable;
        if (list != null && !list.isEmpty()) {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            for (int i = 0; i < textViewArr.length; i++) {
                TextView textView = textViewArr[i];
                if (i < u && com.xunmeng.pinduoduo.aop_defensor.l.y(list, i) != null) {
                    FavoriteMallInfo.g gVar = (FavoriteMallInfo.g) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                    textView.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, gVar.c());
                    textView.setTextColor(com.xunmeng.pinduoduo.util.r.b(gVar.b(), -2085340));
                    Drawable background = textView.getBackground();
                    if (background instanceof PaintDrawable) {
                        paintDrawable = (PaintDrawable) background;
                    } else {
                        paintDrawable = new PaintDrawable();
                    }
                    paintDrawable.setCornerRadius(r.b);
                    paintDrawable.getPaint().setColor(com.xunmeng.pinduoduo.util.r.b(gVar.a(), -1));
                    android.support.v4.view.u.U(textView, paintDrawable);
                } else {
                    textView.setVisibility(8);
                }
            }
            return;
        }
        for (TextView textView2 : textViewArr) {
            textView2.setVisibility(8);
        }
    }

    public static void b(RecPinHeadView[] recPinHeadViewArr, List<String> list) {
        if (list != null && !list.isEmpty()) {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            for (int i = 0; i < recPinHeadViewArr.length; i++) {
                RecPinHeadView recPinHeadView = recPinHeadViewArr[i];
                if (i < u && com.xunmeng.pinduoduo.aop_defensor.l.y(list, i) != null) {
                    recPinHeadView.setVisibility(0);
                    recPinHeadView.c((String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i));
                } else {
                    recPinHeadView.setVisibility(8);
                }
            }
            return;
        }
        for (RecPinHeadView recPinHeadView2 : recPinHeadViewArr) {
            recPinHeadView2.setVisibility(8);
        }
    }

    public static void c(final TextView textView, final View view) {
        textView.post(new Runnable(textView, view) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.f.u

            /* renamed from: a  reason: collision with root package name */
            private final TextView f7413a;
            private final View b;

            @Override // java.lang.Runnable
            public void run() {
                t.d(this.f7413a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7413a = textView;
                this.b = view;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(TextView textView, View view) {
        TextPaint paint = textView.getPaint();
        if (paint != null && Math.abs(paint.getFontMetrics().ascent - paint.getFontMetrics().top) == 0.0f && (view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.topMargin = ScreenUtil.dip2px(2.0f);
            view.setLayoutParams(marginLayoutParams);
        }
    }
}
