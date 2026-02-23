package com.xunmeng.pinduoduo.chat.foundation.a;

import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c<T> implements b<T> {
    public static com.android.efix.a j;

    /* renamed from: a  reason: collision with root package name */
    private final List<T> f11021a;
    private final Object e;
    private final com.xunmeng.pinduoduo.chat.foundation.b.d<T, String> w;
    private a<T> x;

    private String y(T t) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{t}, this, j, false, 21562);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.w.b(t);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.a.b
    public void b(Collection<T> collection) {
        if (!com.android.efix.d.c(new Object[]{collection}, this, j, false, 21554).f1422a && collection != null && collection.size() != 0) {
            ArrayList arrayList = new ArrayList(collection);
            synchronized (this.e) {
                final HashMap hashMap = new HashMap(16);
                final ArrayList arrayList2 = new ArrayList();
                final ArrayList arrayList3 = new ArrayList();
                m.b.i(this.f11021a).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.foundation.a.g

                    /* renamed from: a  reason: collision with root package name */
                    private final c f11025a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                    public boolean test(Object obj) {
                        return this.f11025a.t(obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11025a = this;
                    }
                }).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, hashMap) { // from class: com.xunmeng.pinduoduo.chat.foundation.a.h

                    /* renamed from: a  reason: collision with root package name */
                    private final c f11026a;
                    private final Map b;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        this.f11026a.s(this.b, obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11026a = this;
                        this.b = hashMap;
                    }
                });
                m.b.i(arrayList).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, hashMap, arrayList3, arrayList2) { // from class: com.xunmeng.pinduoduo.chat.foundation.a.i

                    /* renamed from: a  reason: collision with root package name */
                    private final c f11027a;
                    private final Map b;
                    private final List c;
                    private final List d;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        this.f11027a.r(this.b, this.c, this.d, obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11027a = this;
                        this.b = hashMap;
                        this.c = arrayList3;
                        this.d = arrayList2;
                    }
                });
                final ArrayList arrayList4 = new ArrayList(hashMap.values());
                try {
                    com.xunmeng.pinduoduo.chat.api.foundation.m.a(d(), new com.xunmeng.pinduoduo.chat.api.foundation.c(arrayList4) { // from class: com.xunmeng.pinduoduo.chat.foundation.a.j

                        /* renamed from: a  reason: collision with root package name */
                        private final List f11028a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            Collections.sort(this.f11028a, (Comparator) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f11028a = arrayList4;
                        }
                    });
                } catch (Exception e) {
                    if (AbTest.isTrue("ab_chat_enable_conversation_error_log", true)) {
                        PLog.logI("DataSetImpl", ((Collection) m.b.i(arrayList4).n(k.f11029a).n(l.f11030a).c(new ArrayList())).toString(), "0");
                    }
                    PLog.logE("DataSetImpl", Log.getStackTraceString(e), "0");
                    com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
                }
                this.f11021a.clear();
                this.f11021a.addAll(arrayList4);
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList2) != 0 || com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList3) != 0) {
                    this.x.d(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, arrayList2, arrayList3) { // from class: com.xunmeng.pinduoduo.chat.foundation.a.m

                        /* renamed from: a  reason: collision with root package name */
                        private final c f11031a;
                        private final List b;
                        private final List c;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            this.f11031a.n(this.b, this.c, (t) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f11031a = this;
                            this.b = arrayList2;
                            this.c = arrayList3;
                        }
                    });
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.a.b
    public void c(Collection<T> collection) {
        if (!com.android.efix.d.c(new Object[]{collection}, this, j, false, 21555).f1422a && collection != null && collection.size() != 0) {
            final ArrayList arrayList = new ArrayList(collection);
            new Runnable(this, arrayList) { // from class: com.xunmeng.pinduoduo.chat.foundation.a.n

                /* renamed from: a  reason: collision with root package name */
                private final c f11032a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11032a.l(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11032a = this;
                    this.b = arrayList;
                }
            }.run();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.a.b
    public void g() {
        if (com.android.efix.d.c(new Object[0], this, j, false, 21553).f1422a) {
            return;
        }
        synchronized (this.e) {
            this.f11021a.clear();
            this.x.d(e.f11023a);
            this.x.e();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.a.b
    public void h(t<T> tVar) {
        if (com.android.efix.d.c(new Object[]{tVar}, this, j, false, 21556).f1422a) {
            return;
        }
        this.x.b(tVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.a.b
    public void i(t<T> tVar) {
        if (com.android.efix.d.c(new Object[]{tVar}, this, j, false, 21561).f1422a) {
            return;
        }
        this.x.c(tVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.foundation.a.b
    /* renamed from: k */
    public List<T> f() {
        ArrayList arrayList;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, j, false, 21546);
        if (c.f1422a) {
            return (List) c.b;
        }
        synchronized (this.e) {
            arrayList = new ArrayList(this.f11021a);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Conversation p(Object obj) {
        if (obj instanceof Conversation) {
            return (Conversation) obj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void l(List list) {
        synchronized (this.e) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.f11021a) > 0) {
                final ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    arrayList2.add(y(V.next()));
                }
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.f11021a);
                while (V2.hasNext()) {
                    Object next = V2.next();
                    if (arrayList2.contains(y(next))) {
                        hashSet.add(y(next));
                        V2.remove();
                        arrayList.add(next);
                    }
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) != 0) {
                    this.x.d(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, arrayList) { // from class: com.xunmeng.pinduoduo.chat.foundation.a.f

                        /* renamed from: a  reason: collision with root package name */
                        private final c f11024a;
                        private final List b;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            this.f11024a.m(this.b, (t) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f11024a = this;
                            this.b = arrayList;
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(List list, List list2, t tVar) {
        tVar.d(new ArrayList(this.f11021a));
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            tVar.c(list);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list2) != 0) {
            tVar.e(list2);
        }
    }

    public c() {
        this.f11021a = new ArrayList();
        this.e = new Object();
        this.x = new a<>();
        this.w = d.f11022a;
    }

    public c(com.xunmeng.pinduoduo.chat.foundation.b.d<T, String> dVar) {
        this.f11021a = new ArrayList();
        this.e = new Object();
        this.x = new a<>();
        this.w = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(List list, t tVar) {
        tVar.f(list);
        tVar.d(new ArrayList(this.f11021a));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void r(Map map, List list, List list2, Object obj) {
        String y = y(obj);
        if (map.containsKey(y)) {
            list.add(obj);
        } else {
            list2.add(obj);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, y, obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void s(Map map, Object obj) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, y(obj), obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ boolean t(Object obj) {
        if (y(obj) != null) {
            return true;
        }
        return false;
    }

    public Comparator<T> d() {
        return null;
    }
}
