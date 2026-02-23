package com.xunmeng.pinduoduo.arch.config.internal;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.j;
import com.xunmeng.pinduoduo.arch.config.k;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.net_interface.hera.a;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class UpdateManager {
    private final List<a> h;
    private final c i;
    private com.xunmeng.pinduoduo.arch.foundation.c j = com.xunmeng.pinduoduo.arch.foundation.c.c();

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum ResourceType {
        MONICA,
        AB,
        Config
    }

    public void b() {
        int u;
        Object[] objArr = new Object[1];
        List<a> list = this.h;
        if (list == null) {
            u = 0;
        } else {
            u = l.u(list);
        }
        objArr[0] = Integer.valueOf(u);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072mq\u0005\u0007%d", "0", objArr);
        List<a> list2 = this.h;
        if (list2 == null) {
            return;
        }
        Iterator V = l.V(list2);
        while (V.hasNext()) {
            a aVar = (a) V.next();
            ResourceType resourceType = aVar.c;
            if (aVar.f8163a != null) {
                Iterator<LocalProperty> it = aVar.f8163a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    LocalProperty next = it.next();
                    if (next == LocalProperty.MONICA_VERSION) {
                        if (d()) {
                            break;
                        }
                    } else {
                        String m = m(resourceType, next);
                        String k = k(next);
                        if (TextUtils.isEmpty(m)) {
                            m = null;
                        }
                        if (TextUtils.isEmpty(k)) {
                            k = null;
                        }
                        if (!com.xunmeng.pinduoduo.arch.foundation.b.e.c(m, k)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072mZ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", next.val, m, k);
                            aVar.d(next, k, "coldLaunch");
                            break;
                        }
                    }
                }
            }
        }
        l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.config.internal.UpdateManager$5  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass5 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8162a;

        static {
            int[] iArr = new int[LocalProperty.values().length];
            f8162a = iArr;
            try {
                iArr[LocalProperty.UID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8162a[LocalProperty.CHANNEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8162a[LocalProperty.APP_VERSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8162a[LocalProperty.ROM_VERSION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8162a[LocalProperty.CITY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8162a[LocalProperty.PDD_ID.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum LocalProperty {
        APP_VERSION("app_version"),
        ROM_VERSION("rom_version"),
        UID(GroupMemberFTSPO.UID),
        CITY("city"),
        CHANNEL("channel"),
        MONICA_VERSION("monica_version"),
        PDD_ID("pdd_id");
        
        public String val;

        LocalProperty(String str) {
            this.val = str;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public Set<LocalProperty> f8163a;
        public Set<LocalProperty> b;
        public ResourceType c;

        public abstract void d(LocalProperty localProperty, String str, String str2);

        public a(ResourceType resourceType) {
            this.c = resourceType;
        }
    }

    private String k(LocalProperty localProperty) {
        switch (l.b(AnonymousClass5.f8162a, localProperty.ordinal())) {
            case 1:
                return m.d().h();
            case 2:
                return this.j.e().j().get();
            case 3:
                return this.j.e().e();
            case 4:
                return this.j.f().b();
            case 5:
                String b = com.xunmeng.pinduoduo.net_interface.hera.a.a().b("city");
                if (TextUtils.isEmpty(b)) {
                    return com.pushsdk.a.d;
                }
                return b;
            case 6:
                return com.xunmeng.pinduoduo.arch.foundation.c.c().e().a();
            default:
                return null;
        }
    }

    private String m(ResourceType resourceType, LocalProperty localProperty) {
        if (localProperty == LocalProperty.MONICA_VERSION) {
            return String.valueOf(m.j().T());
        }
        j b = d.b();
        return b.f("KEY_LOCAL_PROPERTY_PREFIX_" + resourceType + localProperty.val, null);
    }

    private void n(ResourceType resourceType, LocalProperty localProperty, String str) {
        if (localProperty == LocalProperty.MONICA_VERSION || com.xunmeng.pinduoduo.arch.foundation.b.e.c(m(resourceType, localProperty), str)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = com.pushsdk.a.d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072nr\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", localProperty.val, resourceType, str);
        j b = d.b();
        b.e("KEY_LOCAL_PROPERTY_PREFIX_" + resourceType + localProperty.val, str);
    }

    public void c(ResourceType resourceType) {
        Logger.logI("PinRC.UpdateManager", "updateAllLocalProperty with latest value. resourceType: " + resourceType, "0");
        Iterator V = l.V(this.h);
        while (V.hasNext()) {
            a aVar = (a) V.next();
            if (resourceType == aVar.c) {
                HashSet<LocalProperty> hashSet = new HashSet(aVar.f8163a);
                hashSet.addAll(aVar.b);
                for (LocalProperty localProperty : hashSet) {
                    if (localProperty != LocalProperty.MONICA_VERSION) {
                        n(resourceType, localProperty, k(localProperty));
                    }
                }
            }
        }
    }

    public void e(LocalProperty localProperty, String str) {
        Iterator V = l.V(this.h);
        while (V.hasNext()) {
            a aVar = (a) V.next();
            ResourceType resourceType = aVar.c;
            if (com.xunmeng.pinduoduo.arch.foundation.b.e.c(m(resourceType, localProperty), str)) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00072ns\u0005\u0007%s\u0005\u0007%s", "0", resourceType, localProperty.val);
                return;
            } else if (aVar.b != null && aVar.b.contains(localProperty)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072nt\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", resourceType, localProperty, str);
                aVar.d(localProperty, str, "dynamicProperty");
            }
        }
    }

    public void f(String str) {
        e(LocalProperty.UID, str);
    }

    public void g(String str) {
        MonicaPushPayload monicaPushPayload = (MonicaPushPayload) com.xunmeng.pinduoduo.arch.config.internal.util.a.c(str, MonicaPushPayload.class);
        if (monicaPushPayload != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072nv\u0005\u0007%s", "0", str);
            ((com.xunmeng.pinduoduo.arch.config.internal.f.b) this.i).p(monicaPushPayload.forceUpdateKeys, null, "byPush");
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00072nw\u0005\u0007%s", "0", str);
    }

    public UpdateManager(c cVar, List<a> list) {
        this.i = cVar;
        this.h = list;
    }

    private void l() {
        m.j().m("ab_center.cur_version", false, new com.xunmeng.pinduoduo.arch.config.e() { // from class: com.xunmeng.pinduoduo.arch.config.internal.UpdateManager.2
            @Override // com.xunmeng.pinduoduo.arch.config.e
            public void a(String str, String str2, String str3) {
                if (com.xunmeng.pinduoduo.arch.foundation.b.e.c("ab_center.cur_version", str)) {
                    UpdateManager.this.d();
                }
            }
        });
        com.xunmeng.pinduoduo.net_interface.hera.a.a().d(new a.InterfaceC0748a() { // from class: com.xunmeng.pinduoduo.arch.config.internal.UpdateManager.3
            @Override // com.xunmeng.pinduoduo.net_interface.hera.a.InterfaceC0748a
            public void b() {
                UpdateManager.this.e(LocalProperty.CITY, com.xunmeng.pinduoduo.net_interface.hera.a.a().b("city"));
            }
        });
        m.d().i(new k.d() { // from class: com.xunmeng.pinduoduo.arch.config.internal.UpdateManager.4
            @Override // com.xunmeng.pinduoduo.arch.config.k.d
            public boolean a(String str) {
                UpdateManager.this.g(str);
                return true;
            }
        });
    }

    public void a() {
        ThreadPool.getInstance().scheduleTask(ThreadBiz.BS, "RemoteConfig#initExpAsync", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.internal.UpdateManager.1
            @Override // java.lang.Runnable
            public void run() {
                UpdateManager.this.b();
            }
        }, 2L, TimeUnit.SECONDS);
    }

    public boolean d() {
        long T = m.j().T();
        long c = i.c(m.j().t("ab_center.cur_version", "0"));
        if (c <= T) {
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072n1\u0005\u0007%d\u0005\u0007%s", "0", Long.valueOf(T), Long.valueOf(c));
        ((com.xunmeng.pinduoduo.arch.config.internal.f.b) this.i).p(null, Long.valueOf(c), "byConfig");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class MonicaPushPayload implements Serializable {
        @SerializedName("force_update_keys")
        List<String> forceUpdateKeys;

        private MonicaPushPayload() {
        }
    }
}
