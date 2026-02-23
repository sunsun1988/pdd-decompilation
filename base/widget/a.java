package com.xunmeng.pinduoduo.base.widget;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends MetricAffectingSpan {

    /* renamed from: a  reason: collision with root package name */
    private int f8686a;
    private WeakReference<Context> b;

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            int i = this.f8686a;
            if (i > 0) {
                textPaint.setTextSize(i);
            }
            Context context = this.b.get();
            AssetManager assetManager = null;
            if (context != null) {
                assetManager = context.getAssets();
            }
            if (assetManager != null) {
                try {
                    Typeface createFromAsset = Typeface.createFromAsset(assetManager, "iconfont/iconfont.ttf");
                    if (createFromAsset != null) {
                        textPaint.setTypeface(createFromAsset);
                    }
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        int i;
        if (textPaint != null && (i = this.f8686a) > 0) {
            textPaint.setTextSize(i);
        }
    }

    public a(Context context) {
        this.f8686a = -1;
        this.b = new WeakReference<>(context);
    }

    public a(Context context, int i) {
        this(context);
        this.f8686a = i;
    }
}
