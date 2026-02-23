package com.xunmeng.pinduoduo.image_search.j;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    private com.xunmeng.pinduoduo.image_search.j.a h;
    private final List<com.xunmeng.pinduoduo.image_search.entity.e> i;
    private int j;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.image_search.j.g$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f16491a;

        @Override // java.lang.Runnable
        public void run() {
            this.f16491a.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final g f16492a = new g(null);
    }

    private synchronized void k(List<com.xunmeng.pinduoduo.image_search.entity.e> list) {
        this.i.clear();
        this.i.addAll(list);
    }

    public void c() {
        this.h = null;
    }

    public synchronized void f() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) == 0) {
            com.aimi.android.common.util.c.f1119a.remove("5BDC42A0AA7EC03D8AD1134C206B5188");
        } else {
            com.aimi.android.common.util.c.f1119a.put("5BDC42A0AA7EC03D8AD1134C206B5188", JSONFormatUtils.toJson(this.i));
        }
    }

    public void b() {
        if (this.h == null) {
            this.h = com.xunmeng.pinduoduo.image_search.j.a.a();
        }
        if (this.h.g()) {
            this.h.d();
        }
    }

    public void d() {
        this.i.clear();
    }

    public void e() {
        if (!this.i.isEmpty()) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.Search, "ImageCaptureModel#readShownPhotosFromCache", new Runnable(this) { // from class: com.xunmeng.pinduoduo.image_search.j.h

            /* renamed from: a  reason: collision with root package name */
            private final g f16493a;

            @Override // java.lang.Runnable
            public void run() {
                this.f16493a.g();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16493a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g() {
        k(JSONFormatUtils.fromJson2List(com.aimi.android.common.util.c.f1119a.get("5BDC42A0AA7EC03D8AD1134C206B5188"), com.xunmeng.pinduoduo.image_search.entity.e.class));
    }

    private g() {
        this.i = new ArrayList();
        this.j = 120;
    }

    /* synthetic */ g(AnonymousClass1 anonymousClass1) {
        this();
    }

    public static g a() {
        return a.f16492a;
    }
}
