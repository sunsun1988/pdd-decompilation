package com.xunmeng.pinduoduo.ui.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BorderView extends View {
    private final int ALL_CORNER_DIRECTION;
    private final int COLOR_NOT_SET;
    private final int DOUBLE_ALL_CORNER_DIRECTION;
    private int backgroundColor;
    private ColorStateList clickableTextColorState;
    private Context context;
    private float cornerRadius;
    private float[] fourCornerRadius;
    private final GradientDrawable gd_background;
    private final GradientDrawable gd_pressedBackground;
    private final GradientDrawable gd_unclickBackground;
    private boolean isRadiusHalfHeight;
    private boolean isWidthHeightEqual;
    private int pressedBackgroundColor;
    private int pressedStrokeColor;
    private int strokeColor;
    private int strokeWidth;
    private int unclickBackgroundColor;
    private int unclickStrokeColor;

    public BorderView(Context context) {
        this(context, null);
    }

    public BorderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setStrokeWidth(int i) {
        this.strokeWidth = dp2px(i);
        setBgSelector();
    }

    private void initStateColor() {
        int i = this.pressedBackgroundColor;
        if (i != Integer.MIN_VALUE || this.pressedStrokeColor != Integer.MIN_VALUE) {
            if (i == Integer.MIN_VALUE) {
                this.pressedBackgroundColor = this.backgroundColor;
            }
            if (this.pressedStrokeColor == Integer.MIN_VALUE) {
                this.pressedStrokeColor = this.strokeColor;
            }
        }
        int i2 = this.unclickBackgroundColor;
        if (i2 != Integer.MIN_VALUE || this.unclickStrokeColor != Integer.MIN_VALUE) {
            if (i2 == Integer.MIN_VALUE) {
                this.unclickBackgroundColor = this.backgroundColor;
            }
            if (this.unclickStrokeColor == Integer.MIN_VALUE) {
                this.unclickStrokeColor = this.strokeColor;
            }
        }
    }

    private void obtainAttributes(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.D);
        this.backgroundColor = obtainStyledAttributes.getColor(0, 0);
        this.cornerRadius = obtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.strokeWidth = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        this.strokeColor = obtainStyledAttributes.getColor(7, 0);
        this.isRadiusHalfHeight = obtainStyledAttributes.getBoolean(3, false);
        this.isWidthHeightEqual = obtainStyledAttributes.getBoolean(4, false);
        this.pressedBackgroundColor = obtainStyledAttributes.getColor(5, Integer.MIN_VALUE);
        this.pressedStrokeColor = obtainStyledAttributes.getColor(6, Integer.MIN_VALUE);
        this.unclickBackgroundColor = obtainStyledAttributes.getColor(9, Integer.MIN_VALUE);
        this.unclickStrokeColor = obtainStyledAttributes.getColor(10, Integer.MIN_VALUE);
        parseFourCorner(obtainStyledAttributes.getString(4));
        obtainStyledAttributes.recycle();
    }

    private void setStateDrawable(GradientDrawable gradientDrawable, int i, int i2) {
        if (i == Integer.MIN_VALUE) {
            i = this.backgroundColor;
        }
        if (i2 == Integer.MIN_VALUE) {
            i2 = this.strokeColor;
        }
        setDrawable(gradientDrawable, i, i2);
    }

    protected int dp2px(float f) {
        return (int) ((f * this.context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.backgroundColor = i;
        setBgSelector();
    }

    public void setBgSelector() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        setDrawable(this.gd_background, this.backgroundColor, this.strokeColor);
        int i = this.pressedBackgroundColor;
        if (i != Integer.MIN_VALUE || this.pressedStrokeColor != Integer.MIN_VALUE) {
            setStateDrawable(this.gd_pressedBackground, i, this.pressedStrokeColor);
            stateListDrawable.addState(new int[]{16842919}, this.gd_pressedBackground);
        }
        if ((this.unclickStrokeColor != Integer.MIN_VALUE || this.unclickBackgroundColor != Integer.MIN_VALUE) && !isClickable()) {
            setStateDrawable(this.gd_unclickBackground, this.unclickBackgroundColor, this.unclickStrokeColor);
            stateListDrawable.addState(new int[0], this.gd_unclickBackground);
        } else {
            stateListDrawable.addState(new int[0], this.gd_background);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(stateListDrawable);
        } else {
            setBackgroundDrawable(stateListDrawable);
        }
    }

    public void setClickableTextColorState(ColorStateList colorStateList) {
        this.clickableTextColorState = colorStateList;
        setBgSelector();
    }

    public void setCornerRadiusPx(float f) {
        this.cornerRadius = f;
        setBgSelector();
    }

    public void setFourCornerRadius(float[] fArr) {
        this.fourCornerRadius = fArr;
        setBgSelector();
    }

    public void setIsRadiusHalfHeight(boolean z) {
        this.isRadiusHalfHeight = z;
        setBgSelector();
    }

    public void setIsWidthHeightEqual(boolean z) {
        this.isWidthHeightEqual = z;
        setBgSelector();
    }

    public void setPressedBackgroundColor(int i) {
        this.pressedBackgroundColor = i;
        setBgSelector();
    }

    public void setPressedStrokeColor(int i) {
        this.pressedStrokeColor = i;
        setBgSelector();
    }

    public void setStrokeColor(int i) {
        this.strokeColor = i;
        setBgSelector();
    }

    public void setUnclickBackgroundColor(int i) {
        this.unclickBackgroundColor = i;
        setBgSelector();
    }

    public void setUnclickStrokeColor(int i) {
        this.unclickStrokeColor = i;
        setBgSelector();
    }

    protected int sp2px(float f) {
        return (int) ((f * this.context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public BorderView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ALL_CORNER_DIRECTION = 4;
        this.DOUBLE_ALL_CORNER_DIRECTION = 8;
        this.COLOR_NOT_SET = Integer.MIN_VALUE;
        this.gd_background = new GradientDrawable();
        this.gd_pressedBackground = new GradientDrawable();
        this.gd_unclickBackground = new GradientDrawable();
        this.context = context;
        obtainAttributes(context, attributeSet);
    }

    private void parseFourCorner(String str) {
        if (!TextUtils.isEmpty(str) && str != null) {
            String[] k = l.k(str, ",");
            if (k.length != 4) {
                return;
            }
            this.fourCornerRadius = new float[]{p.d(Float.valueOf(k[0])), p.d(Float.valueOf(k[0])), p.d(Float.valueOf(k[1])), p.d(Float.valueOf(k[1])), p.d(Float.valueOf(k[2])), p.d(Float.valueOf(k[2])), p.d(Float.valueOf(k[3])), p.d(Float.valueOf(k[3]))};
        }
    }

    private void setDrawable(GradientDrawable gradientDrawable, int i, int i2) {
        gradientDrawable.setColor(i);
        float[] fArr = this.fourCornerRadius;
        if (fArr != null && fArr.length == 8) {
            gradientDrawable.setCornerRadii(fArr);
        } else {
            gradientDrawable.setCornerRadius(this.cornerRadius);
        }
        gradientDrawable.setStroke(this.strokeWidth, i2);
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (isRadiusHalfHeight()) {
            setCornerRadius(getHeight() / 2);
        } else {
            setBgSelector();
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (isWidthHeightEqual() && getWidth() > 0 && getHeight() > 0) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
            super.onMeasure(makeMeasureSpec, makeMeasureSpec);
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        super.setClickable(z);
        if (getBackground() != null) {
            setBgSelector();
        }
    }

    public void setClickableTextColor(int i) {
        this.clickableTextColorState = getContext().getResources().getColorStateList(i);
        setBgSelector();
    }

    public void setCornerRadius(float f) {
        this.cornerRadius = dp2px(f);
        setBgSelector();
    }

    public int getBackgroundColor() {
        return this.backgroundColor;
    }

    public ColorStateList getClickableTextColorState() {
        return this.clickableTextColorState;
    }

    public float getCornerRadius() {
        return this.cornerRadius;
    }

    public float[] getFourCornerRadius() {
        return this.fourCornerRadius;
    }

    public int getPressedBackgroundColor() {
        return this.pressedBackgroundColor;
    }

    public int getPressedStrokeColor() {
        return this.pressedStrokeColor;
    }

    public int getStrokeColor() {
        return this.strokeColor;
    }

    public int getStrokeWidth() {
        return this.strokeWidth;
    }

    public int getUnclickBackgroundColor() {
        return this.unclickBackgroundColor;
    }

    public int getUnclickStrokeColor() {
        return this.unclickStrokeColor;
    }

    public boolean isRadiusHalfHeight() {
        return this.isRadiusHalfHeight;
    }

    public boolean isWidthHeightEqual() {
        return this.isWidthHeightEqual;
    }
}
