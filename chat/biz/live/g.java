package com.xunmeng.pinduoduo.chat.biz.live;

import android.text.TextUtils;
import com.aimi.android.common.util.RandomUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.chat.api.foundation.o;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LiveShowInfo;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LiveShowInfoResponse;
import com.xunmeng.pinduoduo.pddplaycontrol.service.ILiveShowInfoService;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g extends com.xunmeng.pinduoduo.chat.api.foundation.a {

    /* renamed from: a  reason: collision with root package name */
    public Map<Integer, Map<Long, f>> f9543a = new HashMap();
    public Map<Integer, Long> b = new HashMap();
    private Map<Integer, j> s = new ConcurrentHashMap();
    private Set<Integer> t = new HashSet();
    private Map<Integer, String> u = new HashMap();
    private a v = new a();
    private Boolean w = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public class a implements Runnable {
        private int c;

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Long l;
            Map map;
            if (this.c > 0 && (l = (Long) l.h(g.this.b, Integer.valueOf(this.c))) != null && (map = (Map) l.h(g.this.f9543a, Integer.valueOf(this.c))) != null) {
                for (Map.Entry entry : map.entrySet()) {
                    Long l2 = (Long) entry.getKey();
                    if (l2 != null) {
                        if (l2.equals(l)) {
                            ((f) entry.getValue()).e(p.c(l));
                        } else {
                            ((f) entry.getValue()).f(p.c(l2));
                        }
                    }
                }
            }
        }

        public void b(int i) {
            this.c = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(final int i, String str, String str2, int i2, String str3) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072RZ\u0005\u0007%d", "0", Integer.valueOf(i));
        ILiveShowInfoService iLiveShowInfoService = (ILiveShowInfoService) Router.build("ILiveShowInfoService").getModuleService(ILiveShowInfoService.class);
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            l.I(hashMap, "cuid_str", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            l.I(hashMap, "mall_id", str2);
        }
        l.I(hashMap, "page_from", String.valueOf(i2));
        l.I(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, str3);
        if (k()) {
            l.I(hashMap, "list_id", System.currentTimeMillis() + "_" + RandomUtils.getInstance().nextInt(10000));
        }
        iLiveShowInfoService.fetchLiveShowInfo(hashMap, new ILiveShowInfoService.a(this, i) { // from class: com.xunmeng.pinduoduo.chat.biz.live.i
            private final g b;
            private final int c;

            @Override // com.xunmeng.pinduoduo.pddplaycontrol.service.ILiveShowInfoService.a
            public void a(LiveShowInfoResponse liveShowInfoResponse) {
                this.b.r(this.c, liveShowInfoResponse);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = i;
            }
        });
    }

    public static g c() {
        return (g) o.a(g.class);
    }

    public j e(int i) {
        return (j) l.h(this.s, Integer.valueOf(i));
    }

    public void f(int i, long j, f fVar) {
        if (i == 0 || j == 0 || fVar == null || !y()) {
            return;
        }
        PLog.logI("LiveStreamService", "idKey: %d", "0", Long.valueOf(j));
        Map map = (Map) l.h(this.f9543a, Integer.valueOf(i));
        if (map == null) {
            map = new HashMap();
            l.I(this.f9543a, Integer.valueOf(i), map);
        }
        l.I(map, Long.valueOf(j), fVar);
        Long l = (Long) l.h(this.b, Integer.valueOf(i));
        if (l == null) {
            l.I(this.b, Integer.valueOf(i), Long.valueOf(j));
            x(i, 1000L);
        } else if (j > p.c(l)) {
            l.I(this.b, Integer.valueOf(i), Long.valueOf(j));
            f fVar2 = (f) l.h(map, l);
            if (fVar2 != null) {
                fVar2.f(p.c(l));
            }
            x(i, 1000L);
        }
    }

    public void g(int i) {
        if (i != 0 && y() && ((Long) l.h(this.b, Integer.valueOf(i))) != null) {
            x(i, 500L);
        }
    }

    public String h(int i) {
        return (String) l.h(this.u, Integer.valueOf(i));
    }

    public void i(int i, String str) {
        l.I(this.u, Integer.valueOf(i), str);
    }

    public void j(int i) {
        if (i == 0 || !y()) {
            return;
        }
        this.b.remove(Integer.valueOf(i));
        this.f9543a.remove(Integer.valueOf(i));
        this.t.remove(Integer.valueOf(i));
        this.s.remove(Integer.valueOf(i));
        this.u.remove(Integer.valueOf(i));
    }

    public boolean k() {
        if (this.w == null) {
            this.w = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_live_stream_card_rec_6300", true));
        }
        return p.g(this.w);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(int i, LiveShowInfoResponse liveShowInfoResponse) {
        if (liveShowInfoResponse != null) {
            j jVar = new j();
            LiveShowInfo liveShowInfo = liveShowInfoResponse.getLiveShowInfo();
            jVar.f9546a = liveShowInfoResponse.getRoomId();
            if (liveShowInfo != null) {
                jVar.b = liveShowInfo.getNativeRouteUrl();
                jVar.c = liveShowInfo.getNativeAutoPlayUrl();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072S9\u0005\u0007%s\u0005\u0007%s", "0", jVar.b, jVar.c);
            }
            JsonElement pendantInfo = liveShowInfoResponse.getPendantInfo();
            if (pendantInfo instanceof JsonObject) {
                JsonObject jsonObject = (JsonObject) pendantInfo;
                PLog.logI("LiveStreamService", "extra: %s", "0", jsonObject);
                jVar.d = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "icon_url");
                jVar.e = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "icon_core_url");
                jVar.f = com.xunmeng.pinduoduo.basekit.util.l.q(jsonObject, "total_amount");
                jVar.g = com.xunmeng.pinduoduo.basekit.util.l.m(jsonObject, "anti_gray");
                jVar.h = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, "anti_gray_toast");
            }
            if (k()) {
                JsonElement ext = liveShowInfoResponse.getExt();
                if (ext instanceof JsonObject) {
                    JsonObject jsonObject2 = (JsonObject) ext;
                    PLog.logI("LiveStreamService", "ext: %s", "0", jsonObject2);
                    JsonObject g = com.xunmeng.pinduoduo.basekit.util.l.g(jsonObject2, "rec_lives_info");
                    JsonObject g2 = com.xunmeng.pinduoduo.basekit.util.l.g(jsonObject2, "lego_template");
                    jVar.i.b = g;
                    jVar.i.f9547a = g2;
                }
            }
            l.I(this.s, Integer.valueOf(i), jVar);
            if (k()) {
                x(i, 1000L);
            }
        }
    }

    private void x(int i, long j) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).removeCallbacks(this.v);
        this.v.b(i);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("LiveStreamService#postPlay", this.v, j);
    }

    public void d(final int i, final String str, final String str2, final String str3, final int i2) {
        if (!y() || this.t.contains(Integer.valueOf(i))) {
            return;
        }
        this.t.add(Integer.valueOf(i));
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "LiveStreamService#requestLiveData", new Runnable(this, i, str, str2, i2, str3) { // from class: com.xunmeng.pinduoduo.chat.biz.live.h

            /* renamed from: a  reason: collision with root package name */
            private final g f9545a;
            private final int b;
            private final String c;
            private final String d;
            private final int e;
            private final String f;

            @Override // java.lang.Runnable
            public void run() {
                this.f9545a.q(this.b, this.c, this.d, this.e, this.f);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9545a = this;
                this.b = i;
                this.c = str;
                this.d = str2;
                this.e = i2;
                this.f = str3;
            }
        });
    }

    private boolean y() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void l() {
    }
}
