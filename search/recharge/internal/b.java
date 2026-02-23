package com.xunmeng.pinduoduo.search.recharge.internal;

import android.support.v7.widget.RecyclerView;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.xunmeng.pinduoduo.util.aa;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends RecyclerView.ViewHolder {
    private a b;
    private float c;
    private float d;

    public b(View view, a aVar) {
        super(view);
        this.b = aVar;
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.search.recharge.internal.b.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return b.this.a(view2, motionEvent);
            }
        });
    }

    private void e() {
        a aVar;
        if (!aa.a() && (aVar = this.b) != null) {
            aVar.clearHistoryMobile();
        }
    }

    public boolean a(View view, MotionEvent motionEvent) {
        int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    e();
                }
            } else {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float f = scaledTouchSlop;
                if (Math.abs(x - this.c) < f && Math.abs(y - this.d) < f) {
                    e();
                }
            }
        } else {
            this.c = motionEvent.getX();
            this.d = motionEvent.getY();
        }
        return true;
    }
}
