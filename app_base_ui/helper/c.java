package com.xunmeng.pinduoduo.app_base_ui.helper;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.xunmeng.pinduoduo.widget.i;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        private int f6988a = 0;
        private long b = 0;
        private final int c = ViewConfiguration.getDoubleTapTimeout();
        private i d;

        public a(i iVar) {
            this.d = iVar;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int i = this.f6988a + 1;
                this.f6988a = i;
                if (1 == i) {
                    this.b = System.currentTimeMillis();
                } else if (2 == i) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - this.b < this.c) {
                        i iVar = this.d;
                        if (iVar != null) {
                            iVar.b(view);
                        }
                        this.f6988a = 0;
                        this.b = 0L;
                    } else {
                        this.b = currentTimeMillis;
                        this.f6988a = 1;
                    }
                }
            }
            return true;
        }
    }

    public static void a(View view, i iVar) {
        if (view != null && iVar != null) {
            view.setOnTouchListener(new a(iVar));
        }
    }
}
