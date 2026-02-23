package com.xunmeng.pinduoduo.effectservice_cimpl.b;

import android.text.TextUtils;
import com.xunmeng.effect_core_api.foundation.u;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.effect_plgx.ELogger;
import com.xunmeng.pinduoduo.effect_plgx.External;
import com.xunmeng.pinduoduo.effectservice.entity.EffectResource;
import com.xunmeng.pinduoduo.effectservice.entity.OMSBizType;
import com.xunmeng.pinduoduo.effectservice.entity.VideoEffectData;
import com.xunmeng.pinduoduo.effectservice_cimpl.entity.EffectLocalRes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements com.xunmeng.pinduoduo.effectservice_cimpl.a.b, f {
    static final /* synthetic */ boolean d = true;
    private static final String s = com.xunmeng.pinduoduo.effectservice_cimpl.d.g.a("EffectDownloadTaskManager");
    private static final a t = new a();
    private static final int w = z();
    private Queue<com.xunmeng.pinduoduo.effectservice_cimpl.c.a> u = new PriorityBlockingQueue();
    private Queue<com.xunmeng.pinduoduo.effectservice_cimpl.c.a> v = new PriorityBlockingQueue();
    private List<EffectLocalRes> x = new CopyOnWriteArrayList();
    private AtomicBoolean y = new AtomicBoolean(false);

    private synchronized void B(List<EffectLocalRes> list) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            EffectLocalRes effectLocalRes = (EffectLocalRes) V.next();
            if (!this.x.contains(effectLocalRes)) {
                this.x.add(effectLocalRes);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void q(EffectResource.a aVar, u.b bVar) {
        if (bVar == null) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().k(s, "font preload failed : %s ", aVar.f14564a);
        } else {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().k(s, "font preload success : %s ", aVar.f14564a);
        }
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.b.f
    public synchronized void g(String str, com.xunmeng.pinduoduo.effectservice.c.f fVar) {
        ELogger logger = External.instance.logger();
        String str2 = s;
        logger.d(str2, "fetchRemoteResource() called with: url = [" + str + "], downloadListener = [" + fVar + "]");
        EffectLocalRes G = G(str);
        if (G == null) {
            ELogger logger2 = External.instance.logger();
            logger2.i(str2, "localRes is null, url: " + str);
            EffectLocalRes effectLocalRes = new EffectLocalRes();
            effectLocalRes.setUrl(str);
            effectLocalRes.setStatus(0);
            if (fVar != null) {
                effectLocalRes.addDownloadListener(fVar);
            }
            this.x.add(effectLocalRes);
            A(effectLocalRes);
        } else if (G.getStatus() == 3 && !TextUtils.isEmpty(G.getPath())) {
            ELogger logger3 = External.instance.logger();
            logger3.i(str2, "successful, url: " + str);
            if (fVar != null) {
                fVar.onHitCache();
                fVar.onDownLoadSucc(str, G.getPath());
            }
        } else if (D(str) != null) {
            ELogger logger4 = External.instance.logger();
            logger4.i(str2, "on the way, url: " + str);
            if (fVar != null) {
                G.addDownloadListener(fVar);
            }
        } else {
            ELogger logger5 = External.instance.logger();
            logger5.i(str2, "failed and retry, url: " + str);
            G.setStatus(0);
            if (fVar != null) {
                G.addDownloadListener(fVar);
            }
            A(G);
        }
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.b.f
    public synchronized void h(VideoEffectData videoEffectData, com.xunmeng.pinduoduo.effectservice.c.f fVar) {
        H(videoEffectData);
        l(videoEffectData.getResourceUrl(), videoEffectData.getTabId(), videoEffectData.getId(), false, fVar);
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.b.f
    public synchronized void i(int i, VideoEffectData videoEffectData, com.xunmeng.pinduoduo.effectservice.c.f fVar) {
        j(i, false, videoEffectData, fVar);
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.b.f
    public synchronized void k(String str, long j, int i, com.xunmeng.pinduoduo.effectservice.c.f fVar) {
        l(str, j, i, false, fVar);
    }

    public synchronized void l(String str, long j, int i, boolean z, com.xunmeng.pinduoduo.effectservice.c.f fVar) {
        C(OMSBizType.INVALID.getInt(), str, j, i, z, fVar);
    }

    private void A(EffectLocalRes effectLocalRes) {
        ELogger logger = External.instance.logger();
        String str = s;
        logger.i(str, "add task, url: " + effectLocalRes.getUrl() + ", tab id: " + effectLocalRes.getTabId() + ", id: " + effectLocalRes.getId());
        this.u.add(new com.xunmeng.pinduoduo.effectservice_cimpl.c.a(effectLocalRes, this));
        E(effectLocalRes.isCallbackInCurrentThread() ^ d);
    }

    private void C(int i, String str, long j, int i2, boolean z, com.xunmeng.pinduoduo.effectservice.c.f fVar) {
        ELogger logger = External.instance.logger();
        String str2 = s;
        logger.d(str2, "fetchRemoteResource() called with: url = [" + str + "], tabId = [" + j + "], id = [" + i2 + "], isCallbackInCurrentThread = [" + z + "], downloadListener = [" + fVar + "]");
        EffectLocalRes G = G(str);
        if (G == null) {
            ELogger logger2 = External.instance.logger();
            logger2.i(str2, "fetchRemoteResource() called with: url = [" + str + "], tabId = [" + j + "], id = [" + i2 + "], downloadListener = [" + fVar + "]");
            EffectLocalRes effectLocalRes = new EffectLocalRes();
            effectLocalRes.setUrl(str);
            effectLocalRes.setTabId(j);
            effectLocalRes.setId(i2);
            effectLocalRes.setOMSBizType(i);
            effectLocalRes.setCallbackInCurrentThread(z);
            effectLocalRes.setStatus(0);
            if (fVar != null) {
                effectLocalRes.addDownloadListener(fVar);
            }
            this.x.add(effectLocalRes);
            A(effectLocalRes);
        } else if (G.getStatus() == 3 && !TextUtils.isEmpty(G.getPath())) {
            ELogger logger3 = External.instance.logger();
            logger3.i(str2, "success with: url = [" + str + "], tabId = [" + j + "], id = [" + i2 + "], downloadListener = [" + fVar + "]");
            if (fVar != null) {
                fVar.onHitCache();
                fVar.onDownLoadSucc(str, G.getPath());
            }
        } else if (D(str) != null) {
            ELogger logger4 = External.instance.logger();
            logger4.i(str2, "on the way with: url = [" + str + "], tabId = [" + j + "], id = [" + i2 + "], downloadListener = [" + fVar + "]");
            if (fVar != null) {
                G.addDownloadListener(fVar);
            }
        } else {
            ELogger logger5 = External.instance.logger();
            logger5.i(str2, "retry with: url = [" + str + "], tabId = [" + j + "], id = [" + i2 + "], downloadListener = [" + fVar + "]");
            G.setStatus(0);
            if (fVar != null) {
                G.addDownloadListener(fVar);
            }
            A(G);
        }
    }

    private com.xunmeng.pinduoduo.effectservice_cimpl.c.a D(String str) {
        for (com.xunmeng.pinduoduo.effectservice_cimpl.c.a aVar : this.v) {
            if (TextUtils.equals(aVar.l(), str)) {
                External.instance.logger().i(s, "current task is running");
                return aVar;
            }
        }
        for (com.xunmeng.pinduoduo.effectservice_cimpl.c.a aVar2 : this.u) {
            if (TextUtils.equals(aVar2.l(), str)) {
                External.instance.logger().i(s, "current task is pending");
                aVar2.f();
                return aVar2;
            }
        }
        return null;
    }

    private void E(boolean z) {
        com.xunmeng.pinduoduo.effectservice_cimpl.c.a poll;
        if (this.v.size() < w && (poll = this.u.poll()) != null) {
            ELogger logger = External.instance.logger();
            String str = s;
            logger.i(str, "schedule task, url: " + poll.l());
            External.instance.scheduler().executeInIo(poll);
            this.v.add(poll);
        }
    }

    private void F(String str, boolean z) {
        ELogger logger = External.instance.logger();
        String str2 = s;
        logger.i(str2, "onCompleteTask url: " + str);
        for (com.xunmeng.pinduoduo.effectservice_cimpl.c.a aVar : this.v) {
            if (TextUtils.equals(aVar.l(), str)) {
                this.v.remove(aVar);
            }
        }
        E(z);
    }

    private EffectLocalRes G(String str) {
        EffectLocalRes effectLocalRes;
        Iterator V = l.V(this.x);
        while (true) {
            if (V.hasNext()) {
                effectLocalRes = (EffectLocalRes) V.next();
                if (TextUtils.equals(str, effectLocalRes.getUrl())) {
                    if (com.xunmeng.pinduoduo.effectservice_cimpl.d.h.a(effectLocalRes.getPath())) {
                        return effectLocalRes;
                    }
                }
            } else {
                effectLocalRes = null;
                break;
            }
        }
        if (effectLocalRes != null && effectLocalRes.getStatus() == 3) {
            this.x.remove(effectLocalRes);
        }
        return null;
    }

    private void H(VideoEffectData videoEffectData) {
        EffectResource effectResource;
        if (videoEffectData != null && com.xunmeng.effect_core_api.foundation.d.a().AB().a("ab_effect_is_load_font_parallel_68900", false) && (effectResource = videoEffectData.getEffectResource()) != null && effectResource.getExternalResList() != null && l.u(effectResource.getExternalResList()) > 0) {
            Iterator V = l.V(effectResource.getExternalResList());
            while (V.hasNext()) {
                final EffectResource.a aVar = (EffectResource.a) V.next();
                if (TextUtils.equals(aVar.b, "font") && com.xunmeng.effect_core_api.foundation.d.a().TYPEFACE().a(aVar.f14564a) == null) {
                    com.xunmeng.effect_core_api.foundation.d.a().TYPEFACE().b(aVar.f14564a, new u.a(aVar) { // from class: com.xunmeng.pinduoduo.effectservice_cimpl.b.b

                        /* renamed from: a  reason: collision with root package name */
                        private final EffectResource.a f14574a;

                        @Override // com.xunmeng.effect_core_api.foundation.u.a
                        public void b(u.b bVar) {
                            a.q(this.f14574a, bVar);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f14574a = aVar;
                        }
                    });
                }
            }
        }
    }

    private static int z() {
        String configuration = External.instance.configuration().getConfiguration("video_album.download_running_task_max_count", com.pushsdk.a.d);
        if (TextUtils.isEmpty(configuration)) {
            return 2;
        }
        try {
            if (!d && configuration == null) {
                throw new AssertionError();
            }
            return Integer.parseInt(configuration);
        } catch (Exception e) {
            External.instance.logger().e(s, e);
            return 2;
        }
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.a.b
    public void a(EffectLocalRes effectLocalRes) {
        if (effectLocalRes != null) {
            ELogger logger = External.instance.logger();
            String str = s;
            logger.i(str, "onTaskStart url: " + effectLocalRes.getUrl());
        }
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.a.b
    public void b(EffectLocalRes effectLocalRes) {
        if (effectLocalRes != null) {
            ELogger logger = External.instance.logger();
            String str = s;
            logger.i(str, "onTaskSuccess url: " + effectLocalRes.getUrl());
            f();
            F(effectLocalRes.getUrl(), effectLocalRes.isCallbackInCurrentThread() ^ d);
        }
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.a.b
    public void c(EffectLocalRes effectLocalRes) {
        if (effectLocalRes != null) {
            ELogger logger = External.instance.logger();
            String str = s;
            logger.i(str, "onTaskFailed url: " + effectLocalRes.getUrl());
            F(effectLocalRes.getUrl(), effectLocalRes.isCallbackInCurrentThread() ^ d);
        }
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.b.f
    public void e() {
        if (this.y.get()) {
            return;
        }
        this.y.set(d);
        if (i.b().d().clearCacheForOnce()) {
            i.b().d().cacheResourceMap(com.pushsdk.a.d);
        }
        String resourceMap = i.b().d().getResourceMap();
        ELogger logger = External.instance.logger();
        String str = s;
        logger.i(str, "load cache data: " + resourceMap);
        B(External.instance.jsonUtil().fromJson2List(resourceMap, EffectLocalRes.class));
    }

    public void f() {
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(this.x);
        while (V.hasNext()) {
            EffectLocalRes effectLocalRes = (EffectLocalRes) V.next();
            if (effectLocalRes.getStatus() == 3) {
                arrayList.add(effectLocalRes);
            }
        }
        String json = External.instance.jsonUtil().toJson(arrayList);
        ELogger logger = External.instance.logger();
        String str = s;
        logger.i(str, "cache data: " + json);
        i.b().d().cacheResourceMap(json);
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.b.f
    public void m(String str, long j, int i, boolean z, com.xunmeng.pinduoduo.effectservice.c.f fVar) {
        C(OMSBizType.INVALID.getInt(), str, j, i, z, fVar);
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.b.f
    public void n() {
        External.instance.logger().i(s, "shutDown");
        this.u.clear();
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.b.f
    public void o(List<com.xunmeng.pinduoduo.effectservice.c.f> list) {
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.effectservice.c.f fVar = (com.xunmeng.pinduoduo.effectservice.c.f) V.next();
                Iterator V2 = l.V(this.x);
                while (V2.hasNext()) {
                    ((EffectLocalRes) V2.next()).getDownloadListenerList().remove(fVar);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.b.f
    public void j(int i, boolean z, VideoEffectData videoEffectData, com.xunmeng.pinduoduo.effectservice.c.f fVar) {
        H(videoEffectData);
        C(i, videoEffectData.getResourceUrl(), videoEffectData.getTabId(), videoEffectData.getId(), z, fVar);
    }

    @Override // com.xunmeng.pinduoduo.effectservice_cimpl.b.f
    public String p(String str) {
        EffectLocalRes G = G(str);
        if (G == null) {
            return null;
        }
        return G.getPath();
    }
}
