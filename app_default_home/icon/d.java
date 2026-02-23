package com.xunmeng.pinduoduo.app_default_home.icon;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.RecyclerView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends Drawable {
    private RecyclerView d;
    private Rect e;
    private RectF f;
    private RectF g;
    private Paint h;
    private final QuickEntranceViewModel k;
    private int i = com.xunmeng.pinduoduo.aop_defensor.h.a("#e8e8e8");
    private int j = com.xunmeng.pinduoduo.aop_defensor.h.a("#ff6969");

    /* renamed from: a  reason: collision with root package name */
    int f7231a = ScreenUtil.dip2px(2.0f);

    private void l() {
        this.d.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.app_default_home.icon.d.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                d.this.invalidateSelf();
            }
        });
    }

    public void b(int i, int i2) {
        this.i = i2;
        this.j = i;
        invalidateSelf();
    }

    public void c(Canvas canvas, int i, int i2) {
        float f;
        int i3;
        int computeHorizontalScrollExtent = this.d.computeHorizontalScrollExtent();
        int computeHorizontalScrollRange = this.d.computeHorizontalScrollRange();
        if (computeHorizontalScrollExtent == computeHorizontalScrollRange) {
            return;
        }
        this.e.set(0, 0, i2, i);
        this.h.setColor(this.i);
        float f2 = i2;
        float f3 = i;
        this.g.set(0.0f, 0.0f, f2, f3);
        RectF rectF = this.g;
        int i4 = this.f7231a;
        canvas.drawRoundRect(rectF, i4, i4, this.h);
        this.f.set((int) (((0 * 1.0f) / computeHorizontalScrollRange) * f2), 0.0f, i3 + ((int) (((computeHorizontalScrollExtent * 1.0f) / f) * f2)), f3);
        this.h.setColor(this.j);
        RectF rectF2 = this.f;
        int i5 = this.f7231a;
        canvas.drawRoundRect(rectF2, i5, i5, this.h);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        int i;
        this.k.d();
        int computeHorizontalScrollOffset = this.d.computeHorizontalScrollOffset();
        int computeHorizontalScrollExtent = this.d.computeHorizontalScrollExtent();
        int computeHorizontalScrollRange = this.d.computeHorizontalScrollRange();
        if (computeHorizontalScrollExtent == computeHorizontalScrollRange) {
            this.e.set(0, 0, 0, 0);
            setBounds(this.e);
            return;
        }
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        this.e.set(0, 0, width, height);
        this.h.setColor(this.i);
        float f2 = width;
        float f3 = height;
        this.g.set(0.0f, 0.0f, f2, f3);
        RectF rectF = this.g;
        int i2 = this.f7231a;
        canvas.drawRoundRect(rectF, i2, i2, this.h);
        this.f.set((int) (((computeHorizontalScrollOffset * 1.0f) / computeHorizontalScrollRange) * f2), 0.0f, i + ((int) (((computeHorizontalScrollExtent * 1.0f) / f) * f2)), f3);
        this.h.setColor(this.j);
        RectF rectF2 = this.f;
        int i3 = this.f7231a;
        canvas.drawRoundRect(rectF2, i3, i3, this.h);
        setBounds(this.e);
    }

    public d(RecyclerView recyclerView, QuickEntranceViewModel quickEntranceViewModel) {
        this.d = recyclerView;
        this.k = quickEntranceViewModel;
        Paint paint = new Paint(1);
        this.h = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f = new RectF();
        this.g = new RectF();
        this.e = new Rect();
        l();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }
}
