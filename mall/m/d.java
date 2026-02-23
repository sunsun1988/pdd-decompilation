package com.xunmeng.pinduoduo.mall.m;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.mall.entity.BrowseRedPacketDynamicViewEntity;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.ak;
import com.xunmeng.pinduoduo.mall.entity.v;
import com.xunmeng.pinduoduo.mall.entity.x;
import com.xunmeng.pinduoduo.mall.red_envelop.BrowseRedPacketView;
import com.xunmeng.pinduoduo.mall.widget.MallCountDownTextView;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    private static List<d> G = new ArrayList();
    public static d c;
    private String A;
    private long C;
    private long D;
    private com.xunmeng.pinduoduo.app_dynamic_view.f.b F;

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<Fragment> f17790a;
    public v b;
    public com.xunmeng.pinduoduo.mall.l.b d;
    private final com.xunmeng.pinduoduo.mall.widget.f z;
    private int B = 0;
    private boolean E = false;
    private boolean H = false;
    public int e = -1;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.m.d$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 implements com.xunmeng.android_ui.red_packet.c {
        final /* synthetic */ com.xunmeng.pinduoduo.mall.red_envelop.a c;

        AnonymousClass3(com.xunmeng.pinduoduo.mall.red_envelop.a aVar) {
            this.c = aVar;
        }

        @Override // com.xunmeng.android_ui.red_packet.c
        public void a() {
            PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Mall);
            final com.xunmeng.pinduoduo.mall.red_envelop.a aVar = this.c;
            mainHandler.postDelayed("RedEnvelopeTimer#doRedPacketSuccess", new Runnable(aVar) { // from class: com.xunmeng.pinduoduo.mall.m.f

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.mall.red_envelop.a f17795a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17795a.j();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17795a = aVar;
                }
            }, 560L);
        }

        @Override // com.xunmeng.android_ui.red_packet.c
        public void b() {
        }
    }

    public void o() {
        this.E = true;
        this.D = System.currentTimeMillis();
        j();
        K();
    }

    private static d I(String str) {
        Iterator V = l.V(G);
        while (V.hasNext()) {
            d dVar = (d) V.next();
            if (TextUtils.equals(str, dVar.A)) {
                return dVar;
            }
        }
        d dVar2 = c;
        if (dVar2 != null) {
            dVar2.k();
        }
        d dVar3 = new d(str);
        c = dVar3;
        G.add(dVar3);
        return dVar3;
    }

    private void K() {
        if (this.E && L() > 500) {
            j();
            this.E = false;
            this.C = this.D;
        }
    }

    private long L() {
        return this.D - this.C;
    }

    public static com.xunmeng.android_ui.red_packet.c u(com.xunmeng.pinduoduo.mall.red_envelop.a aVar) {
        return new AnonymousClass3(aVar);
    }

    public void h() {
        this.B++;
        J();
        Logger.logE("EntryMall_RedEnvelopeTimer", String.valueOf(this.B), "0");
    }

    public void i(String str) {
        int i = this.B - 1;
        this.B = i;
        Logger.logE("ExitMall_RedEnvelopeTimer", String.valueOf(i), "0");
        if (this.B < 1) {
            G.remove(c);
            com.xunmeng.pinduoduo.mall.widget.f.i(this.A);
            if (!TextUtils.isEmpty(str)) {
                MallCountDownTextView.f17962a.remove(str);
            }
            this.F = null;
            if (this.B < 0) {
                v();
            }
            this.B = 0;
        }
        c = null;
    }

    public void j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_end_time", false);
            jSONObject.put("is_time_gone", false);
            com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar = this.F;
            if (bVar != null) {
                bVar.ao(jSONObject);
            }
            this.z.q();
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public void k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_end_time", true);
            jSONObject.put("is_time_gone", false);
            com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar = this.F;
            if (bVar != null) {
                bVar.ao(jSONObject);
            }
            this.z.p();
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public void l() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_end_time", false);
            jSONObject.put("is_time_gone", true);
            com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar = this.F;
            if (bVar != null) {
                bVar.ao(jSONObject);
            }
            this.z.o();
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public void m() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("is_update_current_time", true);
            jSONObject.put("update_current_time", this.e);
            com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar = this.F;
            if (bVar != null && this.e != -1) {
                bVar.ao(jSONObject);
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public void n() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("need_current_time", true);
            com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar = this.F;
            if (bVar != null) {
                bVar.ao(jSONObject);
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public void q(Fragment fragment) {
        Context context;
        v vVar = this.b;
        if (vVar != null && vVar.g != null) {
            ak akVar = this.b.g;
            if (akVar.b == null || akVar.c == null || (context = fragment.getContext()) == null) {
                return;
            }
            com.xunmeng.pinduoduo.mall.red_envelop.a aVar = new com.xunmeng.pinduoduo.mall.red_envelop.a(akVar.f17566a, akVar.e(akVar.b), akVar.e(akVar.c), akVar.f(), akVar.g(), context);
            aVar.i(fragment, "BrowseRedPacket");
            NewEventTrackerUtils.with(context).pageElSn(5953717).impr().track();
            aVar.k(t(aVar));
            aVar.l(u(aVar));
        }
    }

    public void s(BrowseRedPacketView browseRedPacketView, final Fragment fragment) {
        if (browseRedPacketView == null) {
            return;
        }
        com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar = null;
        if (this.b != null && fragment != null) {
            bVar = new com.xunmeng.pinduoduo.app_dynamic_view.f.b(browseRedPacketView);
            Context context = fragment.getContext();
            if (context == null) {
                return;
            }
            bVar.bindData(new BrowseRedPacketDynamicViewEntity(this.b.e, this.b.f));
            NewEventTrackerUtils.with(context).pageElSn(5953714).impr().track();
            bVar.al(new com.xunmeng.pinduoduo.app_dynamic_view.b.d() { // from class: com.xunmeng.pinduoduo.mall.m.d.1
                @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.d
                public void b(Context context2, List<Object> list) {
                    if (list != null && l.u(list) != 0) {
                        JSONObject jSONObject = (JSONObject) l.y(list, 0);
                        boolean optBoolean = jSONObject.optBoolean("net_error");
                        int optInt = jSONObject.optInt("current_time");
                        if (jSONObject.optBoolean("scan_task_success")) {
                            NewEventTrackerUtils.with(context2).pageElSn(5953714).click().track();
                            d.this.q(fragment);
                        } else if (optBoolean) {
                            ToastUtil.showCustomToast(ImString.get(R.string.app_mall_browse_red_packet_net_error_toast));
                        } else {
                            d.this.e = optInt;
                        }
                    }
                }
            });
        }
        this.F = bVar;
        this.f17790a = new WeakReference<>(fragment);
    }

    public com.xunmeng.android_ui.red_packet.a t(final com.xunmeng.pinduoduo.mall.red_envelop.a aVar) {
        return new com.xunmeng.android_ui.red_packet.a() { // from class: com.xunmeng.pinduoduo.mall.m.d.2

            /* compiled from: Pdd */
            /* renamed from: com.xunmeng.pinduoduo.mall.m.d$2$1  reason: invalid class name */
            /* loaded from: classes5.dex */
            public class AnonymousClass1 extends CMTCallback<x> {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ Context f17792a;

                AnonymousClass1(Context context) {
                    this.f17792a = context;
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, x xVar) {
                    if (xVar != null) {
                        if (xVar.f17619a != 0) {
                            com.xunmeng.pinduoduo.common.track.a.a().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("90212")).d(xVar.f17619a).f("goodsId empty").l();
                        }
                        if (xVar.f17619a == 40002) {
                            ThreadPool.getInstance().getMainHandler(ThreadBiz.Mall).postDelayed("RedEnvelopeTimer#createRedPacketClickAndTracerCallback", e.f17794a, 650L);
                            return;
                        }
                        com.xunmeng.pinduoduo.mall.g.a.c(this.f17792a, "LEGO_RED_POCKET_AFTER_FAV", xVar);
                        MessageCenter.getInstance().send(new Message0("close_browse_red_packet_view"));
                    }
                }
            }

            @Override // com.xunmeng.android_ui.red_packet.a
            public void a() {
                Logger.logE("redTest", "init", "0");
            }

            @Override // com.xunmeng.android_ui.red_packet.a
            public void b() {
                Fragment fragment;
                if (d.this.f17790a != null && (fragment = d.this.f17790a.get()) != null) {
                    NewEventTrackerUtils.with(fragment.getContext()).pageElSn(5953720).click().track();
                }
            }

            @Override // com.xunmeng.android_ui.red_packet.a
            public void c() {
                Fragment fragment;
                if (d.this.d == null || d.this.f17790a == null || d.this.f17790a.get() == null || d.this.b == null || (fragment = d.this.f17790a.get()) == null) {
                    return;
                }
                Context context = fragment.getContext();
                NewEventTrackerUtils.with(context).pageElSn(5953719).click().track();
                d.this.d.M(new AnonymousClass1(context), d.this.b.d);
                aVar.m();
            }

            @Override // com.xunmeng.android_ui.red_packet.a
            public void d() {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Ve", "0");
            }
        };
    }

    public void v() {
        List<d> list = G;
        if (list == null) {
            return;
        }
        list.clear();
        c = null;
    }

    private d(String str) {
        this.A = str;
        this.z = com.xunmeng.pinduoduo.mall.widget.f.g(str);
    }

    private void J() {
        long currentTimeMillis = System.currentTimeMillis();
        this.D = currentTimeMillis;
        this.C = currentTimeMillis;
    }

    public static d f(String str) {
        return I(com.xunmeng.pinduoduo.mall.c.f.d(str));
    }

    public static void y(final WeakReference<BaseFragment> weakReference, final MallCombinationInfo.d dVar, final String str, final com.xunmeng.android_ui.red_packet.a aVar) {
        BaseFragment baseFragment;
        ak akVar;
        Context context;
        if (TextUtils.isEmpty(str) || weakReference == null || (baseFragment = weakReference.get()) == null || dVar == null || (akVar = dVar.e) == null || akVar.b == null || akVar.c == null || (context = baseFragment.getContext()) == null) {
            return;
        }
        final com.xunmeng.pinduoduo.mall.red_envelop.a aVar2 = new com.xunmeng.pinduoduo.mall.red_envelop.a(akVar.f17566a, akVar.e(akVar.b), akVar.e(akVar.c), akVar.f(), akVar.g(), context);
        aVar2.i(baseFragment, "BrowseRedPacket");
        NewEventTrackerUtils.with(context).pageElSn(5953717).impr().track();
        aVar2.k(new com.xunmeng.android_ui.red_packet.a() { // from class: com.xunmeng.pinduoduo.mall.m.d.4

            /* compiled from: Pdd */
            /* renamed from: com.xunmeng.pinduoduo.mall.m.d$4$1  reason: invalid class name */
            /* loaded from: classes5.dex */
            public class AnonymousClass1 extends CMTCallback<x> {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ Context f17793a;

                AnonymousClass1(Context context) {
                    this.f17793a = context;
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: c */
                public void onResponseSuccess(int i, x xVar) {
                    if (xVar != null) {
                        if (xVar.f17619a != 0) {
                            com.xunmeng.pinduoduo.common.track.a.a().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("90212")).d(xVar.f17619a).f("goodsId empty").l();
                        }
                        if (xVar.f17619a == 40002) {
                            ThreadPool.getInstance().getMainHandler(ThreadBiz.Mall).postDelayed("RedEnvelopeTimer#createRedPacketClickAndTracerCallback", g.f17796a, 650L);
                            return;
                        }
                        com.xunmeng.pinduoduo.mall.g.a.c(this.f17793a, "LEGO_RED_POCKET_AFTER_FAV", xVar);
                        MessageCenter.getInstance().send(new Message0("close_browse_red_packet_view"));
                    }
                }
            }

            @Override // com.xunmeng.android_ui.red_packet.a
            public void b() {
                Fragment fragment = (Fragment) weakReference.get();
                if (fragment != null) {
                    NewEventTrackerUtils.with(fragment.getContext()).pageElSn(5953720).click().track();
                }
            }

            @Override // com.xunmeng.android_ui.red_packet.a
            public void c() {
                MallCombinationInfo.d dVar2;
                BaseFragment baseFragment2;
                com.xunmeng.android_ui.red_packet.a aVar3 = aVar;
                if (aVar3 != null) {
                    aVar3.c();
                }
                if (weakReference.get() == null || (dVar2 = dVar) == null || dVar2.e == null || (baseFragment2 = (BaseFragment) weakReference.get()) == null) {
                    return;
                }
                Context context2 = baseFragment2.getContext();
                com.xunmeng.pinduoduo.mall.l.b bVar = new com.xunmeng.pinduoduo.mall.l.b(context2, baseFragment2, str, null, null);
                NewEventTrackerUtils.with(context2).pageElSn(5953719).click().track();
                bVar.M(new AnonymousClass1(context2), dVar.c);
                aVar2.m();
                com.xunmeng.pinduoduo.mall.widget.f.f(str).k();
            }

            @Override // com.xunmeng.android_ui.red_packet.a
            public void a() {
            }

            @Override // com.xunmeng.android_ui.red_packet.a
            public void d() {
            }
        });
        aVar2.l(u(aVar2));
    }

    public void g(d dVar) {
        c = dVar;
    }

    public void p(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        this.F = bVar;
    }

    public void w(boolean z) {
        this.H = z;
    }

    public com.xunmeng.pinduoduo.app_dynamic_view.f.b r() {
        return this.F;
    }

    public boolean x() {
        return this.H;
    }
}
