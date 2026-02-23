package com.xunmeng.pinduoduo.glide.target;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a extends EmptyTarget<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    Resources f15584a;

    public abstract void c(Drawable drawable);

    public a(Resources resources) {
        this.f15584a = resources;
    }

    @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
    /* renamed from: b */
    public final void onResourceReady(Bitmap bitmap) {
        byte[] ninePatchChunk = bitmap.getNinePatchChunk();
        if (NinePatch.isNinePatchChunk(ninePatchChunk)) {
            c(new NinePatchDrawable(this.f15584a, bitmap, ninePatchChunk, new Rect(), null));
        } else {
            c(new BitmapDrawable(this.f15584a, bitmap));
        }
    }
}
