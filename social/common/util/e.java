package com.xunmeng.pinduoduo.social.common.util;

import android.content.Context;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    public static <T> GlideUtils.Builder<T> a(Context context) {
        GlideUtils.Builder<T> with = GlideUtils.with(context);
        with.cacheConfig(com.xunmeng.pinduoduo.glide.diskcache.g.f());
        return with;
    }

    public static <T> GlideUtils.Builder<T> b(Context context) {
        GlideUtils.Builder<T> with = GlideUtils.with(context);
        with.cacheConfig(com.xunmeng.pinduoduo.glide.diskcache.b.f());
        return with;
    }

    public static <T> GlideUtils.Builder<T> c(Context context) {
        return d(context, R.color.pdd_res_0x7f060205);
    }

    public static <T> GlideUtils.Builder<T> d(Context context, int i) {
        GlideUtils.Builder<T> with = GlideUtils.with(context);
        with.cacheConfig(com.xunmeng.pinduoduo.glide.diskcache.g.f());
        with.placeHolder(i);
        with.error(i);
        return with;
    }

    public static <T> GlideUtils.Builder<T> e(Context context) {
        GlideUtils.Builder<T> a2 = a(context);
        a2.placeHolder(R.drawable.pdd_res_0x7f0704a5).error((int) R.drawable.pdd_res_0x7f0704a5).diskCacheStrategy(DiskCacheStrategy.SOURCE);
        return a2;
    }

    public static GlideUtils.c f(Context context, String str) {
        GlideUtils.c diskCacheStrategy = GlideUtils.c.a(context, str).diskCacheStrategy(DiskCacheStrategy.SOURCE);
        diskCacheStrategy.cacheConfig(com.xunmeng.pinduoduo.glide.diskcache.g.f());
        return diskCacheStrategy;
    }
}
