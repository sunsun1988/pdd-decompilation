package com.xunmeng.pinduoduo.search.decoration;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchDecoratedBoard extends FrameLayout {
    private Context c;
    private Drawable d;
    private Drawable e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private boolean l;
    private a m;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(int i, int i2);
    }

    public SearchDecoratedBoard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setBackgroundAlpha(int i) {
        b(i, false);
    }

    private void n(Canvas canvas) {
        if (this.d == null) {
            return;
        }
        p(canvas);
        o(canvas, getScrollY());
    }

    private void o(Canvas canvas, int i) {
        Drawable drawable = this.e;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(0, 0, getWidth(), this.f);
        Drawable drawable2 = this.e;
        if (drawable2 instanceof com.xunmeng.pinduoduo.search.decoration.a) {
            ((com.xunmeng.pinduoduo.search.decoration.a) drawable2).a(0, 0, this.i, (this.f * this.j) / getHeight());
        }
        if (i != 0 && this.l) {
            canvas.translate(0.0f, i);
            this.e.draw(canvas);
            canvas.translate(0.0f, -i);
            return;
        }
        this.e.draw(canvas);
    }

    private void p(Canvas canvas) {
        if (this.d == null) {
            return;
        }
        int height = getHeight();
        this.d.setBounds(0, this.f, getWidth(), height);
        Drawable drawable = this.d;
        if (drawable instanceof com.xunmeng.pinduoduo.search.decoration.a) {
            int i = this.f;
            int i2 = this.j;
            ((com.xunmeng.pinduoduo.search.decoration.a) drawable).a(0, (i * i2) / height, this.i, i2);
        }
        this.d.draw(canvas);
    }

    private int q(int[] iArr, int i) {
        if (iArr != null) {
            int i2 = 0;
            int i3 = iArr[1] - iArr[0];
            if (i3 != 0) {
                int i4 = (iArr[0] * (-255)) / i3;
                if (i <= iArr[0]) {
                    if (i > iArr[1]) {
                        i2 = ((i * 255) / i3) + i4;
                    } else {
                        i2 = 255;
                    }
                }
                return Math.min(i2, 255);
            }
        }
        return 255;
    }

    public void b(int i, boolean z) {
        if (i == this.k && !z) {
            return;
        }
        Drawable drawable = this.d;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
        Drawable drawable2 = this.e;
        if (drawable2 != null) {
            drawable2.setAlpha(i);
        }
        a aVar = this.m;
        if (aVar != null) {
            aVar.a(i, this.k);
        }
        this.k = i;
        invalidate();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        setImageDrawable(new ColorDrawable(i));
    }

    public void setImageDrawable(Drawable drawable) {
        Drawable mutate;
        if (this.d != drawable) {
            int i = this.i;
            int i2 = this.j;
            if (drawable != null) {
                this.i = drawable.getIntrinsicWidth();
                this.j = drawable.getIntrinsicHeight();
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                this.d = new com.xunmeng.pinduoduo.search.decoration.a(bitmapDrawable.getBitmap());
                this.e = new com.xunmeng.pinduoduo.search.decoration.a(bitmapDrawable.getBitmap());
            } else {
                this.d = drawable;
                if (drawable == null) {
                    mutate = null;
                } else {
                    mutate = drawable.mutate();
                }
                this.e = mutate;
            }
            if (i != this.i || i2 != this.j) {
                requestLayout();
            }
            invalidate();
        }
    }

    public SearchDecoratedBoard(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = 255;
        this.l = false;
        this.c = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.cF);
        if (obtainStyledAttributes != null) {
            this.d = new ColorDrawable(obtainStyledAttributes.getColor(0, -1));
            this.g = obtainStyledAttributes.getDimensionPixelSize(1, context.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080127));
            this.h = obtainStyledAttributes.getResourceId(2, 0);
            obtainStyledAttributes.recycle();
        }
        if (this.h != 0) {
            setImageDrawable(this.c.getResources().getDrawable(this.h));
        }
        Drawable drawable = this.d;
        if (drawable != null) {
            this.e = drawable.mutate();
        }
        this.f = ScreenUtil.getStatusBarHeight(this.c);
    }

    public void a(int[] iArr, int i) {
        setBackgroundAlpha(q(iArr, i));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        n(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        n(canvas);
    }

    public void setImmersive(boolean z) {
        this.l = z;
    }

    public void setOnBgAlphaChangeListener(a aVar) {
        this.m = aVar;
    }
}
