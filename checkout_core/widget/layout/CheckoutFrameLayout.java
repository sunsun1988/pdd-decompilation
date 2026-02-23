package com.xunmeng.pinduoduo.checkout_core.widget.layout;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.pinduoduo.checkout_core.a.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CheckoutFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f13259a;
    private a b;
    private final boolean c;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        boolean a(View view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        boolean z = false;
        e c = d.c(new Object[]{motionEvent}, this, f13259a, false, 5577);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.c || motionEvent.getAction() == 0) {
            Context context = getContext();
            if (!(context instanceof Activity)) {
                return super.dispatchTouchEvent(motionEvent);
            }
            View currentFocus = ((Activity) context).getCurrentFocus();
            if (currentFocus != null) {
                z = true;
            }
            if (this.c) {
                z = true;
            }
            if (z && (aVar = this.b) != null && aVar.a(currentFocus)) {
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public CheckoutFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = b.g();
    }

    public CheckoutFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = b.g();
    }

    public void setListener(a aVar) {
        this.b = aVar;
    }
}
