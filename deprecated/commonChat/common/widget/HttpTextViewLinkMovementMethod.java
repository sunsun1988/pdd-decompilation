package com.xunmeng.pinduoduo.deprecated.commonChat.common.widget;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.method.Touch;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class HttpTextViewLinkMovementMethod extends LinkMovementMethod {
    static HttpTextViewLinkMovementMethod sInstance;
    private long lastClickTime;

    public static HttpTextViewLinkMovementMethod getInstance() {
        if (sInstance == null) {
            sInstance = new HttpTextViewLinkMovementMethod();
        }
        return sInstance;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1 && action != 0) {
            return Touch.onTouchEvent(textView, spannable, motionEvent);
        }
        int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
        int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
        int scrollX = x + textView.getScrollX();
        int scrollY = y + textView.getScrollY();
        Layout layout = textView.getLayout();
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
        Object[] objArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
        if (objArr.length != 0) {
            if (action == 1) {
                if (System.currentTimeMillis() - this.lastClickTime < 500) {
                    objArr[0].onClick(textView);
                }
            } else if (action == 0) {
                Selection.setSelection(spannable, spannable.getSpanStart(objArr[0]), spannable.getSpanEnd(objArr[0]));
                this.lastClickTime = System.currentTimeMillis();
            }
            return true;
        }
        Selection.removeSelection(spannable);
        super.onTouchEvent(textView, spannable, motionEvent);
        return false;
    }
}
