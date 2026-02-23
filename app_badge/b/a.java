package com.xunmeng.pinduoduo.app_badge.b;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_badge.c;
import com.xunmeng.pinduoduo.app_badge.enitity.BadgeResult;
import com.xunmeng.pinduoduo.app_badge.enitity.RelatedKeys;
import com.xunmeng.pinduoduo.app_badge.enitity.TabBadgeEnitity;
import com.xunmeng.pinduoduo.chat.api.foundation.o;
import com.xunmeng.pinduoduo.home.base.interfaces.IHomeBiz;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.threadpool.z;
import com.xunmeng.router.Router;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends com.xunmeng.pinduoduo.chat.api.foundation.a {
    private IHomeBiz i;
    private b j;
    private int[] k;
    private C0391a q;

    /* renamed from: a  reason: collision with root package name */
    public ConcurrentHashMap<Integer, RelatedKeys> f6940a = new ConcurrentHashMap<>();
    public ConcurrentHashMap<String, Integer> b = new ConcurrentHashMap<>();
    public CopyOnWriteArraySet<String> c = new CopyOnWriteArraySet<>();
    public CopyOnWriteArraySet<String> d = new CopyOnWriteArraySet<>();
    private CopyOnWriteArraySet<String> r = new CopyOnWriteArraySet<>();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_badge.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0391a implements c {
        @Override // com.xunmeng.pinduoduo.app_badge.c
        public void a(final BadgeResult badgeResult) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00071Zs\u0005\u0007%s", "0", badgeResult.toString());
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "HomeBadge#HomeBadgeChangListener", new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.app_badge.b.a.a.1
                @Override // com.xunmeng.pinduoduo.threadpool.an
                public String getSubName() {
                    return ao.a(this);
                }

                @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
                public boolean isNoLog() {
                    return z.a(this);
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_fix_npe_change_5860", true)) {
                        Integer num = (Integer) l.g(a.f().b, badgeResult.key);
                        if (num != null) {
                            a.f().g(p.b(num));
                        }
                    } else if (a.f().b.containsKey(badgeResult.key)) {
                        a.f().g(p.b((Integer) l.g(a.f().b, badgeResult.key)));
                    }
                    a.f().h();
                }
            });
        }
    }

    public synchronized void g(int i) {
        int i2;
        int i3;
        List<String> s = f().s(i);
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        if (!com.xunmeng.pinduoduo.app_badge.a.a.a(s)) {
            sb.append("handleTabShowResult [Group:");
            sb.append(i);
            sb.append("],tabCount:");
            sb.append("[");
            i2 = 0;
            for (int i4 = 0; i4 < l.u(s); i4++) {
                if (com.xunmeng.pinduoduo.app_badge.a.a.d((String) l.y(s, i4))) {
                    int b = com.xunmeng.pinduoduo.app_badge.b.b((String) l.y(s, i4));
                    i2 += b;
                    sb.append((String) l.y(s, i4));
                    sb.append(":");
                    sb.append(b);
                }
            }
            sb.append("]");
            sb.append("; tabCount:");
            sb.append(i2);
            sb.append(";");
        } else {
            i2 = 0;
        }
        List<String> t = f().t(i);
        if (!com.xunmeng.pinduoduo.app_badge.a.a.a(t)) {
            sb.append("tabDot:[");
            int i5 = 0;
            for (int i6 = 0; i6 < l.u(t); i6++) {
                int b2 = com.xunmeng.pinduoduo.app_badge.b.b((String) l.y(t, i6));
                i5 += b2;
                sb.append((String) l.y(t, i6));
                sb.append(":");
                sb.append(b2);
                sb.append(";");
            }
            if (i5 > 0) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            sb.append("] ,showDot:");
            sb.append(i3);
            sb.append(";");
        } else {
            i3 = 0;
        }
        BadgeResult badgeResult = new BadgeResult();
        if (i3 > 0) {
            z = true;
        }
        badgeResult.showDot = z;
        badgeResult.group = i;
        badgeResult.count = i2;
        sb.append(badgeResult.toString());
        PLog.logI("PDD.BadgeManagerV2.HomeBadge", sb.toString(), "0");
        f().B(badgeResult, f().j);
    }

    private void A() {
        PLog.logI("PDD.BadgeManagerV2.HomeBadge", "initConfigEnd homeDotKeyWhiteList:" + f().d.toString(), "0");
        PLog.logI("PDD.BadgeManagerV2.HomeBadge", "initConfigEnd homeBadgeKeyWhiteList=" + f().c.toString(), "0");
        PLog.logI("PDD.BadgeManagerV2.HomeBadge", "initConfigEnd keyRelatedGroupMap:" + f().b.toString(), "0");
    }

    public static synchronized void e(b bVar) {
        synchronized (a.class) {
            f().j = bVar;
            f().q = new C0391a();
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_home_badge_clear_data_5850", true)) {
                f().f6940a.clear();
                f().b.clear();
                f().c.clear();
                f().d.clear();
            }
            f().y();
            if (f().k != null && f().k.length >= 1) {
                f().r.clear();
                for (int i = 0; i < f().k.length; i++) {
                    f().u(l.b(f().k, i));
                }
                if (com.xunmeng.pinduoduo.app_badge.a.a.e() && !com.xunmeng.pinduoduo.app_badge.a.a.a(f().r)) {
                    com.xunmeng.pinduoduo.app_badge.b.e(com.xunmeng.pinduoduo.app_badge.a.c.c(f().r));
                    com.xunmeng.pinduoduo.app_badge.a.e.clear();
                    com.xunmeng.pinduoduo.app_badge.a.e.addAll(f().r);
                    PLog.logI("PDD.BadgeManagerV2.HomeBadge", "tab keys" + com.xunmeng.pinduoduo.app_badge.a.e.toString(), "0");
                }
                f().A();
                for (Map.Entry<Integer, RelatedKeys> entry : f().f6940a.entrySet()) {
                    if (entry != null && entry.getValue() != null && entry.getKey() != null && (!com.xunmeng.pinduoduo.app_badge.a.a.a(entry.getValue().relatedBadgeKeys) || !com.xunmeng.pinduoduo.app_badge.a.a.a(entry.getValue().relatedDotKeys))) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00071ZU\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", entry.getKey(), entry.getValue().relatedBadgeKeys, entry.getValue().relatedDotKeys);
                        com.xunmeng.pinduoduo.app_badge.a.i(entry.getValue().relatedBadgeKeys, entry.getValue().relatedDotKeys, f().q);
                    }
                }
                return;
            }
            PLog.logW(com.pushsdk.a.d, "\u0005\u00071Zu", "0");
        }
    }

    public static a f() {
        return (a) o.a(a.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void l() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000720n", "0");
        this.i = (IHomeBiz) Router.build("home_base").getGlobalService(IHomeBiz.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void m() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000720T", "0");
        f().h();
    }

    private void B(final BadgeResult badgeResult, final b bVar) {
        ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "HomeBadge#postMainThreadShow", new Runnable() { // from class: com.xunmeng.pinduoduo.app_badge.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(badgeResult);
                }
            }
        });
    }

    private List<String> s(int i) {
        RelatedKeys relatedKeys;
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_fix_npe_getRelatedBadgeKeys_5860", true)) {
            ConcurrentHashMap<Integer, RelatedKeys> concurrentHashMap = f().f6940a;
            if (concurrentHashMap != null && (relatedKeys = (RelatedKeys) l.g(concurrentHashMap, Integer.valueOf(i))) != null) {
                return relatedKeys.relatedBadgeKeys;
            }
            return null;
        } else if (f().f6940a != null && l.g(f().f6940a, Integer.valueOf(i)) != null) {
            return ((RelatedKeys) l.g(f().f6940a, Integer.valueOf(i))).relatedBadgeKeys;
        } else {
            return null;
        }
    }

    private List<String> t(int i) {
        RelatedKeys relatedKeys;
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_fix_npe_getRelatedDotKeys_5860", true)) {
            ConcurrentHashMap<Integer, RelatedKeys> concurrentHashMap = f().f6940a;
            if (concurrentHashMap != null && (relatedKeys = (RelatedKeys) l.g(concurrentHashMap, Integer.valueOf(i))) != null) {
                return relatedKeys.relatedDotKeys;
            }
            return null;
        } else if (f().f6940a != null && l.g(f().f6940a, Integer.valueOf(i)) != null) {
            return ((RelatedKeys) l.g(f().f6940a, Integer.valueOf(i))).relatedDotKeys;
        } else {
            return null;
        }
    }

    private void u(int i) {
        List<String> s = f().s(i);
        if (!com.xunmeng.pinduoduo.app_badge.a.a.a(s)) {
            f().r.addAll(s);
            for (int i2 = 0; i2 < l.u(s); i2++) {
                l.J(f().b, (String) l.y(s, i2), Integer.valueOf(i));
            }
        }
        List<String> t = f().t(i);
        if (!com.xunmeng.pinduoduo.app_badge.a.a.a(t)) {
            for (int i3 = 0; i3 < l.u(t); i3++) {
                l.J(f().b, (String) l.y(t, i3), Integer.valueOf(i));
            }
        }
    }

    private void v() {
        if (f().i != null && f().i.getBottomTabs() != null) {
            f().k = f().i.getBottomTabs();
            com.xunmeng.pinduoduo.app_badge.b.d(com.xunmeng.pinduoduo.app_badge.a.c.c(f().k));
        }
    }

    private void w(List<TabBadgeEnitity> list) {
        if (com.xunmeng.pinduoduo.app_badge.a.a.a(list)) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u0007207", "0");
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            TabBadgeEnitity tabBadgeEnitity = (TabBadgeEnitity) V.next();
            if (tabBadgeEnitity != null) {
                if (!com.xunmeng.pinduoduo.app_badge.a.a.a(tabBadgeEnitity.dot_keys)) {
                    f().d.addAll(tabBadgeEnitity.dot_keys);
                }
                if (!com.xunmeng.pinduoduo.app_badge.a.a.a(tabBadgeEnitity.badge_keys)) {
                    f().c.addAll(tabBadgeEnitity.badge_keys);
                }
                if (!com.xunmeng.pinduoduo.app_badge.a.a.a(tabBadgeEnitity.dot_keys) || !com.xunmeng.pinduoduo.app_badge.a.a.a(tabBadgeEnitity.badge_keys)) {
                    RelatedKeys relatedKeys = new RelatedKeys();
                    relatedKeys.relatedBadgeKeys = tabBadgeEnitity.badge_keys;
                    relatedKeys.relatedDotKeys = tabBadgeEnitity.dot_keys;
                    l.J(f().f6940a, Integer.valueOf(tabBadgeEnitity.group_index), relatedKeys);
                }
            }
        }
    }

    private List<TabBadgeEnitity> x() {
        String y;
        if (com.aimi.android.common.auth.b.S()) {
            y = com.xunmeng.pinduoduo.apollo.a.l().y("chat.elder_badge_tab_config", com.pushsdk.a.d);
            if (TextUtils.isEmpty(y)) {
                y = com.xunmeng.pinduoduo.basekit.d.a.b(NewBaseApplication.getContext(), "elder_badge_tabs_config.json");
            }
        } else {
            y = com.xunmeng.pinduoduo.apollo.a.l().y("chat.badge_tab_config", com.pushsdk.a.d);
            if (TextUtils.isEmpty(y)) {
                y = com.xunmeng.pinduoduo.basekit.d.a.b(NewBaseApplication.getContext(), "badge_tabs_config.json");
            }
        }
        return com.xunmeng.pinduoduo.app_badge.a.c.d(y, TabBadgeEnitity.class);
    }

    private void y() {
        f().w(f().x());
        f().v();
    }

    private void z() {
        List d = com.xunmeng.pinduoduo.app_badge.a.c.d(com.xunmeng.pinduoduo.app_badge.b.g(), Integer.class);
        if (com.xunmeng.pinduoduo.app_badge.a.a.a(d)) {
            return;
        }
        f().k = new int[l.u(d)];
        for (int i = 0; i < l.u(d); i++) {
            f().k[i] = p.b((Integer) l.y(d, i));
        }
    }

    public void h() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_badge_compute_icon_count_new_switch_580", true)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("computeTotalCount:");
        if (f().k == null) {
            z();
            if (f().k == null) {
                PLog.logW(com.pushsdk.a.d, "\u0005\u000720y", "0");
                return;
            }
        }
        int i = 0;
        for (int i2 = 0; i2 < f().k.length; i2++) {
            int b = l.b(f().k, i2);
            RelatedKeys relatedKeys = (RelatedKeys) l.g(f().f6940a, Integer.valueOf(b));
            if (relatedKeys != null && !com.xunmeng.pinduoduo.app_badge.a.a.a(relatedKeys.relatedBadgeKeys)) {
                CopyOnWriteArrayList<String> copyOnWriteArrayList = relatedKeys.relatedBadgeKeys;
                sb.append("[group:");
                sb.append(b);
                sb.append("],");
                sb.append("[");
                for (int i3 = 0; i3 < l.u(copyOnWriteArrayList); i3++) {
                    if (com.xunmeng.pinduoduo.app_badge.a.a.d((String) l.y(copyOnWriteArrayList, i3))) {
                        int b2 = com.xunmeng.pinduoduo.app_badge.b.b((String) l.y(copyOnWriteArrayList, i3));
                        i += b2;
                        sb.append((String) l.y(copyOnWriteArrayList, i3));
                        sb.append(":");
                        sb.append(b2);
                        sb.append(";");
                    }
                }
                sb.append("]");
            }
        }
        sb.append(";totalCount:");
        sb.append(i);
        PLog.logI("PDD.BadgeManagerV2.HomeBadge", sb.toString(), "0");
        a.a.a.a.a(NewBaseApplication.getContext(), i);
    }
}
