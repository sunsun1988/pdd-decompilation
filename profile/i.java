package com.xunmeng.pinduoduo.profile;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.profile.j;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.al;
import com.xunmeng.pinduoduo.widget.SmoothImageView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends com.xunmeng.pinduoduo.b.a {
    public LoadingViewHolder j;
    public j k;
    public int l;
    private Activity o;
    private List<String> p;

    private void q(Context context, final ImageView imageView, View view, final String str) {
        WindowManager windowManager = this.b.getWindowManager();
        int width = windowManager.getDefaultDisplay().getWidth();
        int height = windowManager.getDefaultDisplay().getHeight();
        this.j.showLoading(view);
        GlideUtils.with(context).load(str).error(17170451).override(width, height).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.profile.i.4
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                i.this.m(str, imageView);
                i.this.j.hideLoading();
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                return false;
            }
        }).build().into(imageView);
    }

    @Override // com.xunmeng.pinduoduo.b.a
    protected View d(ViewGroup viewGroup, int i) {
        return LayoutInflater.from(this.o).inflate(R.layout.pdd_res_0x7f0c0423, viewGroup, false);
    }

    @Override // com.xunmeng.pinduoduo.b.a
    protected String f(int i) {
        return (String) l.y(this.p, i);
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return l.u(this.p);
    }

    public i(Activity activity, final ViewPager viewPager, List<String> list, int i, final j.c cVar) {
        super(activity, i, viewPager);
        this.l = 0;
        this.o = activity;
        this.p = list;
        this.f8654a = i;
        j jVar = new j(activity, (View) viewPager.getParent(), i);
        this.k = jVar;
        jVar.a(list, i, new j.b() { // from class: com.xunmeng.pinduoduo.profile.i.1
            @Override // com.xunmeng.pinduoduo.profile.j.b
            public void c(int i2) {
                i.this.l = i2;
                viewPager.setCurrentItem(i2);
            }
        }, cVar);
        viewPager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: com.xunmeng.pinduoduo.profile.i.2
            @Override // android.support.v4.view.ViewPager.SimpleOnPageChangeListener, android.support.v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i2) {
                i.this.k.b(i2);
                i.this.l = i2;
                cVar.b(i.this.l);
            }
        });
        this.j = new LoadingViewHolder();
    }

    public static Bitmap n(Bitmap bitmap) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width >= height) {
            width = height;
        }
        return Bitmap.createBitmap(bitmap, (bitmap.getWidth() - width) / 2, (bitmap.getHeight() - width) / 2, width, width);
    }

    @Override // com.xunmeng.pinduoduo.b.a
    protected void g(View view, int i) {
        SmoothImageView smoothImageView = (SmoothImageView) view.findViewById(R.id.pdd_res_0x7f090a0b);
        if (AbTest.instance().isFlowControl("ab_profile_history_big_6180", false)) {
            smoothImageView.setOnViewTapListener(this);
        }
        String str = (String) l.y(this.p, i);
        if (al.h(str)) {
            q(this.o, smoothImageView, view, str);
            return;
        }
        String f = f(i);
        Logger.logI("ProfilePhotoAdapter", "imageUri:" + f, "0");
        GlideUtils.with(this.o).load(f).build().into(smoothImageView);
    }

    public void m(final String str, final ImageView imageView) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Personal, "ProfilePhotoAdapter#loadRawImage", new Runnable() { // from class: com.xunmeng.pinduoduo.profile.i.3
            @Override // java.lang.Runnable
            public void run() {
                final Bitmap n = i.n(com.xunmeng.pinduoduo.chat.api.a.a.i(str, al.i(str, ScreenUtil.getDisplayWidth() * 2, ScreenUtil.getDisplayHeight() * 2)));
                ThreadPool.getInstance().uiTask(ThreadBiz.Personal, "ProfilePhotoAdapter#loadRawImageInner", new Runnable() { // from class: com.xunmeng.pinduoduo.profile.i.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (n != null) {
                            imageView.setImageBitmap(n);
                        } else {
                            imageView.setImageResource(R.drawable.pdd_res_0x7f070570);
                        }
                    }
                });
            }
        });
    }
}
