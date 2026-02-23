package com.xunmeng.pinduoduo.ui.span;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends LinkMovementMethod {
    private static b b;

    public static MovementMethod a() {
        if (b == null) {
            b = new b();
        }
        return b;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        a[] aVarArr;
        int action = motionEvent.getAction();
        if (action == 1 || action == 0 || action == 3) {
            int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
            int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
            int scrollX = x + textView.getScrollX();
            int scrollY = y + textView.getScrollY();
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
            a[] aVarArr2 = (a[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, a.class);
            if (aVarArr2.length != 0 && action == 1) {
                aVarArr2[0].onClick(textView);
            }
            if (action != 0) {
                if ((action == 1 || action == 3) && (aVarArr = (a[]) spannable.getSpans(0, spannable.length(), a.class)) != null && aVarArr.length != 0) {
                    for (a aVar : aVarArr) {
                        aVar.pressStateChange(false);
                        textView.invalidate();
                    }
                }
            } else {
                a[] aVarArr3 = (a[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, a.class);
                if (aVarArr3 != null && aVarArr3.length != 0) {
                    for (a aVar2 : aVarArr3) {
                        aVar2.pressStateChange(true);
                        textView.invalidate();
                    }
                }
            }
        }
        return super.onTouchEvent(textView, spannable, motionEvent);
    }
}
