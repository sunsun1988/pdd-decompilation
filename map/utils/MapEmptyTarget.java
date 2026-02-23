package com.xunmeng.pinduoduo.map.utils;

import android.graphics.drawable.Drawable;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MapEmptyTarget extends EmptyTarget<Drawable> {
    private final MapEmptyTargetRunnable task;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface MapEmptyTargetRunnable {
        void onResourceReady(Drawable drawable);
    }

    public MapEmptyTarget(MapEmptyTargetRunnable mapEmptyTargetRunnable) {
        this.task = mapEmptyTargetRunnable;
    }

    @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
    public void onResourceReady(Drawable drawable) {
        super.onResourceReady((MapEmptyTarget) drawable);
        if (drawable != null) {
            this.task.onResourceReady(drawable);
        }
    }
}
