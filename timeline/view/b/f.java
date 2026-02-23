package com.xunmeng.pinduoduo.timeline.view.b;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.aimi.android.common.util.BarUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.entity.PhotoSearchInfo;
import com.xunmeng.pinduoduo.timeline.view.b.f;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.j;
import java.nio.ByteBuffer;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f extends j implements q {
    public static boolean b;
    private final a h;
    private Bitmap i;
    private String j;
    private View k;
    private View l;
    private PhotoSearchInfo q;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.view.b.f$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 extends com.bumptech.glide.request.target.h<Bitmap> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f24992a;
        final /* synthetic */ PhotoSearchInfo b;
        final /* synthetic */ a c;
        final /* synthetic */ boolean d;

        AnonymousClass1(Activity activity, PhotoSearchInfo photoSearchInfo, a aVar, boolean z) {
            this.f24992a = activity;
            this.b = photoSearchInfo;
            this.c = aVar;
            this.d = z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void f(Bitmap bitmap, Activity activity, PhotoSearchInfo photoSearchInfo, a aVar, boolean z) {
            if (bitmap != null && !activity.isFinishing() && !f.b) {
                PLog.logI("PhotoBrowserSearchDialog", "show searchInfo=" + photoSearchInfo, "0");
                f fVar = new f(activity, aVar);
                com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.timeline.view.b.b_5");
                fVar.d(bitmap, photoSearchInfo);
                fVar.e(z);
                fVar.show();
            }
        }

        @Override // com.bumptech.glide.request.target.Target
        /* renamed from: e */
        public void onResourceReady(final Bitmap bitmap, com.bumptech.glide.request.a.e<? super Bitmap> eVar) {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.PXQ;
            final Activity activity = this.f24992a;
            final PhotoSearchInfo photoSearchInfo = this.b;
            final a aVar = this.c;
            final boolean z = this.d;
            threadPool.uiTask(threadBiz, "PhotoBrowserSearchDialog#ShowPhotoBrowserSearchDialog", new Runnable(bitmap, activity, photoSearchInfo, aVar, z) { // from class: com.xunmeng.pinduoduo.timeline.view.b.g

                /* renamed from: a  reason: collision with root package name */
                private final Bitmap f24993a;
                private final Activity b;
                private final PhotoSearchInfo c;
                private final f.a d;
                private final boolean e;

                @Override // java.lang.Runnable
                public void run() {
                    f.AnonymousClass1.f(this.f24993a, this.b, this.c, this.d, this.e);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24993a = bitmap;
                    this.b = activity;
                    this.c = photoSearchInfo;
                    this.d = aVar;
                    this.e = z;
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void b();

        void c(PhotoSearchInfo photoSearchInfo);
    }

    public void d(Bitmap bitmap, PhotoSearchInfo photoSearchInfo) {
        this.i = bitmap;
        this.q = photoSearchInfo;
        this.j = photoSearchInfo.getGoodsId();
    }

    public void e(boolean z) {
        if (z) {
            l.T(this.l, 0);
            l.T(this.k, 0);
            return;
        }
        l.T(this.l, 8);
        l.T(this.k, 8);
    }

    public f(Context context, a aVar) {
        super(context, R.layout.pdd_res_0x7f0c06ad);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.PopupDialog");
        this.h = aVar;
    }

    public static void g(Activity activity, PhotoSearchInfo photoSearchInfo, boolean z, a aVar) {
        if (!aa.a() && activity != null && !activity.isFinishing()) {
            int displayWidth = ScreenUtil.getDisplayWidth(activity);
            if (photoSearchInfo.getWidth() > 0 && photoSearchInfo.getHeight() > 0 && photoSearchInfo.getWidth() < displayWidth) {
                displayWidth = photoSearchInfo.getWidth();
            }
            String url = photoSearchInfo.getUrl();
            if (url == null) {
                url = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.social.common.util.e.a(activity).load(url).asBitmap().width(displayWidth).into(new AnonymousClass1(activity, photoSearchInfo, aVar, z));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.j
    public void I_() {
        super.I_();
        b = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.j
    public void a(Context context, int i) {
        super.a(context, i);
        View findViewById = findViewById(R.id.ll_root);
        View findViewById2 = findViewById(R.id.pdd_res_0x7f090f4d);
        View findViewById3 = findViewById(R.id.pdd_res_0x7f091783);
        this.k = findViewById(R.id.pdd_res_0x7f091b13);
        this.l = findViewById(R.id.pdd_res_0x7f0905ce);
        findViewById.setOnClickListener(this);
        findViewById2.setOnClickListener(this);
        findViewById3.setOnClickListener(this);
        this.k.setOnClickListener(this);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090f4d) {
            Bitmap bitmap = this.i;
            if (bitmap != null) {
                ByteBuffer allocate = ByteBuffer.allocate(bitmap.getByteCount());
                this.i.copyPixelsToBuffer(allocate);
                com.xunmeng.pinduoduo.image_search.api.a.c.b(getContext(), allocate, com.xunmeng.pinduoduo.image_search.api.a.c.a().setImageDimension(this.i.getWidth(), this.i.getHeight()).setSearchMet("pinxiaoquan").setSource("10164").setShowErrorToast(false));
            }
            a aVar = this.h;
            if (aVar != null) {
                aVar.b();
            }
        } else if (id == R.id.pdd_res_0x7f091783) {
            dismiss();
        } else if (id == R.id.ll_root) {
            dismiss();
        } else if (id == R.id.pdd_res_0x7f091b13) {
            a aVar2 = this.h;
            if (aVar2 != null) {
                aVar2.c(this.q);
            }
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.j
    public void c() {
        super.c();
        b = true;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        return r.b(this);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BarUtils.m(getWindow());
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.8f;
            }
            window.setGravity(80);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        r.a(this, view);
    }
}
