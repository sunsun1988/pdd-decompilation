package com.xunmeng.pinduoduo.app_album.album.interfaces;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.a.a;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_album.album.adapter.b;
import com.xunmeng.pinduoduo.app_album.album.widget.ImagePreviewStatusBar;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SelectedImgTouchCallback extends a.AbstractC0051a {
    private Drawable C = null;
    private int D = -1;
    private int E;
    private a F;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public @interface SourceType {
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void f(int i, int i2);

        void g(int i);

        void h();
    }

    public SelectedImgTouchCallback(int i) {
        this.E = i;
    }

    @Override // android.support.v7.widget.a.a.AbstractC0051a
    public int d(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int i = 15;
        if (layoutManager instanceof GridLayoutManager) {
            return b(15, 0);
        }
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return 0;
        }
        int orientation = ((LinearLayoutManager) layoutManager).getOrientation();
        if (orientation != 0) {
            if (orientation == 1) {
                i = 3;
            } else {
                i = 0;
            }
        }
        return b(i, 0);
    }

    @Override // android.support.v7.widget.a.a.AbstractC0051a
    public boolean i(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = viewHolder2.getAdapterPosition();
        a aVar = this.F;
        if (aVar != null) {
            aVar.f(adapterPosition, adapterPosition2);
            return true;
        }
        return true;
    }

    @Override // android.support.v7.widget.a.a.AbstractC0051a
    public void r(RecyclerView.ViewHolder viewHolder, int i) {
        int adapterPosition = viewHolder.getAdapterPosition();
        a aVar = this.F;
        if (aVar != null) {
            aVar.g(adapterPosition);
        }
    }

    @Override // android.support.v7.widget.a.a.AbstractC0051a
    public void s(RecyclerView.ViewHolder viewHolder, int i) {
        ImageView imageView;
        super.s(viewHolder, i);
        if (viewHolder != null && viewHolder.itemView != null) {
            ImageView imageView2 = null;
            if (i == 2) {
                int i2 = this.E;
                if (1 == i2 && (viewHolder instanceof b.C0389b)) {
                    imageView = ((b.C0389b) viewHolder).b();
                } else if (2 == i2 && (viewHolder instanceof ImagePreviewStatusBar.c)) {
                    imageView = ((ImagePreviewStatusBar.c) viewHolder).f();
                } else {
                    imageView = null;
                }
                if (imageView != null) {
                    l.U(imageView, 8);
                }
                viewHolder.itemView.setAlpha(0.85f);
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(viewHolder.itemView, "scaleX", 1.0f, 1.2f);
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(viewHolder.itemView, "scaleY", 1.0f, 1.2f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(70L);
                animatorSet.playTogether(ofFloat, ofFloat2);
                animatorSet.start();
            }
            if (i == 0) {
                int i3 = this.E;
                if (1 == i3 && (viewHolder instanceof b.C0389b)) {
                    imageView2 = ((b.C0389b) viewHolder).b();
                } else if (2 == i3 && (viewHolder instanceof ImagePreviewStatusBar.c)) {
                    imageView2 = ((ImagePreviewStatusBar.c) viewHolder).f();
                }
                if (imageView2 != null) {
                    l.U(imageView2, 0);
                }
                viewHolder.itemView.setAlpha(1.0f);
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(viewHolder.itemView, "scaleX", 1.2f, 1.0f);
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(viewHolder.itemView, "scaleY", 1.2f, 1.0f);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.setDuration(70L);
                animatorSet2.playTogether(ofFloat3, ofFloat4);
                animatorSet2.start();
            }
        }
    }

    @Override // android.support.v7.widget.a.a.AbstractC0051a
    public void w(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        super.w(recyclerView, viewHolder);
        if (this.C != null) {
            viewHolder.itemView.setBackgroundDrawable(this.C);
        }
        if (this.D != -1) {
            viewHolder.itemView.setBackgroundColor(this.D);
        }
        if (viewHolder != null && viewHolder.itemView != null) {
            ImageView imageView = null;
            int i = this.E;
            if (1 == i && (viewHolder instanceof b.C0389b)) {
                imageView = ((b.C0389b) viewHolder).b();
            } else if (2 == i && (viewHolder instanceof ImagePreviewStatusBar.c)) {
                imageView = ((ImagePreviewStatusBar.c) viewHolder).f();
            }
            if (imageView != null) {
                l.U(imageView, 0);
            }
            viewHolder.itemView.setAlpha(1.0f);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(viewHolder.itemView, "scaleX", 1.2f, 1.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(viewHolder.itemView, "scaleY", 1.2f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(70L);
            animatorSet.playTogether(ofFloat, ofFloat2);
            animatorSet.start();
        }
        a aVar = this.F;
        if (aVar != null) {
            aVar.h();
        }
    }

    @Override // android.support.v7.widget.a.a.AbstractC0051a
    public void x(Canvas canvas, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
        super.x(canvas, recyclerView, viewHolder, f, f2, i, z);
    }

    public void B(a aVar) {
        this.F = aVar;
    }

    @Override // android.support.v7.widget.a.a.AbstractC0051a
    public boolean j() {
        return false;
    }

    @Override // android.support.v7.widget.a.a.AbstractC0051a
    public boolean k() {
        return true;
    }
}
