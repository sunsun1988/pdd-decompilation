package com.xunmeng.pinduoduo.wallet.common.widget;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LevelListDrawable;
import android.text.TextUtils;
import android.widget.TextView;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g extends h {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<TextView> f25682a;
    public LevelListDrawable b;
    private String c;
    private Drawable d;
    private final AtomicBoolean e;

    public g(TextView textView, int i, String str, int i2, int i3, int i4, int i5, boolean z) {
        super(textView.getContext(), i, i2, i3, i4, i5, 0);
        this.b = new LevelListDrawable();
        this.e = new AtomicBoolean(false);
        this.f25682a = new WeakReference<>(textView);
        this.c = str;
        this.tryVerticalCenter = z;
    }

    public g(TextView textView, a aVar) {
        this(textView, aVar.f25684a, aVar.b, aVar.c, aVar.d, aVar.e, aVar.f, aVar.h);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.h, android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        if (this.d == null) {
            Drawable drawable = super.getDrawable();
            this.d = drawable;
            if (drawable != null) {
                this.b.setBounds(0, 0, this.imageWidthInPx, this.imageHeightInPx);
                this.b.addLevel(0, 1, this.d);
            }
        }
        TextView textView = this.f25682a.get();
        if (this.e.compareAndSet(false, true) && textView != null && !TextUtils.isEmpty(this.c)) {
            GlideUtils.with(textView.getContext()).load(this.c).asBitmap().fitCenter().into(new com.bumptech.glide.request.target.h<Bitmap>(this.imageWidthInPx, this.imageHeightInPx) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.g.1
                @Override // com.bumptech.glide.request.target.Target
                /* renamed from: b */
                public void onResourceReady(Bitmap bitmap, com.bumptech.glide.request.a.e<? super Bitmap> eVar) {
                    if (g.this.b.getLevel() >= 2) {
                        return;
                    }
                    g.this.b.addLevel(1, 2, new BitmapDrawable(bitmap));
                    g.this.b.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
                    g.this.b.setLevel(2);
                    TextView textView2 = g.this.f25682a.get();
                    if (textView2 != null) {
                        textView2.invalidate();
                    }
                }
            });
        }
        return this.b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f25684a;
        public String b;
        public int c;
        public int d;
        public int e;
        public int f;
        public String g;
        public boolean h;

        public a i(int i) {
            this.f25684a = i;
            return this;
        }

        public a j(String str) {
            this.b = str;
            return this;
        }

        public a k(int i) {
            this.c = i;
            return this;
        }

        public a l(int i) {
            this.d = i;
            return this;
        }

        public a m(int i) {
            this.e = i;
            return this;
        }

        public a n(int i) {
            this.f = i;
            return this;
        }

        public a o(String str) {
            this.g = str;
            return this;
        }
    }
}
