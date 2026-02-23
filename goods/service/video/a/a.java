package com.xunmeng.pinduoduo.goods.service.video.a;

import android.support.v7.widget.RecyclerView;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a extends RecyclerView.ViewHolder {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.goods.service.video.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0673a {

        /* renamed from: a  reason: collision with root package name */
        public String f16163a;
        public String b;
        public String c;
        public int d;
        public int e;

        public String toString() {
            return "GalleryEntityWrapper{id='" + this.f16163a + "', url='" + this.b + "', videoUrl='" + this.c + "', width=" + this.d + ", height=" + this.e + '}';
        }
    }

    public abstract void k(C0673a c0673a, int i);

    public a(View view) {
        super(view);
    }
}
