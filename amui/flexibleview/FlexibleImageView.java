package com.xunmeng.pinduoduo.amui.flexibleview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.amui.a.c;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class FlexibleImageView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f6396a;
    private static final boolean w = AbTest.instance().isFlowControl("amui_library_enable_refactor_draw_empty_bitmap_5680", true);
    private static final boolean x = com.xunmeng.pinduoduo.amui.b.a.f();
    private static final boolean y = com.xunmeng.pinduoduo.amui.b.a.g();
    private Drawable j;
    private ImageView.ScaleType k;
    private float l;
    private float m;
    private float n;
    private float o;
    private float p;
    private int q;
    private float r;
    private boolean s;
    private int t;
    private ColorFilter u;
    private PorterDuff.Mode v;

    public FlexibleImageView(Context context) {
        this(context, null);
    }

    private Drawable A() {
        e c = d.c(new Object[0], this, f6396a, false, 20175);
        if (c.f1422a) {
            return (Drawable) c.b;
        }
        Resources resources = getResources();
        Drawable drawable = null;
        if (resources == null) {
            return null;
        }
        int i = this.t;
        if (i != 0) {
            try {
                drawable = resources.getDrawable(i);
            } catch (Exception unused) {
                this.t = 0;
            }
        }
        return a.d(drawable);
    }

    private void B() {
        if (d.c(new Object[0], this, f6396a, false, 20176).f1422a) {
            return;
        }
        C(this.j, this.k);
        b();
    }

    private void C(Drawable drawable, ImageView.ScaleType scaleType) {
        if (d.c(new Object[]{drawable, scaleType}, this, f6396a, false, 20177).f1422a || drawable == null) {
            return;
        }
        if (drawable instanceof a) {
            ((a) drawable).b(scaleType, this.r, this.q, this.s, this.l, this.m, this.n, this.o, this.p);
        } else if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i = 0; i < numberOfLayers; i++) {
                C(layerDrawable.getDrawable(i), scaleType);
            }
        }
    }

    private void D() {
        if (!d.c(new Object[0], this, f6396a, false, 20179).f1422a && this.j == null) {
            if (w) {
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                if (measuredWidth > 0 && measuredHeight > 0) {
                    Drawable background = getBackground();
                    if (background != null) {
                        background.setBounds(0, 0, measuredWidth, measuredHeight);
                        setImageDrawable(background);
                        return;
                    }
                    setImageBitmap(Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ALPHA_8));
                    return;
                }
                return;
            }
            setImageBitmap(Bitmap.createBitmap(getMeasuredWidth(), getMeasuredHeight(), Bitmap.Config.ALPHA_8));
        }
    }

    private PorterDuff.Mode E(int i) {
        if (i != 3) {
            if (i != 5) {
                switch (i) {
                    case 14:
                        return PorterDuff.Mode.MULTIPLY;
                    case 15:
                        return PorterDuff.Mode.SCREEN;
                    case 16:
                        return PorterDuff.Mode.ADD;
                    default:
                        return PorterDuff.Mode.SRC_ATOP;
                }
            }
            return PorterDuff.Mode.SRC_IN;
        }
        return PorterDuff.Mode.SRC_OVER;
    }

    private void z(AttributeSet attributeSet) {
        if (d.c(new Object[]{attributeSet}, this, f6396a, false, 20163).f1422a) {
            return;
        }
        final TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.aM);
        this.l = obtainStyledAttributes.getDimensionPixelSize(6, -1);
        this.m = obtainStyledAttributes.getDimensionPixelSize(5, 0);
        this.n = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        this.o = obtainStyledAttributes.getDimensionPixelSize(7, 0);
        this.p = obtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.r = obtainStyledAttributes.getDimensionPixelSize(2, 0);
        this.q = obtainStyledAttributes.getColor(3, -16777216);
        this.s = obtainStyledAttributes.getBoolean(9, false);
        if (attributeSet != null) {
            if (x) {
                b.C0342b.a(new c(this, obtainStyledAttributes) { // from class: com.xunmeng.pinduoduo.amui.flexibleview.b
                    private final FlexibleImageView b;
                    private final TypedArray c;

                    @Override // com.xunmeng.pinduoduo.amui.a.c
                    public void a() {
                        this.b.i(this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = obtainStyledAttributes;
                    }
                }).c("FlexibleImageView");
            } else {
                int attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "tint", 0);
                if (attributeResourceValue != 0) {
                    this.u = new PorterDuffColorFilter(getResources().getColor(attributeResourceValue), this.v);
                }
                int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "tintMode", 0);
                if (attributeIntValue != 0) {
                    this.v = E(attributeIntValue);
                }
            }
        }
        obtainStyledAttributes.recycle();
        B();
    }

    public void b() {
        ColorFilter colorFilter;
        Drawable drawable;
        if (!d.c(new Object[0], this, f6396a, false, 20178).f1422a && (colorFilter = this.u) != null && (drawable = this.j) != null) {
            drawable.setColorFilter(colorFilter);
        }
    }

    public FlexibleImageView c(float f) {
        e c = d.c(new Object[]{new Float(f)}, this, f6396a, false, 20202);
        if (c.f1422a) {
            return (FlexibleImageView) c.b;
        }
        this.l = f;
        B();
        return this;
    }

    public FlexibleImageView d(float f) {
        e c = d.c(new Object[]{new Float(f)}, this, f6396a, false, 20204);
        if (c.f1422a) {
            return (FlexibleImageView) c.b;
        }
        this.l = -1.0f;
        this.m = f;
        B();
        return this;
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        if (d.c(new Object[0], this, f6396a, false, 20166).f1422a) {
            return;
        }
        super.drawableStateChanged();
        invalidate();
    }

    public FlexibleImageView e(float f) {
        e c = d.c(new Object[]{new Float(f)}, this, f6396a, false, 20207);
        if (c.f1422a) {
            return (FlexibleImageView) c.b;
        }
        this.l = -1.0f;
        this.n = f;
        B();
        return this;
    }

    public FlexibleImageView f(float f) {
        e c = d.c(new Object[]{new Float(f)}, this, f6396a, false, 20210);
        if (c.f1422a) {
            return (FlexibleImageView) c.b;
        }
        this.l = -1.0f;
        this.o = f;
        B();
        return this;
    }

    public FlexibleImageView g(float f) {
        e c = d.c(new Object[]{new Float(f)}, this, f6396a, false, 20211);
        if (c.f1422a) {
            return (FlexibleImageView) c.b;
        }
        this.l = -1.0f;
        this.p = f;
        B();
        return this;
    }

    public FlexibleImageView h(float f, float f2, float f3, float f4) {
        e c = d.c(new Object[]{new Float(f), new Float(f2), new Float(f3), new Float(f4)}, this, f6396a, false, 20213);
        if (c.f1422a) {
            return (FlexibleImageView) c.b;
        }
        this.l = -1.0f;
        this.m = f;
        this.n = f2;
        this.p = f3;
        this.o = f4;
        B();
        return this;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (d.c(new Object[]{canvas}, this, f6396a, false, 20174).f1422a) {
            return;
        }
        super.onDraw(canvas);
        D();
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        if (d.c(new Object[]{bitmap}, this, f6396a, false, 20168).f1422a) {
            return;
        }
        this.t = 0;
        this.j = a.c(bitmap);
        B();
        super.setImageDrawable(this.j);
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (d.c(new Object[]{drawable}, this, f6396a, false, 20169).f1422a) {
            return;
        }
        this.t = 0;
        this.j = a.d(drawable);
        B();
        super.setImageDrawable(this.j);
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        if (!d.c(new Object[]{new Integer(i)}, this, f6396a, false, 20171).f1422a && this.t != i) {
            this.t = i;
            this.j = A();
            B();
            super.setImageDrawable(this.j);
        }
    }

    @Override // android.widget.ImageView
    public void setImageTintList(ColorStateList colorStateList) {
        if (d.c(new Object[]{colorStateList}, this, f6396a, false, 20172).f1422a) {
            return;
        }
        super.setImageTintList(colorStateList);
        if (colorStateList != null) {
            this.u = new PorterDuffColorFilter(colorStateList.getDefaultColor(), this.v);
        }
        b();
    }

    @Override // android.widget.ImageView
    public void setImageTintMode(PorterDuff.Mode mode) {
        if (d.c(new Object[]{mode}, this, f6396a, false, 20173).f1422a) {
            return;
        }
        super.setImageTintMode(mode);
        this.v = mode;
        b();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (d.c(new Object[]{scaleType}, this, f6396a, false, 20167).f1422a) {
            return;
        }
        super.setScaleType(scaleType);
        if (this.k != scaleType) {
            this.k = scaleType;
            B();
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(TypedArray typedArray) {
        if (Build.VERSION.SDK_INT >= 21) {
            int i = typedArray.getInt(1, 0);
            if (i != 0) {
                this.v = E(i);
            }
            int color = typedArray.getColor(0, 0);
            if (y) {
                this.u = new PorterDuffColorFilter(color, this.v);
                return;
            } else if (color != 0) {
                this.u = new PorterDuffColorFilter(color, this.v);
                return;
            } else {
                return;
            }
        }
        this.u = new PorterDuffColorFilter(0, this.v);
    }

    public FlexibleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = -1.0f;
        this.m = 0.0f;
        this.n = 0.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = -16777216;
        this.r = 0.0f;
        this.s = false;
        this.v = PorterDuff.Mode.SRC_ATOP;
        z(attributeSet);
    }

    public float getCorner() {
        return this.l;
    }

    public float getCornerBottomLeft() {
        return this.o;
    }

    public float getCornerBottomRight() {
        return this.p;
    }

    public float getCornerTopLeft() {
        return this.m;
    }

    public float getCornerTopRight() {
        return this.n;
    }

    public int getStrokeColor() {
        return this.q;
    }

    public float getStrokeWidth() {
        return this.r;
    }
}
