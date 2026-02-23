package com.xunmeng.pinduoduo.rich.span;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class p extends LinkMovementMethod {

    /* renamed from: a  reason: collision with root package name */
    private o f19973a;
    private r b;
    private q c;

    private r d(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        r rVar;
        q qVar = this.c;
        int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
        int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
        int scrollX = x + textView.getScrollX();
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
            this.c = qVarArr[0];
        } else {
            this.c = null;
        }
        if (qVar != this.c && qVar != null) {
            qVar.e(false);
        }
        return rVar;
    }

    public p(o oVar) {
        this.f19973a = oVar;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            r d = d(textView, spannable, motionEvent);
            this.b = d;
            if (d != null) {
                d.e(true);
                q qVar = this.c;
                if (qVar != null) {
                    qVar.e(true);
                }
                Selection.setSelection(spannable, spannable.getSpanStart(this.b), spannable.getSpanEnd(this.b));
                o oVar = this.f19973a;
                if (oVar != null) {
                    oVar.a(true);
                }
            }
        } else if (motionEvent.getAction() == 2) {
            r d2 = d(textView, spannable, motionEvent);
            r rVar = this.b;
            if (rVar != null && d2 != rVar) {
                rVar.e(false);
                this.b = null;
                Selection.removeSelection(spannable);
                o oVar2 = this.f19973a;
                if (oVar2 != null) {
                    oVar2.a(false);
                }
            }
        } else {
            r rVar2 = this.b;
            if (rVar2 != null) {
                rVar2.e(false);
                q qVar2 = this.c;
                if (qVar2 != null) {
                    qVar2.e(false);
                }
                super.onTouchEvent(textView, spannable, motionEvent);
            }
            this.b = null;
            this.c = null;
            Selection.removeSelection(spannable);
            o oVar3 = this.f19973a;
            if (oVar3 != null) {
                oVar3.a(false);
            }
        }
        return true;
    }
}
