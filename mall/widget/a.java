package com.xunmeng.pinduoduo.mall.widget;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.c.k;
import com.xunmeng.pinduoduo.mall.c.m;
import com.xunmeng.pinduoduo.mall.c.s;
import com.xunmeng.pinduoduo.mall.combiner_order.CombinedOrderModel;
import com.xunmeng.pinduoduo.mall.combiner_order.MallCombinedOrderView;
import com.xunmeng.pinduoduo.mall.combiner_order.r;
import com.xunmeng.pinduoduo.mall.combiner_order.t;
import com.xunmeng.pinduoduo.mall.combiner_order.v;
import com.xunmeng.pinduoduo.mall.combiner_order.x;
import com.xunmeng.pinduoduo.mall.combiner_order.z;
import com.xunmeng.pinduoduo.mall.entity.p;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements View.OnClickListener {
    private static int A;
    public View b;
    public final String c;
    public final CombinedOrderModel d;
    public final MallCombinedOrderView e;
    public String f;
    public String g;
    public p i;
    public com.xunmeng.pinduoduo.mall.i.a j;
    public z k;
    private ImageView x;
    private TextView y;
    private int z;

    /* renamed from: a  reason: collision with root package name */
    public final com.xunmeng.pinduoduo.mall.t.d<Boolean> f17970a = new com.xunmeng.pinduoduo.mall.t.d<>(false);
    public int h = 1;
    private final Runnable B = new Runnable() { // from class: com.xunmeng.pinduoduo.mall.widget.a.1
        @Override // java.lang.Runnable
        public void run() {
            if (!com.xunmeng.pinduoduo.aop_defensor.p.g(a.this.f17970a.a()) && a.this.h == 4) {
                a.this.f17970a.b(true);
                l.T(a.this.b, 0);
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Mall, "AutoFavHintPopupWindow#show", a.this.l, 3000L);
            }
        }
    };
    public final Runnable l = new Runnable() { // from class: com.xunmeng.pinduoduo.mall.widget.a.2
        @Override // java.lang.Runnable
        public void run() {
            a.this.n();
        }
    };
    private final boolean C = s.br();

    public void o() {
        this.h = 1;
        t();
    }

    public void m() {
        if (!com.xunmeng.pinduoduo.aop_defensor.p.g(this.f17970a.a())) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Mall, "AutoFavHintPopupWindow#show", this.B, 300L);
        }
    }

    public void n() {
        if (this.h == 4) {
            t();
        }
        l.T(this.b, 8);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Vx", "0");
        this.f17970a.b(false).c(null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.j == null || this.k == null) {
            return;
        }
        r.b((Activity) this.b.getContext(), this.j, null, this.k, new r.a() { // from class: com.xunmeng.pinduoduo.mall.widget.a.3
            @Override // com.xunmeng.pinduoduo.mall.combiner_order.r.a
            public void d() {
                m.a(a.this.j, a.this.b.getContext());
                if (s.d()) {
                    com.xunmeng.pinduoduo.mall.m.d.f(a.this.c).l();
                    com.xunmeng.pinduoduo.mall.m.d.f(a.this.c).w(true);
                }
            }

            @Override // com.xunmeng.pinduoduo.mall.combiner_order.r.a
            public void e() {
                NewEventTrackerUtils.with(a.this.b.getContext()).pageElSn(8595048).append("f_changge_sku", "0").click().track();
            }

            @Override // com.xunmeng.pinduoduo.mall.combiner_order.r.a
            public void c(z zVar) {
                k.a("mall_sku_changed", zVar.h(), true);
                NewEventTrackerUtils.with(a.this.b.getContext()).pageElSn(4781978).impr().click().track();
                a aVar = a.this;
                aVar.v(aVar.k, zVar, false);
                NewEventTrackerUtils.with(a.this.b.getContext()).pageElSn(8595048).append("f_changge_sku", "1").click().track();
            }

            @Override // com.xunmeng.pinduoduo.mall.combiner_order.r.a
            public void a() {
                com.xunmeng.pinduoduo.mall.combiner_order.s.a(this);
            }

            @Override // com.xunmeng.pinduoduo.mall.combiner_order.r.a
            public void b() {
                com.xunmeng.pinduoduo.mall.combiner_order.s.b(this);
            }
        }, "确定");
    }

    public void p(String str, String str2, int i) {
        Logger.logI("AutoFavHintWrapper", "pendingData sku " + str2, "0");
        if (this.h == 1) {
            this.f = str;
            this.g = str2;
            this.z = i;
            this.h = 2;
        }
    }

    public void q(p pVar) {
        if (this.h == 2) {
            this.i = pVar;
            this.h = 3;
        }
    }

    public boolean r() {
        if (this.h == 3) {
            return true;
        }
        return false;
    }

    public boolean s() {
        if (this.h == 2) {
            return true;
        }
        return false;
    }

    public void t() {
        if (this.h != 1) {
            this.h = 0;
        }
        this.f = null;
        this.g = null;
        this.z = -1;
        n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void u(z zVar, com.xunmeng.pinduoduo.mall.i.a aVar) {
        String str;
        if (this.h == 3 && A != this.z) {
            this.k = zVar;
            if (aVar == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Vz", "0");
                return;
            }
            SkuEntity b = zVar.b();
            String str2 = null;
            if (b != null && b.getSpecs() != null && !b.getSpecs().isEmpty()) {
                List f = com.xunmeng.pinduoduo.mall.p.a.a(b.getSpecs()).b(b.f17973a).f();
                StringBuilder sb = new StringBuilder("已默认选择: ");
                Iterator V = l.V(f);
                while (V.hasNext()) {
                    sb.append((String) V.next());
                }
                str = b.getThumb_url();
                str2 = sb;
            } else if (this.C) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073W4", "0");
                String str3 = aVar.thumb_url;
                str2 = aVar.short_name;
                str = str3;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str2)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073W8", "0");
            } else if (TextUtils.isEmpty(str)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073W9", "0");
            } else {
                l.O(this.y, str2);
                GlideUtils.with(this.b.getContext()).load(str).diskCacheStrategy(DiskCacheStrategy.ALL).into(this.x);
                this.y.setMaxWidth(ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(96.0f));
                this.b.setOnClickListener(this);
                this.j = aVar;
                this.h = 4;
                m();
                A = this.z;
            }
        }
    }

    public void v(final z zVar, final z zVar2, final boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        if (zVar != null) {
            String sku_id = zVar.b().getSku_id();
            str = zVar.h();
            str2 = sku_id;
        } else {
            str = null;
            str2 = null;
        }
        long j = 0;
        if (zVar2 != null) {
            String sku_id2 = zVar2.b().getSku_id();
            if (!z) {
                j = zVar2.c();
            }
            str3 = sku_id2;
            str4 = zVar2.h();
        } else {
            str3 = null;
            str4 = str;
        }
        final long j2 = j;
        if (str4 != null && !TextUtils.isEmpty(str4)) {
            final String str5 = str2;
            final String str6 = str3;
            v.k(this.i, j2, str4, this.c, str2, str3, new t() { // from class: com.xunmeng.pinduoduo.mall.widget.a.4
                @Override // com.xunmeng.pinduoduo.mall.combiner_order.t
                public void a(x xVar) {
                    if (a.this.d != null && a.this.j != null) {
                        a.this.d.e.k(a.this.i, xVar, a.this.j, str5, str6, j2);
                        Map<p, List<z>> q = a.this.d.q();
                        for (Map.Entry<p, List<z>> entry : q.entrySet()) {
                            a.this.w(entry.getKey(), z, zVar, zVar2);
                        }
                        a.this.d.r(q);
                    }
                    a.this.e.H();
                }

                @Override // com.xunmeng.pinduoduo.mall.combiner_order.t
                public void b() {
                    ToastUtil.showCustomToast(ImString.get(R.string.app_mall_combine_mode_bad_network));
                }
            }, null);
        }
    }

    public void w(p pVar, boolean z, z zVar, z zVar2) {
        CombinedOrderModel combinedOrderModel = this.d;
        if (combinedOrderModel == null) {
            return;
        }
        List<z> n = combinedOrderModel.n(pVar);
        long t = this.d.t(pVar);
        if (z && zVar != null && n.contains(zVar)) {
            n.remove(zVar);
            pVar.j(true);
        } else if (!z) {
            n.add(zVar2);
            if (zVar != null) {
                n.remove(zVar);
            }
            pVar.j(true);
        }
        this.d.u(pVar, t);
    }

    public a(View view, String str, CombinedOrderModel combinedOrderModel, MallCombinedOrderView mallCombinedOrderView) {
        this.c = str;
        this.d = combinedOrderModel;
        this.e = mallCombinedOrderView;
        this.b = view.findViewById(R.id.pdd_res_0x7f0903b4);
        this.x = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c04);
        this.y = (TextView) view.findViewById(R.id.pdd_res_0x7f091b4b);
    }
}
