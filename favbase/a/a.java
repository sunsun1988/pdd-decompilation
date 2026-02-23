package com.xunmeng.pinduoduo.favbase.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.favbase.n.w;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public final class a {
    private static final Map<String, View> d = new ConcurrentHashMap(10);
    private static int e;

    public static void a(final Context context, final RecyclerView recyclerView) {
        e = 0;
        ThreadPool.getInstance().ioTask(ThreadBiz.HX, "Fav#FavHolderViewAsyncInflateUtils#preloadGoodsHolderV3ToCache", new Runnable(context, recyclerView) { // from class: com.xunmeng.pinduoduo.favbase.a.b

            /* renamed from: a  reason: collision with root package name */
            private final Context f14968a;
            private final RecyclerView b;

            @Override // java.lang.Runnable
            public void run() {
                a.c(this.f14968a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14968a = context;
                this.b = recyclerView;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(Context context, RecyclerView recyclerView) {
        for (int i = 0; i < 5; i++) {
            View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c024e, (ViewGroup) recyclerView, false);
            if (inflate != null) {
                Map<String, View> map = d;
                l.I(map, "cached_goods_hold_v3" + i, inflate);
            }
        }
        Logger.logI("FavHolderViewAsyncInflateUtils", "preloadGoodsHolderV3ViewToCache cache size " + l.M(d), "0");
    }

    public static View b() {
        String str = "cached_goods_hold_v3" + e;
        if (e < 5) {
            Map<String, View> map = d;
            View view = (View) l.h(map, str);
            w.i("cached_goods_hold_v3" + e);
            if (view != null) {
                map.remove(str);
            } else {
                w.h("cached_goods_hold_v3" + e);
            }
            e++;
            Logger.logI("FavHolderViewAsyncInflateUtils", "getCachedGoodsHolderV3View view is " + view + " sGoodsHolderV3Caches.size " + l.M(map), "0");
            return view;
        }
        return null;
    }
}
