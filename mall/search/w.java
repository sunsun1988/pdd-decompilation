package com.xunmeng.pinduoduo.mall.search;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.IEvent;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.mall.b.ba;
import com.xunmeng.pinduoduo.mall.b.bb;
import com.xunmeng.pinduoduo.mall.b.be;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import com.xunmeng.pinduoduo.mall.holder.ai;
import com.xunmeng.pinduoduo.mall.holder.aj;
import com.xunmeng.pinduoduo.mall.holder.ak;
import com.xunmeng.pinduoduo.mall.holder.cz;
import com.xunmeng.pinduoduo.mall.holder.da;
import com.xunmeng.pinduoduo.util.impr.GoodsTrackable;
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
public class w extends com.xunmeng.pinduoduo.b.b implements com.xunmeng.pinduoduo.mall.b.m {
    public static com.android.efix.a f;
    private String N;
    private String O;
    private LayoutInflater P;
    private boolean Q;
    private int U;
    private PDDFragment V;
    private ai.a Y;
    private com.xunmeng.pinduoduo.mall.a.i ab;
    private boolean ai;
    private com.xunmeng.pinduoduo.mall.entity.p ak;
    private RecyclerView al;
    public com.xunmeng.pinduoduo.mall.entity.k g;
    public com.xunmeng.pinduoduo.mall.a.j n;
    private boolean R = false;
    private int S = 1;
    private int T = -1;
    public boolean h = false;
    private String W = com.pushsdk.a.d;
    private String X = com.pushsdk.a.d;
    private String Z = "TYPE_PRODUCT_NORMAL";
    private String aa = "TYPE_PRODUCT_NORMAL";
    public final List<MallGoods> i = new ArrayList();
    private final List<com.xunmeng.pinduoduo.mall.entity.o> ac = new ArrayList();
    private final Map<Integer, Integer> ad = new HashMap();
    private final List<Integer> ae = new ArrayList();
    public final List<MallGoods> j = new ArrayList();
    private final List<MallGoods> af = new ArrayList();
    private final List<Object> ag = new ArrayList();
    private final List<String> ah = new ArrayList();
    public boolean k = false;
    public boolean l = false;
    public boolean m = false;
    private boolean aj = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a extends com.xunmeng.pinduoduo.mall.a.i {
        public static com.android.efix.a f;

        @Override // com.xunmeng.pinduoduo.mall.a.i
        public void a(View view) {
            Goods goods;
            int indexOf;
            if (com.android.efix.d.c(new Object[]{view}, this, f, false, 9713).f1422a || !(view.getTag() instanceof Goods) || (indexOf = w.this.i.indexOf((goods = (Goods) view.getTag()))) < 0) {
                return;
            }
            HashMap hashMap = new HashMap();
            if (w.this.p(indexOf)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "1125679");
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mall_id", w.this.g.h());
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "98614");
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "query", w.this.g.m());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sort", w.this.g.k());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "list_id", w.this.g.i());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", goods.goods_id);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "idx", indexOf + com.pushsdk.a.d);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "op", EventStat.Op.CLICK.value());
            EventTrackSafetyUtils.trackEvent(view.getContext(), (IEvent) null, hashMap);
            Postcard postcard = new Postcard();
            if (TextUtils.isEmpty(goods.long_thumb_url)) {
                postcard.setGoods_id(goods.goods_id).setThumb_url(com.xunmeng.pinduoduo.router.e.A(goods));
            } else {
                postcard.setGoods_id(goods.goods_id);
            }
            com.xunmeng.pinduoduo.mall.c.d.c(view.getContext(), goods, postcard, hashMap, w.this.g.j(), com.xunmeng.pinduoduo.mall.e.a.f17540a);
        }

        private a() {
        }
    }

    private void aA(be beVar) {
        List<com.xunmeng.pinduoduo.mall.entity.o> a2;
        if (com.android.efix.d.c(new Object[]{beVar}, this, f, false, 9764).f1422a || beVar == null || (a2 = beVar.a()) == null) {
            return;
        }
        this.ac.addAll(a2);
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.i); i++) {
            MallGoods mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i);
            for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.ac); i2++) {
                com.xunmeng.pinduoduo.mall.entity.o oVar = (com.xunmeng.pinduoduo.mall.entity.o) com.xunmeng.pinduoduo.aop_defensor.l.y(this.ac, i2);
                if (mallGoods != null && oVar != null && !TextUtils.isEmpty(oVar.b()) && !TextUtils.isEmpty(mallGoods.goods_id) && com.xunmeng.pinduoduo.aop_defensor.l.R(mallGoods.goods_id, oVar.b())) {
                    mallGoods.hdThumbWm = oVar.f17610a;
                    if (az(mallGoods)) {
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

    private com.xunmeng.pinduoduo.mall.a.i aB() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 9774);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.mall.a.i) c.b;
        }
        if (this.ab == null) {
            this.ab = new a();
        }
        return this.ab;
    }

    private int am() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 9715);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        RecyclerView recyclerView = this.al;
        if (recyclerView == null || recyclerView.getChildCount() == 0) {
            return 0;
        }
        return this.al.getChildAt(0).getHeight();
    }

    private boolean an() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 9716);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        RecyclerView recyclerView = this.al;
        if (recyclerView != null && (recyclerView.getLayoutManager() instanceof StaggeredGridLayoutManager)) {
            int[] t = ((StaggeredGridLayoutManager) this.al.getLayoutManager()).t(new int[]{0, 1});
            return this.T == com.xunmeng.pinduoduo.aop_defensor.l.b(t, 0) - 1 || this.T == com.xunmeng.pinduoduo.aop_defensor.l.b(t, 1) - 1;
        }
        return false;
    }

    private void ao() {
        int u;
        if (com.android.efix.d.c(new Object[0], this, f, false, 9723).f1422a || (u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.i)) == 0) {
            return;
        }
        int i = this.T;
        if (i >= 0 && u > i) {
            List<MallGoods> list = null;
            if (i != 0) {
                list = this.i.subList(0, i);
            }
            this.j.addAll(this.i.subList(this.T, u));
            if (list == null) {
                this.ag.add(da.class);
                this.ae.add(4);
            } else {
                this.ag.addAll(list);
                ap(list, false);
                if (this.m && !this.k && this.aj) {
                    this.ag.add(com.xunmeng.pinduoduo.mall.holder.z.class);
                    this.ae.add(9);
                } else {
                    this.ag.add(aj.class);
                    this.ae.add(3);
                }
            }
            this.ag.addAll(this.j);
            ap(this.j, true);
            return;
        }
        this.ag.addAll(this.i);
        ap(this.i, false);
        if (this.m && !this.l && this.aj) {
            this.l = true;
            this.ag.add(com.xunmeng.pinduoduo.mall.holder.z.class);
            this.ae.add(9);
        }
    }

    private void ap(List<MallGoods> list, boolean z) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 9724).f1422a) {
            return;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            MallGoods mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (mallGoods != null) {
                if (!C() && !TextUtils.isEmpty(mallGoods.long_thumb_url)) {
                    this.ae.add(2);
                } else if (C() && !z) {
                    this.ae.add(5);
                } else if (D() && !z) {
                    this.ae.add(7);
                } else if (z) {
                    this.ae.add(6);
                } else {
                    this.ae.add(1);
                }
            }
        }
    }

    private void aq(com.xunmeng.pinduoduo.mall.holder.v vVar, int i) {
        MallGoods mallGoods;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{vVar, new Integer(i)}, this, f, false, 9728).f1422a) {
            return;
        }
        PLog.logD("UpdateBigType", "UpdateBigType item: " + getDataPosition(i), "0");
        int dataPosition = getDataPosition(i);
        if (dataPosition >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) || dataPosition < 0 || (mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, dataPosition)) == null) {
            return;
        }
        vVar.G(this);
        vVar.F(i);
        vVar.itemView.setTag(mallGoods);
        if (vVar.k != null) {
            vVar.k.setTag(mallGoods);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.h(this.ad, Integer.valueOf(i)) != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(this.ad, Integer.valueOf(i)));
        }
        vVar.C(mallGoods, i2, this.ai);
    }

    private void ar(RecyclerView.ViewHolder viewHolder, int i) {
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f, false, 9729).f1422a) {
            return;
        }
        ak.c(viewHolder, getDataPosition(i), this.i, aB(), null, this.ai);
    }

    private boolean as(int i) {
        return (i == 1 || i == 2 || i == 6) ? false : true;
    }

    private boolean at() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 9736);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) > 0;
    }

    private void au(RecyclerView.ViewHolder viewHolder, int i) {
        int dataPosition;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = true;
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f, false, 9745).f1422a && cz.d(viewHolder) && (dataPosition = getDataPosition(i)) >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.i)) {
            Goods goods = (Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, dataPosition);
            if (!this.Q) {
                if (getItemViewType(i) == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.Q = z3;
            }
            if (p(dataPosition)) {
                int i2 = dataPosition - this.T;
                List<MallGoods> list = this.j;
                if (getItemViewType(i) == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z5 = this.Q;
                if (i2 % 2 != 0) {
                    z4 = false;
                }
                cz.f(viewHolder, i2, list, z2, z5, z4, null, this.ai);
            } else {
                int dataPosition2 = getDataPosition(i);
                List<MallGoods> list2 = this.i;
                if (getItemViewType(i) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z6 = this.Q;
                if (getDataPosition(i) % 2 != 0) {
                    z4 = false;
                }
                cz.f(viewHolder, dataPosition2, list2, z, z6, z4, null, this.ai);
            }
            viewHolder.itemView.setTag(goods);
            viewHolder.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.search.x

                /* renamed from: a  reason: collision with root package name */
                private final w f17866a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f17866a.M(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17866a = this;
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r2, "TYPE_PRODUCT_SINGLE") == false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void av() {
        /*
            r7 = this;
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            com.android.efix.a r2 = com.xunmeng.pinduoduo.mall.search.w.f
            r3 = 9755(0x261b, float:1.367E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r7, r2, r0, r3)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L10
            return
        L10:
            com.xunmeng.pinduoduo.mall.entity.k r1 = r7.g
            android.content.Context r1 = r1.g()
            if (r1 == 0) goto L69
            java.lang.String r2 = r7.Z
            r3 = -1
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.i(r2)
            r5 = 573532139(0x222f67eb, float:2.3771936E-18)
            r6 = 1
            if (r4 == r5) goto L34
            r5 = 1203024221(0x47b4b15d, float:92514.73)
            if (r4 == r5) goto L2b
            goto L3e
        L2b:
            java.lang.String r4 = "TYPE_PRODUCT_SINGLE"
            boolean r2 = com.xunmeng.pinduoduo.aop_defensor.l.R(r2, r4)
            if (r2 == 0) goto L3e
            goto L3f
        L34:
            java.lang.String r0 = "TYPE_PRODUCT_BIG"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r2, r0)
            if (r0 == 0) goto L3e
            r0 = 1
            goto L3f
        L3e:
            r0 = -1
        L3f:
            if (r0 == 0) goto L57
            if (r0 == r6) goto L44
            goto L69
        L44:
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r0 = com.aimi.android.common.stat.util.NewEventTrackerUtils.with(r1)
            r1 = 722691(0xb0703, float:1.012706E-39)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r0 = r0.pageElSn(r1)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r0 = r0.impr()
            r0.track()
            goto L69
        L57:
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r0 = com.aimi.android.common.stat.util.NewEventTrackerUtils.with(r1)
            r1 = 1599558(0x186846, float:2.241458E-39)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r0 = r0.pageElSn(r1)
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils$Builder r0 = r0.impr()
            r0.track()
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.search.w.av():void");
    }

    private void aw() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 9759).f1422a) {
            return;
        }
        this.j.clear();
        this.ag.clear();
        this.ae.clear();
        ao();
        notifyDataSetChanged();
    }

    private boolean ax(MallGoods mallGoods, com.xunmeng.pinduoduo.mall.entity.o oVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{mallGoods, oVar}, this, f, false, 9762);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (mallGoods == null || TextUtils.isEmpty(mallGoods.goods_id) || oVar == null || TextUtils.isEmpty(oVar.b()) || !com.xunmeng.pinduoduo.aop_defensor.l.R(oVar.b(), mallGoods.goods_id)) {
            return false;
        }
        return true;
    }

    private boolean az(MallGoods mallGoods) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{mallGoods}, this, f, false, 9763);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<String> bigThumbUrlList = mallGoods.getBigThumbUrlList();
        return bigThumbUrlList == null || bigThumbUrlList.isEmpty();
    }

    public int A() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 9733);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.i);
    }

    public boolean B() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 9748);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_NORMAL", this.Z);
    }

    public boolean C() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 9750);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_BIG", this.Z);
    }

    public boolean D() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 9751);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_SINGLE", this.Z);
    }

    public void G(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, f, false, 9753).f1422a) {
            return;
        }
        this.Z = str2;
        if (!TextUtils.isEmpty(str)) {
            this.aa = str;
            av();
        }
    }

    public void H(be beVar) {
        if (com.android.efix.d.c(new Object[]{beVar}, this, f, false, 9757).f1422a) {
            return;
        }
        if (!B()) {
            this.Z = "TYPE_PRODUCT_NORMAL";
        } else {
            this.Z = this.aa;
        }
        if (C()) {
            aA(beVar);
            this.ad.clear();
        }
        aw();
    }

    public void I(be beVar, boolean z, boolean z2, boolean z3) {
        List<com.xunmeng.pinduoduo.mall.entity.o> a2;
        if (com.android.efix.d.c(new Object[]{beVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f, false, 9761).f1422a) {
            return;
        }
        if (z) {
            H(beVar);
            return;
        }
        aA(beVar);
        if (z2) {
            notifyDataSetChanged();
            bb p = this.g.p();
            if (p != null) {
                p.b();
            }
        } else if (z3) {
            notifyItemRangeInserted(this.U + 1, com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) - this.U);
        } else if (beVar != null && (a2 = beVar.a()) != null) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(a2); i++) {
                com.xunmeng.pinduoduo.mall.entity.o oVar = (com.xunmeng.pinduoduo.mall.entity.o) com.xunmeng.pinduoduo.aop_defensor.l.y(a2, i);
                int i2 = 0;
                while (true) {
                    if (i2 >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.i)) {
                        break;
                    } else if (ax((MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i2), oVar)) {
                        notifyItemChanged(i2 + 1);
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
    }

    public void J() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 9766).f1422a) {
            return;
        }
        this.ah.clear();
    }

    public List<String> K(int i, int i2, List<MallGoods> list) {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), list}, this, f, false, 9768);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (list == null && i2 > com.xunmeng.pinduoduo.aop_defensor.l.u(this.i)) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.u(this.i);
        }
        ArrayList arrayList = new ArrayList();
        while (i < i2) {
            MallGoods mallGoods = null;
            if (list != null) {
                if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                    mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                }
            } else if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.i)) {
                mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i);
            }
            if (mallGoods != null) {
                List<String> bigThumbUrlList = mallGoods.getBigThumbUrlList();
                if (!this.ah.contains(mallGoods.goods_id) && (bigThumbUrlList == null || bigThumbUrlList.isEmpty())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    this.ah.add(mallGoods.goods_id);
                    arrayList.add(mallGoods.goods_id);
                }
            }
            i++;
        }
        return arrayList;
    }

    public List<String> L(int i) {
        MallGoods mallGoods;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f, false, 9772);
        if (c.f1422a) {
            return (List) c.b;
        }
        int dataPosition = getDataPosition(i);
        if (dataPosition >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) || dataPosition < 0 || ((MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, dataPosition)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = dataPosition - 5;
        if (i2 <= 0) {
            i2 = 0;
        }
        int i3 = dataPosition + 5;
        if (i3 >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.i)) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.u(this.i);
        }
        for (int i4 = 0; i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.i); i4++) {
            if (i4 >= i2 && i4 < i3 && (mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i4)) != null && !TextUtils.isEmpty(mallGoods.goods_id) && !this.ah.contains(mallGoods.goods_id) && az(mallGoods)) {
                this.ah.add(mallGoods.goods_id);
                arrayList.add(mallGoods.goods_id);
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.mall.b.m
    public void ay(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f, false, 9773).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.ad, Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override // com.xunmeng.pinduoduo.b.b, com.xunmeng.pinduoduo.util.impr.GoodsTrackerDelegate.a
    public void e(Goods goods, Map<String, String> map) {
        int indexOf;
        if (com.android.efix.d.c(new Object[]{goods, map}, this, f, false, 9743).f1422a || (indexOf = this.i.indexOf(goods)) < 0) {
            return;
        }
        if (p(indexOf)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "page_el_sn", "1125679");
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "mall_id", this.g.h());
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "goods_id", goods.goods_id);
            return;
        }
        String tagTrackList = MallGoods.getTagTrackList(goods.getTagList());
        if (!TextUtils.isEmpty(tagTrackList)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "tag_id_list", tagTrackList);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "page_el_sn", "98614");
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "query", this.g.m());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "sort", this.g.k());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "list_id", this.g.i());
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f, false, 9738);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int dataPosition = getDataPosition(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next()));
                if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.i)) {
                    MallGoods mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, dataPosition);
                    if (mallGoods != null) {
                        mallGoods.data_position = dataPosition;
                    }
                    arrayList.add(new GoodsTrackable(mallGoods, dataPosition, this.g.i()));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 9731);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.ag);
        if (at()) {
            i = u + 2;
        } else {
            i = u + 1;
        }
        if (this.h) {
            return i + 1;
        }
        return i;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f, false, 9734);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.h && i == 0) {
            return 8;
        }
        if (at() && i == getItemCount() - 1) {
            return 9998;
        }
        if (i == 0) {
            return 9999;
        }
        int i2 = i - 1;
        if (i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.ae) && i2 >= 0) {
            return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.ae, i2));
        }
        return 9997;
    }

    public void o() {
        if (!com.android.efix.d.c(new Object[0], this, f, false, 9714).f1422a && an()) {
            this.al.smoothScrollBy(0, -am());
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f, false, 9727).f1422a) {
            return;
        }
        if (viewHolder.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) viewHolder.itemView.getLayoutParams()).c(as(getItemViewType(i)));
        }
        if (cz.d(viewHolder)) {
            au(viewHolder, i);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.mall.holder.v) {
            aq((com.xunmeng.pinduoduo.mall.holder.v) viewHolder, i);
        } else if (ak.b(viewHolder)) {
            ar(viewHolder, i);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f, false, 9730);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        switch (i) {
            case 1:
            case 2:
            case 6:
                return cz.c(this.P, viewGroup, this.N, this.ak, new WeakReference(this.V));
            case 3:
                return aj.a(viewGroup);
            case 4:
                return da.a(viewGroup);
            case 5:
                return new com.xunmeng.pinduoduo.mall.holder.v(this.P.inflate(R.layout.pdd_res_0x7f0c0310, viewGroup, false), aB(), null, this.N, this.ak, new WeakReference(this.V));
            case 7:
                return ak.a(this.P, viewGroup, this.N, this.ak, new WeakReference(this.V));
            case 8:
                return ai.a(viewGroup, this.W, this.X, this.Y);
            case 9:
                return com.xunmeng.pinduoduo.mall.holder.z.a(this.P, viewGroup, this.onLoadMoreListener, this, new WeakReference(this.V), this.n);
            default:
                return null;
        }
    }

    public RecyclerView.ItemDecoration q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 9717);
        if (c.f1422a) {
            return (RecyclerView.ItemDecoration) c.b;
        }
        return new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.mall.search.w.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int dip2px;
                int i;
                int dip2px2;
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                if (childAdapterPosition < 0) {
                    return;
                }
                int itemViewType = w.this.getItemViewType(childAdapterPosition);
                if (itemViewType != 1 && itemViewType != 2) {
                    if (itemViewType != 5) {
                        if (itemViewType != 6) {
                            if (itemViewType == 9) {
                                rect.set(0, ScreenUtil.dip2px(1.0f), 0, ScreenUtil.dip2px(8.0f));
                                return;
                            }
                            return;
                        }
                    } else {
                        rect.set(0, ScreenUtil.dip2px(8.0f), 0, 0);
                        return;
                    }
                }
                if (view.getLayoutParams() instanceof StaggeredGridLayoutManager.b) {
                    if (((StaggeredGridLayoutManager.b) view.getLayoutParams()).e() % 2 == 0) {
                        i = ScreenUtil.dip2px(1.5f);
                        dip2px = 0;
                    } else {
                        dip2px = ScreenUtil.dip2px(1.5f);
                        i = 0;
                    }
                    if (3 != w.this.getItemViewType(childAdapterPosition - 1) && 3 != w.this.getItemViewType(childAdapterPosition - 2)) {
                        dip2px2 = ScreenUtil.dip2px(3.0f);
                    } else {
                        dip2px2 = ScreenUtil.dip2px(1.0f);
                    }
                    rect.set(dip2px, dip2px2, i, 0);
                }
            }
        };
    }

    public void r(Map<String, PriceInfo> map) {
        PriceInfo priceInfo;
        if (com.android.efix.d.c(new Object[]{map}, this, f, false, 9718).f1422a) {
            return;
        }
        for (int i = 1; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) + 1; i++) {
            Goods goods = (Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, getDataPosition(i));
            if (goods != null && map.containsKey(goods.goods_id) && (priceInfo = (PriceInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, goods.goods_id)) != null) {
                goods.setPriceType(priceInfo.getPriceType());
                goods.setPriceInfo(priceInfo.getPriceInfo());
                notifyItemChanged(i);
            }
        }
    }

    public void s(Set<String> set, boolean z) {
        if (!com.android.efix.d.c(new Object[]{set, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 9719).f1422a && set.size() != 0 && this.ai) {
            for (int i = 1; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) + 1; i++) {
                MallGoods mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, getDataPosition(i));
                if (mallGoods != null && set.contains(mallGoods.goods_id)) {
                    mallGoods.setFav(z);
                    notifyItemChanged(i);
                }
            }
        }
    }

    public void t(Collection<String> collection) {
        if (!com.android.efix.d.c(new Object[]{collection}, this, f, false, 9720).f1422a && collection.size() != 0 && this.ai) {
            for (int i = 1; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) + 1; i++) {
                MallGoods mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, getDataPosition(i));
                if (mallGoods != null && collection.contains(mallGoods.goods_id)) {
                    notifyItemChanged(i);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f, false, 9741).f1422a && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            d(this.V, list, false);
        }
    }

    public HashSet<String> u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 9721);
        if (c.f1422a) {
            return (HashSet) c.b;
        }
        HashSet<String> hashSet = new HashSet<>();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.i);
        while (V.hasNext()) {
            MallGoods mallGoods = (MallGoods) V.next();
            if (mallGoods != null) {
                hashSet.add(mallGoods.goods_id);
            }
        }
        return hashSet;
    }

    public void v(List<MallGoods> list, boolean z, int i, com.xunmeng.pinduoduo.mall.combiner_order.u uVar) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), uVar}, this, f, false, 9722).f1422a || list == null) {
            return;
        }
        if (z) {
            this.R = false;
            this.T = -1;
            int itemCount = getItemCount();
            this.i.clear();
            this.S = 1;
            this.ac.clear();
            this.ad.clear();
            if (!C()) {
                notifyItemRangeRemoved(0, itemCount);
            }
        }
        this.j.clear();
        this.ag.clear();
        this.ae.clear();
        if (!this.R && i >= 0) {
            this.R = true;
            this.T = com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) + i;
        }
        CollectionUtils.removeDuplicate(this.i, list);
        setHasMorePage(!list.isEmpty());
        this.U = com.xunmeng.pinduoduo.aop_defensor.l.u(this.i);
        if (i < 0 && this.k && this.aj) {
            this.af.addAll(list);
            this.i.addAll(this.T, list);
            this.T += com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        } else {
            this.i.addAll(list);
        }
        ao();
        this.Q = false;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
            notifyItemRangeChanged(getItemCount() - 1, 1);
        }
        if (!C()) {
            if (z) {
                notifyDataSetChanged();
            } else {
                notifyItemRangeChanged(this.S, getItemCount() - this.S);
            }
            this.S = com.xunmeng.pinduoduo.aop_defensor.l.u(this.ag) + 1;
        }
    }

    public void x() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 9725).f1422a) {
            return;
        }
        this.R = false;
        this.T = -1;
        this.S = 1;
        this.i.clear();
        this.j.clear();
        this.ag.clear();
        this.ae.clear();
        ba o = this.g.o();
        if (!B() && o != null) {
            o.b("TYPE_PRODUCT_NORMAL", this.aa);
        }
        notifyDataSetChanged();
    }

    public void y(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f, false, 9726).f1422a) {
            return;
        }
        notifyItemRangeChanged(i, getItemCount() - i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getDataPosition(int i) {
        int i2 = i - 1;
        int i3 = this.T;
        if (i3 >= 0 && i2 > i3) {
            return i2 - 1;
        }
        return i2;
    }

    public boolean p(int i) {
        int i2 = this.T;
        if (i2 >= 0 && i >= i2) {
            return true;
        }
        return false;
    }

    public void z(String str, String str2, ai.a aVar) {
        this.W = str;
        this.X = str2;
        this.Y = aVar;
    }

    public w(com.xunmeng.pinduoduo.mall.entity.k kVar, String str, String str2, PDDFragment pDDFragment, com.xunmeng.pinduoduo.mall.entity.p pVar, RecyclerView recyclerView) {
        this.g = kVar;
        this.N = str;
        this.O = str2;
        this.V = pDDFragment;
        this.P = LayoutInflater.from(kVar.g());
        this.ak = pVar;
        this.al = recyclerView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void M(View view) {
        aB().a(view);
    }

    public void w(boolean z) {
        this.ai = z;
    }

    public String E() {
        return this.aa;
    }

    public String F() {
        return this.Z;
    }
}
