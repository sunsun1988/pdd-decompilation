package com.xunmeng.pinduoduo.chat.foundation.c;

import android.support.v4.view.d;
import android.support.v7.widget.RecyclerView;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a implements RecyclerView.i {

    /* renamed from: a  reason: collision with root package name */
    private final d f11041a;
    public final RecyclerView f;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.foundation.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    private class C0535a extends GestureDetector.SimpleOnGestureListener {
        private C0535a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            a.this.i(motionEvent);
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            a.this.d(motionEvent, motionEvent2, f, f2);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            View findChildViewUnder = a.this.f.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
            if (findChildViewUnder != null) {
                a.this.h(a.this.f.getChildViewHolder(findChildViewUnder), motionEvent);
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            a.this.c(motionEvent, motionEvent2, f, f2);
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            View findChildViewUnder = a.this.f.findChildViewUnder(motionEvent.getX(), motionEvent.getY());
            if (findChildViewUnder != null) {
                a.this.g(a.this.f.getChildViewHolder(findChildViewUnder), motionEvent);
                return true;
            }
            a.this.e(motionEvent);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
            super.onShowPress(motionEvent);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        this.f11041a.a(motionEvent);
    }

    public a(RecyclerView recyclerView) {
        this.f = recyclerView;
        this.f11041a = new d(recyclerView.getContext(), new C0535a());
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 1) {
            b(motionEvent);
        }
        this.f11041a.a(motionEvent);
        return false;
    }

    public void b(MotionEvent motionEvent) {
    }

    public void e(MotionEvent motionEvent) {
    }

    public void i(MotionEvent motionEvent) {
    }

    @Override // android.support.v7.widget.RecyclerView.i
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    public void g(RecyclerView.ViewHolder viewHolder, MotionEvent motionEvent) {
    }

    public void h(RecyclerView.ViewHolder viewHolder, MotionEvent motionEvent) {
    }

    public void c(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
    }

    public void d(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
    }
}
