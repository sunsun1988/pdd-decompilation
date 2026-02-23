package com.xunmeng.pinduoduo.ui.span;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.arch.lifecycle.f;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RectShape;
import android.graphics.drawable.shapes.Shape;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.util.x;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class GlideCenterImageSpan extends ReplacementSpan implements f, com.xunmeng.pinduoduo.ui.span.a {
    private WeakReference<TextView> attachedView;
    private Drawable emptyDrawable;
    private View.OnClickListener mOnClickSpan;
    private BitmapDrawable normalDrawable;
    private BitmapDrawable pressDrawable;
    private a info = new a();
    private boolean isPressedState = false;
    private boolean abFix = AbTest.instance().isFlowControl("base_ui_fix_scale_type_5660", true);

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {
        public boolean f;
        public String g;
        public String h;

        /* renamed from: a  reason: collision with root package name */
        public int f25112a = 0;
        public int b = 0;
        public int c = 0;
        public int d = 0;
        public int e = 0;
        public int i = 0;

        public a j(a aVar) {
            if (aVar == null) {
                return this;
            }
            this.f25112a = aVar.f25112a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = aVar.h;
            this.i = aVar.i;
            return this;
        }

        public a k(int i) {
            this.f25112a = i;
            return this;
        }

        public a l(int i) {
            this.b = i;
            return this;
        }

        public a m(boolean z) {
            this.f = z;
            return this;
        }

        public a n(String str) {
            this.g = str;
            return this;
        }

        public a o(String str) {
            this.h = str;
            return this;
        }

        public a p(int i) {
            this.c = i;
            return this;
        }

        public a q(int i) {
            this.d = i;
            return this;
        }

        public a r(int i) {
            this.e = i;
            return this;
        }

        public a s(int i) {
            this.i = i;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createDrawable(Bitmap bitmap, View view) {
        BitmapDrawable bitmapDrawable = this.normalDrawable;
        if (bitmapDrawable != null && bitmapDrawable.getBitmap() != null) {
            this.normalDrawable.getBitmap().recycle();
        }
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(view.getResources(), bitmap);
        this.normalDrawable = bitmapDrawable2;
        bitmapDrawable2.setBounds(0, 0, bitmapDrawable2.getIntrinsicWidth(), this.normalDrawable.getIntrinsicHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createPressedDrawable(Bitmap bitmap, View view) {
        BitmapDrawable bitmapDrawable = this.pressDrawable;
        if (bitmapDrawable != null && bitmapDrawable.getBitmap() != null) {
            this.pressDrawable.getBitmap().recycle();
        }
        BitmapDrawable bitmapDrawable2 = new BitmapDrawable(view.getResources(), bitmap);
        this.pressDrawable = bitmapDrawable2;
        bitmapDrawable2.setBounds(0, 0, bitmapDrawable2.getIntrinsicWidth(), this.pressDrawable.getIntrinsicHeight());
    }

    private Drawable getDrawable() {
        if (this.isPressedState) {
            BitmapDrawable bitmapDrawable = this.pressDrawable;
            if (bitmapDrawable != null) {
                return bitmapDrawable;
            }
            return this.normalDrawable;
        }
        BitmapDrawable bitmapDrawable2 = this.normalDrawable;
        if (bitmapDrawable2 == null) {
            return this.emptyDrawable;
        }
        return bitmapDrawable2;
    }

    @Override // com.xunmeng.pinduoduo.ui.span.a
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.mOnClickSpan;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public void setMargin(int i, int i2) {
        this.info.q(i).r(i2);
    }

    public void setTransY(int i) {
        this.info.p(i);
    }

    public GlideCenterImageSpan(TextView textView, a aVar, View.OnClickListener onClickListener) {
        Shape rectShape;
        this.attachedView = new WeakReference<>(textView);
        this.mOnClickSpan = onClickListener;
        if (aVar != null && textView != null && aVar.b > 0 && aVar.f25112a > 0) {
            this.info.j(aVar);
            if (aVar.f) {
                rectShape = new OvalShape();
            } else {
                rectShape = new RectShape();
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(rectShape);
            shapeDrawable.getPaint().setColor(this.info.i);
            shapeDrawable.setBounds(0, 0, aVar.f25112a, aVar.b);
            this.emptyDrawable = shapeDrawable;
            loadBitmap(textView.getContext(), aVar.g, aVar.f25112a, aVar.b, aVar.f);
            loadBitmap(textView.getContext(), aVar.h, aVar.f25112a, aVar.b, aVar.f);
            if (aVar.h != null || onClickListener != null) {
                textView.setMovementMethod(b.a());
            }
            Context context = textView.getContext();
            if ((context instanceof FragmentActivity) && onClickListener != null && isEnableLeakFix()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075sp", "0");
                ((FragmentActivity) context).getLifecycle().a(this);
                return;
            }
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075so", "0");
    }

    private boolean isEnableLeakFix() {
        return AbTest.instance().isFlowControl("base_ui_span_fix_leak_6020", true);
    }

    private void loadBitmap(final Context context, final String str, int i, int i2, boolean z) {
        if (!TextUtils.isEmpty(str) && x.a(context) && i > 0 && i2 > 0) {
            GlideUtils.Builder diskCacheStrategy = GlideUtils.with(context).load(str).override(i, i2).asBitmap().diskCacheStrategy(DiskCacheStrategy.SOURCE);
            if (this.abFix) {
                diskCacheStrategy.fitCenter();
            } else {
                diskCacheStrategy.centerCrop();
            }
            if (z) {
                diskCacheStrategy.transform(new com.xunmeng.pinduoduo.glide.a(context, ScreenUtil.dip2px(0.5f), -1));
            }
            diskCacheStrategy.into(new EmptyTarget<Bitmap>() { // from class: com.xunmeng.pinduoduo.ui.span.GlideCenterImageSpan.1
                @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                /* renamed from: d */
                public void onResourceReady(Bitmap bitmap) {
                    if (!x.a(context)) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00075sl", "0");
                    } else if (bitmap != null && !bitmap.isRecycled()) {
                        TextView textView = (TextView) GlideCenterImageSpan.this.attachedView.get();
                        if (textView == null) {
                            Logger.logE(com.pushsdk.a.d, "\u0005\u00075sv", "0");
                            return;
                        }
                        Logger.logI("GlideCenterImageSpan", "url is %s", "0", str);
                        if (TextUtils.equals(GlideCenterImageSpan.this.info.g, str)) {
                            GlideCenterImageSpan.this.createDrawable(bitmap, textView);
                            textView.postInvalidate();
                        } else if (TextUtils.equals(GlideCenterImageSpan.this.info.h, str)) {
                            GlideCenterImageSpan.this.createPressedDrawable(bitmap, textView);
                        }
                    } else {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00075su", "0");
                    }
                }
            });
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private void onHostPageDestroy() {
        if (isEnableLeakFix()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075t4", "0");
            this.mOnClickSpan = null;
        }
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Bitmap bitmap;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        if ((drawable instanceof BitmapDrawable) && ((bitmap = ((BitmapDrawable) drawable).getBitmap()) == null || bitmap.isRecycled())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075sr", "0");
            return;
        }
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f2 = i4;
        float f3 = (((((fontMetrics.ascent + f2) + fontMetrics.descent) + f2) / 2.0f) - (drawable.getBounds().bottom / 2.0f)) + this.info.c;
        float f4 = f3 - ((f3 - ((((((fontMetrics.bottom + f2) + fontMetrics.top) + f2) / 2.0f) - (drawable.getBounds().bottom / 2.0f)) + this.info.c)) / 2.0f);
        canvas.save();
        canvas.translate(f + this.info.d, f4);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        int i3;
        int i4;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            i3 = this.info.f25112a + this.info.d;
            i4 = this.info.e;
        } else {
            Rect bounds = drawable.getBounds();
            if (fontMetricsInt != null) {
                fontMetricsInt.ascent = -bounds.bottom;
                fontMetricsInt.descent = 0;
                fontMetricsInt.top = fontMetricsInt.ascent;
                fontMetricsInt.bottom = 0;
            }
            i3 = bounds.right + this.info.d;
            i4 = this.info.e;
        }
        return i3 + i4;
    }

    @Override // com.xunmeng.pinduoduo.ui.span.a
    public void pressStateChange(boolean z) {
        this.isPressedState = z;
    }
}
