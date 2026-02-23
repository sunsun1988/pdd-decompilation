package com.xunmeng.pinduoduo.goods.util.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface d {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a(Bitmap bitmap);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b implements a {
        WeakReference<ImageView> b;

        @Override // com.xunmeng.pinduoduo.goods.util.a.d.a
        public void a(Bitmap bitmap) {
            ImageView imageView = this.b.get();
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
        }

        public b(ImageView imageView) {
            this.b = new WeakReference<>(imageView);
        }
    }

    void c(a aVar);

    void d(a aVar);

    void e(Context context, String str);
}
