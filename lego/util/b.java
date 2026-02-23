package com.xunmeng.pinduoduo.lego.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.MessageQueue;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.apm.common.FinalizeWatcher;
import com.xunmeng.pinduoduo.arch.config.f;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.e.i;
import com.xunmeng.pinduoduo.lego.debug.ILegoDebugService;
import com.xunmeng.pinduoduo.lego.debug.ILegoDebugServiceCore;
import com.xunmeng.pinduoduo.lego.dependency.IMMKVProvider;
import com.xunmeng.pinduoduo.lego.dependency.j;
import com.xunmeng.pinduoduo.lego.dependency.k;
import com.xunmeng.pinduoduo.lego.interfaces.ILegoMainAppService;
import com.xunmeng.pinduoduo.lego.service.ILegoPreloadService;
import com.xunmeng.pinduoduo.lego.v8.core.y;
import com.xunmeng.pinduoduo.lego.v8.view.nest.LegoChildRecyclerView;
import com.xunmeng.pinduoduo.lego.v8.view.nest.LegoParentListView;
import com.xunmeng.pinduoduo.m2.m2function.y;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sa.f.b;
import com.xunmeng.pinduoduo.threadpool.MainIdleTask;
import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.threadpool.z;
import com.xunmeng.router.Router;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b implements j {
    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void b(TextView textView) {
        com.xunmeng.pinduoduo.widget.pay.a.b(textView, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void aC(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Message0 message0) {
        String str = message0.name;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (l.R(BotMessageConstants.APP_GO_TO_BACK, str)) {
            cVar.cZ(false);
        } else if (l.R(BotMessageConstants.APP_GO_TO_FRONT, str)) {
            cVar.cZ(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public com.xunmeng.pinduoduo.lego.v8.list.b B(RecyclerView recyclerView, com.xunmeng.pinduoduo.lego.v8.list.d dVar) {
        return new com.xunmeng.pinduoduo.lego.v8.list.c(recyclerView, dVar);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void D(Context context, View view, int i) {
        if (context != null && (context instanceof BaseActivity)) {
            int[] iArr = new int[2];
            BaseActivity baseActivity = (BaseActivity) context;
            if (baseActivity.U != null && baseActivity.U.containsKey("go_top_margin_right") && baseActivity.U.containsKey("go_top_margin_bottom")) {
                iArr[0] = com.xunmeng.pinduoduo.basekit.commonutil.b.a((String) l.h(baseActivity.U, "go_top_margin_right"));
                iArr[1] = com.xunmeng.pinduoduo.basekit.commonutil.b.a((String) l.h(baseActivity.U, "go_top_margin_bottom"));
            } else {
                iArr[0] = 16;
                iArr[1] = 76;
                if (baseActivity.U != null) {
                    Map<String, String> map = baseActivity.U;
                    l.I(map, "go_top_margin_right", com.pushsdk.a.d + l.b(iArr, 0));
                    Map<String, String> map2 = baseActivity.U;
                    l.I(map2, "go_top_margin_bottom", com.pushsdk.a.d + l.b(iArr, 1));
                }
            }
            iArr[1] = l.b(iArr, 1) - baseActivity.getBottomBarHeight();
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams.rightMargin = com.xunmeng.pinduoduo.lego.v8.utils.b.m(l.b(iArr, 0));
                layoutParams.bottomMargin = com.xunmeng.pinduoduo.lego.v8.utils.b.m(l.b(iArr, 1)) + i;
                view.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public RecyclerView F(Context context) {
        return new LegoParentListView(context);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public RecyclerView G(Context context) {
        return new LegoChildRecyclerView(context);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void I(final com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        MessageReceiver messageReceiver = new MessageReceiver(cVar) { // from class: com.xunmeng.pinduoduo.lego.util.d

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.lego.v8.core.c f16760a;

            @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
            public void onReceive(Message0 message0) {
                b.aC(this.f16760a, message0);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16760a = cVar;
            }
        };
        MessageCenter.getInstance().register(messageReceiver, Arrays.asList(BotMessageConstants.APP_GO_TO_FRONT, BotMessageConstants.APP_GO_TO_BACK));
        cVar.cX(messageReceiver);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public String M(String str) {
        return com.xunmeng.pinduoduo.r.b.c.f19687a.r(str);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public String N(String str) {
        return com.xunmeng.pinduoduo.r.b.c.f19687a.p(str);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public SharedPreferences R() {
        return com.xunmeng.pinduoduo.ag.a.d("lego_template_cache", true, "Lego");
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    @Deprecated
    public ILegoDebugServiceCore T() {
        if (Router.hasRoute("LegoDebugService")) {
            return (ILegoDebugServiceCore) Router.build("LegoDebugService").getModuleService(ILegoDebugService.class);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aD(final String str, com.xunmeng.pinduoduo.sa.f.a aVar) {
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.MiscImpl", str + " 未找到, 开始下载");
        aVar.b(str, new b.InterfaceC0818b() { // from class: com.xunmeng.pinduoduo.lego.util.b.3
            @Override // com.xunmeng.pinduoduo.sa.f.b.InterfaceC0818b
            public void a(b.c cVar) {
                String str2;
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                if (cVar != null && cVar.f20064a != null) {
                    str2 = " 下载成功";
                } else {
                    str2 = " 下载失败";
                }
                sb.append(str2);
                com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.MiscImpl", sb.toString());
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void ab(long j, Map<String, String> map, Map<String, String> map2, Map<String, Long> map3, Map<String, Float> map4, String str, String str2) {
        com.xunmeng.core.track.api.pmm.params.c v = new c.a().q(j).l(map).n(map2).o(map3).p(map4).v();
        if (!TextUtils.isEmpty(str)) {
            v.h = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            v.i = str2;
        }
        ITracker.PMMReport().customReport(v);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public IMMKVProvider al(String str) {
        return new y(str);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void am(String str) {
        if (Router.hasRoute("lego.ILegoPreloadService")) {
            ((ILegoPreloadService) Router.build("lego.ILegoPreloadService").getModuleService(ILegoPreloadService.class)).preloadLDS(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public Runnable ar(final Runnable runnable) {
        return new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.lego.util.b.4
            @Override // java.lang.Runnable
            public void run() {
                runnable.run();
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public String getSubName() {
                return ao.a(this);
            }

            @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
            public boolean isNoLog() {
                return z.a(this);
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void as(List<y.c> list, String str) {
        ((ILegoMainAppService) Router.build("ILegoMainAppService").getModuleService(ILegoMainAppService.class)).addVideoPreloadList(list, str);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void at(String str) {
        ((ILegoMainAppService) Router.build("ILegoMainAppService").getModuleService(ILegoMainAppService.class)).startVideoPreload(str);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void au(String str) {
        ((ILegoMainAppService) Router.build("ILegoMainAppService").getModuleService(ILegoMainAppService.class)).clearVideoPreload(str);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void av(String str) {
        ((ILegoMainAppService) Router.build("ILegoMainAppService").getModuleService(ILegoMainAppService.class)).stopVideoPreload(str);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public String aw() {
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.b);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public Object i() {
        return new com.xunmeng.pinduoduo.lego.v8.core.e();
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void j(Object obj, String str) {
        if (obj instanceof com.xunmeng.pinduoduo.lego.view.b) {
            ((com.xunmeng.pinduoduo.lego.view.b) obj).R(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void z(com.xunmeng.pinduoduo.lego.v8.core.c cVar, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("page_el_sn")) {
                int a2 = k.a(jSONObject.opt("page_el_sn"));
                jSONObject.remove("page_el_sn");
                EventTrackSafetyUtils.Builder pageElSn = com.xunmeng.el.v8.c.c.b(cVar).pageElSn(a2);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object opt = jSONObject.opt(next);
                    if (!TextUtils.isEmpty(next) && opt != null) {
                        pageElSn.append(next, opt);
                    }
                }
                pageElSn.impr().track();
                if (com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
                    Log.d("LegoTrackImpr", str);
                }
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public View C(ViewGroup viewGroup) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0d80, viewGroup, false);
        viewGroup.addView(inflate);
        return inflate.findViewById(R.id.pdd_res_0x7f090856);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public RecyclerView E(Context context, ViewGroup viewGroup) {
        return (RecyclerView) l.N(context, R.layout.pdd_res_0x7f0c0854, viewGroup).findViewById(R.id.pdd_res_0x7f090d07);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public Typeface H(com.xunmeng.pinduoduo.lego.v8.core.c cVar, final String str) {
        final com.xunmeng.pinduoduo.sa.f.a aVar;
        if (cVar.aM() instanceof com.xunmeng.pinduoduo.sa.f.a) {
            aVar = (com.xunmeng.pinduoduo.sa.f.a) cVar.aM();
        } else {
            com.xunmeng.pinduoduo.sa.f.a a2 = com.xunmeng.pinduoduo.sa.f.b.a();
            cVar.aN(a2);
            aVar = a2;
        }
        b.c a3 = aVar.a(str);
        if (a3 != null) {
            com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.MiscImpl", str + " 已找到");
            return a3.f20064a;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.Lego, "MiscImpl#getCustomTypeface", new Runnable(this, str, aVar) { // from class: com.xunmeng.pinduoduo.lego.util.c

            /* renamed from: a  reason: collision with root package name */
            private final b f16759a;
            private final String b;
            private final com.xunmeng.pinduoduo.sa.f.a c;

            @Override // java.lang.Runnable
            public void run() {
                this.f16759a.aD(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16759a = this;
                this.b = str;
                this.c = aVar;
            }
        });
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void J(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        MessageCenter.getInstance().unregister((MessageReceiver) cVar.cY(), Arrays.asList(BotMessageConstants.APP_GO_TO_FRONT, BotMessageConstants.APP_GO_TO_BACK));
        cVar.cX(null);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public boolean K() {
        return com.xunmeng.pinduoduo.app_status.c.a();
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public String L(String str, String str2) {
        return com.xunmeng.pinduoduo.apollo.a.l().y(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public InputStream O(String str) throws IOException {
        return com.xunmeng.pinduoduo.arch.foundation.c.c().d().getAssets().open(str);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public boolean P(Context context, String str) {
        return VersionUtils.needUpgrade(context, str);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public String Q(Context context) {
        return VersionUtils.getVersionName(context);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public boolean U(File file, String str) {
        return com.xunmeng.pinduoduo.sensitive_api.storage.l.d(file, str);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public byte[] V(String str) {
        return com.xunmeng.pinduoduo.basekit.commonutil.a.b(str);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public boolean W(String str) {
        return com.xunmeng.pinduoduo.sensitive_api.c.m(str);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public String X(String str, String str2) {
        com.xunmeng.pinduoduo.arch.vita.fs.d.a x = com.xunmeng.pinduoduo.arch.vita.k.a().x(str);
        String str3 = null;
        if (x != null) {
            File f = x.f(str2);
            if (f != null && l.G(f)) {
                str3 = l.H(f);
            }
            x.k();
        }
        return str3;
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void Y(com.xunmeng.pinduoduo.lego.v8.core.c cVar, String str) {
        com.xunmeng.pinduoduo.lego.view.e eVar = (com.xunmeng.pinduoduo.lego.view.e) cVar.bP();
        if (eVar != null) {
            if (str == null) {
                str = "null";
            }
            eVar.d(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void Z(com.xunmeng.pinduoduo.lego.v8.core.c cVar, int i) {
        ((com.xunmeng.pinduoduo.lego.view.b) cVar.bQ()).X(i);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public Typeface a(Context context) {
        return com.xunmeng.pinduoduo.widget.pay.a.e(context);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void aA(Object obj, Runnable runnable) {
        runnable.getClass();
        FinalizeWatcher.d(obj, e.b(runnable));
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void ac(com.xunmeng.pinduoduo.lego.v8.core.c cVar, int i, int i2, Map<String, String> map, String str) {
        Map<String, String> a2 = com.xunmeng.pinduoduo.lego.v8.core.b.a(map, cVar);
        ErrorReportParams.a aVar = new ErrorReportParams.a();
        aVar.o(i).q(i2).B(a2);
        if (str != null) {
            aVar.p(str);
        }
        ITracker.PMMReport().errorReport(aVar.F());
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void ad(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Integer num, String str, Integer num2, String str2, String str3, String str4, Map<String, String> map, String str5, String str6, Integer num3) {
        Map<String, String> a2 = com.xunmeng.pinduoduo.lego.v8.core.b.a(map, cVar);
        ErrorReportParams.a aVar = new ErrorReportParams.a();
        if (num != null) {
            aVar.q(p.b(num));
        }
        if (str != null) {
            aVar.s(str);
        }
        if (num2 != null) {
            aVar.o(p.b(num2));
        }
        if (str2 != null) {
            aVar.t(str2);
        }
        if (str3 != null) {
            aVar.v(str3);
            aVar.r(r.a(str3).getPath());
        }
        if (str4 != null) {
            aVar.p(str4);
        }
        aVar.B(a2);
        ErrorReportParams F = aVar.F();
        if (str5 != null) {
            F.h = str5;
        }
        if (str6 != null) {
            F.i = str6;
        }
        if (num3 != null) {
            F.j = p.b(num3);
        }
        ITracker.PMMReport().errorReport(F);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void ae(String str, String str2, JSONObject jSONObject, Boolean bool, String str3, boolean z, boolean z2, long j, String str4, String str5, com.xunmeng.pinduoduo.lego.dependency.a.a<String> aVar) {
        com.xunmeng.pinduoduo.lego.a.b.c(str, str2, p.g(bool), jSONObject, str3, z, z2, j, str4, str5, aVar);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void af(String str, Runnable runnable) {
        ThreadPool.getInstance().uiTask(ThreadBiz.Lego, str, runnable);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void ag(com.xunmeng.pinduoduo.lego.v8.core.c cVar, JSONObject jSONObject) {
        com.xunmeng.pinduoduo.lego.view.b e = ((com.xunmeng.pinduoduo.lego.view.e) cVar.bP()).e();
        if (jSONObject.has("loading")) {
            e.x(jSONObject.optBoolean("loading"), com.pushsdk.a.d);
        }
        if (jSONObject.has("error")) {
            int optInt = jSONObject.optInt("error");
            jSONObject.optString("message", com.pushsdk.a.d);
            e.G(optInt);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void ah(com.xunmeng.pinduoduo.lego.v8.core.c cVar, JSONObject jSONObject) {
        com.xunmeng.pinduoduo.lego.view.b bVar = (com.xunmeng.pinduoduo.lego.view.b) cVar.bQ();
        if (jSONObject != null) {
            bVar.y(jSONObject);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void ai(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ((com.xunmeng.pinduoduo.lego.view.b) cVar.bQ()).f();
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void ak(String str, Runnable runnable, long j) {
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Lego, str, runnable, j);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public double an() {
        return com.xunmeng.el.v8.c.e.a();
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public JSONObject ao() {
        return com.xunmeng.el.v8.c.e.b();
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public JSONObject ap() {
        return com.xunmeng.el.v8.c.e.c();
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void aq(View view, String str, Runnable runnable) {
        ThreadPool.getInstance().postTaskWithView(view, ThreadBiz.Lego, str, runnable);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public String ax() {
        return com.xunmeng.pinduoduo.lego.v8.utils.a.a();
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public boolean ay() {
        return p.g(com.xunmeng.pinduoduo.bridge.a.u());
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public String az(String str) {
        try {
            com.xunmeng.pinduoduo.arch.vita.model.c b = com.xunmeng.pinduoduo.arch.vita.k.a().w().a("web.pinduoduo").b(str);
            if (b != null) {
                return new String(b.d());
            }
            return null;
        } catch (Exception e) {
            PLog.e("LegoV8.MiscImpl", "查询组件包出错", e);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public Typeface c(Context context) {
        return Typeface.createFromAsset(context.getAssets(), "iconfont/iconfont.ttf");
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public boolean d(String str, boolean z) {
        return com.xunmeng.pinduoduo.apollo.a.l().s(str, z);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public boolean e() {
        if (!NewAppConfig.debuggable() && !com.xunmeng.pinduoduo.lego.v8.e.a.b().r()) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public boolean f() {
        return NewAppConfig.d();
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public boolean g() {
        return NewAppConfig.c();
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public String h(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Map<String, String> pageContext;
        if (cVar.bK() instanceof com.aimi.android.common.interfaces.c) {
            Map<String, String> pageContext2 = ((com.aimi.android.common.interfaces.c) cVar.bK()).getPageContext();
            if (pageContext2 == null) {
                return null;
            }
            return (String) l.h(pageContext2, "page_sn");
        } else if (!(cVar.bI() instanceof com.aimi.android.common.interfaces.c) || (pageContext = ((com.aimi.android.common.interfaces.c) cVar.bI()).getPageContext()) == null) {
            return null;
        } else {
            return (String) l.h(pageContext, "page_sn");
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void k(com.xunmeng.pinduoduo.lego.v8.core.c cVar, String str) {
        com.xunmeng.pinduoduo.router.e.a(cVar.bI(), com.xunmeng.pinduoduo.router.e.C(str), null);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public Application l() {
        return NewBaseApplication.c();
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public Activity m() {
        return com.xunmeng.pinduoduo.util.a.f().g();
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void n(String str, Runnable runnable, long j) {
        ThreadPool.getInstance().delayTask(ThreadBiz.Lego, str, runnable, j);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void o(String str, Runnable runnable) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Lego, str, runnable);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void p(String str, Runnable runnable) {
        ThreadPool.getInstance().singleTask(ThreadBiz.Lego, str, runnable);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void q(String str, final MessageQueue.IdleHandler idleHandler) {
        ThreadPool.getInstance().addMainIdleHandler(new MainIdleTask(ThreadBiz.Lego, str) { // from class: com.xunmeng.pinduoduo.lego.util.b.1
            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                return idleHandler.queueIdle();
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void r(String str, Runnable runnable) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Lego, str, runnable);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public long s() {
        return TimeStamp.getRealLocalTimeV2();
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public String t(Context context) {
        return com.xunmeng.pinduoduo.secure_interface.d.a().g(context, Long.valueOf(TimeStamp.getRealLocalTimeV2()));
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public String u() {
        return com.xunmeng.pinduoduo.basekit.a.b.b().b();
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public String v(String str, String str2) {
        String y = m.j().y(str, str2);
        PLog.logI("LegoV8.MiscImpl", "abtestNew: " + str + " -> " + y, "0");
        return y;
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public String w(final String str, final String str2, boolean z, final com.xunmeng.pinduoduo.lego.dependency.e eVar) {
        String v = v(str, str2);
        m.aj(str, z, new f() { // from class: com.xunmeng.pinduoduo.lego.util.b.2
            @Override // com.xunmeng.pinduoduo.arch.config.f
            public void b() {
                String v2 = b.this.v(str, str2);
                com.xunmeng.pinduoduo.lego.dependency.e eVar2 = eVar;
                if (eVar2 != null) {
                    eVar2.a(v2);
                }
            }
        });
        return v;
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public boolean x(String str, boolean z) {
        boolean a2 = i.a(str, z);
        PLog.logI("LegoV8.MiscImpl", "abtestNew: " + str + " -> " + a2, "0");
        return a2;
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public boolean y(com.xunmeng.pinduoduo.lego.v8.core.c cVar, JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        if (!keys.hasNext()) {
            return false;
        }
        EventTrackSafetyUtils.Builder b = com.xunmeng.el.v8.c.c.b(cVar);
        while (keys.hasNext()) {
            String next = keys.next();
            Object opt = jSONObject.opt(next);
            if (opt instanceof Double) {
                opt = new DecimalFormat("#.##").format(p.e((Double) opt));
            }
            if (!TextUtils.isEmpty(next) && opt != null) {
                b.append(next, opt);
            }
        }
        b.click().track();
        return true;
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public int A() {
        return R.id.pdd_res_0x7f091126;
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public File aB() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public com.xunmeng.pinduoduo.lego.dependency.b.a aj() {
        return com.xunmeng.el.v8.c.c.f2817a;
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void S(String str, Map<String, String> map, boolean z, com.xunmeng.pinduoduo.lego.dependency.a.a<JSONObject> aVar, com.xunmeng.pinduoduo.lego.v8.core.ao aoVar) {
        com.xunmeng.pinduoduo.lego.a.b.b(str, map, z, aVar, aoVar);
    }

    @Override // com.xunmeng.pinduoduo.lego.dependency.j
    public void aa(Context context, String str, Map<String, Long> map) {
        com.xunmeng.pinduoduo.app_apm_page.apm.page.d.e(context, str, map);
    }
}
