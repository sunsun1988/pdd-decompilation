package com.xunmeng.pinduoduo.login.util;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.AppCompatEditText;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.login.util.d;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class VerificationCodeEditText extends AppCompatEditText implements TextWatcher, d {
    private int b;
    private int c;
    private int d;
    private int e;
    private float f;
    private d.a g;
    private int h;
    private int i;
    private Paint j;
    private Paint k;
    private Paint l;
    private InputMethodManager m;

    public VerificationCodeEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setBottomLineHeight(int i) {
        this.f = i;
        postInvalidate();
    }

    static int a(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) l.P(context, "window");
        if (windowManager != null) {
            com.xunmeng.pinduoduo.aop_defensor.d.e(windowManager.getDefaultDisplay(), displayMetrics);
        }
        return displayMetrics.widthPixels;
    }

    private void n() {
        Paint paint = new Paint();
        this.j = paint;
        paint.setColor(p(17170445));
        this.k = new Paint();
        this.l = new Paint();
        this.k.setColor(this.d);
        this.l.setColor(this.e);
        this.k.setStrokeWidth(this.f);
        this.l.setStrokeWidth(this.f);
    }

    public void setFigures(int i) {
        this.b = i;
        postInvalidate();
    }

    public void setVerCodeMargin(int i) {
        this.c = i;
        postInvalidate();
    }

    public VerificationCodeEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.h = 0;
        this.i = 0;
        o(attributeSet);
        setBackgroundColor(ContextCompat.getColor(context, 17170445));
        n();
        setFocusableInTouchMode(true);
        this.m = (InputMethodManager) l.P(getContext(), "input_method");
        super.addTextChangedListener(this);
    }

    private void o(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.dr);
        this.b = obtainStyledAttributes.getInteger(3, 6);
        this.c = (int) obtainStyledAttributes.getDimension(5, 0.0f);
        this.d = obtainStyledAttributes.getColor(2, getCurrentTextColor());
        this.e = obtainStyledAttributes.getColor(1, p(17170432));
        this.f = obtainStyledAttributes.getDimension(0, ScreenUtil.dip2px(5.0f));
        obtainStyledAttributes.recycle();
        if (Build.VERSION.SDK_INT >= 17) {
            setLayoutDirection(0);
        }
    }

    private int p(int i) {
        return ContextCompat.getColor(getContext(), i);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        Editable text = getText();
        if (text != null) {
            this.h = text.length();
            postInvalidate();
            if (text.length() == this.b) {
                d.a aVar = this.g;
                if (aVar != null) {
                    aVar.c(text);
                    return;
                }
                return;
            }
            int length = text.length();
            int i = this.b;
            if (length > i) {
                text.delete(i, text.length());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Editable text = getText();
        if (text != null) {
            this.h = text.length();
        }
        postInvalidate();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Editable text = getText();
        if (text != null) {
            this.h = text.length();
            int paddingLeft = (this.i - getPaddingLeft()) - getPaddingRight();
            int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            for (int i = 0; i < this.b; i++) {
                canvas.save();
                canvas.restore();
            }
            String obj = text.toString();
            for (int i2 = 0; i2 < l.m(obj); i2++) {
                canvas.save();
                TextPaint paint = getPaint();
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setColor(getCurrentTextColor());
                Paint.FontMetrics fontMetrics = paint.getFontMetrics();
                float f = (((measuredHeight - fontMetrics.bottom) + fontMetrics.top) / 2.0f) - fontMetrics.top;
                canvas.drawText(String.valueOf(obj.charAt(i2)), (paddingLeft * i2) + (this.c * i2) + (paddingLeft / 2), f, paint);
                canvas.restore();
            }
            for (int i3 = 0; i3 < this.b; i3++) {
                canvas.save();
                float f2 = measuredHeight - (this.f / 2.0f);
                int i4 = (paddingLeft * i3) + (this.c * i3);
                int i5 = paddingLeft + i4;
                if (i3 < this.h) {
                    canvas.drawLine(i4, f2, i5, f2, this.k);
                } else {
                    canvas.drawLine(i4, f2, i5, f2, this.l);
                }
                canvas.restore();
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            size = a(getContext());
        }
        int i3 = this.c;
        int i4 = this.b;
        this.i = (size - (i3 * (i4 - 1))) / i4;
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != 1073741824) {
            size2 = this.i;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.widget.TextView, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Editable text = getText();
        if (text != null) {
            this.h = text.length();
            postInvalidate();
            d.a aVar = this.g;
            if (aVar != null) {
                aVar.b(text, i, i2, i3);
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            requestFocus();
            this.m.showSoftInput(this, 0);
            Editable text = getText();
            if (text != null) {
                setSelection(text.length());
            }
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBottomNormalColor(int i) {
        this.d = p(i);
        postInvalidate();
    }

    public void setBottomSelectedColor(int i) {
        this.d = p(i);
        postInvalidate();
    }

    @Override // android.widget.TextView
    public final void setCursorVisible(boolean z) {
        super.setCursorVisible(z);
    }

    public void setOnVerificationCodeChangedListener(d.a aVar) {
        this.g = aVar;
    }

    public void setSelectedBackgroundColor(int i) {
        postInvalidate();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
