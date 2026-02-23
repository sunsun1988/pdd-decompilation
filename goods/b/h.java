package com.xunmeng.pinduoduo.goods.b;

import android.app.Activity;
import android.os.SystemClock;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.gson.JsonElement;
import com.xunmeng.android_ui.smart_list.SmartListDelegateAdapter;
import com.xunmeng.android_ui.smart_list.interfacecs.IDataLoaderStateListener;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.dynamic.section.aj;
import com.xunmeng.pinduoduo.goods.dynamic.section.al;
import com.xunmeng.pinduoduo.goods.entity.GoodsControl;
import com.xunmeng.pinduoduo.goods.entity.GoodsDecoration;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.holder.MergeGroupViewHolder;
import com.xunmeng.pinduoduo.goods.holder.ag;
import com.xunmeng.pinduoduo.goods.model.ae;
import com.xunmeng.pinduoduo.goods.util.aa;
import com.xunmeng.pinduoduo.goods.util.ab;
import com.xunmeng.pinduoduo.goods.util.ad;
import com.xunmeng.pinduoduo.goods.z.ac;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.SimpleTrackingKeyProvider;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.router.Router;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h extends com.xunmeng.pinduoduo.b.b implements com.xunmeng.pinduoduo.goods.b.a.c, com.xunmeng.pinduoduo.goods.o.b<Boolean>, com.xunmeng.pinduoduo.goods.z.k {
    public static com.android.efix.a f;
    private Activity C;
    private GoodsViewModel D;
    private LayoutInflater E;
    private ICommentTrack F;
    private SimpleTrackingKeyProvider G;
    private com.xunmeng.pinduoduo.goods.b.a.a H;
    private int J;
    private Boolean O;
    public com.xunmeng.pinduoduo.goods.model.m g;
    public ProductDetailFragment h;
    public SmartListDelegateAdapter k;
    private Map<String, Long> I = new HashMap(10);
    public boolean j = false;
    private int K = 0;
    private int L = 2;
    private final com.xunmeng.pinduoduo.goods.holder.a.d M = new com.xunmeng.pinduoduo.goods.holder.a.d();
    private final Map<Object, RecyclerView.ViewHolder> N = new HashMap(4);
    public com.xunmeng.pinduoduo.goods.b.a.a i = new com.xunmeng.pinduoduo.goods.b.a.a(this).add(9999).add(1);

    private boolean P() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 7111);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.O == null) {
            this.O = Boolean.valueOf(com.xunmeng.pinduoduo.goods.util.b.a.a(this.C));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.O);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0092, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r1, com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel.IconContentVO.TYPE_TEXT) != false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private int Q(int r6) {
        /*
            r5 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r6)
            r3 = 0
            r1[r3] = r2
            com.android.efix.a r2 = com.xunmeng.pinduoduo.goods.b.h.f
            r4 = 7117(0x1bcd, float:9.973E-42)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r5, r2, r3, r4)
            boolean r2 = r1.f1422a
            if (r2 == 0) goto L20
            java.lang.Object r6 = r1.b
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            return r6
        L20:
            com.xunmeng.pinduoduo.goods.model.m r1 = r5.g
            r2 = 16455424(0xfb1700, float:2.305896E-38)
            if (r1 != 0) goto L28
            return r2
        L28:
            java.util.List r1 = com.xunmeng.pinduoduo.goods.util.ab.s(r1)
            if (r1 != 0) goto L2f
            return r2
        L2f:
            com.xunmeng.pinduoduo.goods.b.a.a r4 = r5.i
            int r6 = com.xunmeng.pinduoduo.goods.util.q.c(r4, r6, r2)
            if (r6 <= 0) goto L41
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.u(r1)
            if (r6 != r4) goto L41
            r6 = 16455434(0xfb170a, float:2.3058974E-38)
            return r6
        L41:
            if (r6 < 0) goto Lc4
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.u(r1)
            if (r6 < r4) goto L4b
            goto Lc4
        L4b:
            java.lang.Object r6 = com.xunmeng.pinduoduo.aop_defensor.l.y(r1, r6)
            com.xunmeng.pinduoduo.goods.entity.GoodsDecoration r6 = (com.xunmeng.pinduoduo.goods.entity.GoodsDecoration) r6
            r1 = 0
            if (r6 == 0) goto L58
            java.lang.String r1 = r6.getType()
        L58:
            if (r1 != 0) goto L5b
            return r2
        L5b:
            r6 = -1
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.i(r1)
            switch(r4) {
                case -313290756: goto L9f;
                case -312367235: goto L95;
                case 3556653: goto L8c;
                case 100313435: goto L82;
                case 1495781058: goto L78;
                case 2123163726: goto L6e;
                case 2123164687: goto L64;
                default: goto L63;
            }
        L63:
            goto La9
        L64:
            java.lang.String r0 = "goods3_1"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r0)
            if (r0 == 0) goto La9
            r0 = 5
            goto Laa
        L6e:
            java.lang.String r0 = "goods2_1"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r0)
            if (r0 == 0) goto La9
            r0 = 4
            goto Laa
        L78:
            java.lang.String r0 = "image_hot_zone"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r0)
            if (r0 == 0) goto La9
            r0 = 6
            goto Laa
        L82:
            java.lang.String r0 = "image"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r0)
            if (r0 == 0) goto La9
            r0 = 0
            goto Laa
        L8c:
            java.lang.String r3 = "text"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r3)
            if (r1 == 0) goto La9
            goto Laa
        L95:
            java.lang.String r0 = "goods1_2.618"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r0)
            if (r0 == 0) goto La9
            r0 = 3
            goto Laa
        L9f:
            java.lang.String r0 = "goods1_1.618"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r0)
            if (r0 == 0) goto La9
            r0 = 2
            goto Laa
        La9:
            r0 = -1
        Laa:
            switch(r0) {
                case 0: goto Lc4;
                case 1: goto Lc4;
                case 2: goto Lc0;
                case 3: goto Lbc;
                case 4: goto Lb8;
                case 5: goto Lb4;
                case 6: goto Lb0;
                default: goto Lad;
            }
        Lad:
            r6 = 9997(0x270d, float:1.4009E-41)
            return r6
        Lb0:
            r6 = 16455425(0xfb1701, float:2.3058962E-38)
            return r6
        Lb4:
            r6 = 16455429(0xfb1705, float:2.3058967E-38)
            return r6
        Lb8:
            r6 = 16455428(0xfb1704, float:2.3058966E-38)
            return r6
        Lbc:
            r6 = 16455427(0xfb1703, float:2.3058965E-38)
            return r6
        Lc0:
            r6 = 16455426(0xfb1702, float:2.3058963E-38)
            return r6
        Lc4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.goods.b.h.Q(int):int");
    }

    private boolean R() {
        boolean z;
        com.xunmeng.pinduoduo.goods.model.m mVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 7120);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (S() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return V() > 0 && (mVar = this.g) != null && mVar.Y();
        }
        com.xunmeng.pinduoduo.goods.model.m mVar2 = this.g;
        return mVar2 != null && mVar2.Y();
    }

    private int S() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 7121);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        List<GoodsDecoration> s = ab.s(this.g);
        CollectionUtils.removeNull(s);
        if (s == null || s.isEmpty()) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(s);
    }

    private String T() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 7125);
        if (c.f1422a) {
            return (String) c.b;
        }
        ProductDetailFragment productDetailFragment = this.h;
        if (productDetailFragment != null) {
            return productDetailFragment.getListId();
        }
        return null;
    }

    private void U(List<Trackable> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f, false, 7132).f1422a) {
            return;
        }
        if (this.G == null) {
            this.G = new SimpleTrackingKeyProvider() { // from class: com.xunmeng.pinduoduo.goods.b.h.1
                @Override // com.xunmeng.pinduoduo.util.impr.SimpleTrackingKeyProvider, com.xunmeng.pinduoduo.util.impr.GoodsTrackerDelegate.c
                public String getGoodsIdKey() {
                    return "rec_goods_id";
                }

                @Override // com.xunmeng.pinduoduo.util.impr.SimpleTrackingKeyProvider, com.xunmeng.pinduoduo.util.impr.GoodsTrackerDelegate.c
                public String getPageElementSN() {
                    return "99084";
                }
            };
        }
        this.b = this.G;
        c(this.C, list, true);
    }

    private int V() {
        com.xunmeng.pinduoduo.goods.model.m mVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 7136);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (S() <= 0 && (mVar = this.g) != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.u(mVar.L.e());
        }
        return 0;
    }

    private int W() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 7137);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        com.xunmeng.pinduoduo.goods.model.m mVar = this.g;
        if (mVar == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(mVar.L.f());
    }

    private boolean X() {
        GoodsResponse d;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 7139);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.goods.model.m mVar = this.g;
        return (mVar == null || (d = mVar.d()) == null || this.L == 4 || d.getIs_mall_rec() != 1) ? false : true;
    }

    private int Y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 7140);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        GoodsControl v = ab.v(this.g);
        GoodsViewModel goodsViewModel = this.D;
        return (goodsViewModel == null || !goodsViewModel.getImageFoldValue() || v == null || v.getGraphicDetailFolding() != 1) ? 0 : 16455424;
    }

    private void Z() {
        int i;
        com.xunmeng.pinduoduo.goods.model.w s;
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], this, f, false, 7142).f1422a) {
            return;
        }
        ProductDetailFragment productDetailFragment = this.h;
        if (productDetailFragment != null && productDetailFragment.V()) {
            i = 2;
        } else if (this.K == 1) {
            i = 4;
        } else {
            i = 0;
        }
        this.L = i;
        this.i = new com.xunmeng.pinduoduo.goods.b.a.a(this);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073zr\u0005\u0007%d", "0", Integer.valueOf(i));
        if (i == 2) {
            this.i.g(9999).g(1);
        } else if (i == 4) {
            this.i.g(9999).g(513);
            if (!com.xunmeng.pinduoduo.goods.dynamic.b.a.a(this.i, this.g, Y())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073zO", "0");
                if (com.xunmeng.pinduoduo.goods.util.j.U()) {
                    com.xunmeng.pinduoduo.goods.m.a.c.a(53701, "abnormal_no_section_list", Arrays.toString(Thread.currentThread().getStackTrace()));
                }
                boolean L = ae.L(this.g);
                if (X() && ae.K(this.g)) {
                    z = true;
                }
                if (L || z) {
                    this.i.g(16515071).g(16453632).with(com.xunmeng.pinduoduo.goods.z.ab.c()).g(16453888).with(com.xunmeng.pinduoduo.goods.z.t.a());
                }
            }
            this.i.g(300).g(284).g(9998).with(ac.c(1191430));
        } else {
            this.i.g(9999).g(1);
            if (!com.xunmeng.pinduoduo.goods.dynamic.b.a.a(this.i, this.g, Y())) {
                Logger.logI("GoodsDynamicParser", "local", "0");
                if (com.xunmeng.pinduoduo.goods.util.j.T()) {
                    ProductDetailFragment productDetailFragment2 = this.h;
                    if (productDetailFragment2 != null && (s = productDetailFragment2.s()) != null) {
                        ad.b("GoodsDetailAdapter_request", s.f);
                        ad.b("GoodsDetailAdapter_response", s.g);
                    }
                    com.xunmeng.pinduoduo.goods.m.a.c.a(53700, "check_code_is_not_go_normal", Arrays.toString(Thread.currentThread().getStackTrace()));
                }
                this.i.g(16449792).g(16515071).g(16450560).g(16450896).g(16515071).g(16451072).with(com.xunmeng.pinduoduo.goods.z.v.a()).g(16515071).g(16451328).with(ac.c(3885935)).g(16515071).g(16451840).with(ac.c(3421131)).g(16515071).g(16452096).with(com.xunmeng.pinduoduo.goods.z.a.c(l())).g(16452097).with(com.xunmeng.pinduoduo.goods.z.h.a()).g(16452352).g(16515071).g(16452864).with(com.xunmeng.pinduoduo.goods.z.x.a()).g(16515071).g(16453120).with(com.xunmeng.pinduoduo.goods.z.s.c(l())).g(16515071).g(16453376).with(ac.c(384489)).g(16515071).g(16453632).with(com.xunmeng.pinduoduo.goods.z.ab.c()).g(16453888).with(com.xunmeng.pinduoduo.goods.z.t.a()).g(16515071).g(16454144).with(com.xunmeng.pinduoduo.goods.z.q.a()).g(16515071).g(16454400).with(com.xunmeng.pinduoduo.goods.z.i.a()).g(16454657).g(16454912).with(com.xunmeng.pinduoduo.goods.z.r.c()).g(16455168).with(com.xunmeng.pinduoduo.goods.z.o.a()).g(16455424).with(com.xunmeng.pinduoduo.goods.z.f.a()).g(16455680).with(com.xunmeng.pinduoduo.goods.z.ae.a());
            }
            this.i.g(300).g(284).g(9998).with(ac.c(1191430));
        }
        this.i.build();
    }

    private boolean aa(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f, false, 7150);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        switch (i) {
            case 16449792:
            case 16450048:
            case 16450304:
                return this.g != null;
            case 16450064:
                return this.g != null && com.xunmeng.pinduoduo.goods.util.j.aK();
            case 16450560:
                return com.xunmeng.pinduoduo.goods.dynamic.a.e.e(this.g);
            case 16450896:
                return com.xunmeng.pinduoduo.goods.dynamic.a.h.f(this.g);
            case 16451072:
                return MergeGroupViewHolder.checkValid(this.g);
            case 16451328:
                return al.g(this.g);
            case 16451840:
                return com.xunmeng.pinduoduo.goods.dynamic.section.a.b(this.g);
            case 16452096:
                return com.xunmeng.pinduoduo.goods.holder.ae.c(this.g);
            case 16452097:
                return com.xunmeng.pinduoduo.goods.holder.f.a(this.g);
            case 16452352:
                return com.xunmeng.pinduoduo.goods.dynamic.section.f.b(this.g);
            case 16452864:
                return com.xunmeng.pinduoduo.goods.dynamic.section.t.y(this.g);
            case 16453120:
                return com.xunmeng.pinduoduo.goods.dynamic.section.o.b(this.g);
            case 16453376:
                return com.xunmeng.pinduoduo.goods.dynamic.section.s.b(this.g);
            case 16453632:
                return ae.L(this.g);
            case 16453888:
                return X() && ae.K(this.g);
            case 16454144:
                return X() && ag.b(this.g);
            case 16454400:
                return R();
            case 16454912:
                return R() && W() > 0;
            case 16455680:
                return this.g != null;
            case 16515071:
                return this.i.f15655a != 16515071;
            default:
                return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.o.b
    /* renamed from: A */
    public void update(Boolean bool) {
        if (!com.android.efix.d.c(new Object[]{bool}, this, f, false, 7172).f1422a && !com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            Z();
        }
    }

    @Override // com.xunmeng.pinduoduo.b.b, com.xunmeng.pinduoduo.util.impr.GoodsTrackerDelegate.a
    public void e(Goods goods, Map<String, String> map) {
        Map<String, JsonElement> trackInfo;
        if (com.android.efix.d.c(new Object[]{goods, map}, this, f, false, 7134).f1422a) {
            return;
        }
        super.e(goods, map);
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "list_width", "0");
        String T = T();
        if (!TextUtils.isEmpty(T)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "list_id", T);
        }
        if (this.g != null && (trackInfo = goods.getTrackInfo()) != null) {
            for (Map.Entry<String, JsonElement> entry : trackInfo.entrySet()) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                if (value != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map, key, value.toString());
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f, false, 7128);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            LinkedList linkedList = new LinkedList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                ItemFlex.d extra = this.i.getExtra(b);
                if (extra instanceof com.xunmeng.pinduoduo.goods.z.n) {
                    com.xunmeng.pinduoduo.goods.z.n nVar = (com.xunmeng.pinduoduo.goods.z.n) extra;
                    nVar.g(b, this.g, T());
                    while (nVar.hasNext()) {
                        Trackable h = nVar.h();
                        if (h != null) {
                            linkedList.add(h);
                        }
                    }
                }
            }
            return linkedList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 7114);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        com.xunmeng.pinduoduo.goods.b.a.a aVar = this.H;
        com.xunmeng.pinduoduo.goods.b.a.a aVar2 = this.i;
        if (aVar == aVar2 && (i = this.J) != 0) {
            return i;
        }
        int count = aVar2.getCount();
        this.H = this.i;
        this.J = count;
        return count;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f, false, 7115);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int itemViewType = this.i.getItemViewType(i);
        if (itemViewType == 16455424) {
            return Q(i);
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cm() && itemViewType == 16453632) {
            return com.xunmeng.pinduoduo.goods.dynamic.a.l.e(this.g);
        }
        return itemViewType;
    }

    public ICommentTrack l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 7104);
        if (c.f1422a) {
            return (ICommentTrack) c.b;
        }
        if (this.F == null) {
            this.F = (ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class);
        }
        return this.F;
    }

    public void m(final com.xunmeng.pinduoduo.goods.model.m mVar) {
        if (com.android.efix.d.c(new Object[]{mVar}, this, f, false, 7107).f1422a || mVar == null) {
            return;
        }
        this.g = mVar;
        if (com.xunmeng.pinduoduo.goods.util.ag.x(mVar.d())) {
            this.K = 1;
        } else {
            this.K = 0;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073zm", "0");
        if (com.xunmeng.pinduoduo.goods.util.j.bS()) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Goods, "GoodsDetailAdapter#initDelegateAdapter", new Runnable(this, mVar) { // from class: com.xunmeng.pinduoduo.goods.b.i

                /* renamed from: a  reason: collision with root package name */
                private final h f15668a;
                private final com.xunmeng.pinduoduo.goods.model.m b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f15668a.B(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15668a = this;
                    this.b = mVar;
                }
            });
        } else {
            B(mVar);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (com.android.efix.d.c(new Object[]{recyclerView}, this, f, false, 7113).f1422a) {
            return;
        }
        super.onAttachedToRecyclerView(recyclerView);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f, false, 7108).f1422a) {
            return;
        }
        GoodsViewModel goodsViewModel = this.D;
        if (goodsViewModel != null && viewHolder != null) {
            goodsViewModel.onBindViewType(viewHolder.getItemViewType());
        }
        if (viewHolder != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.M.d(viewHolder, i, this.i, this.h, this.g);
            if (com.xunmeng.pinduoduo.goods.util.j.cF() && n() && !this.j && !(viewHolder instanceof aj)) {
                Map<String, Long> map = this.I;
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, viewHolder.getItemViewType() + "_bind_cost", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, f, false, 7106).f1422a) {
            return;
        }
        super.onBindLoadingFooter(viewHolder);
        if (viewHolder instanceof com.xunmeng.pinduoduo.goods.holder.b) {
            if (getHasMorePage()) {
                ((com.xunmeng.pinduoduo.goods.holder.b) viewHolder).b();
                if (this.h != null) {
                    if (this.mainHandler.hasMessages(0)) {
                        this.mainHandler.removeMessages(0);
                    }
                    if (!this.loadingMore) {
                        this.loadingMore = true;
                        if (this.onLoadMoreListener != null) {
                            this.onLoadMoreListener.onLoadMore();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            ((com.xunmeng.pinduoduo.goods.holder.b) viewHolder).c();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f, false, 7109);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        RecyclerView.ViewHolder c2 = this.M.c(i, viewGroup, this.E, this.h, this.g, this.N);
        if (c2 == null) {
            if (!NewAppConfig.debuggable()) {
                c2 = onCreateEmptyHolder(viewGroup);
            } else {
                throw new NullPointerException("no view holder created");
            }
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cF() && n() && !this.j && !(c2 instanceof aj)) {
            Map<String, Long> map = this.I;
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, i + "_create_cost", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
        }
        return c2;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateLoadingFooter(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f, false, 7112);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        this.loadingFooterHolder = new com.xunmeng.pinduoduo.goods.holder.b(this.E.inflate(R.layout.pdd_res_0x7f0c0788, viewGroup, false));
        return this.loadingFooterHolder;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, f, false, 7110).f1422a) {
            return;
        }
        super.onViewAttachedToWindow(viewHolder);
        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            StaggeredGridLayoutManager.b bVar = (StaggeredGridLayoutManager.b) layoutParams;
            bVar.c(true);
            viewHolder.itemView.setLayoutParams(bVar);
        }
        if ((viewHolder instanceof com.xunmeng.pinduoduo.goods.holder.z) && P()) {
            ViewGroup.LayoutParams layoutParams2 = viewHolder.itemView.getLayoutParams();
            layoutParams2.height = ScreenUtil.getDisplayWidth(this.C) / 2;
            viewHolder.itemView.setLayoutParams(layoutParams2);
        }
    }

    public boolean p(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f, false, 7116);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.i.getItemViewType(i) == 16455424;
    }

    public com.xunmeng.pinduoduo.goods.holder.z q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 7122);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.holder.z) c.b;
        }
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) com.xunmeng.pinduoduo.aop_defensor.l.h(this.N, "GoodsDetail.ProductDetailBanner");
        if (viewHolder instanceof com.xunmeng.pinduoduo.goods.holder.z) {
            return (com.xunmeng.pinduoduo.goods.holder.z) viewHolder;
        }
        return null;
    }

    public View r() {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 7124);
        if (c.f1422a) {
            return (View) c.b;
        }
        if (this.K == 1) {
            str = "ProductAbnormalBanner";
        } else {
            str = "GoodsDetail.ProductDetailBanner";
        }
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) com.xunmeng.pinduoduo.aop_defensor.l.h(this.N, str);
        if (viewHolder != null) {
            return viewHolder.itemView;
        }
        return null;
    }

    public void s() {
        ProductDetailFragment productDetailFragment;
        if (com.android.efix.d.c(new Object[0], this, f, false, 7126).f1422a || (productDetailFragment = this.h) == null) {
            return;
        }
        boolean U = productDetailFragment.U();
        boolean V = this.h.V();
        if (U || V) {
            if (U) {
                this.h.ai().s();
            }
            Z();
            notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void stopLoadingMore(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 7105).f1422a) {
            return;
        }
        this.loadingMore = false;
        if (this.loadingFooterHolder instanceof com.xunmeng.pinduoduo.goods.holder.b) {
            ((com.xunmeng.pinduoduo.goods.holder.b) this.loadingFooterHolder).a(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.z.k
    public int t(int i) {
        ProductDetailFragment productDetailFragment;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f, false, 7131);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!com.xunmeng.pinduoduo.goods.util.j.av() || getItemViewType(i) != 16453632 || (productDetailFragment = this.h) == null) {
            return 0;
        }
        return productDetailFragment.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f08016c);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f, false, 7129).f1422a && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable != null && (trackable instanceof com.xunmeng.pinduoduo.goods.z.l)) {
                    ((com.xunmeng.pinduoduo.goods.z.l) trackable).d(this.C);
                }
            }
            U(list);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xunmeng.pinduoduo.goods.b.a.c
    public int v(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f, false, 7146);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        switch (i) {
            case 1:
            case 513:
            case 9999:
            case 16457728:
            case 16514816:
            case 16515070:
                break;
            case 284:
            case 300:
                return aa.b(this.g) ? 1 : 0;
            case 16454657:
                if (!com.xunmeng.pinduoduo.goods.util.j.k()) {
                    return 0;
                }
                return com.xunmeng.pinduoduo.goods.dynamic.section.a.a.a(this.g);
            case 16455168:
                if (!R()) {
                    return 0;
                }
                return V();
            case 16455424:
                int i2 = Y() == 0 ? 0 : 1;
                if (!R()) {
                    return 0;
                }
                return S() + i2;
            default:
                switch (i) {
                    case 16450305:
                    case 16450306:
                    case 16450307:
                    case 16450308:
                    case 16450309:
                        break;
                    default:
                        switch (i) {
                            case 16450311:
                            case 16450312:
                            case 16450313:
                            case 16450314:
                            case 16450315:
                            case 16450316:
                            case 16450317:
                            case 16450318:
                            case 16450319:
                            case 16450320:
                            case 16450321:
                            case 16450322:
                                break;
                            default:
                                return aa(i) ? 1 : 0;
                        }
                }
        }
        return 1;
    }

    public int w(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f, false, 7157);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.i.i(i);
    }

    public void x(StaggeredGridLayoutManager staggeredGridLayoutManager, String str) {
        int i;
        int i2;
        int i3 = 0;
        if (com.android.efix.d.c(new Object[]{staggeredGridLayoutManager, str}, this, f, false, 7160).f1422a || staggeredGridLayoutManager == null) {
            return;
        }
        int dip2px = ScreenUtil.dip2px(54.0f);
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("pgc", str)) {
            i = 16452864;
            i3 = ScreenUtil.dip2px(137.0f) + ((ScreenUtil.getDisplayWidth(this.C) - ScreenUtil.dip2px(42.0f)) / 3);
        } else {
            i = -1;
        }
        if (i == -1 || (i2 = this.i.i(i)) < 0) {
            return;
        }
        staggeredGridLayoutManager.C(i2, (int) ((ScreenUtil.getScreenHeight() - dip2px) - i3));
    }

    /* renamed from: y */
    public void B(com.xunmeng.pinduoduo.goods.model.m mVar) {
        HashMap hashMap;
        GoodsResponse d;
        String mall_sn;
        String str;
        int i = 1;
        if (!com.android.efix.d.c(new Object[]{mVar}, this, f, false, 7163).f1422a && this.h != null && this.k == null) {
            if (com.xunmeng.pinduoduo.goods.util.ag.x(mVar.d())) {
                i = 11;
                hashMap = new HashMap(2);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", mVar.u());
            } else {
                hashMap = new HashMap(8);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", mVar.u());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mall_id", com.xunmeng.pinduoduo.goods.util.ag.C(mVar));
                com.xunmeng.pinduoduo.goods.model.m mVar2 = this.g;
                if (mVar2 == null) {
                    d = null;
                } else {
                    d = mVar2.d();
                }
                if (d == null) {
                    mall_sn = com.pushsdk.a.d;
                } else {
                    mall_sn = d.getMall_sn();
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mall_sn", mall_sn);
                if (d != null && !TextUtils.isEmpty(d.getBottomRecAppName())) {
                    str = d.getBottomRecAppName();
                } else {
                    str = "goods_detail";
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "app_name", str);
                Map<String, String> referPageContext = this.h.getReferPageContext();
                Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(referPageContext, "refer_page_sn");
                if (h != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "refer_page_sn", (String) h);
                }
                Object h2 = com.xunmeng.pinduoduo.aop_defensor.l.h(referPageContext, "refer_page_name");
                if (h2 != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "refer_page_name", (String) h2);
                }
            }
            this.k = new com.xunmeng.android_ui.smart_list.business.bottom_recommend.a().i(this).h(this.h.ad()).l(i).o(hashMap).k(new com.xunmeng.android_ui.smart_list.a() { // from class: com.xunmeng.pinduoduo.goods.b.h.2
                public static com.android.efix.a u;

                @Override // com.xunmeng.android_ui.smart_list.a
                public int f() {
                    com.android.efix.e c = com.android.efix.d.c(new Object[0], this, u, false, 7073);
                    if (c.f1422a) {
                        return ((Integer) c.b).intValue();
                    }
                    return h.this.i.getPositionStart(284);
                }

                @Override // com.xunmeng.android_ui.smart_list.a
                public BaseFragment i() {
                    return h.this.h;
                }

                @Override // com.xunmeng.android_ui.smart_list.a
                public IDataLoaderStateListener r() {
                    return h.this.h;
                }
            }).p();
        }
    }

    public int z(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f, false, 7169);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int i2 = this.i.i(i);
        if (i2 == -1 && this.L != 4) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073As", "0");
            if (com.xunmeng.pinduoduo.goods.util.j.O()) {
                com.xunmeng.pinduoduo.goods.m.a.c.a(53600, "find_threshold_position_is_nev", "getThresholdPosition(), position = -1");
            }
        }
        return i2;
    }

    public boolean n() {
        com.xunmeng.pinduoduo.goods.model.m mVar = this.g;
        if (mVar != null && mVar.N) {
            return true;
        }
        return false;
    }

    public boolean u() {
        if (this.K != 0) {
            return true;
        }
        return false;
    }

    public h(ProductDetailFragment productDetailFragment) {
        this.h = productDetailFragment;
        this.C = productDetailFragment.getActivity();
        this.D = GoodsViewModel.from(productDetailFragment);
        this.E = LayoutInflater.from(this.C);
        this.D.getImageFoldObservable().a(this);
    }

    public Map<String, Long> o() {
        return this.I;
    }
}
