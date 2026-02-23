package com.xunmeng.pinduoduo.rocket;

import android.app.Application;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.appinit.annotations.PROCESS;
import com.xunmeng.pinduoduo.appinit.annotations.STAGE;
import com.xunmeng.pinduoduo.appinit.annotations.THREAD;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.rocket.core.a;
import com.xunmeng.pinduoduo.rocket.core.a.b;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private HashMap<STAGE, Map<THREAD, Set<String>>> f = new HashMap<>();
    private HashSet<String> g;
    private HashSet<String> h;
    private List<PddRocketTask> i;
    private com.xunmeng.pinduoduo.rocket.core.a j;

    private List<com.xunmeng.pinduoduo.rocket.a.a> l() {
        Set<String> set;
        LinkedList linkedList = new LinkedList();
        HashSet hashSet = new HashSet();
        Map<THREAD, Set<String>> map = this.f.get(STAGE.AppInit);
        if (map != null && (set = map.get(THREAD.BACKGROUND)) != null) {
            hashSet = set;
        }
        linkedList.add(com.xunmeng.pinduoduo.rocket.a.b.g(hashSet));
        HashSet hashSet2 = new HashSet();
        hashSet2.add(com.xunmeng.pinduoduo.rocket.a.b.f19976a);
        Map<THREAD, Set<String>> map2 = this.f.get(STAGE.HomeReadyInit);
        if (map2 != null) {
            Set<String> set2 = map2.get(THREAD.BACKGROUND);
            Set<String> set3 = map2.get(THREAD.MAIN);
            if (set2 != null) {
                hashSet2.addAll(set2);
            }
            if (set3 != null) {
                hashSet2.addAll(set3);
            }
        }
        linkedList.add(com.xunmeng.pinduoduo.rocket.a.b.h(hashSet2));
        HashSet hashSet3 = new HashSet();
        hashSet3.add(com.xunmeng.pinduoduo.rocket.a.b.b);
        Map<THREAD, Set<String>> map3 = this.f.get(STAGE.HomeIdleInit);
        if (map3 != null) {
            Set<String> set4 = map3.get(THREAD.BACKGROUND);
            Set<String> set5 = map3.get(THREAD.MAIN);
            if (set4 != null) {
                hashSet3.addAll(set4);
            }
            if (set5 != null) {
                hashSet3.addAll(set5);
            }
        }
        linkedList.add(com.xunmeng.pinduoduo.rocket.a.b.i(hashSet3));
        return linkedList;
    }

    private List<PddRocketTask> n(List<PddRocketTask> list) {
        LinkedList linkedList = new LinkedList();
        for (PddRocketTask pddRocketTask : list) {
            if (!STAGE.AppInit.equals(pddRocketTask.o()) || !THREAD.MAIN.equals(pddRocketTask.n())) {
                break;
            }
            linkedList.add(pddRocketTask);
            v(pddRocketTask.o(), pddRocketTask.n(), pddRocketTask.j());
        }
        return linkedList;
    }

    private List<com.xunmeng.pinduoduo.rocket.core.c> o(Application application, List<PddRocketTask> list) {
        LinkedList linkedList = new LinkedList();
        for (PddRocketTask pddRocketTask : list) {
            if (STAGE.AppInit.equals(pddRocketTask.o()) && THREAD.BACKGROUND.equals(pddRocketTask.n())) {
                linkedList.add(s(application, pddRocketTask, null));
                v(pddRocketTask.o(), pddRocketTask.n(), pddRocketTask.j());
            }
        }
        return linkedList;
    }

    private List<com.xunmeng.pinduoduo.rocket.core.c> p(Application application, List<PddRocketTask> list) {
        LinkedList linkedList = new LinkedList();
        for (PddRocketTask pddRocketTask : list) {
            if (STAGE.HomeReadyInit.equals(pddRocketTask.o())) {
                linkedList.add(s(application, pddRocketTask, com.xunmeng.pinduoduo.rocket.a.b.f19976a));
                v(pddRocketTask.o(), pddRocketTask.n(), pddRocketTask.j());
            }
        }
        return linkedList;
    }

    private List<com.xunmeng.pinduoduo.rocket.core.c> q(Application application, List<PddRocketTask> list) {
        LinkedList linkedList = new LinkedList();
        for (PddRocketTask pddRocketTask : list) {
            if (STAGE.HomeIdleInit.equals(pddRocketTask.o())) {
                linkedList.add(s(application, pddRocketTask, com.xunmeng.pinduoduo.rocket.a.b.b));
                v(pddRocketTask.o(), pddRocketTask.n(), pddRocketTask.j());
            }
        }
        return linkedList;
    }

    private List<com.xunmeng.pinduoduo.rocket.core.c> r(Application application, List<PddRocketTask> list) {
        LinkedList linkedList = new LinkedList();
        for (PddRocketTask pddRocketTask : list) {
            if (STAGE.UserIdleInit.equals(pddRocketTask.o())) {
                linkedList.add(s(application, pddRocketTask, com.xunmeng.pinduoduo.rocket.a.b.c));
                v(pddRocketTask.o(), pddRocketTask.n(), pddRocketTask.j());
            }
        }
        return linkedList;
    }

    private String t(Collection<PddRocketTask> collection) {
        StringBuilder sb = new StringBuilder();
        for (PddRocketTask pddRocketTask : collection) {
            sb.append(pddRocketTask.j());
            sb.append(", ");
        }
        return sb.toString();
    }

    private static String u(Collection<com.xunmeng.pinduoduo.rocket.core.c> collection) {
        StringBuilder sb = new StringBuilder();
        for (com.xunmeng.pinduoduo.rocket.core.c cVar : collection) {
            sb.append(cVar.f);
            sb.append(", ");
        }
        return sb.toString();
    }

    private void v(STAGE stage, THREAD thread, String str) {
        Map<THREAD, Set<String>> map = this.f.get(stage);
        if (map == null) {
            map = new HashMap<>();
            this.f.put(stage, map);
        }
        Set<String> set = map.get(thread);
        if (set == null) {
            set = new HashSet<>();
            map.put(thread, set);
        }
        set.add(str);
    }

    public HashSet<String> d() {
        HashSet<String> hashSet = this.g;
        if (hashSet == null) {
            return new HashSet<>();
        }
        return hashSet;
    }

    public HashSet<String> e() {
        HashSet<String> hashSet = this.h;
        if (hashSet == null) {
            return new HashSet<>();
        }
        return hashSet;
    }

    private com.xunmeng.pinduoduo.rocket.core.a k(Application application, b bVar, List<PddRocketTask> list, PROCESS process) {
        List<com.xunmeng.pinduoduo.rocket.core.c> o = o(application, list);
        String str = a.f19975a;
        Logger.logI(str, "process[" + process + "] [" + STAGE.AppInit + "/" + THREAD.BACKGROUND + "] task list(" + o.size() + "): " + u(o), "0");
        LinkedList linkedList = new LinkedList(o);
        List<com.xunmeng.pinduoduo.rocket.core.c> p = p(application, list);
        String str2 = a.f19975a;
        Logger.logI(str2, "process[" + process + "] [" + STAGE.HomeReadyInit + "] task list(" + p.size() + "): " + u(p), "0");
        linkedList.addAll(p);
        List<com.xunmeng.pinduoduo.rocket.core.c> q = q(application, list);
        String str3 = a.f19975a;
        Logger.logI(str3, "process[" + process + "] [" + STAGE.HomeIdleInit + "] task list(" + q.size() + "): " + u(q), "0");
        linkedList.addAll(q);
        List<com.xunmeng.pinduoduo.rocket.core.c> r = r(application, list);
        String str4 = a.f19975a;
        Logger.logI(str4, "process[" + process + "] [" + STAGE.UserIdleInit + "] task list(" + r.size() + "): " + u(r), "0");
        linkedList.addAll(r);
        linkedList.addAll(l());
        if (!linkedList.isEmpty()) {
            com.xunmeng.pinduoduo.rocket.core.a c = com.xunmeng.pinduoduo.rocket.core.a.c(new a.C0813a().g(process.getName()).h(new b.a() { // from class: com.xunmeng.pinduoduo.rocket.d.1
                @Override // com.xunmeng.pinduoduo.rocket.core.a.b.a
                public void b(String str5) {
                    Logger.logD(a.f19975a, str5, "0");
                }
            }).d(bVar.d).f(linkedList));
            if (bVar.b) {
                new com.xunmeng.pinduoduo.rocket.b.a.b().a(c, Long.valueOf(bVar.c));
            }
            return c;
        }
        return null;
    }

    private List<PddRocketTask> m(PROCESS process, b bVar, boolean z) {
        h a2 = f.a(process, bVar, z);
        List<PddRocketTask> a3 = a2.a();
        this.g = a2.b();
        this.h = a2.c();
        String str = a.f19975a;
        Logger.logI(str, "process[" + process + "] start task (" + this.g.size() + "): " + this.g, "0");
        String str2 = a.f19975a;
        Logger.logI(str2, "process[" + process + "] Abandoned startup tasks (" + this.h.size() + "): " + this.h, "0");
        return a3;
    }

    private com.xunmeng.pinduoduo.rocket.core.c s(final Application application, final PddRocketTask pddRocketTask, String str) {
        if (!TextUtils.isEmpty(str)) {
            pddRocketTask.k().add(str);
        }
        return new com.xunmeng.pinduoduo.rocket.core.c(pddRocketTask.j(), pddRocketTask.l().priority, pddRocketTask.k()) { // from class: com.xunmeng.pinduoduo.rocket.d.2
            @Override // com.xunmeng.pinduoduo.rocket.core.c
            public void d() {
                super.d();
                if (THREAD.MAIN.equals(pddRocketTask.n())) {
                    com.xunmeng.pinduoduo.rocket.core.a.f.b(new Runnable() { // from class: com.xunmeng.pinduoduo.rocket.d.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            pddRocketTask.run(application);
                        }
                    });
                } else {
                    pddRocketTask.run(application);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(b bVar, boolean z) {
        PROCESS a2 = e.a(NewBaseApplication.c(), bVar.f19977a);
        if (a2 == null) {
            return;
        }
        List<PddRocketTask> m = m(a2, bVar, z);
        this.i = n(m);
        String str = a.f19975a;
        Logger.logI(str, "process[" + a2 + "] [" + STAGE.AppInit + "/" + THREAD.MAIN + "] task list(" + this.i.size() + "): " + t(this.i), "0");
        this.j = k(NewBaseApplication.c(), bVar, m, a2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<PddRocketTask> b() {
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.xunmeng.pinduoduo.rocket.core.a c() {
        return this.j;
    }
}
