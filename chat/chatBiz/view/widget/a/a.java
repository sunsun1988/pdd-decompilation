package com.xunmeng.pinduoduo.chat.chatBiz.view.widget.a;

import android.text.Layout;
import android.text.Spannable;
import android.view.MotionEvent;
import android.widget.TextView;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.af;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends af {
    private static a b;

    public static a a() {
        if (b == null) {
            b = new a();
        }
        return b;
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.widget.af, android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 0 || action == 3) {
            int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
            int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
            int scrollX = x + textView.getScrollX();
            int scrollY = y + textView.getScrollY();
            Layout layout = textView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
            if (action != 0) {
                if (action == 1 || action == 3) {
                    for (b bVar : (b[]) spannable.getSpans(0, spannable.length(), b.class)) {
                        bVar.b(false);
                        textView.invalidate();
                    }
                }
            } else {
                b[] bVarArr = (b[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, b.class);
                if (bVarArr.length != 0) {
                    bVarArr[0].b(true);
                    textView.invalidate();
                }
            }
        }
        return super.onTouchEvent(textView, spannable, motionEvent);
    }
}
