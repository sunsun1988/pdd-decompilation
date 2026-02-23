package com.xunmeng.pinduoduo.wallet.common.widget.span;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.arch.lifecycle.f;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.wallet.common.widget.h;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class TouchableImageSpan extends h implements f, c {
    private final e coreImpl;
    private final boolean displayText;
    private final int[] iconColorList;
    private final boolean isBoldText;
    private boolean isPressed;
    private final boolean keepOriginTextStyle;
    private final Context mContext;
    private Drawable normalDrawable;
    private com.xunmeng.pinduoduo.wallet.common.base.a.a onClickListener;
    private Drawable pressedDrawable;
    private final int resourceId;
    private final String resourceText;
    private final int[] textColorList;
    private final int textLeftMargin;
    private final int textOffsetY;
    private TextPaint textPaint;
    private Integer textWidth;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f25704a;
        public final int[] b = {-10987173, -15395562};
        public final int[] c = {-10987173, -15395562};
        public boolean d = false;
        public boolean e = false;
        public int f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;
        public com.xunmeng.pinduoduo.wallet.common.base.a.a l;
        public int m;
        public int n;
        public String o;

        public a q(int i, int i2) {
            int[] iArr = this.b;
            iArr[0] = i;
            iArr[1] = i2;
            return this;
        }

        public a r(int i, int i2) {
            int[] iArr = this.c;
            iArr[0] = i;
            iArr[1] = i2;
            return this;
        }

        public a z(int i, int i2) {
            this.j = i;
            this.k = i2;
            return this;
        }

        public a A(com.xunmeng.pinduoduo.wallet.common.base.a.a aVar) {
            this.l = aVar;
            return this;
        }

        public a B(String str) {
            this.o = str;
            return this;
        }

        public a p(String str) {
            this.f25704a = str;
            return this;
        }

        public a s(boolean z) {
            this.d = z;
            return this;
        }

        public a t(boolean z) {
            this.e = z;
            return this;
        }

        public a u(int i) {
            this.g = i;
            return this;
        }

        public a v(int i) {
            this.h = i;
            return this;
        }

        public a w(int i) {
            this.f = i;
            return this;
        }

        public a x(int i) {
            this.n = i;
            return this;
        }

        public a y(int i) {
            this.i = i;
            return this;
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.h, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int b;
        int b2;
        Integer num = this.textWidth;
        if (num == null) {
            b = 0;
        } else {
            b = p.b(num);
        }
        super.draw(canvas, charSequence, i, i2, f + b + this.textLeftMargin, i3, i4, i5, paint);
        TextPaint textPaint = this.textPaint;
        if (textPaint != null && this.displayText) {
            if (!this.keepOriginTextStyle) {
                if (this.isPressed) {
                    b2 = l.b(this.textColorList, 1);
                } else {
                    b2 = l.b(this.textColorList, 0);
                }
                textPaint.setColor(b2);
                this.textPaint.setFakeBoldText(this.isBoldText);
            }
            canvas.drawText(this.resourceText, f + this.textLeftMargin, i4 + this.textOffsetY, this.textPaint);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public TouchableImageSpan(android.content.Context r10, com.xunmeng.pinduoduo.wallet.common.widget.span.TouchableImageSpan.a r11) {
        /*
            r9 = this;
            int r2 = r11.i
            int r0 = r11.j
            r8 = 0
            if (r0 <= 0) goto L10
            int r0 = r11.j
            float r0 = (float) r0
            int r0 = com.xunmeng.pinduoduo.basekit.util.ScreenUtil.dip2px(r0)
            r3 = r0
            goto L11
        L10:
            r3 = 0
        L11:
            int r0 = r11.k
            if (r0 <= 0) goto L1e
            int r0 = r11.k
            float r0 = (float) r0
            int r0 = com.xunmeng.pinduoduo.basekit.util.ScreenUtil.dip2px(r0)
            r4 = r0
            goto L1f
        L1e:
            r4 = 0
        L1f:
            int r5 = r11.f
            int r6 = r11.h
            int r7 = r11.n
            r0 = r9
            r1 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r9.isPressed = r8
            com.xunmeng.pinduoduo.wallet.common.widget.span.e r0 = new com.xunmeng.pinduoduo.wallet.common.widget.span.e
            r0.<init>()
            r9.coreImpl = r0
            r9.mContext = r10
            int r10 = r11.i
            r9.resourceId = r10
            java.lang.String r10 = r11.f25704a
            r9.resourceText = r10
            int r0 = r11.g
            r9.textLeftMargin = r0
            int[] r0 = r11.b
            r9.textColorList = r0
            int[] r0 = r11.c
            r9.iconColorList = r0
            boolean r0 = r11.d
            r9.isBoldText = r0
            boolean r0 = r11.e
            r9.keepOriginTextStyle = r0
            int r0 = r11.m
            r9.textOffsetY = r0
            com.xunmeng.pinduoduo.wallet.common.base.a.a r11 = r11.l
            r9.onClickListener = r11
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            r10 = r10 ^ 1
            r9.displayText = r10
            com.xunmeng.pinduoduo.wallet.common.base.a.a r10 = r9.onClickListener
            if (r10 == 0) goto L6c
            android.arch.lifecycle.Lifecycle r10 = r10.getLifecycle()
            r10.a(r9)
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.wallet.common.widget.span.TouchableImageSpan.<init>(android.content.Context, com.xunmeng.pinduoduo.wallet.common.widget.span.TouchableImageSpan$a):void");
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.h, android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        Drawable drawable;
        int intrinsicWidth;
        int intrinsicHeight;
        int intrinsicWidth2;
        int intrinsicHeight2;
        if (this.normalDrawable == null && this.resourceId != 0) {
            try {
                Drawable drawable2 = this.mContext.getResources().getDrawable(this.resourceId);
                this.normalDrawable = drawable2;
                if (this.imageWidthInPx > 0) {
                    intrinsicWidth2 = this.imageWidthInPx;
                } else {
                    intrinsicWidth2 = this.normalDrawable.getIntrinsicWidth();
                }
                if (this.imageHeightInPx > 0) {
                    intrinsicHeight2 = this.imageHeightInPx;
                } else {
                    intrinsicHeight2 = this.normalDrawable.getIntrinsicHeight();
                }
                drawable2.setBounds(0, 0, intrinsicWidth2, intrinsicHeight2);
            } catch (Exception e) {
                Logger.e("DDPay.TouchableImageSpan", e);
            }
        }
        if (this.pressedDrawable == null && (drawable = super.getDrawable()) != null) {
            Drawable a2 = com.xunmeng.pinduoduo.wallet.common.util.d.a(drawable, l.b(this.iconColorList, 1));
            this.pressedDrawable = a2;
            if (this.imageWidthInPx > 0) {
                intrinsicWidth = this.imageWidthInPx;
            } else {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (this.imageHeightInPx > 0) {
                intrinsicHeight = this.imageHeightInPx;
            } else {
                intrinsicHeight = drawable.getIntrinsicHeight();
            }
            a2.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        }
        if (this.isPressed) {
            return this.pressedDrawable;
        }
        return this.normalDrawable;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.h, android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        TextPaint textPaint;
        if (this.textPaint == null && (paint instanceof TextPaint)) {
            this.textPaint = (TextPaint) paint;
        }
        if (this.textWidth == null) {
            if (this.displayText && (textPaint = this.textPaint) != null) {
                this.textWidth = Integer.valueOf((int) textPaint.measureText(this.resourceText));
            } else {
                this.textWidth = 0;
            }
        }
        return super.getSize(paint, charSequence, i, i2, fontMetricsInt) + p.b(this.textWidth) + this.textLeftMargin;
    }

    public void onClick(View view) {
        com.xunmeng.pinduoduo.wallet.common.base.a.a aVar = this.onClickListener;
        if (aVar != null) {
            aVar.onClick(view);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        com.xunmeng.pinduoduo.wallet.common.base.a.a aVar = this.onClickListener;
        if (aVar != null) {
            aVar.getLifecycle().b(this);
        }
        this.onClickListener = null;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.span.c
    public boolean onTouch(View view, MotionEvent motionEvent) {
        this.isPressed = this.coreImpl.onTouch(view, motionEvent);
        if (!this.coreImpl.f25706a && motionEvent.getAction() == 1) {
            onClick(view);
        }
        return this.isPressed;
    }

    public TouchableImageSpan(a aVar) {
        this(NewBaseApplication.getContext(), aVar);
    }
}
