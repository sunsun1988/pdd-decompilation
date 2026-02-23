package com.xunmeng.pinduoduo.chat.biz.emotion.c;

import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(List list) {
        if (list != null && l.u(list) > 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (str != null) {
                    GlideUtils.with(NewBaseApplication.b).load(str).diskCacheStrategy(DiskCacheStrategy.SOURCE).cacheConfig(new com.xunmeng.pinduoduo.glide.diskcache.d("chat_gif_glide_cache_key")).build().downloadOnly();
                }
            }
        }
    }

    public static void a(final List<String> list) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "EmoticonHelper#preloadImage", new Runnable(list) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.c.b

            /* renamed from: a  reason: collision with root package name */
            private final List f9128a;

            @Override // java.lang.Runnable
            public void run() {
                a.b(this.f9128a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9128a = list;
            }
        });
    }
}
