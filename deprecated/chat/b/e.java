package com.xunmeng.pinduoduo.deprecated.chat.b;

import android.graphics.Rect;
import android.text.TextPaint;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    public static int a(TextView textView, String str) {
        TextPaint paint = textView.getPaint();
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, l.m(str), rect);
        return rect.width() + ScreenUtil.dip2px(4.0f);
    }
}
