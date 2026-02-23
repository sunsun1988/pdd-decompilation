package com.xunmeng.pinduoduo.app_base_ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PDDRecyclerView extends RecyclerView {
    private static final boolean DEBUG = false;
    private int offsetX;
    private int offsetY;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface IRecycleHolder {
        void onRecycle();
    }

    public PDDRecyclerView(Context context) {
        this(context, null);
    }

    public PDDRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    static /* synthetic */ int access$012(PDDRecyclerView pDDRecyclerView, int i) {
        int i2 = pDDRecyclerView.offsetX + i;
        pDDRecyclerView.offsetX = i2;
        return i2;
    }

    static /* synthetic */ int access$112(PDDRecyclerView pDDRecyclerView, int i) {
        int i2 = pDDRecyclerView.offsetY + i;
        pDDRecyclerView.offsetY = i2;
        return i2;
    }

    private void addScrollListener() {
        addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView.2
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                PDDRecyclerView.access$012(PDDRecyclerView.this, i);
                PDDRecyclerView.access$112(PDDRecyclerView.this, i2);
            }
        });
    }

    private void setRecyclerListener(Context context) {
        setRecyclerListener(new RecyclerView.l() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView.1
            @Override // android.support.v7.widget.RecyclerView.l
            public void a(RecyclerView.ViewHolder viewHolder) {
                IRecycleHolder iRecycleHolder;
                if (viewHolder != null && (viewHolder instanceof IRecycleHolder) && (iRecycleHolder = (IRecycleHolder) viewHolder) != null) {
                    iRecycleHolder.onRecycle();
                }
            }
        });
    }

    public PDDRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setRecyclerListener(context);
        addScrollListener();
    }

    @Override // android.support.v7.widget.RecyclerView
    public boolean fling(int i, int i2) {
        return super.fling(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.offsetY = 0;
        this.offsetX = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void setCacheEnabled(boolean z) {
    }

    public void setChildrenCacheEnabled(boolean z) {
    }

    public void setLoadWhenScrollSlow(boolean z) {
    }

    public void setSlowFlingMode(boolean z) {
    }

    public void setSpeedMode(boolean z) {
    }

    public void setThresholdScale(float f) {
    }

    public int getOffsetX() {
        return this.offsetX;
    }

    public int getOffsetY() {
        return this.offsetY;
    }
}
