package com.xunmeng.pinduoduo.lego.v8.view;

import android.content.Context;
import android.graphics.Typeface;
import android.support.v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class IconFontTextView extends AppCompatTextView {

    /* renamed from: a  reason: collision with root package name */
    private static Typeface f16950a;

    public IconFontTextView(Context context) {
        this(context, null);
    }

    public IconFontTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IconFontTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        try {
            if (f16950a == null) {
                f16950a = com.xunmeng.pinduoduo.lego.dependency.a.g().c(context);
            }
            Typeface typeface = f16950a;
            if (typeface != null) {
                setTypeface(typeface);
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }
}
