package com.xunmeng.pinduoduo.album.plugin.support;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.android.efix.a;
import com.android.efix.e;
import com.xunmeng.effect_core_api.foundation.d;
import com.xunmeng.effect_core_api.foundation.o;
import com.xunmeng.effect_core_api.foundation.thread.IThreadV2;
import com.xunmeng.pinduoduo.album.api.config.IAlbumBasicService;
import com.xunmeng.pinduoduo.album.api.interfaces.IResourceMaterialLoad;
import com.xunmeng.pinduoduo.album.api.plugin.IAlbumService;
import com.xunmeng.pinduoduo.album.plugin.support.AlbumPlugin;
import com.xunmeng.pinduoduo.album.plugin.support.AlbumServiceImp;
import com.xunmeng.pinduoduo.album.video.api.services.IAlgoSysService;
import com.xunmeng.pinduoduo.album.video.api.services.IFaceDetectorService;
import com.xunmeng.pinduoduo.album.video.api.services.IVideoFilterSaveService;
import com.xunmeng.pinduoduo.album.video.api.utils.TAG_IMPL;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.effect.e_component.report.BasicReportStage;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMember;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMemberType;
import com.xunmeng.pinduoduo.effect.e_component.utils.Suppliers;
import com.xunmeng.pinduoduo.effect.e_component.utils.i;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class AlbumServiceImp implements IAlbumService {

    /* renamed from: a  reason: collision with root package name */
    public static final String f6197a = TAG_IMPL.build("AlbumServiceImp");
    public static boolean b = d.a().AB().a("ab_effect_pre_load_plugin_68400", false);
    public static a efixTag;
    public i<IAlbumService> c = Suppliers.a(AlbumServiceImp$$Lambda$0.f6198a);

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    private static class CacheMethodStage extends BasicReportStage {
        public static a efixTag;
        @ReportMemberType(ReportMemberType.MemberType.TAG)
        @ReportMember("interface_name")
        public String interface_name;
        @ReportMemberType(ReportMemberType.MemberType.TAG)
        @ReportMember("method_retain")
        public int method_retain;
        @ReportMemberType(ReportMemberType.MemberType.TAG)
        @ReportMember("name")
        public final String name;

        public CacheMethodStage(int i) {
            super(i);
            this.name = "effect_album_plugin";
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public class ProxyService<T> {
        public static a efixTag;
        private Class<T> e;
        private T f;
        private AtomicReference<T> g = new AtomicReference<>(null);
        private final CopyOnWriteArrayList<Pair<Method, Object[]>> h = new CopyOnWriteArrayList<>();

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Pdd */
        /* loaded from: classes3.dex */
        public class a_1 {
            public static a efixTag;
            public Object b;
            public boolean c;

            private a_1() {
            }
        }

        private void i(Method method, Object[] objArr) {
            if (com.android.efix.d.c(new Object[]{method, objArr}, this, efixTag, false, 20066).f1422a) {
                return;
            }
            d.a().LOG().f(AlbumServiceImp.f6197a, "checkAndCacheInvoke, isPluginReady:%s, method:%s", Boolean.valueOf(AlbumPlugin.f6196a.g()), method.getName());
            if (AlbumPlugin.f6196a.g()) {
                return;
            }
            this.h.add(new Pair<>(method, objArr));
            d.a().LOG().h(AlbumServiceImp.f6197a, "checkAndCacheInvoke, cache method:%s", method.getName());
        }

        private void j(Method method, ProxyService<T>.a_1 a_1Var) {
            if (com.android.efix.d.c(new Object[]{method, a_1Var}, this, efixTag, false, 20069).f1422a) {
                return;
            }
            if (this.g.get() != AlbumServiceImp.this.c.get() && this.g.get() != null) {
                d.a().LOG().f(AlbumServiceImp.f6197a, "tryInvokeCacheMethod , isPluginReady: %s, methodCache.size: %s", Boolean.valueOf(AlbumPlugin.f6196a.g()), Integer.valueOf(l.x(this.h)));
                if (AlbumPlugin.f6196a.g() && l.x(this.h) != 0) {
                    Iterator<Pair<Method, Object[]>> it = this.h.iterator();
                    while (it.hasNext()) {
                        Pair<Method, Object[]> next = it.next();
                        try {
                            d.a().LOG().h(AlbumServiceImp.f6197a, "tryInvokeCacheMethod invoke %s", ((Method) next.first).getName());
                            a_1Var.b = ((Method) next.first).invoke(this.g.get(), (Object[]) next.second);
                            a_1Var.c = TextUtils.equals(((Method) next.first).getName(), method.getName());
                            d.a().LOG().h(AlbumServiceImp.f6197a, "tryInvokeCacheMethod Method %s hitCache %s", ((Method) next.first).getName(), Boolean.valueOf(a_1Var.c));
                        } catch (Exception e) {
                            com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(e, AlbumServiceImp.f6197a);
                        }
                    }
                    this.h.clear();
                    return;
                }
                return;
            }
            d.a().LOG().e(AlbumServiceImp.f6197a, "no need InvokeCacheMethod");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public void c() {
            boolean z;
            boolean z2;
            if (com.android.efix.d.c(new Object[0], this, efixTag, false, 20092).f1422a) {
                return;
            }
            d.a().LOG().j(AlbumServiceImp.f6197a, "initRealImplIfNeeded");
            if (this.e == null) {
                d.a().LOG().j(AlbumServiceImp.f6197a, "initRealImpl serviceCls is null");
                return;
            }
            AlbumServiceImp albumServiceImp = AlbumServiceImp.this;
            if (this.g.get() == null) {
                z = true;
            } else {
                z = false;
            }
            IAlbumService a2 = albumServiceImp.a(z);
            if (this.g.get() != null && a2 != AlbumServiceImp.this.c.get() && this.g.get() == a2) {
                z2 = false;
            } else {
                z2 = true;
            }
            d.a().LOG().h(AlbumServiceImp.f6197a, "initRealImpl needRefresh: %s", Boolean.valueOf(z2));
            if (z2) {
                l(a2);
            }
        }

        private void l(IAlbumService iAlbumService) {
            if (com.android.efix.d.c(new Object[]{iAlbumService}, this, efixTag, false, 20094).f1422a) {
                return;
            }
            d.a().LOG().j(AlbumServiceImp.f6197a, "doInitRealImpl");
            if (l.R(this.e.getName(), IResourceMaterialLoad.class.getName())) {
                this.g.set(iAlbumService.createResourceMaterialLoad());
            } else if (l.R(this.e.getName(), IVideoFilterSaveService.class.getName())) {
                this.g.set(iAlbumService.createVideoFilterSaveService());
            } else if (l.R(this.e.getName(), IAlbumBasicService.class.getName())) {
                this.g.set(iAlbumService.createAlbumBasicService());
            } else if (l.R(this.e.getName(), IFaceDetectorService.class.getName())) {
                this.g.set(iAlbumService.createFaceDetectorService());
            } else if (l.R(this.e.getName(), IAlgoSysService.class.getName())) {
                this.g.set(iAlbumService.createAlgoSysService());
            } else {
                d.a().LOG().j(AlbumServiceImp.f6197a, "getRealImpl serviceCls is unknown type");
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ Object d(Class cls, Object obj, Method method, Object[] objArr) throws Throwable {
            if (cls != null && method != null) {
                d.a().LOG().f(AlbumServiceImp.f6197a, "%s invoke method: %s", cls.getName(), method.getName());
            }
            try {
                if (!AlbumPlugin.f6196a.g() && AlbumServiceImp.b) {
                    boolean b = AlbumPlugin.f6196a.b(false, 300L);
                    o LOG = d.a().LOG();
                    String str = AlbumServiceImp.f6197a;
                    LOG.g(str, "LoadPlugin status " + b);
                }
                i(method, objArr);
                if (!AlbumPlugin.f6196a.g()) {
                    l(AlbumServiceImp.this.c.get());
                } else {
                    c();
                }
                ProxyService<T>.a_1 a_1Var = new a_1();
                j(method, a_1Var);
                if (a_1Var.c) {
                    return a_1Var.b;
                }
                return method.invoke(this.g.get(), objArr);
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.effect.e_component.c.a e = com.xunmeng.pinduoduo.effect.e_component.c.a.e();
                e.f(th, AlbumServiceImp.f6197a + "#InvocationHandler");
                return null;
            }
        }

        public ProxyService(final Class<T> cls) {
            this.f = null;
            this.e = cls;
            this.f = (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{this.e}, new InvocationHandler(this, cls) { // from class: com.xunmeng.pinduoduo.album.plugin.support.AlbumServiceImp$ProxyService$$Lambda$0

                /* renamed from: a  reason: collision with root package name */
                private final AlbumServiceImp.ProxyService f6199a;
                private final Class b;

                @Override // java.lang.reflect.InvocationHandler
                public Object invoke(Object obj, Method method, Object[] objArr) {
                    return this.f6199a.d(this.b, obj, method, objArr);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6199a = this;
                    this.b = cls;
                }
            });
            d.a().THREAD_V2().l(IThreadV2.EffectThreadType.Effect, "initRealImplIfNeeded", new Runnable(this) { // from class: com.xunmeng.pinduoduo.album.plugin.support.AlbumServiceImp$ProxyService$$Lambda$1

                /* renamed from: a  reason: collision with root package name */
                private final AlbumServiceImp.ProxyService f6200a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6200a.c();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6200a = this;
                }
            });
            AlbumPlugin.f6196a.h(new AlbumPlugin.IPluginCallback(this) { // from class: com.xunmeng.pinduoduo.album.plugin.support.AlbumServiceImp$ProxyService$$Lambda$2

                /* renamed from: a  reason: collision with root package name */
                private final AlbumServiceImp.ProxyService f6201a;

                @Override // com.xunmeng.pinduoduo.album.plugin.support.AlbumPlugin.IPluginCallback
                public void onPluginReady() {
                    this.f6201a.b();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6201a = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b() {
            String str;
            d.a().LOG().e(AlbumServiceImp.f6197a, "onPluginReady");
            if (l.x(this.h) > 0) {
                CacheMethodStage cacheMethodStage = new CacheMethodStage(90854);
                cacheMethodStage.method_retain = l.x(this.h);
                Class<T> cls = this.e;
                if (cls != null) {
                    str = cls.getName();
                } else {
                    str = "null";
                }
                cacheMethodStage.interface_name = str;
                cacheMethodStage.reportFirstTime(false);
            }
        }

        public T getService() {
            return this.f;
        }
    }

    @Override // com.xunmeng.pinduoduo.album.api.plugin.IAlbumService
    public IAlbumBasicService createAlbumBasicService() {
        e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 20070);
        if (c.f1422a) {
            return (IAlbumBasicService) c.b;
        }
        return (IAlbumBasicService) new ProxyService(IAlbumBasicService.class).getService();
    }

    @Override // com.xunmeng.pinduoduo.album.api.plugin.IAlbumService
    public IAlgoSysService createAlgoSysService() {
        e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 20088);
        if (c.f1422a) {
            return (IAlgoSysService) c.b;
        }
        return (IAlgoSysService) new ProxyService(IAlgoSysService.class).getService();
    }

    @Override // com.xunmeng.pinduoduo.album.api.plugin.IAlbumService
    public IFaceDetectorService createFaceDetectorService() {
        e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 20071);
        if (c.f1422a) {
            return (IFaceDetectorService) c.b;
        }
        return (IFaceDetectorService) new ProxyService(IFaceDetectorService.class).getService();
    }

    @Override // com.xunmeng.pinduoduo.album.api.plugin.IAlbumService
    public IResourceMaterialLoad createResourceMaterialLoad() {
        e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 20063);
        if (c.f1422a) {
            return (IResourceMaterialLoad) c.b;
        }
        return (IResourceMaterialLoad) new ProxyService(IResourceMaterialLoad.class).getService();
    }

    @Override // com.xunmeng.pinduoduo.album.api.plugin.IAlbumService
    public IVideoFilterSaveService createVideoFilterSaveService() {
        e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 20064);
        if (c.f1422a) {
            return (IVideoFilterSaveService) c.b;
        }
        return (IVideoFilterSaveService) new ProxyService(IVideoFilterSaveService.class).getService();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class AlbumPluginStatusStage extends BasicReportStage {
        public static a efixTag;
        @ReportMemberType(ReportMemberType.MemberType.TAG)
        @ReportMember("abEnablePlugin")
        public boolean abEnablePlugin;
        @ReportMemberType(ReportMemberType.MemberType.TAG)
        @ReportMember("abRemoveDefault")
        public boolean abRemoveDefault;
        @ReportMemberType(ReportMemberType.MemberType.TAG)
        @ReportMember("callValid")
        public boolean callValid;
        @ReportMemberType(ReportMemberType.MemberType.TAG)
        @ReportMember("componentVersion")
        public String componentVersion;
        @ReportMemberType(ReportMemberType.MemberType.TAG)
        @ReportMember("nonull")
        public boolean isNotNull;
        @ReportMemberType(ReportMemberType.MemberType.TAG)
        @ReportMember("mainThread")
        public boolean mainThread;
        @ReportMemberType(ReportMemberType.MemberType.TAG)
        @ReportMember("name")
        public final String name;
        @ReportMemberType(ReportMemberType.MemberType.TAG)
        @ReportMember("pluginVersion")
        public long pluginVersion;
        @ReportMemberType(ReportMemberType.MemberType.TAG)
        @ReportMember("status")
        public int status;
        @ReportMember("wait")
        public long wait;

        public String toString() {
            e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 20061);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "AlbumPluginStatusStage{name='effect_album_plugin', wait=" + this.wait + ", mainThread=" + this.mainThread + ", isNotNull=" + this.isNotNull + ", callValid=" + this.callValid + ", abEnablePlugin=" + this.abEnablePlugin + ", abRemoveDefault=" + this.abRemoveDefault + ", componentVersion='" + this.componentVersion + "', pluginVersion=" + this.pluginVersion + '}';
        }

        public AlbumPluginStatusStage(long j) {
            super(j);
            this.name = "effect_album_plugin";
            this.abEnablePlugin = true;
            this.abRemoveDefault = true;
        }
    }

    public IAlbumService a(boolean z) {
        boolean z2;
        boolean z3;
        e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 20095);
        if (c.f1422a) {
            return (IAlbumService) c.b;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            z2 = true;
        } else {
            z2 = false;
        }
        o LOG = d.a().LOG();
        String str = f6197a;
        LOG.f(str, "getCompatibleService uiThread = %s", Boolean.valueOf(z2));
        AlbumPluginStatusStage albumPluginStatusStage = new AlbumPluginStatusStage(90854L);
        try {
            long currentTimeMillis = System.currentTimeMillis();
            boolean b2 = AlbumPlugin.f6196a.b(z2, c_1.a(z2));
            albumPluginStatusStage.wait = System.currentTimeMillis() - currentTimeMillis;
            IAlbumService service = AlbumPlugin.f6196a.getService();
            if (service != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            albumPluginStatusStage.isNotNull = z3;
            albumPluginStatusStage.mainThread = z2;
            albumPluginStatusStage.componentVersion = AlbumPlugin.f6196a.c();
            albumPluginStatusStage.pluginVersion = AlbumPlugin.f6196a.d();
            if (b2 && service != null) {
                d.a().MMKV("pdd_album_video").k("album_plugin_mode", true);
                d.a().LOG().e(str, "plugin instance");
                albumPluginStatusStage.callValid = true;
                d.a().LOG().f(str, "report message:%s", albumPluginStatusStage);
                albumPluginStatusStage.reportFirstTime(false);
                return service;
            }
            d.a().LOG().e(str, "empty instance");
            albumPluginStatusStage.callValid = z;
            IAlbumService iAlbumService = this.c.get();
            d.a().LOG().f(str, "report message:%s", albumPluginStatusStage);
            albumPluginStatusStage.reportFirstTime(false);
            return iAlbumService;
        } catch (Throwable th) {
            d.a().LOG().f(f6197a, "report message:%s", albumPluginStatusStage);
            albumPluginStatusStage.reportFirstTime(false);
            throw th;
        }
    }
}
