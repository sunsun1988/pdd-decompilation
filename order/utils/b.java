package com.xunmeng.pinduoduo.order.utils;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends LinkMovementMethod {

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.pinduoduo.order.c.c f18829a;

    private com.xunmeng.pinduoduo.order.c.c b(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
        int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
        int scrollX = x + textView.getScrollX();
        int scrollY = y + textView.getScrollY();
        Layout layout = textView.getLayout();
        int lineForVertical = layout.getLineForVertical(scrollY);
        float f = scrollX;
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
        float lineRight = layout.getLineRight(lineForVertical);
        float lineLeft = layout.getLineLeft(lineForVertical);
        float lineTop = layout.getLineTop(lineForVertical);
        float lineBottom = layout.getLineBottom(lineForVertical);
        int dip2px = ScreenUtil.dip2px(4.0f);
        if (f > lineRight || f < lineLeft) {
            return null;
        }
        float f2 = scrollY;
        float f3 = dip2px;
        if (f2 < lineTop - f3 || f2 > lineBottom + f3) {
            return null;
        }
        com.xunmeng.pinduoduo.order.c.c[] cVarArr = (com.xunmeng.pinduoduo.order.c.c[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, com.xunmeng.pinduoduo.order.c.c.class);
        if (cVarArr.length <= 0) {
            return null;
        }
        return cVarArr[0];
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            com.xunmeng.pinduoduo.order.c.c b = b(textView, spannable, motionEvent);
            this.f18829a = b;
            if (b == null) {
                return false;
            }
            b.a(true);
            Selection.setSelection(spannable, spannable.getSpanStart(this.f18829a), spannable.getSpanEnd(this.f18829a));
        } else if (motionEvent.getAction() == 2) {
            com.xunmeng.pinduoduo.order.c.c b2 = b(textView, spannable, motionEvent);
            com.xunmeng.pinduoduo.order.c.c cVar = this.f18829a;
            if (cVar != null && b2 != cVar) {
                cVar.a(false);
                this.f18829a = null;
                Selection.removeSelection(spannable);
            }
        } else {
            com.xunmeng.pinduoduo.order.c.c cVar2 = this.f18829a;
            if (cVar2 != null) {
                cVar2.a(false);
                super.onTouchEvent(textView, spannable, motionEvent);
            }
            this.f18829a = null;
            Selection.removeSelection(spannable);
        }
        return true;
    }
}
