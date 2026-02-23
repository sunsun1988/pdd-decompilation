package com.xunmeng.pinduoduo.classification.widgets;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class AlphaConstraintLayout extends ConstraintLayout {
    private float n;

    public AlphaConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = 0.6f;
    }

    public AlphaConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.n = 0.6f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                setAlpha(1.0f);
            }
        } else {
            setAlpha(this.n);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setPressAlpha(float f) {
        this.n = f;
    }

    public float getPressAlpha() {
        return this.n;
    }
}
