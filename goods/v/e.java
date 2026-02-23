package com.xunmeng.pinduoduo.goods.v;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends LinkMovementMethod {
    private static e b;

    public static MovementMethod a() {
        if (b == null) {
            b = new e();
        }
        return b;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 0 || action == 3) {
            int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
            int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
            int scrollX = x + textView.getScrollX();
            int scrollY = y + textView.getScrollY();
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
            b[] bVarArr = (b[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, b.class);
            if (bVarArr.length != 0 && action == 1) {
                bVarArr[0].onClick(textView);
            }
            if (action != 0) {
                if (action == 1 || action == 3) {
                    for (b bVar : (b[]) spannable.getSpans(0, spannable.length(), b.class)) {
                        bVar.a(false);
                        textView.invalidate();
                    }
                }
            } else if (((b[]) spannable.getSpans(0, spannable.length(), b.class)).length != 0) {
                for (b bVar2 : (b[]) spannable.getSpans(0, spannable.length(), b.class)) {
                    bVar2.a(true);
                    textView.invalidate();
                }
            }
        }
        return super.onTouchEvent(textView, spannable, motionEvent);
    }
}
