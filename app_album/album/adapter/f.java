package com.xunmeng.pinduoduo.app_album.album.adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_album.album.MediaPreviewActivity;
import com.xunmeng.pinduoduo.app_album.album.adapter.interfaces.VideoPreviewService;
import com.xunmeng.pinduoduo.app_album.album.widget.ImagePreviewStatusBar;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import uk.co.senab.photoview.d;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f extends com.xunmeng.pinduoduo.b.a implements d.f {
    public static final String j = "f";
    private List<String> B;
    private boolean C;
    private View D;
    private int E;
    private boolean F;
    public Activity k;
    public ImagePreviewStatusBar l;
    public boolean m;
    public LoadingViewHolder n;
    public View o;
    public VideoPreviewService p;
    public boolean q;
    public boolean r;
    public Map<String, BaseMedia> s;

    @Override // com.xunmeng.pinduoduo.b.a
    protected View d(ViewGroup viewGroup, int i) {
        return LayoutInflater.from(this.k).inflate(R.layout.pdd_res_0x7f0c009a, viewGroup, false);
    }

    @Override // com.xunmeng.pinduoduo.b.a
    protected String f(int i) {
        return (String) l.y(this.B, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c4  */
    @Override // com.xunmeng.pinduoduo.b.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void g(final android.view.View r13, int r14) {
        /*
            r12 = this;
            r12.E = r14
            r12.o = r13
            r1 = 2131298827(0x7f090a0b, float:1.8215638E38)
            android.view.View r1 = r13.findViewById(r1)
            r4 = r1
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r1 = 2131299442(0x7f090c72, float:1.8216886E38)
            android.view.View r7 = r13.findViewById(r1)
            r1 = 2131298193(0x7f090791, float:1.8214352E38)
            android.view.View r1 = r13.findViewById(r1)
            r3 = r1
            com.xunmeng.android_ui.RoundedCornerFrameLayout r3 = (com.xunmeng.android_ui.RoundedCornerFrameLayout) r3
            if (r4 == 0) goto L29
            com.xunmeng.pinduoduo.app_album.album.adapter.f$2 r1 = new com.xunmeng.pinduoduo.app_album.album.adapter.f$2
            r1.<init>()
            r4.setOnClickListener(r1)
        L29:
            java.util.List<java.lang.String> r1 = r12.B
            java.lang.Object r1 = com.xunmeng.pinduoduo.aop_defensor.l.y(r1, r14)
            r6 = r1
            java.lang.String r6 = (java.lang.String) r6
            java.util.Map<java.lang.String, com.xunmeng.pinduoduo.entity.BaseMedia> r1 = r12.s
            java.lang.Object r1 = com.xunmeng.pinduoduo.aop_defensor.l.h(r1, r6)
            com.xunmeng.pinduoduo.entity.BaseMedia r1 = (com.xunmeng.pinduoduo.entity.BaseMedia) r1
            if (r1 == 0) goto L41
            java.lang.String r1 = com.xunmeng.pinduoduo.app_album.album.a.b.f(r1)
            goto L42
        L41:
            r1 = r6
        L42:
            boolean r2 = com.xunmeng.pinduoduo.app_album.album.a.b.a(r6)
            r8 = 8
            r9 = 0
            if (r2 == 0) goto L91
            boolean r0 = com.xunmeng.pinduoduo.util.al.e(r6)
            if (r0 == 0) goto L7e
            r10 = 1
            android.app.Activity r0 = r12.k
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r0 = com.xunmeng.pinduoduo.glide.GlideUtils.with(r0)
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r0 = r0.load(r1)
            com.bumptech.glide.load.engine.DiskCacheStrategy r1 = com.bumptech.glide.load.engine.DiskCacheStrategy.RESULT
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r0 = r0.diskCacheStrategy(r1)
            r1 = 2131166576(0x7f070570, float:1.7947401E38)
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r0 = r0.error(r1)
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r0 = r0.centerCrop()
            r0.into(r4)
            com.xunmeng.pinduoduo.app_album.album.adapter.f$3 r11 = new com.xunmeng.pinduoduo.app_album.album.adapter.f$3
            r0 = r11
            r1 = r12
            r2 = r7
            r4 = r13
            r5 = r6
            r0.<init>()
            r7.setOnClickListener(r11)
            goto Lb5
        L7e:
            android.app.Activity r1 = r12.k
            int r2 = com.xunmeng.pinduoduo.basekit.util.ScreenUtil.getDisplayWidth()
            int r3 = com.xunmeng.pinduoduo.basekit.util.ScreenUtil.getDisplayHeight()
            r0 = r12
            r5 = r13
            r0.G(r1, r2, r3, r4, r5, r6)
            com.xunmeng.pinduoduo.aop_defensor.l.T(r7, r8)
            goto Lb4
        L91:
            java.lang.String r0 = r12.f(r14)
            java.util.Map<java.lang.String, com.xunmeng.pinduoduo.entity.BaseMedia> r1 = r12.s
            java.lang.Object r1 = com.xunmeng.pinduoduo.aop_defensor.l.h(r1, r0)
            com.xunmeng.pinduoduo.entity.BaseMedia r1 = (com.xunmeng.pinduoduo.entity.BaseMedia) r1
            if (r1 == 0) goto La3
            java.lang.String r0 = com.xunmeng.pinduoduo.app_album.album.a.b.f(r1)
        La3:
            android.app.Activity r1 = r12.k
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r1 = com.xunmeng.pinduoduo.glide.GlideUtils.with(r1)
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r0 = r1.load(r0)
            com.xunmeng.pinduoduo.glide.GlideUtils$Builder r0 = r0.build()
            r0.into(r4)
        Lb4:
            r10 = 0
        Lb5:
            boolean r0 = r12.C
            if (r0 == 0) goto Lbe
            r12.C = r9
            r12.x()
        Lbe:
            if (r10 == 0) goto Lc4
            com.xunmeng.pinduoduo.aop_defensor.l.T(r7, r9)
            goto Lc7
        Lc4:
            com.xunmeng.pinduoduo.aop_defensor.l.T(r7, r8)
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_album.album.adapter.f.g(android.view.View, int):void");
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return l.u(this.B);
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getItemPosition(Object obj) {
        if (this.F) {
            return -2;
        }
        return super.getItemPosition(obj);
    }

    @Override // android.support.v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        this.D = (View) obj;
    }

    public void t(String str) {
        ImagePreviewStatusBar imagePreviewStatusBar = this.l;
        if (imagePreviewStatusBar != null) {
            imagePreviewStatusBar.o(str);
        }
    }

    public void w(String str) {
        ImagePreviewStatusBar imagePreviewStatusBar = this.l;
        if (imagePreviewStatusBar != null) {
            imagePreviewStatusBar.s(str);
        }
    }

    public void x() {
        ImagePreviewStatusBar imagePreviewStatusBar = this.l;
        if (imagePreviewStatusBar != null) {
            imagePreviewStatusBar.r(this.m);
        }
        this.m = !this.m;
    }

    public void y() {
        VideoPreviewService videoPreviewService = this.p;
        if (videoPreviewService != null) {
            videoPreviewService.stopController();
            this.q = false;
            this.r = false;
            View view = this.o;
            if (view != null) {
                View findViewById = view.findViewById(R.id.pdd_res_0x7f090a0b);
                View findViewById2 = this.o.findViewById(R.id.pdd_res_0x7f090c72);
                if (findViewById != null) {
                    findViewById.bringToFront();
                }
                if (findViewById2 != null) {
                    l.T(findViewById2, 0);
                    findViewById2.bringToFront();
                }
            }
        }
    }

    public void z() {
        VideoPreviewService videoPreviewService = this.p;
        if (videoPreviewService != null) {
            videoPreviewService.releaseController();
        }
    }

    private void G(final Context context, int i, int i2, final ImageView imageView, View view, String str) {
        int i3;
        final int i4;
        final int i5;
        BitmapFactory.Options p = com.xunmeng.pinduoduo.sensitive_api.c.p(str, i, i2);
        int i6 = 0;
        if (p != null) {
            i6 = p.outWidth / p.inSampleSize;
            i3 = p.outHeight / p.inSampleSize;
        } else {
            i3 = 0;
        }
        if (i6 < 1) {
            i4 = 1;
        } else {
            i4 = i6;
        }
        if (i3 < 1) {
            i5 = 1;
        } else {
            i5 = i3;
        }
        this.n.showLoading(view);
        BaseMedia baseMedia = (BaseMedia) l.h(this.s, str);
        if (baseMedia != null) {
            str = com.xunmeng.pinduoduo.app_album.album.a.b.f(baseMedia);
        }
        final String str2 = str;
        GlideUtils.with(context).load(str2).error(R.drawable.pdd_res_0x7f070570).override(i4, i5).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.app_album.album.adapter.f.4
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                GlideUtils.with(context).load(str2).diskCache(DiskCacheStrategy.NONE).asBitmap().override(i4, i5).into(new com.bumptech.glide.request.target.h<Bitmap>() { // from class: com.xunmeng.pinduoduo.app_album.album.adapter.f.4.1
                    @Override // com.bumptech.glide.request.target.Target
                    /* renamed from: b */
                    public void onResourceReady(Bitmap bitmap, com.bumptech.glide.request.a.e eVar) {
                        imageView.setImageBitmap(bitmap);
                    }
                });
                f.this.n.hideLoading();
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                return false;
            }
        }).build().into(imageView);
    }

    public f(Activity activity, boolean z, final ViewPager viewPager, List<String> list, List<String> list2, int i, ImagePreviewStatusBar.b bVar, int i2, boolean z2, boolean z3, boolean z4, int i3, int i4, boolean z5, boolean z6, boolean z7, boolean z8, int i5, int i6, String str) {
        super(activity, i, viewPager);
        this.B = new LinkedList();
        this.m = true;
        this.s = new HashMap();
        this.k = activity;
        if (z2) {
            this.B.clear();
            this.B.addAll(list2);
        } else {
            this.B = list;
        }
        this.f8654a = i;
        this.C = z;
        this.F = z5;
        this.l = new ImagePreviewStatusBar(activity, (View) viewPager.getParent(), i, i2, z2, z3, z4, i3, i4, bVar, z5, z6, z7, z8, i5, i6, str);
        if (activity instanceof MediaPreviewActivity) {
            this.s = ((MediaPreviewActivity) activity).f6831a;
        }
        this.l.n(this.B, list2, new i(viewPager) { // from class: com.xunmeng.pinduoduo.app_album.album.adapter.g
            private final ViewPager b;

            @Override // com.xunmeng.pinduoduo.app_album.album.adapter.i
            public void a(int i7, View view) {
                this.b.setCurrentItem(i7, false);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = viewPager;
            }
        }, bVar, this, this.s);
        viewPager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.xunmeng.pinduoduo.app_album.album.adapter.f.1
            @Override // android.support.v4.view.ViewPager.SimpleOnPageChangeListener, android.support.v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i7) {
                if (f.this.l != null) {
                    f.this.l.q(i7);
                }
            }
        });
        this.n = new LoadingViewHolder();
    }

    @Override // com.xunmeng.pinduoduo.b.a, android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        super.destroyItem(viewGroup, i, obj);
    }

    @Override // com.xunmeng.pinduoduo.b.a, uk.co.senab.photoview.d.f
    public void onViewTap(View view, float f, float f2) {
        x();
    }

    public int u() {
        return this.E;
    }

    public View v() {
        return this.o;
    }
}
