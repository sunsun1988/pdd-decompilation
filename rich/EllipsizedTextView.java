package com.xunmeng.pinduoduo.rich;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.support.v7.widget.AppCompatTextView;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class EllipsizedTextView extends AppCompatTextView {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f19927a;
    private int b;
    private int d;

    public EllipsizedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void e(CharSequence charSequence, TextView.BufferType bufferType) {
        int paddingLeft;
        int paddingRight;
        float ellipsizedWidth;
        if (charSequence == null) {
            charSequence = com.pushsdk.a.d;
        }
        int i = this.b;
        if (i == 0) {
            paddingLeft = getWidth() - getPaddingLeft();
            paddingRight = getPaddingRight();
        } else {
            paddingLeft = i - getPaddingLeft();
            paddingRight = getPaddingRight();
        }
        int i2 = paddingLeft - paddingRight;
        if (i2 <= 0) {
            super.setText(charSequence, bufferType);
            return;
        }
        StaticLayout f = f(charSequence, i2);
        if (f.getLineCount() >= this.d) {
            float f2 = 0.0f;
            int i3 = 0;
            while (true) {
                int i4 = this.d;
                if (i3 < i4) {
                    if (i3 < i4 - 1) {
                        ellipsizedWidth = f.getLineWidth(i3);
                    } else {
                        ellipsizedWidth = f.getEllipsizedWidth();
                    }
                    f2 += ellipsizedWidth;
                    i3++;
                } else {
                    super.setText(TextUtils.ellipsize(charSequence, getPaint(), f2, TextUtils.TruncateAt.END), bufferType);
                    return;
                }
            }
        } else {
            super.setText(charSequence, bufferType);
        }
    }

    private StaticLayout f(CharSequence charSequence, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new StaticLayout(charSequence, getPaint(), i, Layout.Alignment.ALIGN_NORMAL, getLineSpacingMultiplier(), getLineSpacingExtra(), false);
        }
        return new StaticLayout(charSequence, getPaint(), i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        int i = this.d;
        if (i <= 100 && i > 0 && this.f19927a) {
            e(charSequence, bufferType);
        } else {
            super.setText(charSequence, bufferType);
        }
    }

    public EllipsizedTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f19927a = AbTest.instance().isFlowControl("ab_rich_enable_ellipsize_5490", true);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{16843091}, i, 0);
        this.d = obtainStyledAttributes.getInteger(0, Integer.MAX_VALUE);
        obtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        super.setMaxLines(i);
        this.d = i;
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        this.b = i;
    }
}
