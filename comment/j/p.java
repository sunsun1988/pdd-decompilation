package com.xunmeng.pinduoduo.comment.j;

import android.app.Activity;
import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment.camera_video.t;
import com.xunmeng.pinduoduo.comment.model.CommentCameraViewModel;
import com.xunmeng.pinduoduo.comment.view.TabItemView;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public Activity f13610a;
    public Context b;
    public View c;
    public ImageView d;
    public boolean e;
    private TabItemView l;
    private TabItemView m;
    private TabItemView n;
    private int p;
    private a q;
    private CommentCameraViewModel r;
    private final List<TabItemView> o = new ArrayList();
    private boolean s = com.xunmeng.pinduoduo.comment.utils.a.o();

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void aJ(int i, boolean z, int i2);
    }

    private void t() {
        int i;
        int i2;
        this.o.add(this.l);
        if (this.r.b().e().takePicture) {
            this.o.add(this.m);
        }
        if (this.r.b().e().takeVideo) {
            this.o.add(this.n);
        }
        if (this.r.b().e().mFromComment && this.r.b().e().mSelectType == 1) {
            this.r.b().e().selectCount = 1;
        }
        TabItemView tabItemView = this.l;
        int i3 = 0;
        if (this.o.contains(tabItemView)) {
            i = 0;
        } else {
            i = 8;
        }
        tabItemView.setVisibility(i);
        TabItemView tabItemView2 = this.m;
        if (this.o.contains(tabItemView2)) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        tabItemView2.setVisibility(i2);
        TabItemView tabItemView3 = this.n;
        if (!this.o.contains(tabItemView3)) {
            i3 = 8;
        }
        tabItemView3.setVisibility(i3);
    }

    private void u() {
        this.p = this.r.b().e().mSelectType;
    }

    private void v() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.o) == 3) {
            TabItemView tabItemView = (TabItemView) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, 1);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) tabItemView.getLayoutParams();
            layoutParams.startToEnd = R.id.pdd_res_0x7f09160e;
            layoutParams.endToStart = R.id.pdd_res_0x7f09160e;
            tabItemView.setLayoutParams(layoutParams);
        }
        x();
    }

    private void x() {
        ViewGroup viewGroup;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.o) != 3 || (viewGroup = (ViewGroup) this.m.getParent()) == null) {
            return;
        }
        int i = 0;
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.o); i2++) {
            ((TabItemView) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i2)).measure(0, 0);
            i += ((TabItemView) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i2)).getMeasuredWidth();
        }
        int displayWidth = (ScreenUtil.getDisplayWidth(this.b) / 2) - (i / 2);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams();
        marginLayoutParams.leftMargin = displayWidth;
        marginLayoutParams.rightMargin = displayWidth;
        viewGroup.setLayoutParams(marginLayoutParams);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
        if (android.text.TextUtils.isEmpty(r4) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String y() {
        /*
            r6 = this;
            android.app.Activity r0 = r6.f13610a
            java.lang.String r1 = "0"
            java.lang.String r2 = ""
            if (r0 == 0) goto L4f
            r3 = 1
            boolean r0 = com.xunmeng.pinduoduo.comment_base.c.b.c(r0, r3)
            if (r0 != 0) goto L10
            goto L4f
        L10:
            java.lang.String r0 = "com.xunmeng.pinduoduo.comment.holder.TabItemViewHolder"
            android.content.Context r4 = r6.b
            java.lang.String r4 = com.xunmeng.pinduoduo.sensitive_api.c.e(r4, r0)
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            r5 = r5 ^ r3
            if (r5 != 0) goto L2c
            android.content.Context r4 = r6.b
            java.lang.String r4 = com.xunmeng.pinduoduo.sensitive_api.c.d(r4, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L2c
            goto L2d
        L2c:
            r3 = r5
        L2d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = "hasLatestMedia:"
            r0.append(r5)
            r0.append(r3)
            java.lang.String r5 = " latestImagePath:"
            r0.append(r5)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r5 = "TabItemViewHolder"
            com.xunmeng.core.log.Logger.logI(r5, r0, r1)
            if (r3 == 0) goto L4e
            r2 = r4
        L4e:
            return r2
        L4f:
            java.lang.String r0 = "\u0005\u00073aG"
            com.xunmeng.core.log.Logger.logI(r2, r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.comment.j.p.y():java.lang.String");
    }

    public void f(Activity activity, View view, a aVar) {
        CommentCameraViewModel commentCameraViewModel;
        this.f13610a = activity;
        this.b = view.getContext();
        Activity activity2 = this.f13610a;
        if (activity2 instanceof FragmentActivity) {
            commentCameraViewModel = CommentCameraViewModel.a((FragmentActivity) activity2);
        } else {
            commentCameraViewModel = new CommentCameraViewModel();
        }
        this.r = commentCameraViewModel;
        this.q = aVar;
        this.l = (TabItemView) view.findViewById(R.id.pdd_res_0x7f0915fc);
        this.m = (TabItemView) view.findViewById(R.id.pdd_res_0x7f091602);
        this.n = (TabItemView) view.findViewById(R.id.pdd_res_0x7f091612);
        this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a1a);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090467);
        this.c = findViewById;
        findViewById.setOnClickListener(this);
        t();
        u();
        v();
        w();
    }

    public void g(int i) {
        boolean z;
        boolean z2;
        this.p = i;
        TabItemView tabItemView = this.l;
        boolean z3 = false;
        if (2 == i) {
            z = true;
        } else {
            z = false;
        }
        tabItemView.setSelect(z);
        TabItemView tabItemView2 = this.m;
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        tabItemView2.setSelect(z2);
        TabItemView tabItemView3 = this.n;
        if (1 == i) {
            z3 = true;
        }
        tabItemView3.setSelect(z3);
    }

    public void h() {
        if (this.o.contains(this.n) && !this.r.b().e().mFromComment && !com.xunmeng.pinduoduo.comment.k.a.a()) {
            this.n.setTabItemRecommendVisibility(0);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073a1", "0");
        }
    }

    public void i(final com.xunmeng.pinduoduo.arch.foundation.a.a<Boolean> aVar) {
        if (this.s && com.xunmeng.pinduoduo.comment.k.a.s()) {
            return;
        }
        if (this.r.b().c) {
            aVar.a(false);
        } else {
            ThreadPool.getInstance().ioTask(ThreadBiz.Comment, "TabItemViewHolder#showAlbumBubble", new Runnable(this, aVar) { // from class: com.xunmeng.pinduoduo.comment.j.q

                /* renamed from: a  reason: collision with root package name */
                private final p f13613a;
                private final com.xunmeng.pinduoduo.arch.foundation.a.a b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f13613a.k(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13613a = this;
                    this.b = aVar;
                }
            });
        }
    }

    public void j() {
        if (this.c.getVisibility() == 0) {
            this.c.startAnimation(AnimationUtils.loadAnimation(this.b, R.anim.pdd_res_0x7f010037));
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.c, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0074 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ void k(final com.xunmeng.pinduoduo.arch.foundation.a.a r5) {
        /*
            r4 = this;
            java.lang.String r0 = "TabItemViewHolder"
            java.lang.String r1 = r4.y()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L97
            r5 = 0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            r2.<init>()     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            java.lang.String r3 = "showAlbumBubble current thread:"
            r2.append(r3)     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            java.lang.Thread r3 = java.lang.Thread.currentThread()     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            r2.append(r3)     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            java.lang.String r2 = r2.toString()     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            java.lang.String r3 = "0"
            com.xunmeng.core.log.Logger.logI(r0, r2, r3)     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            android.content.Context r2 = r4.b     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r2 = com.xunmeng.pinduoduo.glide.GlideUtils.with(r2)     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r1 = r2.load(r1)     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            com.bumptech.glide.load.DecodeFormat r2 = com.bumptech.glide.load.DecodeFormat.PREFER_RGB_565     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r1 = r1.format(r2)     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r1 = r1.dontAnimate()     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r1 = r1.centerCrop()     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            r2 = 0
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r1 = r1.reportEmptyUrlStack(r2)     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            com.bumptech.glide.load.engine.DiskCacheStrategy r2 = com.bumptech.glide.load.engine.DiskCacheStrategy.RESULT     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r1 = r1.diskCache(r2)     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r1 = r1.asBitmap()     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            java.lang.Object r1 = r1.fetch(r2, r2)     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1     // Catch: java.lang.IllegalArgumentException -> L57 java.lang.InterruptedException -> L5c java.util.concurrent.ExecutionException -> L61
            goto L66
        L57:
            r1 = move-exception
            com.xunmeng.core.log.Logger.e(r0, r1)
            goto L65
        L5c:
            r1 = move-exception
            com.xunmeng.core.log.Logger.e(r0, r1)
            goto L65
        L61:
            r1 = move-exception
            com.xunmeng.core.log.Logger.e(r0, r1)
        L65:
            r1 = r5
        L66:
            if (r1 == 0) goto L74
            android.graphics.drawable.BitmapDrawable r5 = new android.graphics.drawable.BitmapDrawable
            android.content.Context r0 = r4.b
            android.content.res.Resources r0 = r0.getResources()
            r5.<init>(r0, r1)
            goto L86
        L74:
            android.content.Context r1 = r4.b     // Catch: java.lang.Exception -> L82
            android.content.res.Resources r1 = r1.getResources()     // Catch: java.lang.Exception -> L82
            r2 = 2131099864(0x7f0600d8, float:1.7812093E38)
            android.graphics.drawable.Drawable r5 = android.support.v4.content.a.f.a(r1, r2, r5)     // Catch: java.lang.Exception -> L82
            goto L86
        L82:
            r1 = move-exception
            com.xunmeng.core.log.Logger.e(r0, r1)
        L86:
            com.xunmeng.pinduoduo.threadpool.ThreadPool r0 = com.xunmeng.pinduoduo.threadpool.ThreadPool.getInstance()
            com.xunmeng.pinduoduo.threadpool.ThreadBiz r1 = com.xunmeng.pinduoduo.threadpool.ThreadBiz.Comment
            com.xunmeng.pinduoduo.comment.j.p$1 r2 = new com.xunmeng.pinduoduo.comment.j.p$1
            r2.<init>()
            java.lang.String r5 = "TabItemViewHolder#showAlbumBubble#latestImagePathNotEmpty"
            r0.uiTask(r1, r5, r2)
            goto La7
        L97:
            com.xunmeng.pinduoduo.threadpool.ThreadPool r0 = com.xunmeng.pinduoduo.threadpool.ThreadPool.getInstance()
            com.xunmeng.pinduoduo.threadpool.ThreadBiz r1 = com.xunmeng.pinduoduo.threadpool.ThreadBiz.Comment
            com.xunmeng.pinduoduo.comment.j.p$2 r2 = new com.xunmeng.pinduoduo.comment.j.p$2
            r2.<init>()
            java.lang.String r5 = "TabItemViewHolder#showAlbumBubble#latestImagePathEmpty"
            r0.uiTask(r1, r5, r2)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.comment.j.p.k(com.xunmeng.pinduoduo.arch.foundation.a.a):void");
    }

    private void w() {
        v();
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.o);
        int dimensionPixelOffset = this.b.getResources().getDimensionPixelOffset(R.dimen.pdd_res_0x7f0800f0);
        for (int i = 0; i < u; i++) {
            ((TabItemView) com.xunmeng.pinduoduo.aop_defensor.l.y(this.o, i)).setPadding(dimensionPixelOffset, 0, dimensionPixelOffset, 0);
        }
        this.l.setTabItemName(ImString.getString((int) R.string.app_comment_camera_entrance_album_text));
        this.m.setTabItemName(ImString.getString((int) R.string.app_comment_camera_entrance_camera_text));
        this.n.setTabItemName(ImString.getString((int) R.string.app_comment_camera_entrance_video_text));
        this.l.setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.n.setOnClickListener(this);
        a aVar = this.q;
        if (aVar != null) {
            int i2 = this.p;
            aVar.aJ(i2, false, i2);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar;
        int id = view.getId();
        int i = 2;
        if (id == R.id.pdd_res_0x7f0915fc) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073a2", "0");
            if (this.e && this.s) {
                com.xunmeng.pinduoduo.comment.k.a.r(true);
            }
        } else {
            if (id == R.id.pdd_res_0x7f091602) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073aa", "0");
            } else if (id == R.id.pdd_res_0x7f091612) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073ab", "0");
                if (this.n.getVisibility() == 0) {
                    this.n.setTabItemRecommendVisibility(8);
                    com.xunmeng.pinduoduo.comment.k.a.b();
                }
                i = 1;
            } else if (view.getId() == R.id.pdd_res_0x7f090467) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073aw", "0");
                if (this.s) {
                    com.xunmeng.pinduoduo.comment.k.a.r(true);
                }
                t.s(this.b);
                EventTrackSafetyUtils.with(this.b).pageElSn(4051437).click().track();
            }
            i = 0;
        }
        int i2 = this.p;
        if (i != i2 && (aVar = this.q) != null) {
            aVar.aJ(i, true, i2);
        }
    }
}
