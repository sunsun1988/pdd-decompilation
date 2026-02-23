package com.xunmeng.pinduoduo.social.common.s;

import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import com.xunmeng.pinduoduo.rich.span.q;
import com.xunmeng.pinduoduo.rich.span.r;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends LinkMovementMethod {
    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 0 || action == 3) {
            r[] rVarArr = (r[]) spannable.getSpans(0, textView.getWidth(), r.class);
            if (rVarArr != null && rVarArr.length != 0) {
                boolean z = false;
                for (r rVar : rVarArr) {
                    if (rVar != null) {
                        if (action == 0) {
                            rVar.e(true);
                            Selection.setSelection(spannable, spannable.getSpanStart(rVar), spannable.getSpanEnd(rVar));
                        } else {
                            if (!z && action == 1) {
                                super.onTouchEvent(textView, spannable, motionEvent);
                                z = true;
                            }
                            rVar.e(false);
                            Selection.removeSelection(spannable);
                        }
                    }
                }
            } else {
                Selection.removeSelection(spannable);
            }
            q[] qVarArr = (q[]) spannable.getSpans(0, textView.getWidth(), q.class);
            if (qVarArr != null && qVarArr.length != 0) {
                for (q qVar : qVarArr) {
                    if (qVar != null) {
                        if (action == 0) {
                            qVar.e(true);
                            Selection.setSelection(spannable, spannable.getSpanStart(qVar), spannable.getSpanEnd(qVar));
                        } else {
                            qVar.e(false);
                            Selection.removeSelection(spannable);
                        }
                    }
                }
            } else {
                Selection.removeSelection(spannable);
            }
        }
        return true;
    }
}
