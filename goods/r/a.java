package com.xunmeng.pinduoduo.goods.r;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.util.n;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements Runnable {
    private final WeakReference<ProductDetailFragment> c;
    private com.xunmeng.pinduoduo.goods.o.b<com.xunmeng.pinduoduo.goods.o.a> d;

    private void e() {
        final ProductDetailFragment productDetailFragment = this.c.get();
        if (!n.b(productDetailFragment)) {
            return;
        }
        GoodsViewModel fromContext = GoodsViewModel.fromContext(productDetailFragment.getContext());
        if (this.d == null && fromContext != null) {
            com.xunmeng.pinduoduo.goods.o.b<com.xunmeng.pinduoduo.goods.o.a> bVar = new com.xunmeng.pinduoduo.goods.o.b(this, productDetailFragment) { // from class: com.xunmeng.pinduoduo.goods.r.b

                /* renamed from: a  reason: collision with root package name */
                private final a f16138a;
                private final ProductDetailFragment b;

                @Override // com.xunmeng.pinduoduo.goods.o.b
                public void update(Object obj) {
                    this.f16138a.b(this.b, (com.xunmeng.pinduoduo.goods.o.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16138a = this;
                    this.b = productDetailFragment;
                }
            };
            this.d = bVar;
            fromContext.observeSceneEvent(bVar);
        }
    }

    public void a() {
        ProductDetailFragment productDetailFragment = this.c.get();
        if (!n.b(productDetailFragment)) {
            return;
        }
        if (productDetailFragment.N()) {
            productDetailFragment.O();
            return;
        }
        e();
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods).postDelayed("EndRenderManager#checkRegisterRenderListener#OnEndRender", this, 800L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(ProductDetailFragment productDetailFragment, com.xunmeng.pinduoduo.goods.o.a aVar) {
        if (aVar != null && aVar.f16111a == 13) {
            ProductDetailFragment productDetailFragment2 = this.c.get();
            if (!n.b(productDetailFragment) || productDetailFragment2.N()) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073E9", "0");
            f();
            productDetailFragment2.O();
            com.xunmeng.pinduoduo.goods.m.a.b.c("render_end", 0L);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        ProductDetailFragment productDetailFragment = this.c.get();
        if (!n.b(productDetailFragment)) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073E8", "0");
        f();
        productDetailFragment.O();
        com.xunmeng.pinduoduo.goods.m.a.b.c("render_timeout", 1L);
    }

    public a(ProductDetailFragment productDetailFragment) {
        this.c = new WeakReference<>(productDetailFragment);
    }

    private void f() {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods).removeCallbacks(this);
    }
}
