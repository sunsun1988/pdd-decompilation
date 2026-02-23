package com.xunmeng.pinduoduo.ui.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import android.util.Log;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TagSpan extends ReplacementSpan {
    private Builder builder;
    private RectF strokeRectF;
    private int tagFillColor;
    private int tagHeight;
    private int tagLineSpacing;
    private int tagMarginLeft;
    private int tagMarginRight;
    private int tagPaddingHorizontal;
    private int tagStrokeColor;
    private int tagStrokeRadius;
    private int tagStrokeWidth;
    private Paint.Style tagStyle;
    private boolean tagTextBold;
    private int tagTextColor;
    private int tagTextSize;
    private int tagWidth;
    private boolean textWithTopAndBottom;
    private int translationX;
    private int translationY;

    public TagSpan() {
        this(null);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class Builder {
        private int tagTextSize = dp2px(9.0f);
        private int tagTextColor = -2085340;
        private int tagHeight = dp2px(14.0f);
        private int tagLineSpacing = dp2px(5.0f);
        private int tagMarginLeft = dp2px(4.0f);
        private int tagMarginRight = 0;
        private int tagPaddingHorizontal = dp2px(3.0f);
        private int tagStrokeRadius = dp2px(2.0f);
        private int tagStrokeColor = -2085340;
        private int tagStrokeWidth = 1;
        private int tagFillColor = 0;
        private Paint.Style tagStyle = Paint.Style.STROKE;
        private int translationY = 0;
        private int translationX = 0;
        private boolean tagTextBold = false;
        private boolean textWithTopAndBottom = false;

        private int dp2px(float f) {
            return ScreenUtil.dip2px(f);
        }

        public Builder setColor(int i) {
            this.tagStrokeColor = i;
            return this;
        }

        public Builder setHeight(int i) {
            this.tagHeight = i;
            return this;
        }

        public Builder setLineSpacing(int i) {
            this.tagLineSpacing = i;
            return this;
        }

        public Builder setMarginLeft(int i) {
            this.tagMarginLeft = i;
            return this;
        }

        public Builder setMarginRight(int i) {
            this.tagMarginRight = i;
            return this;
        }

        public Builder setPaddingHorizontal(int i) {
            this.tagPaddingHorizontal = i;
            return this;
        }

        public Builder setStrokeRadius(int i) {
            this.tagStrokeRadius = i;
            return this;
        }

        public Builder setStrokeWidth(int i) {
            this.tagStrokeWidth = i;
            return this;
        }

        public Builder setTagFillColor(int i) {
            this.tagFillColor = i;
            return this;
        }

        public Builder setTagStyle(Paint.Style style) {
            this.tagStyle = style;
            return this;
        }

        public Builder setTagTextBold(boolean z) {
            this.tagTextBold = z;
            return this;
        }

        public Builder setTextColor(int i) {
            this.tagTextColor = i;
            return this;
        }

        public Builder setTextSize(int i) {
            this.tagTextSize = i;
            return this;
        }

        public Builder setTextWithTopAndBottom(boolean z) {
            this.textWithTopAndBottom = z;
            return this;
        }

        public Builder setTranslationX(int i) {
            this.translationX = i;
            return this;
        }

        public Builder setTranslationY(int i) {
            this.translationY = i;
            return this;
        }

        public int getTagFillColor() {
            return this.tagFillColor;
        }

        public Paint.Style getTagStyle() {
            return this.tagStyle;
        }

        public int getTranslationX() {
            return this.translationX;
        }

        public boolean isTextWithTopAndBottom() {
            return this.textWithTopAndBottom;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float f2;
        int i6;
        Log.d("tagSpan", "x:" + f + ",top:" + i3 + ",y:" + i4 + ",bottom:" + i5);
        float textSize = paint.getTextSize();
        int color = paint.getColor();
        Paint.Style style = paint.getStyle();
        float strokeWidth = paint.getStrokeWidth();
        int i7 = (i5 - this.tagLineSpacing) - i3;
        RectF rectF = this.strokeRectF;
        int i8 = this.tagMarginLeft;
        int i9 = this.translationX;
        int i10 = this.tagHeight;
        int i11 = this.translationY;
        rectF.set(i8 + f + i9, ((i7 - i10) / 2) + i3 + i11, i8 + f + this.tagWidth + i9, i3 + ((i10 + i7) / 2) + i11);
        if (this.tagFillColor != 0) {
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.tagFillColor);
            RectF rectF2 = this.strokeRectF;
            int i12 = this.tagStrokeRadius;
            canvas.drawRoundRect(rectF2, i12, i12, paint);
        }
        Paint.Style style2 = this.tagStyle;
        if (style2 != null) {
            paint.setStyle(style2);
        }
        paint.setStrokeWidth(this.tagStrokeWidth);
        paint.setColor(this.tagStrokeColor);
        RectF rectF3 = this.strokeRectF;
        int i13 = this.tagStrokeRadius;
        canvas.drawRoundRect(rectF3, i13, i13, paint);
        paint.setStyle(style);
        paint.setStrokeWidth(strokeWidth);
        paint.setTextSize(this.tagTextSize);
        paint.setColor(this.tagTextColor);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        boolean isFakeBoldText = paint.isFakeBoldText();
        paint.setFakeBoldText(this.tagTextBold);
        if (this.textWithTopAndBottom) {
            f2 = ((i3 + (i7 / 2.0f)) - (fontMetrics.top / 2.0f)) - (fontMetrics.bottom / 2.0f);
            i6 = this.translationY;
        } else {
            f2 = ((i3 + (i7 / 2.0f)) - (fontMetrics.ascent / 2.0f)) - (fontMetrics.descent / 2.0f);
            i6 = this.translationY;
        }
        canvas.drawText(charSequence, i, i2, f + this.tagMarginLeft + this.tagStrokeWidth + this.tagPaddingHorizontal + this.translationX, f2 + i6, paint);
        paint.setFakeBoldText(isFakeBoldText);
        paint.setTextSize(textSize);
        paint.setColor(color);
    }

    public void rebuild(Builder builder) {
        if (builder == null) {
            builder = new Builder();
        }
        this.builder = builder;
        this.tagTextSize = builder.tagTextSize;
        this.tagTextColor = builder.tagTextColor;
        this.tagHeight = builder.tagHeight;
        this.tagLineSpacing = builder.tagLineSpacing;
        this.tagMarginRight = builder.tagMarginRight;
        this.tagMarginLeft = builder.tagMarginLeft;
        this.tagPaddingHorizontal = builder.tagPaddingHorizontal;
        this.tagStrokeRadius = builder.tagStrokeRadius;
        this.tagStrokeColor = builder.tagStrokeColor;
        this.tagStrokeWidth = builder.tagStrokeWidth;
        this.tagStyle = builder.tagStyle;
        this.translationY = builder.translationY;
        this.translationX = builder.translationX;
        this.tagTextBold = builder.tagTextBold;
        this.tagFillColor = builder.tagFillColor;
        this.textWithTopAndBottom = builder.textWithTopAndBottom;
    }

    public TagSpan(Builder builder) {
        this.strokeRectF = new RectF();
        this.tagTextBold = false;
        this.textWithTopAndBottom = false;
        rebuild(builder);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        float textSize = paint.getTextSize();
        paint.setTextSize(this.tagTextSize);
        int measureText = (int) paint.measureText(charSequence, i, i2);
        paint.setTextSize(textSize);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = -this.tagHeight;
            fontMetricsInt.bottom = 0;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = fontMetricsInt.ascent;
        }
        int i3 = (this.tagStrokeWidth * 2) + (this.tagPaddingHorizontal * 2) + measureText;
        this.tagWidth = i3;
        return this.tagMarginLeft + i3 + this.tagMarginRight;
    }

    public Builder getBuilder() {
        return this.builder;
    }

    public RectF getRect() {
        return this.strokeRectF;
    }
}
