package com.xunmeng.pinduoduo.social.common.s;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.rich.span.q;
import com.xunmeng.pinduoduo.rich.span.r;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends LinkMovementMethod {

    /* renamed from: a  reason: collision with root package name */
    private r f22096a;
    private q b;

    private r c(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        r rVar;
        q qVar = this.b;
        int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
        int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
        int scrollX = x + textView.getScrollX() + ScreenUtil.dip2px(15.0f);
        Layout layout = textView.getLayout();
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y + textView.getScrollY()), scrollX);
        r[] rVarArr = (r[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, r.class);
        if (rVarArr.length > 0) {
            rVar = rVarArr[0];
        } else {
            rVar = null;
        }
        q[] qVarArr = (q[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, q.class);
        if (qVarArr.length > 0) {
            this.b = qVarArr[0];
        } else {
            this.b = null;
        }
        if (qVar != this.b && qVar != null) {
            qVar.e(false);
        }
        return rVar;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            r c = c(textView, spannable, motionEvent);
            this.f22096a = c;
            if (c != null) {
                c.e(true);
                q qVar = this.b;
                if (qVar != null) {
                    qVar.e(true);
                }
                Selection.setSelection(spannable, spannable.getSpanStart(this.f22096a), spannable.getSpanEnd(this.f22096a));
            }
        } else if (motionEvent.getAction() == 2) {
            r c2 = c(textView, spannable, motionEvent);
            r rVar = this.f22096a;
            if (rVar != null && c2 != rVar) {
                rVar.e(false);
                this.f22096a = null;
                Selection.removeSelection(spannable);
            }
        } else {
            r rVar2 = this.f22096a;
            if (rVar2 != null) {
                rVar2.e(false);
                q qVar2 = this.b;
                if (qVar2 != null) {
                    qVar2.e(false);
                }
                super.onTouchEvent(textView, spannable, motionEvent);
            }
            this.f22096a = null;
            this.b = null;
            Selection.removeSelection(spannable);
        }
        return true;
    }
}
