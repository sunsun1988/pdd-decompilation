package com.xunmeng.pinduoduo.comment.widget;

import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment.widget.VideoEditFrameRangeView;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VideoEditClipView extends FrameLayout {
    private VideoEditFrameRangeView o;
    private LinearLayout p;
    private int q;
    private int r;
    private int s;
    private int t;
    private com.xunmeng.pinduoduo.comment_base.extension.d u;
    private int v;
    private int w;
    private com.xunmeng.pinduoduo.comment.utils.d x;
    private final PddHandler y;
    private final String z;

    public VideoEditClipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void A() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        this.p = linearLayout;
        linearLayout.setOrientation(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = getResources().getDimensionPixelOffset(R.dimen.pdd_res_0x7f0800f1);
        layoutParams.bottomMargin = getResources().getDimensionPixelOffset(R.dimen.pdd_res_0x7f0800f1);
        layoutParams.leftMargin = ScreenUtil.dip2px(10.0f);
        layoutParams.rightMargin = ScreenUtil.dip2px(10.0f);
        layoutParams.gravity = 17;
        this.p.setLayoutParams(layoutParams);
        addView(this.p);
    }

    public void a(final String str, long j) {
        this.q = 10;
        int displayWidth = ScreenUtil.getDisplayWidth(getContext()) - ScreenUtil.dip2px(60.0f);
        this.r = displayWidth;
        this.s = displayWidth / this.q;
        this.t = ScreenUtil.dip2px(45.0f);
        if (!TextUtils.isEmpty(str) && Build.VERSION.SDK_INT >= 17) {
            this.x = new com.xunmeng.pinduoduo.comment.utils.d(this.s, this.y, str, this.v, this.w, this.q);
            ThreadPool.getInstance().ioTask(ThreadBiz.Comment, "VideoEditClipView#initPicLayoutV2", new Runnable() { // from class: com.xunmeng.pinduoduo.comment.widget.VideoEditClipView.2
                @Override // java.lang.Runnable
                public void run() {
                    if (!TextUtils.isEmpty(str)) {
                        VideoEditClipView.this.x.l();
                    }
                }
            });
            return;
        }
        this.x = new com.xunmeng.pinduoduo.comment.utils.d(this.s, this.t, this.y);
        ThreadPool.getInstance().ioTask(ThreadBiz.Comment, "VideoEditClipView#initPicLayout", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.comment.widget.a

            /* renamed from: a  reason: collision with root package name */
            private final VideoEditClipView f13758a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f13758a.h(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13758a = this;
                this.b = str;
            }
        });
    }

    public void b() {
        this.x.j();
    }

    public void c() {
        this.x.k();
    }

    public void d(long j, int i, int i2, final VideoEditFrameRangeView.a aVar) {
        VideoEditFrameRangeView videoEditFrameRangeView = new VideoEditFrameRangeView(getContext(), j, i, i2, new VideoEditFrameRangeView.a() { // from class: com.xunmeng.pinduoduo.comment.widget.VideoEditClipView.3
            @Override // com.xunmeng.pinduoduo.comment.widget.VideoEditFrameRangeView.a
            public void b(float f, float f2, String str) {
                VideoEditClipView.this.v = (int) f;
                VideoEditClipView.this.w = (int) f2;
                VideoEditFrameRangeView.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.b(f, f2, str);
                }
            }

            @Override // com.xunmeng.pinduoduo.comment.widget.VideoEditFrameRangeView.a
            public void c() {
                VideoEditFrameRangeView.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.c();
                }
            }

            @Override // com.xunmeng.pinduoduo.comment.widget.VideoEditFrameRangeView.a
            public void d(boolean z, float f, float f2, String str) {
                VideoEditClipView.this.v = (int) f;
                VideoEditClipView.this.w = (int) f2;
                VideoEditFrameRangeView.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.d(z, f, f2, str);
                }
            }

            @Override // com.xunmeng.pinduoduo.comment.widget.VideoEditFrameRangeView.a
            public void e() {
                VideoEditFrameRangeView.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.e();
                }
            }

            @Override // com.xunmeng.pinduoduo.comment.widget.VideoEditFrameRangeView.a
            public void f(float f) {
                VideoEditFrameRangeView.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.f(f);
                }
            }

            @Override // com.xunmeng.pinduoduo.comment.widget.VideoEditFrameRangeView.a
            public void g() {
                VideoEditFrameRangeView.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.g();
                }
            }
        });
        this.o = videoEditFrameRangeView;
        addView(videoEditFrameRangeView);
    }

    public void e() {
        if (!TextUtils.isEmpty(this.z)) {
            if (com.xunmeng.pinduoduo.comment.utils.a.p()) {
                com.xunmeng.pinduoduo.comment_base.c.e.m(this.z);
            } else {
                StorageApi.h(new File(this.z), "com.xunmeng.pinduoduo.comment.widget.VideoEditClipView");
            }
        }
        this.x.i();
    }

    public void f() {
        VideoEditFrameRangeView videoEditFrameRangeView = this.o;
        if (videoEditFrameRangeView != null) {
            videoEditFrameRangeView.c();
        }
    }

    public void g() {
        VideoEditFrameRangeView videoEditFrameRangeView = this.o;
        if (videoEditFrameRangeView != null) {
            videoEditFrameRangeView.d();
        }
    }

    public void setVideoPlayProgress(float f) {
        VideoEditFrameRangeView videoEditFrameRangeView = this.o;
        if (videoEditFrameRangeView != null) {
            videoEditFrameRangeView.setVideoPlayProgress(f);
        }
    }

    public VideoEditClipView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.w = -1;
        this.y = ThreadPool.getInstance().newMainHandler(ThreadBiz.Comment, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.comment.widget.VideoEditClipView.1
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                if (message.what == 0) {
                    Object obj = message.obj;
                    if (obj instanceof com.xunmeng.pinduoduo.comment_base.extension.d) {
                        VideoEditClipView.this.u = (com.xunmeng.pinduoduo.comment_base.extension.d) obj;
                        RoundedImageView roundedImageView = new RoundedImageView(VideoEditClipView.this.getContext());
                        roundedImageView.setImageBitmap(com.xunmeng.pinduoduo.sensitive_api.c.o(VideoEditClipView.this.u.f13778a, null));
                        roundedImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                        if (VideoEditClipView.this.u.c) {
                            roundedImageView.setCornerRadius(ScreenUtil.dip2px(2.0f), 0.0f, ScreenUtil.dip2px(2.0f), 0.0f);
                        } else if (VideoEditClipView.this.u.d) {
                            roundedImageView.setCornerRadius(0.0f, ScreenUtil.dip2px(2.0f), 0.0f, ScreenUtil.dip2px(2.0f));
                        }
                        VideoEditClipView.this.p.addView(roundedImageView, new LinearLayout.LayoutParams(-2, -1));
                    }
                }
            }
        });
        this.z = com.xunmeng.pinduoduo.comment_base.c.e.a();
        A();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.x.e(str, this.v, this.w, this.q);
        }
    }

    public int getEndPos() {
        return this.w;
    }

    public int getStartPos() {
        return this.v;
    }
}
