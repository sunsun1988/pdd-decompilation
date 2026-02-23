package com.xunmeng.pinduoduo.apollo.c;

import com.xunmeng.core.ab.api.GlobalListener;
import com.xunmeng.core.ab.api.IAbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements com.xunmeng.core.ab.a.b {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apollo.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0381a implements IAbTest {

        /* renamed from: a  reason: collision with root package name */
        private Map<com.xunmeng.core.ab.api.e, com.xunmeng.pinduoduo.apollo.g.e> f6762a = new ConcurrentHashMap();
        private Map<com.xunmeng.core.ab.api.a, com.xunmeng.pinduoduo.arch.config.a> b = new ConcurrentHashMap();
        private Map<com.xunmeng.core.ab.api.b, com.xunmeng.pinduoduo.arch.config.f> c = new ConcurrentHashMap();

        @Override // com.xunmeng.core.ab.api.IAbTest
        public void addAbChangeListener(com.xunmeng.core.ab.api.e eVar) {
            if (eVar == null || ((com.xunmeng.pinduoduo.apollo.g.e) l.h(this.f6762a, eVar)) != null) {
                return;
            }
            eVar.getClass();
            com.xunmeng.pinduoduo.apollo.g.e a2 = b.a(eVar);
            l.I(this.f6762a, eVar, a2);
            com.xunmeng.pinduoduo.apollo.a.l().t(a2);
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public void removeAbChangeListener(com.xunmeng.core.ab.api.e eVar) {
            com.xunmeng.pinduoduo.apollo.g.e eVar2;
            if (eVar == null || (eVar2 = (com.xunmeng.pinduoduo.apollo.g.e) l.h(this.f6762a, eVar)) == null) {
                return;
            }
            this.f6762a.remove(eVar);
            com.xunmeng.pinduoduo.apollo.a.l().u(eVar2);
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public boolean staticRegisterABChangeListener(String str, boolean z, com.xunmeng.core.ab.api.a aVar) {
            if (((com.xunmeng.pinduoduo.arch.config.a) l.h(this.b, aVar)) != null) {
                return false;
            }
            aVar.getClass();
            com.xunmeng.pinduoduo.arch.config.a a2 = c.a(aVar);
            l.I(this.b, aVar, a2);
            return m.ad(str, z, a2);
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public void staticRegisterExpKeyChangedListener(String str, boolean z, com.xunmeng.core.ab.api.b bVar) {
            if (((com.xunmeng.pinduoduo.arch.config.f) l.h(this.c, bVar)) != null) {
                return;
            }
            bVar.getClass();
            com.xunmeng.pinduoduo.arch.config.f a2 = d.a(bVar);
            l.I(this.c, bVar, a2);
            m.aj(str, z, a2);
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public void staticRegisterGlobalListener(GlobalListener globalListener) {
            if (globalListener == null) {
                return;
            }
            m.ah(new j(globalListener));
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public boolean staticUnRegisterABChangeListener(String str, com.xunmeng.core.ab.api.a aVar) {
            com.xunmeng.pinduoduo.arch.config.a aVar2 = (com.xunmeng.pinduoduo.arch.config.a) l.h(this.b, aVar);
            if (aVar2 == null) {
                return false;
            }
            this.b.remove(aVar);
            return m.ae(str, aVar2);
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public void staticUnRegisterExpKeyChangeListener(String str, com.xunmeng.core.ab.api.b bVar) {
            com.xunmeng.pinduoduo.arch.config.f fVar = (com.xunmeng.pinduoduo.arch.config.f) l.h(this.c, bVar);
            if (fVar == null) {
                return;
            }
            this.c.remove(bVar);
            m.ak(str, fVar);
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public void staticUnRegisterGlobalListener(GlobalListener globalListener) {
            if (globalListener == null) {
                return;
            }
            m.ai(new j(globalListener));
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public String getExpTagByPageSn(String str) {
            return m.j().A(str);
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public String getExpTagForTrack(Map<String, String> map) {
            return m.j().B(map);
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public String getExpValue(String str, String str2) {
            return m.j().y(str, str2);
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public boolean getGrayValue(String str, boolean z) {
            return com.xunmeng.pinduoduo.apollo.a.l().D(str, z);
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public String getTag(String str) {
            return m.j().D(str);
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public boolean isFlowControl(String str, boolean z) {
            return com.xunmeng.pinduoduo.apollo.a.l().s(str, z);
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public boolean isUpdatedCurrentProcess(int i) {
            return m.j().s(i);
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public Boolean tryGetAbValue(String str, boolean z) {
            if (m.k()) {
                return Boolean.valueOf(isFlowControl(str, z));
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071Wj\u0005\u0007%s", "0", str);
            return null;
        }

        @Override // com.xunmeng.core.ab.api.IAbTest
        public String tryGetExpValue(String str, String str2) {
            if (m.k()) {
                return getExpValue(str, str2);
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071Wk\u0005\u0007%s", "0", str);
            return null;
        }
    }

    @Override // com.xunmeng.core.ab.a.b
    public IAbTest a() {
        return new C0381a();
    }

    @Override // com.xunmeng.core.ab.a.b
    public com.xunmeng.core.ab.api.c b() {
        return new com.xunmeng.core.ab.api.c() { // from class: com.xunmeng.pinduoduo.apollo.c.a.1
            @Override // com.xunmeng.core.ab.api.c
            public void a(boolean z) {
                com.xunmeng.pinduoduo.apollo.a.l().I().c(z);
            }

            @Override // com.xunmeng.core.ab.api.c
            public boolean b(String str) {
                return com.xunmeng.pinduoduo.apollo.a.l().I().d(str);
            }

            @Override // com.xunmeng.core.ab.api.c
            public String c(String str, String str2) {
                return com.xunmeng.pinduoduo.apollo.a.l().I().e(str, str2);
            }

            @Override // com.xunmeng.core.ab.api.c
            public String d(Map<String, String> map) {
                return com.xunmeng.pinduoduo.apollo.a.l().I().f(map);
            }
        };
    }
}
