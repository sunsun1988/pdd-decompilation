package com.xunmeng.pinduoduo.mall.b;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.mall.MallProductSortFragment;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import com.xunmeng.pinduoduo.mall.holder.cz;
import com.xunmeng.pinduoduo.util.impr.GoodsTrackable;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bg extends BaseLoadingListAdapter implements m, ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17400a;
    private LayoutInflater B;
    private bb H;
    private com.xunmeng.pinduoduo.mall.a.i I;
    private boolean J;
    private com.xunmeng.pinduoduo.mall.entity.p K;
    public MallProductSortFragment d;
    public String e;
    public String f;
    private String x;
    private String y;
    private boolean z;
    public final int b = ScreenUtil.dip2px(8.0f);
    public final List<MallGoods> c = new ArrayList();
    private int A = 0;
    private String C = "TYPE_PRODUCT_NORMAL";
    private String D = "TYPE_PRODUCT_NORMAL";
    private final List<com.xunmeng.pinduoduo.mall.entity.o> E = new ArrayList();
    private final Map<Integer, Integer> F = new HashMap();
    private final List<String> G = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a extends com.xunmeng.pinduoduo.mall.a.i {
        public static com.android.efix.a f;

        @Override // com.xunmeng.pinduoduo.mall.a.i
        public void a(View view) {
            MallGoods mallGoods;
            int indexOf;
            if (com.android.efix.d.c(new Object[]{view}, this, f, false, 9077).f1422a) {
                return;
            }
            Object tag = view.getTag();
            if (!(tag instanceof MallGoods) || (indexOf = bg.this.c.indexOf((mallGoods = (MallGoods) tag))) < 0) {
                return;
            }
            NewEventTrackerUtils.with(view.getContext()).pageElSn(34026).append("goods_id", mallGoods.goods_id).append("idx", String.valueOf(indexOf)).append("rec_goods_id", mallGoods.goods_id).append("list_id", bg.this.d.getListId()).append("p_rec", (Object) mallGoods.p_rec).append("_oc_promotion_tag", bg.this.f).append("cate_id", bg.this.e).click().track();
            Postcard postcard = new Postcard();
            if (TextUtils.isEmpty(mallGoods.long_thumb_url)) {
                postcard.setGoods_id(mallGoods.goods_id).setThumb_url(com.xunmeng.pinduoduo.router.e.A(mallGoods));
            } else {
                postcard.setGoods_id(mallGoods.goods_id);
            }
            com.xunmeng.pinduoduo.mall.c.d.c(view.getContext(), mallGoods, postcard, null, bg.this.d.q(), com.xunmeng.pinduoduo.mall.e.a.f17540a);
        }

        private a() {
        }
    }

    private void L(RecyclerView.ViewHolder viewHolder, int i, Goods goods, int i2) {
        boolean z;
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i), goods, new Integer(i2)}, this, f17400a, false, 9159).f1422a) {
            return;
        }
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!this.z) {
            this.z = z;
        }
        List<MallGoods> list = this.c;
        boolean z3 = this.z;
        if (i2 % 2 != 0) {
            z2 = false;
        }
        cz.f(viewHolder, i2, list, z, z3, z2, null, this.J);
        viewHolder.itemView.setTag(goods);
        viewHolder.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.b.bh

            /* renamed from: a  reason: collision with root package name */
            private final bg f17402a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17402a.w(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17402a = this;
            }
        });
    }

    private void M(com.xunmeng.pinduoduo.mall.holder.v vVar, int i) {
        MallGoods mallGoods;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{vVar, new Integer(i)}, this, f17400a, false, 9166).f1422a) {
            return;
        }
        PLog.logD("UpdateBigType", "UpdateBigType item: " + getDataPosition(i), "0");
        int dataPosition = getDataPosition(i);
        if (dataPosition >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) || dataPosition < 0 || (mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, dataPosition)) == null) {
            return;
        }
        vVar.G(this);
        vVar.F(i);
        vVar.itemView.setTag(mallGoods);
        if (vVar.k != null) {
            vVar.k.setTag(mallGoods);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.h(this.F, Integer.valueOf(i)) != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(this.F, Integer.valueOf(i)));
        }
        vVar.C(mallGoods, i2, this.J);
    }

    private void N(RecyclerView.ViewHolder viewHolder, int i) {
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f17400a, false, 9174).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mall.holder.ak.c(viewHolder, i, this.c, S(), null, this.J);
    }

    private boolean O() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17400a, false, 9223);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) > 0;
    }

    private boolean P(MallGoods mallGoods, com.xunmeng.pinduoduo.mall.entity.o oVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{mallGoods, oVar}, this, f17400a, false, 9292);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (mallGoods == null || TextUtils.isEmpty(mallGoods.goods_id) || oVar == null || TextUtils.isEmpty(oVar.b()) || !com.xunmeng.pinduoduo.aop_defensor.l.R(oVar.b(), mallGoods.goods_id)) {
            return false;
        }
        return true;
    }

    private boolean Q(MallGoods mallGoods) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{mallGoods}, this, f17400a, false, 9297);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<String> bigThumbUrlList = mallGoods.getBigThumbUrlList();
        return bigThumbUrlList == null || bigThumbUrlList.isEmpty();
    }

    private void R(be beVar) {
        List<com.xunmeng.pinduoduo.mall.entity.o> a2;
        if (com.android.efix.d.c(new Object[]{beVar}, this, f17400a, false, 9301).f1422a || beVar == null || (a2 = beVar.a()) == null) {
            return;
        }
        this.E.addAll(a2);
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c); i++) {
            MallGoods mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i);
            for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.E); i2++) {
                com.xunmeng.pinduoduo.mall.entity.o oVar = (com.xunmeng.pinduoduo.mall.entity.o) com.xunmeng.pinduoduo.aop_defensor.l.y(this.E, i2);
                if (mallGoods != null && oVar != null && !TextUtils.isEmpty(oVar.b()) && !TextUtils.isEmpty(mallGoods.goods_id) && com.xunmeng.pinduoduo.aop_defensor.l.R(mallGoods.goods_id, oVar.b())) {
                    mallGoods.hdThumbWm = oVar.f17610a;
                    if (Q(mallGoods)) {
                        List<String> c = oVar.c();
                        if (c != null && !c.isEmpty()) {
                            mallGoods.setBigThumbUrlList(oVar.c());
                        } else {
                            ArrayList arrayList = new ArrayList();
                            if (!TextUtils.isEmpty(mallGoods.hd_thumb_url)) {
                                arrayList.add(mallGoods.hd_thumb_url);
                            } else if (TextUtils.isEmpty(mallGoods.thumb_url)) {
                                arrayList.add(mallGoods.thumb_url);
                            }
                            mallGoods.setBigThumbUrlList(arrayList);
                        }
                    }
                }
            }
        }
    }

    private com.xunmeng.pinduoduo.mall.a.i S() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17400a, false, 9325);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.mall.a.i) c.b;
        }
        if (this.I == null) {
            this.I = new a();
        }
        return this.I;
    }

    @Override // com.xunmeng.pinduoduo.mall.b.m
    public void ay(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f17400a, false, 9323).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.F, Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f17400a, false, 9231);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                int itemViewType = getItemViewType(b);
                if (itemViewType == 1 || itemViewType == 2 || itemViewType == 5) {
                    int dataPosition = getDataPosition(b);
                    if (dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
                        MallGoods mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, dataPosition);
                        if (mallGoods != null) {
                            mallGoods.data_position = dataPosition;
                        }
                        arrayList.add(new GoodsTrackable(mallGoods, dataPosition, this.d.getListId()));
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    public RecyclerView.ItemDecoration g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17400a, false, 9136);
        if (c.f1422a) {
            return (RecyclerView.ItemDecoration) c.b;
        }
        return new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.mall.b.bg.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int dip2px;
                int i;
                int i2;
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                if (childAdapterPosition < 0) {
                    return;
                }
                int itemViewType = bg.this.getItemViewType(childAdapterPosition);
                if (itemViewType != 1 && itemViewType != 2) {
                    if (itemViewType == 5) {
                        rect.set(0, bg.this.b, 0, 0);
                    }
                } else if (view.getLayoutParams() instanceof StaggeredGridLayoutManager.b) {
                    int dataPosition = bg.this.getDataPosition(childAdapterPosition);
                    if (((StaggeredGridLayoutManager.b) view.getLayoutParams()).e() % 2 == 0) {
                        i = ScreenUtil.dip2px(1.5f);
                        dip2px = 0;
                    } else {
                        dip2px = ScreenUtil.dip2px(1.5f);
                        i = 0;
                    }
                    if (dataPosition > 1) {
                        i2 = ScreenUtil.dip2px(3.0f);
                    } else {
                        i2 = 0;
                    }
                    rect.set(dip2px, i2, i, 0);
                }
            }
        };
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17400a, false, 9191);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
        if (O()) {
            return u + 2;
        }
        return u + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r1, "TYPE_PRODUCT_BIG") != false) goto L28;
     */
    @Override // android.support.v7.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getItemViewType(int r8) {
        /*
            r7 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r8)
            r3 = 0
            r1[r3] = r2
            com.android.efix.a r2 = com.xunmeng.pinduoduo.mall.b.bg.f17400a
            r4 = 9214(0x23fe, float:1.2912E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r7, r2, r3, r4)
            boolean r2 = r1.f1422a
            if (r2 == 0) goto L20
            java.lang.Object r8 = r1.b
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            return r8
        L20:
            if (r8 != 0) goto L25
            r8 = 9999(0x270f, float:1.4012E-41)
            return r8
        L25:
            boolean r1 = r7.O()
            if (r1 == 0) goto L35
            int r1 = r7.getItemCount()
            int r1 = r1 - r0
            if (r8 != r1) goto L35
            r8 = 9998(0x270e, float:1.401E-41)
            return r8
        L35:
            int r8 = r8 - r0
            if (r8 < 0) goto L92
            java.util.List<com.xunmeng.pinduoduo.mall.entity.MallGoods> r1 = r7.c
            int r1 = com.xunmeng.pinduoduo.aop_defensor.l.u(r1)
            if (r8 >= r1) goto L92
            java.util.List<com.xunmeng.pinduoduo.mall.entity.MallGoods> r1 = r7.c
            java.lang.Object r8 = com.xunmeng.pinduoduo.aop_defensor.l.y(r1, r8)
            com.xunmeng.pinduoduo.mall.entity.MallGoods r8 = (com.xunmeng.pinduoduo.mall.entity.MallGoods) r8
            if (r8 == 0) goto L92
            java.lang.String r1 = r7.C
            r2 = -1
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.i(r1)
            r5 = 573532139(0x222f67eb, float:2.3771936E-18)
            r6 = 2
            if (r4 == r5) goto L76
            r3 = 1065544188(0x3f82e9fc, float:1.0227656)
            if (r4 == r3) goto L6c
            r3 = 1203024221(0x47b4b15d, float:92514.73)
            if (r4 == r3) goto L62
            goto L7f
        L62:
            java.lang.String r3 = "TYPE_PRODUCT_SINGLE"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r3)
            if (r1 == 0) goto L7f
            r3 = 1
            goto L80
        L6c:
            java.lang.String r3 = "TYPE_PRODUCT_NORMAL"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r3)
            if (r1 == 0) goto L7f
            r3 = 2
            goto L80
        L76:
            java.lang.String r4 = "TYPE_PRODUCT_BIG"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r4)
            if (r1 == 0) goto L7f
            goto L80
        L7f:
            r3 = -1
        L80:
            if (r3 == 0) goto L90
            if (r3 == r0) goto L8e
            java.lang.String r8 = r8.long_thumb_url
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 != 0) goto L8d
            return r6
        L8d:
            return r0
        L8e:
            r8 = 6
            return r8
        L90:
            r8 = 5
            return r8
        L92:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.b.bg.getItemViewType(int):int");
    }

    public void h(List<MallGoods> list, boolean z, com.xunmeng.pinduoduo.mall.combiner_order.u uVar) {
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), uVar}, this, f17400a, false, 9140).f1422a || list == null) {
            return;
        }
        if (z) {
            this.c.clear();
            this.G.clear();
            this.F.clear();
            this.E.clear();
            this.z = false;
            if (!k()) {
                this.H.b();
            }
        }
        CollectionUtils.removeDuplicate(this.c, list);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            z2 = true;
        }
        setHasMorePage(z2);
        this.A = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        this.c.addAll(list);
        com.xunmeng.pinduoduo.mall.c.ae.a(this.c);
        if (!k()) {
            notifyDataSetChanged();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
            notifyDataSetChanged();
        }
    }

    public int i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17400a, false, 9228);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
    }

    public boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17400a, false, 9242);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_NORMAL", this.C);
    }

    public boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17400a, false, 9245);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_BIG", this.C);
    }

    public void l(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, f17400a, false, 9247).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            this.D = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            this.C = str2;
        }
    }

    public void n(be beVar) {
        if (com.android.efix.d.c(new Object[]{beVar}, this, f17400a, false, 9250).f1422a) {
            return;
        }
        if (!j()) {
            this.C = "TYPE_PRODUCT_NORMAL";
        } else {
            this.C = this.D;
        }
        if (k()) {
            R(beVar);
            this.F.clear();
        }
        notifyDataSetChanged();
    }

    public void o(be beVar, boolean z, boolean z2, boolean z3) {
        List<com.xunmeng.pinduoduo.mall.entity.o> a2;
        if (com.android.efix.d.c(new Object[]{beVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f17400a, false, 9254).f1422a) {
            return;
        }
        if (z) {
            n(beVar);
            return;
        }
        R(beVar);
        if (z2) {
            notifyDataSetChanged();
            this.H.b();
        } else if (z3) {
            notifyItemRangeInserted(this.A + 1, com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) - this.A);
        } else if (beVar != null && (a2 = beVar.a()) != null) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(a2); i++) {
                com.xunmeng.pinduoduo.mall.entity.o oVar = (com.xunmeng.pinduoduo.mall.entity.o) com.xunmeng.pinduoduo.aop_defensor.l.y(a2, i);
                int i2 = 0;
                while (true) {
                    if (i2 >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
                        break;
                    } else if (P((MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i2), oVar)) {
                        notifyItemChanged(i2);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f17400a, false, 9149).f1422a) {
            return;
        }
        int itemViewType = getItemViewType(i);
        if (viewHolder.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.b) {
            StaggeredGridLayoutManager.b bVar = (StaggeredGridLayoutManager.b) viewHolder.itemView.getLayoutParams();
            if (itemViewType != 1 && itemViewType != 2) {
                z = true;
            }
            bVar.c(z);
        }
        int dataPosition = getDataPosition(i);
        if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
            Goods goods = (Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, dataPosition);
            if (cz.d(viewHolder)) {
                L(viewHolder, itemViewType, goods, dataPosition);
            } else if (viewHolder instanceof com.xunmeng.pinduoduo.mall.holder.v) {
                M((com.xunmeng.pinduoduo.mall.holder.v) viewHolder, i);
            } else if (com.xunmeng.pinduoduo.mall.holder.ak.b(viewHolder)) {
                N(viewHolder, dataPosition);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f17400a, false, 9184);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        if (i != 1 && i != 2) {
            if (i != 5) {
                if (i != 6) {
                    return null;
                }
                return com.xunmeng.pinduoduo.mall.holder.ak.a(this.B, viewGroup, this.x, this.K, new WeakReference(this.d));
            }
            return new com.xunmeng.pinduoduo.mall.holder.v(this.B.inflate(R.layout.pdd_res_0x7f0c0310, viewGroup, false), S(), null, this.x, this.K, new WeakReference(this.d));
        }
        return cz.c(this.B, viewGroup, this.x, this.K, new WeakReference(this.d));
    }

    public void p(Map<String, PriceInfo> map) {
        PriceInfo priceInfo;
        if (com.android.efix.d.c(new Object[]{map}, this, f17400a, false, 9259).f1422a) {
            return;
        }
        for (int i = 1; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) + 1; i++) {
            Goods goods = (Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i - 1);
            if (goods != null && map.containsKey(goods.goods_id) && (priceInfo = (PriceInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, goods.goods_id)) != null) {
                goods.setPriceType(priceInfo.getPriceType());
                goods.setPriceInfo(priceInfo.getPriceInfo());
                notifyItemChanged(i);
            }
        }
    }

    public void q(Set<String> set, boolean z) {
        MallGoods mallGoods;
        if (!com.android.efix.d.c(new Object[]{set, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17400a, false, 9272).f1422a && set.size() != 0 && this.J) {
            for (int i = 1; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) + 1; i++) {
                int dataPosition = getDataPosition(i);
                if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) && (mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, dataPosition)) != null && set.contains(mallGoods.goods_id)) {
                    mallGoods.setFav(z);
                    notifyItemChanged(i);
                }
            }
        }
    }

    public void r(Collection<String> collection) {
        MallGoods mallGoods;
        if (!com.android.efix.d.c(new Object[]{collection}, this, f17400a, false, 9280).f1422a && collection.size() != 0 && this.J) {
            for (int i = 1; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) + 1; i++) {
                int dataPosition = getDataPosition(i);
                if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) && (mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, dataPosition)) != null && collection.contains(mallGoods.goods_id)) {
                    notifyItemChanged(i);
                }
            }
        }
    }

    public HashSet<String> s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17400a, false, 9288);
        if (c.f1422a) {
            return (HashSet) c.b;
        }
        HashSet<String> hashSet = new HashSet<>();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.c);
        while (V.hasNext()) {
            MallGoods mallGoods = (MallGoods) V.next();
            if (mallGoods != null) {
                hashSet.add(mallGoods.goods_id);
            }
        }
        return hashSet;
    }

    public List<String> t(int i, int i2, List<MallGoods> list) {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), list}, this, f17400a, false, 9308);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (list == null && i2 > com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
        }
        ArrayList arrayList = new ArrayList();
        while (i < i2) {
            MallGoods mallGoods = null;
            if (list != null) {
                if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                    mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                }
            } else if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
                mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i);
            }
            if (mallGoods != null) {
                List<String> bigThumbUrlList = mallGoods.getBigThumbUrlList();
                if (!this.G.contains(mallGoods.goods_id) && (bigThumbUrlList == null || bigThumbUrlList.isEmpty())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    this.G.add(mallGoods.goods_id);
                    arrayList.add(mallGoods.goods_id);
                }
            }
            i++;
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f17400a, false, 9237).f1422a && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            if (TextUtils.isEmpty(this.d.getListId())) {
                this.d.generateListId();
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof GoodsTrackable) {
                    GoodsTrackable goodsTrackable = (GoodsTrackable) trackable;
                    Goods goods = (Goods) goodsTrackable.t;
                    if (goods != null) {
                        HashMap hashMap = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", goods.goods_id);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "idx", String.valueOf(goodsTrackable.idx));
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "rec_goods_id", goods.goods_id);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "list_id", this.d.getListId());
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "cate_id", this.e);
                        String tagTrackList = MallGoods.getTagTrackList(goods.getTagList());
                        if (!TextUtils.isEmpty(tagTrackList)) {
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "tag_id_list", tagTrackList);
                        }
                        NewEventTrackerUtils.with(this.d.getContext()).append(hashMap).append("p_rec", (Object) goods.p_rec).pageElSn(34026).impr().track();
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f17400a, false, 9329).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public List<String> u(int i) {
        MallGoods mallGoods;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17400a, false, 9316);
        if (c.f1422a) {
            return (List) c.b;
        }
        int dataPosition = getDataPosition(i);
        if (dataPosition >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) || dataPosition < 0 || ((MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, dataPosition)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = dataPosition - 5;
        if (i2 <= 0) {
            i2 = 0;
        }
        int i3 = dataPosition + 5;
        if (i3 >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
        }
        for (int i4 = 0; i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c); i4++) {
            if (i4 >= i2 && i4 < i3 && (mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i4)) != null && !TextUtils.isEmpty(mallGoods.goods_id) && !this.G.contains(mallGoods.goods_id) && Q(mallGoods)) {
                this.G.add(mallGoods.goods_id);
                arrayList.add(mallGoods.goods_id);
            }
        }
        return arrayList;
    }

    public bg(MallProductSortFragment mallProductSortFragment, String str, bb bbVar, String str2, String str3, com.xunmeng.pinduoduo.mall.entity.p pVar, String str4) {
        this.d = mallProductSortFragment;
        this.B = LayoutInflater.from(mallProductSortFragment.getContext());
        this.e = str;
        this.x = str2;
        this.y = str3;
        this.H = bbVar;
        this.K = pVar;
        this.f = str4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(View view) {
        S().a(view);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getDataPosition(int i) {
        return i - 1;
    }

    public void v(boolean z) {
        this.J = z;
    }

    public String m() {
        return this.C;
    }
}
