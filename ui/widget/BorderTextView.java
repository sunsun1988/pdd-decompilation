package com.xunmeng.pinduoduo.ui.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.support.v7.widget.AppCompatTextView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BorderTextView extends AppCompatTextView {
    private final int ALL_CORNER_DIRECTION;
    private final int COLOR_NOT_SET;
    private final int DOUBLE_ALL_CORNER_DIRECTION;
    private int backgroundColor;
    private ColorStateList clickableTextColorState;
    private Context context;
    private float cornerRadius;
    private float[] fourCornerRadius;
    private GradientDrawable gd_background;
    private GradientDrawable gd_pressedBackground;
    private GradientDrawable gd_unclickBackground;
    private boolean isRadiusHalfHeight;
    private boolean isWidthHeightEqual;
    private int pressedBackgroundColor;
    private int pressedStrokeColor;
    private int strokeColor;
    private int strokeWidth;
    private int unclickBackgroundColor;
    private int unclickStrokeColor;
    private int unclickTextColor;

    public BorderTextView(Context context) {
        this(context, null);
    }

    public BorderTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private GradientDrawable getGdBg() {
        if (this.gd_background == null) {
            this.gd_background = new GradientDrawable();
        }
        return this.gd_background;
    }

    private GradientDrawable getGdPressedBg() {
        if (this.gd_pressedBackground == null) {
            this.gd_pressedBackground = new GradientDrawable();
        }
        return this.gd_pressedBackground;
    }

    private GradientDrawable getGdUnClickBg() {
        if (this.gd_unclickBackground == null) {
            this.gd_unclickBackground = new GradientDrawable();
        }
        return this.gd_unclickBackground;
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.C);
        this.backgroundColor = obtainStyledAttributes.getColor(1, 0);
        this.cornerRadius = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.strokeWidth = obtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.strokeColor = obtainStyledAttributes.getColor(8, 0);
        this.isRadiusHalfHeight = obtainStyledAttributes.getBoolean(5, false);
        this.isWidthHeightEqual = obtainStyledAttributes.getBoolean(6, false);
        this.pressedBackgroundColor = obtainStyledAttributes.getColor(2, Integer.MIN_VALUE);
        this.pressedStrokeColor = obtainStyledAttributes.getColor(7, Integer.MIN_VALUE);
        this.unclickBackgroundColor = obtainStyledAttributes.getColor(9, Integer.MIN_VALUE);
        this.unclickStrokeColor = obtainStyledAttributes.getColor(10, Integer.MIN_VALUE);
        this.unclickTextColor = obtainStyledAttributes.getColor(11, Integer.MIN_VALUE);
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
        setDrawable(getGdBg(), this.backgroundColor, this.strokeColor);
        if (this.pressedBackgroundColor != Integer.MIN_VALUE || this.pressedStrokeColor != Integer.MIN_VALUE) {
            setStateDrawable(getGdPressedBg(), this.pressedBackgroundColor, this.pressedStrokeColor);
            stateListDrawable.addState(new int[]{16842919}, getGdPressedBg());
        }
        if ((this.unclickStrokeColor != Integer.MIN_VALUE || this.unclickBackgroundColor != Integer.MIN_VALUE) && !isClickable()) {
            setStateDrawable(getGdUnClickBg(), this.unclickBackgroundColor, this.unclickStrokeColor);
            stateListDrawable.addState(new int[0], getGdUnClickBg());
        } else {
            stateListDrawable.addState(new int[0], getGdBg());
        }
        if (this.unclickTextColor != Integer.MIN_VALUE && !isClickable()) {
            this.clickableTextColorState = getTextColors();
            setTextColor(this.unclickTextColor);
        } else {
            ColorStateList colorStateList = this.clickableTextColorState;
            if (colorStateList != null) {
                setTextColor(colorStateList);
            }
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

    public void setUnclickTextColor(int i) {
        this.unclickTextColor = i;
        setBgSelector();
    }

    protected int sp2px(float f) {
        return (int) ((f * this.context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public BorderTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ALL_CORNER_DIRECTION = 4;
        this.DOUBLE_ALL_CORNER_DIRECTION = 8;
        this.COLOR_NOT_SET = Integer.MIN_VALUE;
        this.context = context;
        obtainAttributes(context, attributeSet);
    }

    private void parseFourCorner(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] k = l.k(str, ",");
        if (k.length != 4) {
            return;
        }
        this.fourCornerRadius = new float[]{p.d(Float.valueOf(k[0])), p.d(Float.valueOf(k[0])), p.d(Float.valueOf(k[1])), p.d(Float.valueOf(k[1])), p.d(Float.valueOf(k[2])), p.d(Float.valueOf(k[2])), p.d(Float.valueOf(k[3])), p.d(Float.valueOf(k[3]))};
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (isRadiusHalfHeight()) {
            setCornerRadius(getHeight() / 2);
        } else {
            setBgSelector();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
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

    public void setStrokeWidth(float f) {
        this.strokeWidth = dp2px(f);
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

    public int getUnclickTextColor() {
        return this.unclickTextColor;
    }

    public boolean isRadiusHalfHeight() {
        return this.isRadiusHalfHeight;
    }

    public boolean isWidthHeightEqual() {
        return this.isWidthHeightEqual;
    }
}
