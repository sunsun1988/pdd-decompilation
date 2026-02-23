package com.xunmeng.pinduoduo.pddmap.viewholder;

import android.opengl.GLSurfaceView;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface GLViewHolder {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public enum RenderMode {
        RENDER_WHEN_DIRTY,
        RENDER_CONTINUOUSLY
    }

    void a(GLSurfaceView.Renderer renderer);

    void b();

    void c(RenderMode renderMode);

    void d(Runnable runnable);

    void e();

    void f();

    void g();

    View h();
}
