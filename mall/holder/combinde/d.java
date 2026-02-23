package com.xunmeng.pinduoduo.mall.holder.combinde;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.a.i;
import com.xunmeng.pinduoduo.mall.c.ac;
import com.xunmeng.pinduoduo.mall.c.j;
import com.xunmeng.pinduoduo.mall.c.k;
import com.xunmeng.pinduoduo.mall.c.m;
import com.xunmeng.pinduoduo.mall.c.o;
import com.xunmeng.pinduoduo.mall.c.s;
import com.xunmeng.pinduoduo.mall.combiner_order.CombinedOrderModel;
import com.xunmeng.pinduoduo.mall.combiner_order.n;
import com.xunmeng.pinduoduo.mall.combiner_order.r;
import com.xunmeng.pinduoduo.mall.combiner_order.t;
import com.xunmeng.pinduoduo.mall.combiner_order.u;
import com.xunmeng.pinduoduo.mall.combiner_order.v;
import com.xunmeng.pinduoduo.mall.combiner_order.x;
import com.xunmeng.pinduoduo.mall.combiner_order.z;
import com.xunmeng.pinduoduo.mall.entity.MallTabInfo;
import com.xunmeng.pinduoduo.mall.entity.combinedOrder.b;
import com.xunmeng.pinduoduo.mall.entity.combinedOrder.e;
import com.xunmeng.pinduoduo.mall.entity.p;
import com.xunmeng.pinduoduo.mall.holder.combinde.a;
import com.xunmeng.pinduoduo.mall.view.ai;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends RecyclerView.ViewHolder implements View.OnClickListener, a.b {
    private static final int o = ScreenUtil.dip2px(13.0f);
    private static final int p = ScreenUtil.dip2px(19.0f);
    private static final int q = ScreenUtil.dip2px(46.0f);
    private static int r = 3;
    private static int s = 5;
    private static int t = 13;
    private static final int u = ScreenUtil.dip2px(60.0f);
    private static final int v = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(180.0f);
    private static final int w = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(244.0f);
    private RecyclerView A;
    private TextView B;
    private TextView C;
    private TextView D;
    private TextView E;
    private TextView F;
    private View G;
    private View H;
    private TextView I;
    private LinearLayout J;
    private LinearLayout K;
    private a L;
    private List<String> M;
    private String N;
    private PDDFragment O;
    private RecyclerView P;
    private i Q;
    private boolean R;
    private boolean S;
    public Context c;
    public com.xunmeng.pinduoduo.mall.entity.combinedOrder.c d;
    public List<z> e;
    public String f;
    public CombinedOrderModel g;
    public n h;
    public p i;
    private ImageView x;
    private TextView y;
    private TextView z;

    @Override // com.xunmeng.pinduoduo.mall.holder.combinde.a.b
    public void b(z zVar) {
        m(zVar, null, true);
    }

    private void T() {
        ImageView imageView = (ImageView) this.itemView.findViewById(R.id.iv_goods_img);
        this.x = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(this);
        }
        TextView textView = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0918b4);
        this.z = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        this.y = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091a6f);
        this.I = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f090147);
        this.A = (RecyclerView) this.itemView.findViewById(R.id.pdd_res_0x7f09155f);
        this.C = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091c14);
        this.E = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091c01);
        this.F = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091b03);
        this.C.setOnClickListener(this);
        this.B = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f09096f);
        View findViewById = this.itemView.findViewById(R.id.pdd_res_0x7f091501);
        this.H = findViewById;
        findViewById.setOnClickListener(this);
        this.A.setLayoutManager(new LinearLayoutManager(this.itemView.getContext()));
        a aVar = new a(this.c, this);
        this.L = aVar;
        this.A.addItemDecoration(aVar.d());
        this.A.setAdapter(this.L);
        this.D = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091b0a);
        this.G = this.itemView.findViewById(R.id.pdd_res_0x7f0914af);
        this.J = (LinearLayout) this.itemView.findViewById(R.id.pdd_res_0x7f0913cc);
        this.K = (LinearLayout) this.itemView.findViewById(R.id.pdd_res_0x7f090535);
        if (this.O != null) {
            RecyclerView recyclerView = this.A;
            a aVar2 = this.L;
            ChildRecyclerViewTrackableManager childRecyclerViewTrackableManager = new ChildRecyclerViewTrackableManager(recyclerView, aVar2, aVar2);
            childRecyclerViewTrackableManager.setMinVisibleRatio(0.75f);
            new ChildRecyclerViewTrackableStateManager().init(new ImpressionTracker(childRecyclerViewTrackableManager), this.A, this.P, this.O);
        }
    }

    private void U(int i) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.C.getLayoutParams();
        layoutParams.topMargin = i;
        this.C.setLayoutParams(layoutParams);
    }

    private void V(int i) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.K.getLayoutParams();
        layoutParams.bottomMargin = i;
        this.K.setLayoutParams(layoutParams);
    }

    private boolean W(int i, String str) {
        TextPaint paint = this.F.getPaint();
        if (((int) (((int) (0 + h.b(paint, ImString.getString(R.string.app_mall_packet_goods_vh_sku_text, Integer.valueOf(i)) + "¥"))) + h.b(this.y.getPaint(), str))) <= w) {
            return false;
        }
        return true;
    }

    private void X(String str) {
        o.d(this.E, str);
        o.d(this.F, str);
        o.d(this.y, str);
    }

    private int Y() {
        int i = CombinedOrderModel.c;
        p pVar = this.i;
        if (pVar != null) {
            u g = pVar.g();
            if (g != null) {
                i = g.a();
            } else {
                i = CombinedOrderModel.c;
            }
        }
        com.xunmeng.pinduoduo.mall.entity.combinedOrder.c cVar = this.d;
        if (cVar != null && l.u(cVar.getSkuIds()) > l.u(this.M)) {
            if (this.g != null) {
                if (!this.d.a() || l.u(this.g.n(this.i)) < i) {
                    return 0;
                }
                return 2;
            }
            return 2;
        }
        return 1;
    }

    private void Z() {
        this.M.clear();
        Iterator V = l.V(this.e);
        while (V.hasNext()) {
            this.M.add(((z) V.next()).b().getSku_id());
        }
    }

    private SpannableStringBuilder ab(String str, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        if (this.R) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i), 0, l.m(str), 17);
        } else if (str.contains(".")) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(13.0f)), str.indexOf("."), l.m(str), 17);
        }
        return spannableStringBuilder;
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.combinde.a.b
    public void a(final z zVar) {
        String str;
        MallTabInfo c;
        if (this.d == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.M);
        if (zVar != null) {
            arrayList.remove(zVar.b().getSku_id());
        }
        p pVar = this.i;
        if (pVar != null && (c = pVar.c()) != null) {
            str = c.skuButtonPromotionTips;
        } else {
            str = com.pushsdk.a.d;
        }
        r.b((Activity) this.itemView.getContext(), this.d, arrayList, zVar, new r.a() { // from class: com.xunmeng.pinduoduo.mall.holder.combinde.d.1
            @Override // com.xunmeng.pinduoduo.mall.combiner_order.r.a
            public void c(z zVar2) {
                if (l.u(d.this.e) == 0 && s.D()) {
                    k.a("mall_sku_changed", zVar2.h(), true);
                } else {
                    Iterator V = l.V(d.this.e);
                    while (true) {
                        if (!V.hasNext()) {
                            break;
                        }
                        z zVar3 = (z) V.next();
                        if (zVar3 != null && TextUtils.equals(zVar3.h(), zVar2.h())) {
                            k.a("mall_sku_changed", zVar2.h(), zVar3.e());
                            break;
                        }
                    }
                }
                NewEventTrackerUtils.with(d.this.c).pageElSn(4781978).impr().click().track();
                d.this.m(zVar, zVar2, false);
            }

            @Override // com.xunmeng.pinduoduo.mall.combiner_order.r.a
            public void d() {
                m.a(d.this.d, d.this.c);
                if (s.d()) {
                    com.xunmeng.pinduoduo.mall.m.d.f(d.this.f).l();
                    com.xunmeng.pinduoduo.mall.m.d.f(d.this.f).w(true);
                }
            }

            @Override // com.xunmeng.pinduoduo.mall.combiner_order.r.a
            public void a() {
            }

            @Override // com.xunmeng.pinduoduo.mall.combiner_order.r.a
            public void b() {
            }

            @Override // com.xunmeng.pinduoduo.mall.combiner_order.r.a
            public void e() {
                com.xunmeng.pinduoduo.mall.combiner_order.s.c(this);
            }
        }, str);
    }

    public void j(com.xunmeng.pinduoduo.mall.entity.combinedOrder.c cVar, p pVar, int i, List<b.h> list) {
        boolean z;
        String normalReFormatPrice;
        String str;
        int i2;
        boolean z2;
        String str2;
        if (cVar == null) {
            return;
        }
        this.d = cVar;
        this.itemView.setTag(cVar);
        this.i = pVar;
        GlideUtils.with(this.itemView.getContext()).load(cVar.thumb_url).into(this.x);
        cVar.iconList = cVar.getGoodsIconList();
        if (!this.R) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            TextView textView = this.z;
            int i3 = v;
            int i4 = u;
            String e = j.e(textView, i3, 2, i4, cVar.goods_name);
            TextPaint paint = this.z.getPaint();
            if (h.b(paint, e) < i3 && h.b(paint, e) + i4 > i3) {
                str2 = e + ImString.getString((int) R.string.app_mall_goods_name_detail) + " ";
                s = 3;
            } else {
                str2 = e + "  " + ImString.getString((int) R.string.app_mall_goods_name_detail) + " ";
                s = 5;
            }
            int m = l.m(str2);
            Drawable drawable = this.c.getResources().getDrawable(R.drawable.pdd_res_0x7f070289);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            ai aiVar = new ai(drawable, ScreenUtil.dip2px(4.0f), 0);
            spannableStringBuilder.append((CharSequence) str2);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(15.0f)), 0, m - s, 17);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(ac.b("#ff151516")), 0, m - s, 17);
            int i5 = m - 1;
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(14.0f)), m - s, i5, 17);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(ac.b("#ff58595B")), m - r, i5, 33);
            spannableStringBuilder.setSpan(aiVar, i5, m, 17);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(14.0f)), i5, m, 17);
            l.O(this.z, spannableStringBuilder);
        } else if (!TextUtils.isEmpty(cVar.short_name)) {
            o.h(this.z, cVar.short_name);
        } else {
            l.O(this.z, cVar.goods_name);
        }
        List<e.d> e2 = cVar.e();
        this.e.clear();
        if (l.u(cVar.c()) != 0) {
            this.e.addAll(cVar.c());
        } else {
            List<z> b = com.xunmeng.pinduoduo.mall.combiner_order.e.b(e2, cVar.goods_id, cVar.getGroupId(), cVar.a(), cVar.getOverseaType());
            this.e = b;
            cVar.d(b);
        }
        Z();
        a aVar = this.L;
        if (aVar != null) {
            List<z> list2 = this.e;
            int Y = Y();
            if (l.u(cVar.getSkuIds()) > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            aVar.c(cVar, list2, Y, z2);
        }
        this.E.setVisibility(8);
        if (l.u(this.e) > 1) {
            z = true;
        } else {
            z = false;
        }
        long j = 0;
        if (this.R) {
            if (l.u(this.e) > 0) {
                Iterator V = l.V(this.e);
                int i6 = 0;
                while (V.hasNext()) {
                    z zVar = (z) V.next();
                    j += zVar.b().getGroup_price() * zVar.c();
                    i6 = (int) (i6 + zVar.c());
                }
                if (z) {
                    this.E.setVisibility(0);
                }
                str = SourceReFormat.normalReFormatPrice(j, false);
                i2 = i6;
                l.O(this.y, ab(str, p));
                k(cVar, list, str, z, i2);
            }
            normalReFormatPrice = SourceReFormat.normalReFormatPrice(this.d.price, false);
        } else if (l.u(this.e) < 2 && this.d != null) {
            if (l.u(this.e) > 0) {
                z zVar2 = (z) l.y(this.e, 0);
                normalReFormatPrice = zVar2 != null ? SourceReFormat.normalReFormatPrice(zVar2.b().getGroup_price(), false) : com.pushsdk.a.d;
            } else {
                normalReFormatPrice = SourceReFormat.normalReFormatPrice(this.d.price, false);
            }
        } else {
            Iterator V2 = l.V(this.e);
            while (V2.hasNext()) {
                z zVar3 = (z) V2.next();
                j += zVar3.b().getGroup_price() * zVar3.c();
            }
            this.E.setVisibility(0);
            normalReFormatPrice = SourceReFormat.normalReFormatPrice(j, false);
        }
        str = normalReFormatPrice;
        i2 = 0;
        l.O(this.y, ab(str, p));
        k(cVar, list, str, z, i2);
    }

    public void l(z zVar, z zVar2) {
        int i;
        if (zVar == null) {
            if (zVar2 != null && this.e.contains(zVar2)) {
                this.e.remove(zVar2);
            } else {
                return;
            }
        } else {
            if (zVar2 != null) {
                i = this.e.indexOf(zVar2);
            } else {
                i = -1;
            }
            if (i != -1) {
                this.e.set(i, zVar);
            } else {
                this.e.add(zVar);
            }
        }
        Z();
        com.xunmeng.pinduoduo.mall.entity.combinedOrder.c cVar = this.d;
        if (cVar != null) {
            cVar.d(this.e);
        }
    }

    public void m(final z zVar, final z zVar2, final boolean z) {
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
            v.k(this.i, j2, str4, this.f, str2, str3, new t() { // from class: com.xunmeng.pinduoduo.mall.holder.combinde.d.2
                @Override // com.xunmeng.pinduoduo.mall.combiner_order.t
                public void a(x xVar) {
                    boolean z2;
                    if (d.this.g != null) {
                        if (d.this.d != null) {
                            d.this.g.e.k(d.this.i, xVar, d.this.d, str5, str6, j2);
                        }
                        d.this.l(zVar2, zVar);
                        if (d.this.d != null && d.this.d.a()) {
                            Map<p, List<z>> q2 = d.this.g.q();
                            for (Map.Entry<p, List<z>> entry : q2.entrySet()) {
                                d.this.n(entry.getKey(), z, zVar, zVar2);
                            }
                            d.this.g.r(q2);
                        } else if (d.this.d != null && !d.this.d.a() && !z && d.this.h != null) {
                            if (r.c(d.this.d, d.this.i, d.this.d.c(), d.this.g.n(d.this.i)) == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            d.this.h.c(d.this.d, z2);
                        }
                        d dVar = d.this;
                        dVar.j(dVar.d, d.this.i, 0, null);
                    }
                }

                @Override // com.xunmeng.pinduoduo.mall.combiner_order.t
                public void b() {
                    ToastUtil.showCustomToast(ImString.get(R.string.app_mall_combine_mode_bad_network));
                }
            }, null);
        }
    }

    public void n(p pVar, boolean z, z zVar, z zVar2) {
        CombinedOrderModel combinedOrderModel = this.g;
        if (combinedOrderModel == null) {
            return;
        }
        List<z> n = combinedOrderModel.n(pVar);
        long t2 = this.g.t(pVar);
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
        this.g.u(pVar, t2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        n nVar;
        int i;
        if (this.d != null && this.g != null && !aa.a()) {
            if (view.getId() == R.id.pdd_res_0x7f091501) {
                NewEventTrackerUtils.with(this.c).pageElSn(5587410).append("goods_id", this.d.getGoodsId()).click().track();
                boolean z = false;
                if (this.d.a()) {
                    if (this.h != null) {
                        k.a("mall_sku_changed", this.d.goods_id, false);
                        this.h.c(this.d, false);
                        return;
                    }
                    return;
                }
                com.xunmeng.pinduoduo.mall.entity.combinedOrder.c cVar = this.d;
                int c = r.c(cVar, this.i, cVar.c(), this.g.n(this.i));
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c != 3) {
                                if (c != 4) {
                                    ToastUtil.showCustomToast(ImString.get(R.string.app_mall_combine_mode_cannot_merge_pay));
                                    return;
                                } else {
                                    ToastUtil.showCustomToast(ImString.get(R.string.app_mall_combine_mode_select_oversea_good));
                                    return;
                                }
                            }
                            ToastUtil.showCustomToast(ImString.get(R.string.app_mall_combine_mode_select_normal_good));
                            return;
                        }
                        ToastUtil.showCustomToast(ImString.format(R.string.app_mall_combine_mode_max_select_num_v2, Integer.valueOf(CombinedOrderModel.c)));
                        return;
                    } else if (s.A()) {
                        if (this.d.f()) {
                            i = R.string.app_mall_combine_mode_cannot_merge_pay_v2;
                        } else {
                            i = R.string.app_mall_combine_mode_not_on_sale;
                        }
                        ToastUtil.showCustomToast(ImString.get(i));
                        return;
                    } else {
                        ToastUtil.showCustomToast(ImString.get(R.string.app_mall_combine_mode_cannot_merge_pay));
                        return;
                    }
                }
                if (l.u(this.d.c()) == 0) {
                    z = true;
                }
                if (!z && (nVar = this.h) != null) {
                    nVar.c(this.d, !this.B.isSelected());
                    k.a("mall_sku_changed", this.d.goods_id, true);
                    return;
                }
                a(null);
            } else if (view.getId() == R.id.pdd_res_0x7f091c14) {
                n nVar2 = this.h;
                if (nVar2 != null) {
                    nVar2.b(this.d.getGoodsId());
                }
                NewEventTrackerUtils.with(this.c).pageElSn(5587411).click().track();
            } else if (view.getId() == R.id.iv_goods_img || view.getId() == R.id.pdd_res_0x7f0918b4) {
                this.Q.b(view, this.d);
                EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this.c).pageElSn(5595035);
                com.xunmeng.pinduoduo.mall.entity.combinedOrder.c cVar2 = this.d;
                if (cVar2 != null) {
                    str = cVar2.getGoodsId();
                } else {
                    str = com.pushsdk.a.d;
                }
                pageElSn.append("goods_id", str).click().track();
                MessageCenter.getInstance().send(new Message0("ClickSkuEntryProductDetail"));
                if (s.d()) {
                    com.xunmeng.pinduoduo.mall.m.d.f(this.f).l();
                    com.xunmeng.pinduoduo.mall.m.d.f(this.f).w(true);
                }
            }
        }
    }

    public d(View view, n nVar, String str, String str2, PDDFragment pDDFragment, RecyclerView recyclerView, i iVar) {
        super(view);
        this.M = new ArrayList();
        this.e = new ArrayList();
        this.R = true;
        this.S = s.E();
        Context context = view.getContext();
        this.c = context;
        this.h = nVar;
        this.g = CombinedOrderModel.i(context, str);
        this.f = str;
        this.N = str2;
        this.O = pDDFragment;
        this.P = recyclerView;
        this.Q = iVar;
        T();
    }

    private void aa(com.xunmeng.pinduoduo.mall.entity.combinedOrder.c cVar) {
        int i;
        boolean a2 = cVar.a();
        boolean f = cVar.f();
        ViewGroup.LayoutParams layoutParams = this.B.getLayoutParams();
        boolean z = true;
        int i2 = 0;
        if (a2) {
            if (!f) {
                this.B.setEnabled(false);
                this.B.setActivated(true);
                layoutParams.width = com.xunmeng.pinduoduo.app_search_common.b.a.A;
                layoutParams.height = com.xunmeng.pinduoduo.app_search_common.b.a.r;
                l.O(this.B, "失效");
            } else {
                this.B.setActivated(true);
                this.B.setEnabled(true);
                int i3 = com.xunmeng.pinduoduo.app_search_common.b.a.v;
                layoutParams.height = i3;
                layoutParams.width = i3;
                l.O(this.B, com.pushsdk.a.d);
            }
        } else if (!f) {
            this.B.setEnabled(false);
            this.B.setActivated(true);
            layoutParams.width = com.xunmeng.pinduoduo.app_search_common.b.a.A;
            layoutParams.height = com.xunmeng.pinduoduo.app_search_common.b.a.r;
            l.O(this.B, "失效");
        } else if (r.c(cVar, this.i, cVar.c(), this.g.n(this.i)) != 0) {
            this.B.setEnabled(false);
            this.B.setActivated(false);
            int i4 = com.xunmeng.pinduoduo.app_search_common.b.a.v;
            layoutParams.height = i4;
            layoutParams.width = i4;
            l.O(this.B, com.pushsdk.a.d);
        } else {
            this.B.setEnabled(true);
            this.B.setActivated(false);
            int i5 = com.xunmeng.pinduoduo.app_search_common.b.a.v;
            layoutParams.height = i5;
            layoutParams.width = i5;
            l.O(this.B, com.pushsdk.a.d);
        }
        this.B.setSelected((a2 && f) ? false : false);
        this.B.setLayoutParams(layoutParams);
        TextView textView = this.D;
        if (f) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        View view = this.G;
        if (f) {
            i2 = 8;
        }
        l.T(view, i2);
    }

    public void k(com.xunmeng.pinduoduo.mall.entity.combinedOrder.c cVar, List<b.h> list, String str, boolean z, int i) {
        boolean z2;
        aa(cVar);
        if (this.L.getItemCount() == 1) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.A.getLayoutParams();
            int i2 = layoutParams.height;
            int i3 = q;
            if (i2 < i3) {
                layoutParams.height = i3;
                this.A.setLayoutParams(layoutParams);
            }
        } else {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.A.getLayoutParams();
            if (layoutParams2.height == q) {
                layoutParams2.height = -2;
                this.A.setLayoutParams(layoutParams2);
            }
        }
        if (this.R) {
            if (list != null) {
                Iterator V = l.V(list);
                z2 = false;
                while (V.hasNext()) {
                    b.h hVar = (b.h) V.next();
                    String str2 = cVar.goods_id;
                    if (TextUtils.equals(str2, hVar.f17593a + com.pushsdk.a.d)) {
                        o.h(this.I, com.xunmeng.pinduoduo.mall.entity.combinedOrder.b.j(hVar.b));
                        o.a(this.I, 0);
                        l.O(this.y, ab(str, o));
                        o.h(this.E, ImString.getString((int) R.string.app_mall_before_coupon_text));
                        o.a(this.E, 0);
                        X(ImString.getString((int) R.color.pdd_res_0x7f06017a));
                        V(ScreenUtil.dip2px(-1.0f));
                        U(ScreenUtil.dip2px(4.0f));
                        z2 = true;
                    }
                }
            } else {
                z2 = false;
            }
            if (!z2) {
                o.a(this.I, 8);
                if (z) {
                    o.a(this.E, 0);
                } else {
                    o.a(this.E, 8);
                }
                if (this.R) {
                    if (i > 1) {
                        this.E.setVisibility(0);
                        o.g(this.E, t);
                        o.h(this.E, ImString.getString(R.string.app_mall_packet_goods_vh_sku_text, Integer.valueOf(i)));
                        if (W(i, str)) {
                            this.J.setOrientation(1);
                            U(ScreenUtil.dip2px(0.0f));
                        } else {
                            this.J.setOrientation(0);
                            U(ScreenUtil.dip2px(4.0f));
                        }
                    } else {
                        U(ScreenUtil.dip2px(4.0f));
                        this.E.setVisibility(8);
                    }
                } else {
                    U(ScreenUtil.dip2px(0.0f));
                    o.h(this.E, ImString.getString((int) R.string.app_mall_total_size_text));
                }
                X(ImString.getString((int) R.color.pdd_res_0x7f060172));
                V(ScreenUtil.dip2px(-2.5f));
            }
        }
    }
}
