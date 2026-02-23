package com.xunmeng.pinduoduo.chat.mall.mall.component;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aa extends com.xunmeng.pinduoduo.chat.api.foundation.a {
    private ScheduledFuture<?> q;
    private Map<String, Set<WeakReference<a>>> k = new ConcurrentHashMap();
    private Map<String, MallOnlineInfo> r = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a(MallOnlineInfo mallOnlineInfo);
    }

    public void c(String str) {
        MallOnlineInfo mallOnlineInfo;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zv\u0005\u0007%s", "0", str);
        if (!TextUtils.isEmpty(str) && (mallOnlineInfo = (MallOnlineInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.r, str)) != null && mallOnlineInfo.timeStamp != null && TimeStamp.getRealLocalTimeV2() - com.xunmeng.pinduoduo.basekit.commonutil.b.b(mallOnlineInfo.timeStamp) > 45000) {
            t(str, new com.xunmeng.pinduoduo.chat.api.foundation.g<MallOnlineInfo>() { // from class: com.xunmeng.pinduoduo.chat.mall.mall.component.aa.1
                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                /* renamed from: d */
                public void a(MallOnlineInfo mallOnlineInfo2) {
                    aa.this.e(mallOnlineInfo2);
                }

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                public void b(String str2, Object obj) {
                }
            });
        }
    }

    public static aa a() {
        return (aa) com.xunmeng.pinduoduo.chat.api.foundation.o.a(aa.class);
    }

    private void t(String str, final com.xunmeng.pinduoduo.chat.api.foundation.g<MallOnlineInfo> gVar) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("chat_type_id", (Number) 1);
        jsonObject.addProperty("conv_uid", str);
        NetworkWrapV2.b("/api/zaire_biz/conv/get_active_status", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), new NetworkWrapV2.a<MallOnlineInfo>(MallOnlineInfo.class) { // from class: com.xunmeng.pinduoduo.chat.mall.mall.component.aa.3
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2.a
            /* renamed from: g */
            public void a(NetworkWrapV2.b bVar, MallOnlineInfo mallOnlineInfo) {
                if (bVar == null && mallOnlineInfo != null) {
                    gVar.a(mallOnlineInfo);
                } else if (bVar != null) {
                    com.xunmeng.pinduoduo.chat.api.foundation.g gVar2 = gVar;
                    gVar2.b(com.pushsdk.a.d + bVar.f8959a, bVar.b);
                }
            }
        });
    }

    private void u(MallOnlineInfo mallOnlineInfo) {
        Set<WeakReference> set;
        if (mallOnlineInfo.convUid != null && (set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(this.k, mallOnlineInfo.convUid)) != null) {
            for (WeakReference weakReference : set) {
                a aVar = (a) weakReference.get();
                if (aVar != null) {
                    aVar.a(mallOnlineInfo);
                }
            }
        }
    }

    public void b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("mall_id", com.pushsdk.a.d);
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zt\u0005\u0007%s\u0005\u0007%s", "0", optString, com.xunmeng.pinduoduo.chat.api.foundation.f.e(jSONObject));
        if (TextUtils.equals(jSONObject.optString(Consts.PAGE_SOURCE, com.pushsdk.a.d), "manual")) {
            MallOnlineInfo mallOnlineInfo = new MallOnlineInfo(optString, "在线中", jSONObject.optString("ts", com.pushsdk.a.d));
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.r, optString, mallOnlineInfo);
            u(mallOnlineInfo);
        }
    }

    public void f(String str) {
        ScheduledFuture<?> scheduledFuture = this.q;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.q = null;
        }
    }

    public void g(String str, a aVar) {
        if (aVar == null) {
            return;
        }
        Set set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(this.k, str);
        if (set == null) {
            set = new CopyOnWriteArraySet();
        }
        set.add(new WeakReference(aVar));
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.k, str, set);
    }

    public void h(String str, a aVar) {
        Set set;
        if (aVar != null && (set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(this.k, str)) != null) {
            WeakReference weakReference = null;
            Iterator it = set.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                WeakReference weakReference2 = (WeakReference) it.next();
                if (((a) weakReference2.get()) == aVar) {
                    weakReference = weakReference2;
                    break;
                }
            }
            if (weakReference != null) {
                set.remove(weakReference);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(String str) {
        t(str, new com.xunmeng.pinduoduo.chat.api.foundation.g<MallOnlineInfo>() { // from class: com.xunmeng.pinduoduo.chat.mall.mall.component.aa.2
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            /* renamed from: d */
            public void a(MallOnlineInfo mallOnlineInfo) {
                aa.this.e(mallOnlineInfo);
            }

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            public void b(String str2, Object obj) {
            }
        });
    }

    private aa() {
    }

    private long s() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.apollo.a.l().y("chat.store_active_status_loop_query_time", "45"), 45);
    }

    public void d(final String str) {
        this.q = ThreadPool.getInstance().scheduleWithFixedDelay(ThreadBiz.Chat, "MallOnlineStatusService#query_mall_info_task", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.chat.mall.mall.component.ab

            /* renamed from: a  reason: collision with root package name */
            private final aa f11729a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f11729a.j(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11729a = this;
                this.b = str;
            }
        }, 0L, s(), TimeUnit.SECONDS);
    }

    public void e(final MallOnlineInfo mallOnlineInfo) {
        u(mallOnlineInfo);
        if (!TextUtils.isEmpty(mallOnlineInfo.convUid)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.r, mallOnlineInfo.convUid, mallOnlineInfo);
        }
        MessageCenter.getInstance().send(new Message0("chat_mall_online_info_update"));
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MallOnlineStatusService#handleResponse", new Runnable(mallOnlineInfo) { // from class: com.xunmeng.pinduoduo.chat.mall.mall.component.ac

            /* renamed from: a  reason: collision with root package name */
            private final MallOnlineInfo f11730a;

            @Override // java.lang.Runnable
            public void run() {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072ZX\u0005\u0007%s", "0", com.xunmeng.pinduoduo.chat.api.foundation.f.e(this.f11730a));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11730a = mallOnlineInfo;
            }
        });
    }
}
