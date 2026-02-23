package com.xunmeng.pinduoduo.rich.span.a;

import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import com.xunmeng.pinduoduo.rich.span.l;
import com.xunmeng.pinduoduo.rich.span.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends LinkMovementMethod {

    /* renamed from: a  reason: collision with root package name */
    private final o f19959a;
    private l b;
    private List<l> c;

    private List<l> e(l lVar, Spannable spannable) {
        l[] lVarArr;
        ArrayList arrayList = new ArrayList();
        if (lVar != null) {
            int f = lVar.f();
            for (l lVar2 : (l[]) spannable.getSpans(0, spannable.length(), l.class)) {
                if (lVar2.f() == f) {
                    arrayList.add(lVar2);
                }
            }
        }
        return arrayList;
    }

    private void f(boolean z) {
        List<l> list = this.c;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ((l) V.next()).e(z);
            }
        }
    }

    public g(o oVar) {
        this.f19959a = oVar;
    }

    private l d(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
        int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
        int scrollX = x + textView.getScrollX();
        Layout layout = textView.getLayout();
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y + textView.getScrollY()), scrollX);
        l[] lVarArr = (l[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, l.class);
        if (lVarArr.length > 0) {
            return lVarArr[0];
        }
        return null;
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            l d = d(textView, spannable, motionEvent);
            this.b = d;
            List<l> e = e(d, spannable);
            this.c = e;
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(e) > 0) {
                f(true);
                Selection.setSelection(spannable, spannable.getSpanStart(this.b), spannable.getSpanEnd(this.b));
                o oVar = this.f19959a;
                if (oVar != null) {
                    oVar.a(true);
                }
            }
        } else if (motionEvent.getAction() == 2) {
            l d2 = d(textView, spannable, motionEvent);
            l lVar = this.b;
            if (lVar != null && d2 != lVar) {
                List<l> list = this.c;
                if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                    f(false);
                    super.onTouchEvent(textView, spannable, motionEvent);
                }
                this.b = null;
                this.c = null;
                Selection.removeSelection(spannable);
                o oVar2 = this.f19959a;
                if (oVar2 != null) {
                    oVar2.a(false);
                }
            }
        } else {
            List<l> list2 = this.c;
            if (list2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) > 0) {
                f(false);
                super.onTouchEvent(textView, spannable, motionEvent);
            }
            this.b = null;
            this.c = null;
            Selection.removeSelection(spannable);
            o oVar3 = this.f19959a;
            if (oVar3 != null) {
                oVar3.a(false);
            }
        }
        return true;
    }
}
