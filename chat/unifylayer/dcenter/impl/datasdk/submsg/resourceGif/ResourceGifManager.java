package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.resourceGif;

import android.text.TextUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ResourceGifManager {
    private final Map<String, ResourceGifConfig> i;
    private final Map<String, AnimStatus> j;
    private final Map<String, b> k;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public enum AnimStatus {
        READY,
        PLAY,
        END
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final ResourceGifManager f13112a = new ResourceGifManager();
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void a();

        void b();
    }

    private AnimStatus m(String str) {
        AnimStatus animStatus;
        if (this.j.containsKey(str)) {
            animStatus = (AnimStatus) l.h(this.j, str);
        } else {
            animStatus = null;
        }
        if (animStatus == null) {
            String b2 = f.b(str);
            if (!TextUtils.isEmpty(b2)) {
                animStatus = AnimStatus.valueOf(b2);
            } else {
                animStatus = AnimStatus.READY;
                f.a(str, AnimStatus.READY.name());
            }
            synchronized (this.j) {
                l.I(this.j, str, animStatus);
            }
        }
        return animStatus;
    }

    public ResourceGifConfig b(String str) {
        return (ResourceGifConfig) l.h(this.i, str);
    }

    public void c(String str, b bVar) {
        l.I(this.k, str, bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(String str) {
        l.I(this.j, str, AnimStatus.END);
        f.a(str, AnimStatus.END.name());
        m.a((b) l.h(this.k, str), e.f13116a);
    }

    private ResourceGifManager() {
        this.i = new ConcurrentHashMap();
        this.j = new ConcurrentHashMap();
        this.k = new ConcurrentHashMap();
        l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(List list) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            GlideUtils.with(NewBaseApplication.getContext()).load((String) V.next()).cacheConfig(new com.xunmeng.pinduoduo.glide.diskcache.d("resource_gif_config")).diskCacheStrategy(DiskCacheStrategy.SOURCE).downloadOnly();
        }
    }

    private void l() {
        Iterator V = l.V(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.resourceGif.a.a());
        while (V.hasNext()) {
            ResourceGifConfig resourceGifConfig = (ResourceGifConfig) V.next();
            l.I(this.i, resourceGifConfig.getId(), resourceGifConfig);
            final ArrayList<String> arrayList = new ArrayList<String>(resourceGifConfig) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.resourceGif.ResourceGifManager.1
                final /* synthetic */ ResourceGifConfig val$config;

                {
                    this.val$config = resourceGifConfig;
                    add(resourceGifConfig.getCoverImg());
                    add(resourceGifConfig.getAnimImg());
                    addAll(resourceGifConfig.getIndexList());
                }
            };
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "preloadConfig", new Runnable(arrayList) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.resourceGif.d

                /* renamed from: a  reason: collision with root package name */
                private final List f13115a;

                @Override // java.lang.Runnable
                public void run() {
                    ResourceGifManager.g(this.f13115a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13115a = arrayList;
                }
            });
        }
    }

    public void d(final String str, int i) {
        AnimStatus m = m(str);
        if (m != AnimStatus.END) {
            l.I(this.j, str, AnimStatus.PLAY);
            m.a((b) l.h(this.k, str), com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.resourceGif.b.f13113a);
            if (m == AnimStatus.READY) {
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "setResourceGifStatus", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.resourceGif.c

                    /* renamed from: a  reason: collision with root package name */
                    private final ResourceGifManager f13114a;
                    private final String b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f13114a.h(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f13114a = this;
                        this.b = str;
                    }
                }, i);
            }
        }
    }

    public boolean e(String str) {
        if (m(str) == AnimStatus.PLAY) {
            return true;
        }
        return false;
    }

    public boolean f(String str) {
        if (m(str) == AnimStatus.END) {
            return true;
        }
        return false;
    }

    public static ResourceGifManager a() {
        return a.f13112a;
    }
}
