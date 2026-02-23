package com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ChatBottomContainer;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ChatMsgRecyclerView extends RecyclerView implements ChatBottomContainer.a {
    float b;
    float c;
    com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.a d;
    private a j;
    private b k;
    private boolean l;
    private boolean m;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface b {
        void a(float f);
    }

    public ChatMsgRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void i() {
        this.l = true;
        q(true);
    }

    private int getHeaderOriginHeight() {
        f a2 = this.d.a();
        if (a2 != null) {
            return a2.h();
        }
        return 0;
    }

    private int getHeaderVisibleHeight() {
        f a2 = this.d.a();
        if (a2 != null) {
            return a2.f();
        }
        return 0;
    }

    private void p(float f) {
        f a2 = this.d.a();
        if (a2 != null) {
            a2.b(f);
        }
    }

    private void q(boolean z) {
        f a2 = this.d.a();
        if (a2 != null) {
            if (z) {
                a2.k(2);
            }
            a2.j();
        }
    }

    private void r() {
        f a2 = this.d.a();
        if (a2 != null) {
            a2.k(1);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ChatBottomContainer.a
    public void a() {
        scrollToPosition(this.d.getItemCount() - 1);
    }

    public void f() {
        f a2 = this.d.a();
        if (a2 != null) {
            a2.g();
            a2.k(3);
            this.m = true;
        }
    }

    public void g() {
        if (this.m) {
            this.m = false;
            f a2 = this.d.a();
            if (a2 != null) {
                a2.k(4);
                a2.j();
            }
        }
    }

    public ChatMsgRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = 0.0f;
        this.c = 0.0f;
    }

    private float n(float f) {
        if (getHeaderVisibleHeight() > getHeaderOriginHeight()) {
            return f * 0.5f;
        }
        return f;
    }

    private boolean o() {
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager) || ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() > 1) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        b bVar;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 2 && (bVar = this.k) != null) {
                bVar.a(motionEvent.getRawY() - this.c);
            }
        } else {
            this.c = motionEvent.getRawY();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getFirstVisibleItem() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) getLayoutManager();
        if (linearLayoutManager != null) {
            return linearLayoutManager.findFirstVisibleItemPosition();
        }
        return 0;
    }

    public int getLastVisibleItem() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) getLayoutManager();
        if (linearLayoutManager != null) {
            return linearLayoutManager.findLastVisibleItemPosition();
        }
        return 0;
    }

    public void h(int i, int i2) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) getLayoutManager();
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(i, i2);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        return super.onInterceptHoverEvent(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
        if (r0 != 3) goto L24;
     */
    @Override // android.support.v7.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            boolean r0 = r4.o()
            if (r0 == 0) goto L5a
            int r0 = r5.getAction()
            if (r0 == 0) goto L54
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L32
            r3 = 2
            if (r0 == r3) goto L17
            r3 = 3
            if (r0 == r3) goto L32
            goto L5a
        L17:
            float r0 = r5.getRawY()
            float r1 = r4.b
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 != 0) goto L22
            goto L24
        L22:
            float r2 = r0 - r1
        L24:
            r4.b = r0
            r0 = 1072064102(0x3fe66666, float:1.8)
            float r2 = r2 / r0
            float r0 = r4.n(r2)
            r4.p(r0)
            goto L5a
        L32:
            r4.b = r2
            boolean r0 = r4.l
            if (r0 != 0) goto L4e
            int r0 = r4.getHeaderVisibleHeight()
            int r2 = r4.getHeaderOriginHeight()
            if (r0 <= r2) goto L4e
            r4.m = r1
            r4.r()
            com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.ChatMsgRecyclerView$a r0 = r4.j
            if (r0 == 0) goto L4e
            r0.a()
        L4e:
            boolean r0 = r4.l
            r4.q(r0)
            goto L5a
        L54:
            float r0 = r5.getRawY()
            r4.b = r0
        L5a:
            boolean r5 = super.onTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.ChatMsgRecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.support.v7.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        super.setAdapter(adapter);
        this.d = (com.xunmeng.pinduoduo.chat.chatBiz.view.widget.recycleview.a) adapter;
    }

    public void setOnRefreshListener(a aVar) {
        this.j = aVar;
    }

    public void setOnTouchMoveListener(b bVar) {
        this.k = bVar;
    }

    public boolean e() {
        return this.m;
    }
}
