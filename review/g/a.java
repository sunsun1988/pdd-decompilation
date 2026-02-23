package com.xunmeng.pinduoduo.review.g;

import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements GestureDetector.OnDoubleTapListener {

    /* renamed from: a  reason: collision with root package name */
    public InterfaceC0807a f19862a;
    private uk.co.senab.photoview.d b;
    private long c;
    private long d;
    private int e = 600;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.review.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0807a {
        void a();
    }

    private boolean f() {
        this.d = this.c;
        long currentTimeMillis = System.currentTimeMillis();
        this.c = currentTimeMillis;
        if (currentTimeMillis - this.d < this.e) {
            return true;
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        if (this.b == null || f()) {
            return false;
        }
        InterfaceC0807a interfaceC0807a = this.f19862a;
        if (interfaceC0807a == null) {
            try {
                float s = this.b.s();
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (s < this.b.q()) {
                    uk.co.senab.photoview.d dVar = this.b;
                    dVar.K(dVar.r(), x, y, true);
                } else {
                    uk.co.senab.photoview.d dVar2 = this.b;
                    dVar2.K(dVar2.p(), x, y, true);
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        } else {
            interfaceC0807a.a();
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        RectF k;
        if (this.b == null || f()) {
            return false;
        }
        ImageView o = this.b.o();
        if (this.b.F() != null && (k = this.b.k()) != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (k.contains(x, y)) {
                this.b.F().e(o, (x - k.left) / k.width(), (y - k.top) / k.height());
                return true;
            }
        }
        if (this.b.H() != null) {
            this.b.H().onViewTap(o, motionEvent.getX(), motionEvent.getY());
        }
        return false;
    }

    public a(uk.co.senab.photoview.c cVar) {
        if (cVar instanceof uk.co.senab.photoview.d) {
            this.b = (uk.co.senab.photoview.d) cVar;
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }
}
