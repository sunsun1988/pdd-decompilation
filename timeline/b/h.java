package com.xunmeng.pinduoduo.timeline.b;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.DiskCacheStrategy;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class h {
    public static void a(Context context, String str, com.bumptech.glide.request.target.h<Drawable> hVar) {
        com.xunmeng.pinduoduo.social.common.util.e.c(context).load(str).centerCrop().diskCacheStrategy(DiskCacheStrategy.SOURCE).into(hVar);
    }
}
