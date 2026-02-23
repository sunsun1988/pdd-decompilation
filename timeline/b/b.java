package com.xunmeng.pinduoduo.timeline.b;

import android.graphics.Bitmap;
import android.support.v4.app.Fragment;
import android.widget.ImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b implements Runnable {
    private final WeakReference<Bitmap> b;
    private final WeakReference<Fragment> c;
    private final WeakReference<ImageView> d;
    private float e;
    private float f;
    private a g;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(Bitmap bitmap);
    }

    public b(Bitmap bitmap, Fragment fragment, ImageView imageView, float f, float f2) {
        this(bitmap, fragment, imageView, f, f2, null);
    }

    private boolean i() {
        Fragment fragment = this.c.get();
        if (fragment != null && fragment.isAdded() && !com.xunmeng.pinduoduo.util.a.c(fragment.getContext())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(Bitmap bitmap) {
        ImageView imageView = this.d.get();
        if (imageView != null && h(bitmap)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000759v", "0");
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setImageBitmap(bitmap);
            a aVar = this.g;
            if (aVar != null) {
                aVar.a(bitmap);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Bitmap bitmap = this.b.get();
            Fragment fragment = this.c.get();
            if (h(bitmap)) {
                PLog.logI("AddFriendUnlockBlurTask", "blurUnlock pre,scale=" + this.e + ",radius=" + this.f, "0");
                Bitmap b = com.xunmeng.pinduoduo.util.o.b(fragment.getContext(), bitmap, this.e, this.f);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000758s", "0");
                if (b != null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000758t", "0");
                    final Bitmap createBitmap = Bitmap.createBitmap(b, 0, 0, b.getWidth(), b.getHeight());
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000758U", "0");
                    if (i()) {
                        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "AddFriendUnlockBlurTask#blurUnlockBackgroundAfter", new Runnable(this, createBitmap) { // from class: com.xunmeng.pinduoduo.timeline.b.c

                            /* renamed from: a  reason: collision with root package name */
                            private final b f22974a;
                            private final Bitmap b;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f22974a.a(this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f22974a = this;
                                this.b = createBitmap;
                            }
                        });
                    }
                }
            } else {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000758Y", "0");
            }
        } catch (Exception e) {
            PLog.e("AddFriendUnlockBlurTask", e);
        }
    }

    public b(Bitmap bitmap, Fragment fragment, ImageView imageView, float f, float f2, a aVar) {
        this.b = new WeakReference<>(bitmap);
        this.c = new WeakReference<>(fragment);
        this.d = new WeakReference<>(imageView);
        this.e = f;
        this.f = f2;
        this.g = aVar;
    }

    private boolean h(Bitmap bitmap) {
        if (i() && bitmap != null && !bitmap.isRecycled()) {
            return true;
        }
        return false;
    }
}
