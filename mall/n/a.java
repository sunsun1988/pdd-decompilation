package com.xunmeng.pinduoduo.mall.n;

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
/* loaded from: classes5.dex */
public class a extends c {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<TextView> f17801a;
    public LevelListDrawable b;
    private String i;
    private Drawable j;
    private final AtomicBoolean k;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.n.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0726a {

        /* renamed from: a  reason: collision with root package name */
        public int f17803a = 17170445;
        public String b;
        public int c;
        public int d;
        public int e;
        public int f;

        public a m(TextView textView) {
            return new a(textView, this);
        }

        public C0726a g(int i) {
            this.f17803a = i;
            return this;
        }

        public C0726a h(String str) {
            this.b = str;
            return this;
        }

        public C0726a i(int i) {
            this.c = i;
            return this;
        }

        public C0726a j(int i) {
            this.d = i;
            return this;
        }

        public C0726a k(int i) {
            this.e = i;
            return this;
        }

        public C0726a l(int i) {
            this.f = i;
            return this;
        }
    }

    public a(TextView textView, C0726a c0726a) {
        this(textView, c0726a.f17803a, c0726a.b, c0726a.c, c0726a.d, c0726a.e, c0726a.f);
    }

    @Override // com.xunmeng.pinduoduo.mall.n.c, android.text.style.ImageSpan, android.text.style.DynamicDrawableSpan
    public Drawable getDrawable() {
        if (this.j == null) {
            Drawable drawable = super.getDrawable();
            this.j = drawable;
            if (drawable != null) {
                this.b.setBounds(0, 0, this.c, this.d);
                this.b.addLevel(0, 1, this.j);
            }
        }
        TextView textView = this.f17801a.get();
        if (this.k.compareAndSet(false, true) && textView != null && !TextUtils.isEmpty(this.i)) {
            GlideUtils.with(textView.getContext()).load(this.i).asBitmap().fitCenter().into(new com.bumptech.glide.request.target.h<Bitmap>(this.c, this.d) { // from class: com.xunmeng.pinduoduo.mall.n.a.1
                @Override // com.bumptech.glide.request.target.Target
                /* renamed from: b */
                public void onResourceReady(Bitmap bitmap, com.bumptech.glide.request.a.e<? super Bitmap> eVar) {
                    if (a.this.b.getLevel() >= 2) {
                        return;
                    }
                    a.this.b.addLevel(1, 2, new BitmapDrawable(bitmap));
                    a.this.b.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
                    a.this.b.setLevel(2);
                    TextView textView2 = a.this.f17801a.get();
                    if (textView2 != null) {
                        textView2.invalidate();
                    }
                }
            });
        }
        return this.b;
    }

    public a(TextView textView, int i, String str, int i2, int i3, int i4, int i5) {
        super(textView.getContext(), i, i2, i3, i4, i5);
        this.b = new LevelListDrawable();
        this.k = new AtomicBoolean(false);
        this.f17801a = new WeakReference<>(textView);
        this.i = str;
    }
}
