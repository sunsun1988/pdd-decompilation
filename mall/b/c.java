package com.xunmeng.pinduoduo.mall.b;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.bumptech.glide.request.target.Target;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.config.GoodsConfig;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.mall.MallFragment;
import com.xunmeng.pinduoduo.mall.entity.CustomMallInfo;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.MallDecorationResponse;
import com.xunmeng.pinduoduo.mall.entity.MallDynamicViewEntity;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import com.xunmeng.pinduoduo.mall.entity.MallPageGoods;
import com.xunmeng.pinduoduo.mall.entity.MallRecommendMallInfo;
import com.xunmeng.pinduoduo.mall.entity.MallRecommendProductBoard;
import com.xunmeng.pinduoduo.mall.entity.MallTabInfo;
import com.xunmeng.pinduoduo.mall.entity.ai;
import com.xunmeng.pinduoduo.mall.holder.cz;
import com.xunmeng.pinduoduo.mall.holder.db;
import com.xunmeng.pinduoduo.mall.recommend.MallRecommendGoods;
import com.xunmeng.pinduoduo.mall.t.d;
import com.xunmeng.pinduoduo.mall.view.MallProductPageView;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.GoodsTrackable;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.util.page_time.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends BaseLoadingListAdapter implements GlideUtils.Listener, m, ITrack {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17405a;
    private static final int aM = ScreenUtil.dip2px(80.0f);
    private static final int aN = ScreenUtil.dip2px(40.0f);
    private static final int aP = ScreenUtil.dip2px(3.0f);
    private static final int aQ;
    private String aO;
    private RecyclerView.ViewHolder aR;
    private MallProductPageView aS;
    private String aT;
    private String aU;
    private String aV;
    public Context b;
    private com.xunmeng.pinduoduo.mall.a.i bA;
    private com.xunmeng.pinduoduo.mall.a.k bB;
    private RecyclerView bE;
    private WeakReference<BaseFragment> bJ;
    private com.xunmeng.pinduoduo.mall.holder.y bL;
    private String bM;
    private LayoutInflater br;
    private boolean bs;
    private ba bz;
    public CustomMallInfo c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String i;
    public com.xunmeng.pinduoduo.mall.h.b p;
    public com.xunmeng.pinduoduo.mall.a.f q;
    public com.xunmeng.pinduoduo.mall.holder.z r;
    public boolean u;
    public com.xunmeng.pinduoduo.mall.a.j x;
    public boolean z;
    private boolean aW = false;
    private boolean aX = true;
    private boolean aY = true;
    private boolean aZ = true;
    private boolean ba = false;
    public boolean g = false;
    private boolean bb = false;
    @Deprecated
    private boolean bc = false;
    private boolean bd = false;
    private int be = 0;
    private final List<MallPageGoods.MallPrioritySortInfo> bf = new ArrayList();
    public final List<MallGoods> j = new ArrayList();
    private List<MallGoods> bg = new ArrayList();
    private final List<ai.c> bh = new ArrayList();
    public final List<MallRecommendGoods> k = new ArrayList();
    private final List<Integer> bi = new ArrayList();
    private final List<MallRecommendMallInfo> bj = new ArrayList();
    private final List<MallRecommendProductBoard> bk = new ArrayList();
    private final List<com.xunmeng.pinduoduo.mall.entity.i> bl = new ArrayList();
    private List<Object> bm = new ArrayList();
    private int bn = 0;
    private int bo = 0;
    public int l = ScreenUtil.dip2px(3.0f);
    private int bp = ScreenUtil.dip2px(1.5f);
    public int m = ScreenUtil.dip2px(8.0f);
    private int bq = -1;
    public Map<Integer, Integer> n = new HashMap();
    public boolean o = false;
    private boolean bt = false;
    private String bu = "TYPE_PRODUCT_NORMAL";
    private String bv = "TYPE_PRODUCT_NORMAL";
    private final List<com.xunmeng.pinduoduo.mall.entity.o> bw = new ArrayList();
    private final Map<Integer, Integer> bx = new HashMap();
    private final List<String> by = new ArrayList();
    private final Map<Integer, DynamicViewEntity> bC = new HashMap();
    private final Map<Integer, MallDynamicViewEntity> bD = new HashMap();
    public int s = -1;
    public int t = -1;
    private boolean bG = false;
    private boolean bH = false;
    private boolean bI = false;
    public final com.xunmeng.pinduoduo.mall.t.d<Integer> v = new com.xunmeng.pinduoduo.mall.t.d<>(-1);
    public com.xunmeng.pinduoduo.mall.entity.p w = new com.xunmeng.pinduoduo.mall.entity.p();
    private boolean bK = true;
    public int y = 0;
    private boolean bN = false;
    private com.xunmeng.pinduoduo.app_dynamic_view.b.d bO = new com.xunmeng.pinduoduo.app_dynamic_view.b.d() { // from class: com.xunmeng.pinduoduo.mall.b.c.4

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f17409a;

        @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.d
        public void b(Context context, List<Object> list) {
            if (!com.android.efix.d.c(new Object[]{context, list}, this, f17409a, false, 9000).f1422a && list != null) {
                boolean optBoolean = ((JSONObject) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).optBoolean("isFav");
                Logger.logE("MallProductAdapter", "fav_lego card is_fav: " + optBoolean, "0");
                if (!com.aimi.android.common.auth.b.K()) {
                    if (c.this.c != null) {
                        com.xunmeng.pinduoduo.mall.c.ai.a(c.this.c.mall_id, context);
                    }
                } else if (c.this.q != null) {
                    c.this.q.j(!c.this.o, c.this.A, true, "2182914", "100102", 1);
                }
            }
        }
    };
    private a bP = new a();
    public ICommonCallBack A = new ICommonCallBack(this) { // from class: com.xunmeng.pinduoduo.mall.b.d

        /* renamed from: a  reason: collision with root package name */
        private final c f17414a;

        @Override // com.aimi.android.common.callback.ICommonCallBack
        public void invoke(int i, Object obj) {
            this.f17414a.aE(i, obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f17414a = this;
        }
    };
    private final boolean bQ = com.xunmeng.pinduoduo.mall.c.s.bD();
    private com.xunmeng.pinduoduo.mall.h.a bF = new com.xunmeng.pinduoduo.mall.h.a();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a implements com.xunmeng.pinduoduo.app_dynamic_view.b.d {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f17410a;

        @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.d
        public void b(Context context, List<Object> list) {
            if (!com.android.efix.d.c(new Object[]{context, list}, this, f17410a, false, 9002).f1422a && list != null && (com.xunmeng.pinduoduo.mall.c.r.a(list, 0) instanceof JSONObject)) {
                c.this.notifyDataSetChanged();
            }
        }

        private a() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class b extends com.xunmeng.pinduoduo.mall.a.i {
        public static com.android.efix.a f;

        @Override // com.xunmeng.pinduoduo.mall.a.i
        public void a(View view) {
            if (com.android.efix.d.c(new Object[]{view}, this, f, false, 9003).f1422a) {
                return;
            }
            if (!(view.getTag() instanceof MallGoods)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073SF", "0");
                return;
            }
            MallGoods mallGoods = (MallGoods) view.getTag();
            int indexOf = c.this.j.indexOf(mallGoods);
            if (indexOf < 0) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073SG", "0");
                return;
            }
            String str = mallGoods.goods_id;
            Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(99755);
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_section", "goods_list");
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_element", "goods");
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "goods_id", str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "_oc_promotion_tag", c.this.h);
            com.xunmeng.android_ui.util.l.a(mallGoods, pageMap);
            if (!TextUtils.isEmpty(c.this.i)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "_oc_refer_ad", c.this.i);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "idx", String.valueOf(indexOf));
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "list_id", c.this.e);
            if (c.this.ao()) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "pic_idx", String.valueOf(mallGoods.getBigTypePosition()));
            }
            String str2 = mallGoods.flip;
            if (!TextUtils.isEmpty(str2)) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "flip", str2);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "rec_goods_id", mallGoods.goods_id);
            if (mallGoods.isVideoGoods() && c.this.y == 2) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "play_photo_or_video", "video");
            } else if (mallGoods.isCyclePicGoods() && c.this.y == 2) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "play_photo_or_video", "photo");
            }
            NewEventTrackerUtils.appendTrans(pageMap, "p_rec", mallGoods.p_rec);
            MallTabInfo c = c.this.w.c();
            if (c != null) {
                String type = c.getType();
                String promotionDetailType = c.getPromotionDetailType();
                if (!TextUtils.isEmpty(type) && !TextUtils.isEmpty(promotionDetailType)) {
                    type = type + '_' + promotionDetailType;
                }
                if (!TextUtils.isEmpty(type)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "tab_type", type);
                }
            }
            EventTrackSafetyUtils.trackEvent(view.getContext(), EventStat.Event.MALL_GOODS_CLICK, pageMap);
            Postcard postcard = new Postcard();
            if (TextUtils.isEmpty(mallGoods.long_thumb_url)) {
                postcard.setGoods_id(mallGoods.goods_id).setThumb_url(com.xunmeng.pinduoduo.router.e.A(mallGoods)).setPage_from("39");
            } else {
                postcard.setGoods_id(mallGoods.goods_id).setPage_from("39");
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073T6", "0");
            com.xunmeng.pinduoduo.mall.c.d.c(view.getContext(), mallGoods, postcard, pageMap, c.this.d, com.xunmeng.pinduoduo.mall.combiner_order.q.b(c.this.w));
        }

        @Override // com.xunmeng.pinduoduo.mall.a.i
        public void c(View view) {
            int indexOf;
            EventStat.Event event;
            if (com.android.efix.d.c(new Object[]{view}, this, f, false, 9004).f1422a) {
                return;
            }
            Goods goods = null;
            if (view.getTag() instanceof Goods) {
                goods = (Goods) view.getTag();
            }
            Goods goods2 = goods;
            if (goods2 == null || (indexOf = c.this.k.indexOf(goods2)) < 0) {
                return;
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "97696");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "rec_goods_id", goods2.goods_id);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "idx", String.valueOf(indexOf));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "list_id", c.this.f);
            com.xunmeng.android_ui.util.l.a(goods2, hashMap);
            NewEventTrackerUtils.appendTrans(hashMap, "ad", goods2.ad);
            NewEventTrackerUtils.appendTrans(hashMap, "p_rec", goods2.p_rec);
            NewEventTrackerUtils.appendTrans(hashMap, "p_search", goods2.p_search);
            if (com.xunmeng.pinduoduo.util.c.b(goods2)) {
                event = EventStat.Event.GENERAL_CLICK_AD;
            } else {
                event = EventStat.Event.GENERAL_CLICK;
            }
            EventTrackSafetyUtils.trackEvent(c.this.b, event, hashMap);
            Postcard postcard = new Postcard();
            postcard.setPage_from("39");
            postcard.setThumb_url(com.xunmeng.pinduoduo.router.e.A(goods2));
            if (!TextUtils.isEmpty(goods2.link_url)) {
                com.xunmeng.pinduoduo.mall.c.d.c(c.this.b, goods2, postcard, hashMap, c.this.d, com.xunmeng.pinduoduo.mall.combiner_order.q.b(c.this.w));
            } else {
                com.xunmeng.pinduoduo.router.e.o(c.this.b, goods2, postcard, hashMap);
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.a.i
        public void d(MallGoods mallGoods, View view, int i) {
            if (!com.android.efix.d.c(new Object[]{mallGoods, view, new Integer(i)}, this, f, false, 9005).f1422a && c.this.p != null) {
                c.this.p.f(mallGoods, view, i);
            }
        }

        @Override // com.xunmeng.pinduoduo.mall.a.i
        public void e(MallGoods mallGoods, View view) {
            if (!com.android.efix.d.c(new Object[]{mallGoods, view}, this, f, false, 9006).f1422a && c.this.p != null) {
                c.this.p.g(mallGoods, view);
            }
        }

        public b() {
        }
    }

    private List<ai.c> bS(List<ai.c> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f17405a, false, 9083);
        if (c.f1422a) {
            return (List) c.b;
        }
        ai.c cVar = null;
        ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        for (int i = 0; i < u; i++) {
            int i2 = Integer.MAX_VALUE;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ai.c cVar2 = (ai.c) V.next();
                if (cVar2.c < i2) {
                    i2 = cVar2.c;
                    cVar = cVar2;
                }
            }
            if (cVar != null) {
                arrayList.add(cVar);
                list.remove(cVar);
            }
        }
        return arrayList;
    }

    private void bT() {
        if (com.android.efix.d.c(new Object[0], this, f17405a, false, 9087).f1422a) {
            return;
        }
        this.j.clear();
        this.bg.clear();
        this.bw.clear();
        this.bx.clear();
        this.by.clear();
        this.bs = false;
    }

    private boolean bU() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9103);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("default", this.aT) && com.xunmeng.pinduoduo.aop_defensor.l.R("0", this.aU);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r7, "default") != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void bV(java.lang.String r7, boolean r8) {
        /*
            r6 = this;
            r0 = 2
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r7
            java.lang.Byte r3 = new java.lang.Byte
            r3.<init>(r8)
            r4 = 1
            r1[r4] = r3
            com.android.efix.a r3 = com.xunmeng.pinduoduo.mall.b.c.f17405a
            r5 = 9107(0x2393, float:1.2762E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r6, r3, r2, r5)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L1b
            return
        L1b:
            if (r8 != 0) goto La0
            boolean r8 = android.text.TextUtils.isEmpty(r7)
            if (r8 != 0) goto La0
            java.lang.String r8 = r6.aT
            boolean r8 = com.xunmeng.pinduoduo.aop_defensor.l.R(r7, r8)
            if (r8 == 0) goto L2d
            goto La0
        L2d:
            r8 = -1
            int r1 = com.xunmeng.pinduoduo.aop_defensor.l.i(r7)
            r3 = 4
            r5 = 3
            switch(r1) {
                case -1468263350: goto L5f;
                case -1465996275: goto L55;
                case 3355: goto L4b;
                case 106934601: goto L41;
                case 1544803905: goto L38;
                default: goto L37;
            }
        L37:
            goto L69
        L38:
            java.lang.String r1 = "default"
            boolean r7 = com.xunmeng.pinduoduo.aop_defensor.l.R(r7, r1)
            if (r7 == 0) goto L69
            goto L6a
        L41:
            java.lang.String r1 = "price"
            boolean r7 = com.xunmeng.pinduoduo.aop_defensor.l.R(r7, r1)
            if (r7 == 0) goto L69
            r2 = 3
            goto L6a
        L4b:
            java.lang.String r1 = "id"
            boolean r7 = com.xunmeng.pinduoduo.aop_defensor.l.R(r7, r1)
            if (r7 == 0) goto L69
            r2 = 1
            goto L6a
        L55:
            java.lang.String r1 = "_sales"
            boolean r7 = com.xunmeng.pinduoduo.aop_defensor.l.R(r7, r1)
            if (r7 == 0) goto L69
            r2 = 2
            goto L6a
        L5f:
            java.lang.String r1 = "_price"
            boolean r7 = com.xunmeng.pinduoduo.aop_defensor.l.R(r7, r1)
            if (r7 == 0) goto L69
            r2 = 4
            goto L6a
        L69:
            r2 = -1
        L6a:
            if (r2 == 0) goto L83
            if (r2 == r4) goto L80
            if (r2 == r0) goto L7d
            if (r2 == r5) goto L7a
            if (r2 == r3) goto L77
            java.lang.String r7 = ""
            goto L85
        L77:
            java.lang.String r7 = "99172"
            goto L85
        L7a:
            java.lang.String r7 = "99173"
            goto L85
        L7d:
            java.lang.String r7 = "99175"
            goto L85
        L80:
            java.lang.String r7 = "99174"
            goto L85
        L83:
            java.lang.String r7 = "99176"
        L85:
            java.util.HashMap r8 = new java.util.HashMap
            r8.<init>()
            java.lang.String r0 = "page_el_sn"
            com.xunmeng.pinduoduo.aop_defensor.l.I(r8, r0, r7)
            com.aimi.android.common.stat.EventStat$Op r7 = com.aimi.android.common.stat.EventStat.Op.CLICK
            java.lang.String r7 = r7.value()
            java.lang.String r0 = "op"
            com.xunmeng.pinduoduo.aop_defensor.l.I(r8, r0, r7)
            android.content.Context r7 = r6.b
            r0 = 0
            com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils.trackEvent(r7, r0, r8)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.b.c.bV(java.lang.String, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bW */
    public void aL() {
        if (com.android.efix.d.c(new Object[0], this, f17405a, false, 9114).f1422a || this.loadingMore) {
            return;
        }
        this.loadingMore = true;
        if (this.onLoadMoreListener != null) {
            this.onLoadMoreListener.onLoadMore();
        }
    }

    private void cA(be beVar) {
        List<com.xunmeng.pinduoduo.mall.entity.o> a2;
        if (com.android.efix.d.c(new Object[]{beVar}, this, f17405a, false, 9387).f1422a || beVar == null || (a2 = beVar.a()) == null) {
            return;
        }
        this.bw.addAll(a2);
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j); i++) {
            MallGoods mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i);
            for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bw); i2++) {
                com.xunmeng.pinduoduo.mall.entity.o oVar = (com.xunmeng.pinduoduo.mall.entity.o) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bw, i2);
                if (oVar != null && !TextUtils.isEmpty(oVar.b()) && !TextUtils.isEmpty(mallGoods.goods_id) && com.xunmeng.pinduoduo.aop_defensor.l.R(mallGoods.goods_id, oVar.b())) {
                    mallGoods.hdThumbWm = oVar.f17610a;
                    if (cx(mallGoods)) {
                        List<String> c = oVar.c();
                        if (c != null && !c.isEmpty()) {
                            mallGoods.setBigThumbUrlList(c);
                            GlideUtils.with(this.b).load(com.xunmeng.pinduoduo.aop_defensor.l.y(c, 0)).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).override(ScreenUtil.getDisplayWidth(this.b), ScreenUtil.getDisplayWidth(this.b)).build().preload();
                        } else {
                            ArrayList arrayList = new ArrayList();
                            if (!TextUtils.isEmpty(mallGoods.hd_thumb_url)) {
                                arrayList.add(mallGoods.hd_thumb_url);
                            } else if (TextUtils.isEmpty(mallGoods.thumb_url)) {
                                arrayList.add(mallGoods.thumb_url);
                            }
                            mallGoods.setBigThumbUrlList(arrayList);
                        }
                        List<String> d = oVar.d();
                        if (d != null && !d.isEmpty()) {
                            mallGoods.setVideos(d);
                        }
                    }
                }
            }
        }
    }

    private <T extends com.xunmeng.pinduoduo.mall.i.c> void cB(List<String> list, boolean z, List<T> list2, int i) {
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), list2, new Integer(i)}, this, f17405a, false, 9414).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.u(list2);
        HashSet<String> ax = ax();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (ax.contains(str)) {
                for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list2); i2++) {
                    com.xunmeng.pinduoduo.mall.i.c cVar = (com.xunmeng.pinduoduo.mall.i.c) com.xunmeng.pinduoduo.mall.c.r.a(list2, i2);
                    if (cVar != null && !(cVar instanceof ai.c) && cVar.goods_id != null && com.xunmeng.pinduoduo.aop_defensor.l.R(cVar.goods_id, str)) {
                        cVar.setFav(z);
                        notifyItemChanged(com.xunmeng.pinduoduo.mall.c.ak.a(cr(i2) + i, 0, com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm) - 1));
                    }
                }
            }
        }
    }

    private com.xunmeng.pinduoduo.mall.a.i cC() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9442);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.mall.a.i) c.b;
        }
        if (this.bA == null) {
            this.bA = new b();
        }
        return this.bA;
    }

    private void cD() {
        WeakReference<BaseFragment> weakReference;
        if (!com.android.efix.d.c(new Object[0], this, f17405a, false, 9455).f1422a && (weakReference = this.bJ) != null) {
            BaseFragment baseFragment = weakReference.get();
            if (baseFragment instanceof MallFragment) {
                ((MallFragment) baseFragment).dq();
            }
        }
    }

    private BaseFragment cE() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9462);
        if (c.f1422a) {
            return (BaseFragment) c.b;
        }
        WeakReference<BaseFragment> weakReference = this.bJ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private void ca(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, f17405a, false, 9123).f1422a && com.xunmeng.pinduoduo.mall.c.s.aV() && viewHolder != null && !this.bN) {
            com.xunmeng.pinduoduo.util.page_time.f.a(viewHolder.itemView, new f.a(this) { // from class: com.xunmeng.pinduoduo.mall.b.h

                /* renamed from: a  reason: collision with root package name */
                private final c f17418a;

                @Override // com.xunmeng.pinduoduo.util.page_time.f.a
                public void b() {
                    this.f17418a.aI();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17418a = this;
                }
            });
        }
    }

    private void cb(RecyclerView.ViewHolder viewHolder) {
        View findViewById;
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, f17405a, false, 9125).f1422a || this.z || viewHolder == null || viewHolder.itemView == null || (findViewById = viewHolder.itemView.findViewById(R.id.pdd_res_0x7f090034)) == null) {
            return;
        }
        com.xunmeng.pinduoduo.util.page_time.f.a(findViewById, new f.a() { // from class: com.xunmeng.pinduoduo.mall.b.c.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17407a;

            @Override // com.xunmeng.pinduoduo.util.page_time.f.a
            public void b() {
                if (com.android.efix.d.c(new Object[0], this, f17407a, false, 8999).f1422a) {
                    return;
                }
                long B = com.xunmeng.pinduoduo.util.page_time.g.d((Activity) c.this.b).B("has_pic");
                long B2 = com.xunmeng.pinduoduo.util.page_time.g.d((Activity) c.this.b).B("no_pic");
                if (B > 0 && B < B2 && !c.this.z) {
                    c.this.z = true;
                    com.xunmeng.pinduoduo.util.page_time.g.d((Activity) c.this.b).x("has_pic");
                    c.this.aA();
                }
            }
        });
    }

    private void cc() {
        this.be = 0;
    }

    private void cd() {
        if (com.android.efix.d.c(new Object[0], this, f17405a, false, 9182).f1422a) {
            return;
        }
        if (!this.k.isEmpty()) {
            this.bm.add(com.xunmeng.pinduoduo.mall.recommend.b.class);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm) - 1), 10);
            this.bq = com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm) - 1;
            this.bo = com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm);
            this.bm.addAll(this.bi);
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.bi);
            for (int i = 0; i < u; i++) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(this.bo + i), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bi, i))));
            }
        }
        com.xunmeng.pinduoduo.mall.a.k kVar = this.bB;
        if (kVar != null) {
            kVar.a();
        }
    }

    private void ce() {
        if (com.android.efix.d.c(new Object[0], this, f17405a, false, 9186).f1422a) {
            return;
        }
        this.bm.add(com.xunmeng.pinduoduo.mall.o.f.class);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm) - 1), 33);
        if (!this.j.isEmpty()) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("0", this.aU) && !this.bf.isEmpty()) {
                this.bm.add(com.xunmeng.pinduoduo.mall.holder.s.class);
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm) - 1), 2);
            }
            this.bn = com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm);
            if (ab() && bU() && com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) % 2 != 0) {
                List<MallGoods> list = this.j;
                MallGoods mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1);
                if (!(mallGoods instanceof ai.c) && (!com.xunmeng.pinduoduo.mall.c.s.m() || !this.bg.contains(mallGoods))) {
                    this.bg.add(mallGoods);
                }
            }
            this.bm.addAll(this.j);
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm);
            for (int i = this.bn; i < u; i++) {
                int dataPosition = getDataPosition(i);
                if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j)) {
                    MallGoods mallGoods2 = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, dataPosition);
                    if (mallGoods2.isCyclePicGoods() && bR() && cy()) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(i), 34);
                        mallGoods2.setVideos(null);
                        mallGoods2.setBigThumbUrlList(mallGoods2.cyclePicList);
                        if (this.y == 0) {
                            this.y = 1;
                        }
                    } else if (mallGoods2.isVideoGoods() && bR() && cy()) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(i), 34);
                        if (mallGoods2.goodsVideo != null && mallGoods2.goodsVideo.b != null && mallGoods2.goodsVideo.f17553a != null) {
                            mallGoods2.setVideos(Collections.singletonList(mallGoods2.goodsVideo.b));
                            mallGoods2.setBigThumbUrlList(Collections.singletonList(mallGoods2.goodsVideo.f17553a));
                        }
                        if (this.y == 0) {
                            this.y = 1;
                        }
                    } else if (mallGoods2 instanceof ai.c) {
                        ai.c cVar = (ai.c) mallGoods2;
                        if (cy() || cz()) {
                            cf(cVar, i);
                        }
                    } else {
                        String str = this.bu;
                        char c = 65535;
                        int i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
                        if (i2 != 573532139) {
                            if (i2 != 1065544188) {
                                if (i2 == 1203024221 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_SINGLE")) {
                                    c = 0;
                                }
                            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_NORMAL")) {
                                c = 2;
                            }
                        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "TYPE_PRODUCT_BIG")) {
                            c = 1;
                        }
                        if (c != 0) {
                            if (c != 1) {
                                if (!TextUtils.isEmpty(mallGoods2.long_thumb_url)) {
                                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(i), 8);
                                } else {
                                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(i), 0);
                                }
                            } else {
                                com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(i), 14);
                            }
                        } else {
                            com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(i), 16);
                        }
                    }
                }
            }
        }
        if (!aa()) {
            if (!ab()) {
                this.bm.add(com.xunmeng.pinduoduo.mall.holder.r.class);
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm) - 1), 13);
            } else {
                stopLoadingMore(true);
                this.bm.add(com.xunmeng.pinduoduo.mall.holder.z.class);
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm) - 1), 31);
            }
        } else if (ab()) {
            stopLoadingMore(true);
            this.bm.add(com.xunmeng.pinduoduo.mall.holder.z.class);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm) - 1), 31);
        } else {
            this.bm.add(LoadingFooterHolder.class);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm) - 1), 9998);
        }
        if (ae() && !this.k.isEmpty()) {
            this.bm.add(com.xunmeng.pinduoduo.mall.recommend.b.class);
            this.bq = com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm) - 1;
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm) - 1), 4);
            this.bo = com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm);
            this.bm.addAll(this.bi);
            int u2 = com.xunmeng.pinduoduo.aop_defensor.l.u(this.bi);
            for (int i3 = 0; i3 < u2; i3++) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(this.bo + i3), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bi, i3))));
            }
            if (!bY()) {
                this.bm.add(com.xunmeng.pinduoduo.mall.recommend.a.class);
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm) - 1), 6);
            } else {
                this.bm.add(LoadingFooterHolder.class);
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm) - 1), 9998);
            }
        }
        com.xunmeng.pinduoduo.mall.a.k kVar = this.bB;
        if (kVar != null) {
            kVar.b(this.be, 0);
        }
        RecyclerView.ViewHolder viewHolder = this.aR;
        if (viewHolder instanceof com.xunmeng.pinduoduo.mall.o.f) {
            ((com.xunmeng.pinduoduo.mall.o.f) viewHolder).s(com.xunmeng.pinduoduo.mall.c.al.h(this.bu));
        }
    }

    private void cf(ai.c cVar, int i) {
        boolean z;
        boolean z2 = false;
        if (!com.android.efix.d.c(new Object[]{cVar, new Integer(i)}, this, f17405a, false, 9215).f1422a && cVar.f17565a != null && cVar.b != null) {
            Logger.logD("MallProductAdapter", "parseMallCard.index:" + i, "0");
            MallDynamicViewEntity mallDynamicViewEntity = new MallDynamicViewEntity();
            mallDynamicViewEntity.setDynamicTemplateEntity(cVar.f17565a);
            mallDynamicViewEntity.setData(cVar.b);
            mallDynamicViewEntity.setCardType(cVar.getType());
            mallDynamicViewEntity.setIdx(i);
            JsonObject jsonObject = null;
            if (cVar.b != null) {
                jsonObject = com.xunmeng.pinduoduo.basekit.util.l.a(cVar.b);
            }
            int type = cVar.getType();
            int i2 = -1;
            if (jsonObject != null) {
                if (!cz() && cVar.c != -1) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                jsonObject.addProperty("style", Integer.valueOf(i2));
                jsonObject.addProperty("idx", Integer.valueOf(i));
                boolean t = com.xunmeng.pinduoduo.basekit.util.l.t(jsonObject, "need_single_column", true);
                z = com.xunmeng.pinduoduo.basekit.util.l.t(jsonObject, "need_double_column", true);
                if (type != 2) {
                    z2 = t;
                }
            } else {
                z2 = true;
                z = true;
            }
            if (i2 == 1 && z2) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(i), Integer.valueOf(((type * 2) + 10000) - 1));
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.bD, Integer.valueOf(i), mallDynamicViewEntity);
            } else if (i2 == 2 && z) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(i), Integer.valueOf((type * 2) + 10000));
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.bD, Integer.valueOf(i), mallDynamicViewEntity);
            }
        }
    }

    private void ch(RecyclerView.ViewHolder viewHolder, int i) {
        MallGoods mallGoods;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f17405a, false, 9248).f1422a) {
            return;
        }
        int dataPosition = getDataPosition(i);
        PLog.logD("UpdateBigType", "UpdateBigType item: " + dataPosition, "0");
        if (!(viewHolder instanceof com.xunmeng.pinduoduo.mall.holder.v) || dataPosition >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) || dataPosition < 0 || (mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, dataPosition)) == null) {
            return;
        }
        com.xunmeng.pinduoduo.mall.holder.v vVar = (com.xunmeng.pinduoduo.mall.holder.v) viewHolder;
        vVar.G(this);
        vVar.F(i);
        vVar.itemView.setTag(mallGoods);
        if (vVar.k != null) {
            vVar.k.setTag(mallGoods);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.h(this.bx, Integer.valueOf(i)) != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(this.bx, Integer.valueOf(i)));
        }
        vVar.D(mallGoods, i2, this, this.bG);
    }

    private void ci(RecyclerView.ViewHolder viewHolder, int i) {
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f17405a, false, 9253).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mall.holder.ak.c(viewHolder, getDataPosition(i), this.j, cC(), this, this.bG);
    }

    private void cj(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, f17405a, false, 9257).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.mall.o.f)) {
            viewHolder.itemView.setBackgroundColor(-1);
        }
    }

    private void ck(RecyclerView.ViewHolder viewHolder) {
        if (!com.android.efix.d.c(new Object[]{viewHolder}, this, f17405a, false, 9260).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.mall.holder.s)) {
            ((com.xunmeng.pinduoduo.mall.holder.s) viewHolder).a(this.bf);
        }
    }

    private Boolean[] cl(int i, int i2) {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f17405a, false, 9264);
        if (c.f1422a) {
            return (Boolean[]) c.b;
        }
        Boolean[] boolArr = {false, false};
        if (i % 2 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (i + 1 == i2) {
                boolArr[1] = true;
            }
        } else if (i - 1 == i2) {
            boolArr[0] = true;
        }
        return boolArr;
    }

    private void cm(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        boolean z2;
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f17405a, false, 9267).f1422a && com.xunmeng.pinduoduo.mall.holder.ad.b(viewHolder)) {
            int cq = cq(i);
            if (cq < com.xunmeng.pinduoduo.aop_defensor.l.u(this.k) && cq >= 0) {
                MallRecommendGoods mallRecommendGoods = (MallRecommendGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, cq);
                if (mallRecommendGoods == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073T8", "0");
                    return;
                }
                if ((i - this.bo) % 2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                mallRecommendGoods.setLeft(z);
                boolean z3 = false;
                boolean z4 = false;
                for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bj); i2++) {
                    MallRecommendMallInfo mallRecommendMallInfo = (MallRecommendMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bj, i2);
                    if (mallRecommendMallInfo != null) {
                        Boolean[] cl = cl(i - this.bo, mallRecommendMallInfo.getIndex());
                        if (!z3 && !com.xunmeng.pinduoduo.aop_defensor.p.g(cl[0])) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (!z4 && !com.xunmeng.pinduoduo.aop_defensor.p.g(cl[1])) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                    }
                }
                for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bk); i3++) {
                    MallRecommendProductBoard mallRecommendProductBoard = (MallRecommendProductBoard) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bk, i3);
                    if (mallRecommendProductBoard != null) {
                        Boolean[] cl2 = cl(i - this.bo, mallRecommendProductBoard.getIndex());
                        if (!z3 && !com.xunmeng.pinduoduo.aop_defensor.p.g(cl2[0])) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (!z4 && !com.xunmeng.pinduoduo.aop_defensor.p.g(cl2[1])) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                    }
                }
                boolean z5 = z3;
                boolean z6 = z4;
                for (int i4 = 0; i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bl); i4++) {
                    com.xunmeng.pinduoduo.mall.entity.i iVar = (com.xunmeng.pinduoduo.mall.entity.i) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bl, i4);
                    if (iVar != null) {
                        Boolean[] cl3 = cl(i - this.bo, iVar.a());
                        if (!z5 && !com.xunmeng.pinduoduo.aop_defensor.p.g(cl3[0])) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (!z6 && !com.xunmeng.pinduoduo.aop_defensor.p.g(cl3[1])) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                    }
                }
                com.xunmeng.pinduoduo.mall.holder.n nVar = (com.xunmeng.pinduoduo.mall.holder.n) viewHolder;
                List<MallRecommendGoods> list = this.k;
                if (this.bG && this.w.d()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                com.xunmeng.pinduoduo.mall.holder.ad.c(nVar, list, mallRecommendGoods, cq, z5, z6, z2);
                viewHolder.itemView.setTag(mallRecommendGoods);
                viewHolder.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.b.j

                    /* renamed from: a  reason: collision with root package name */
                    private final c f17420a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f17420a.aG(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17420a = this;
                    }
                });
                return;
            }
            Logger.logD(com.pushsdk.a.d, "\u0005\u00073SD", "0");
        }
    }

    private void cn(RecyclerView.ViewHolder viewHolder, int i) {
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f17405a, false, 9277).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.mall.holder.ab)) {
            int i2 = i - this.bo;
            for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bk); i3++) {
                MallRecommendProductBoard mallRecommendProductBoard = (MallRecommendProductBoard) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bk, i3);
                if (mallRecommendProductBoard != null && i2 == mallRecommendProductBoard.getIndex()) {
                    ((com.xunmeng.pinduoduo.mall.holder.ab) viewHolder).a(mallRecommendProductBoard, co());
                    return;
                }
            }
        }
    }

    private int co() {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9281);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.p.b(this.v.a()) > 0) {
            i = com.xunmeng.pinduoduo.aop_defensor.p.b(this.v.a()) + aP;
        } else {
            i = aQ;
        }
        Logger.logI("MallProductAdapter", "getItemHeight:" + i, "0");
        return i;
    }

    private void cp(RecyclerView.ViewHolder viewHolder, int i) {
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f17405a, false, 9285).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.mall.holder.af)) {
            int i2 = i - this.bo;
            for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bj); i3++) {
                MallRecommendMallInfo mallRecommendMallInfo = (MallRecommendMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bj, i3);
                if (mallRecommendMallInfo != null && i2 == mallRecommendMallInfo.getIndex()) {
                    ((com.xunmeng.pinduoduo.mall.holder.af) viewHolder).a(mallRecommendMallInfo, (ScreenUtil.getDisplayWidth(this.b) / 2) - ScreenUtil.dip2px(1.5f), this.aV, co());
                    return;
                }
            }
        }
    }

    private int cq(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17405a, false, 9290);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        PLog.logD("MallProductAdapter", "position : " + i + " mMallRecommendProductStartPosition : " + this.bo, "0");
        int i2 = i - this.bo;
        int i3 = 0;
        for (int i4 = 0; i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bj); i4++) {
            MallRecommendMallInfo mallRecommendMallInfo = (MallRecommendMallInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bj, i4);
            if (mallRecommendMallInfo != null && i2 > mallRecommendMallInfo.getIndex()) {
                i3++;
            }
        }
        for (int i5 = 0; i5 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bk); i5++) {
            MallRecommendProductBoard mallRecommendProductBoard = (MallRecommendProductBoard) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bk, i5);
            if (mallRecommendProductBoard != null && i2 > mallRecommendProductBoard.getIndex()) {
                i3++;
            }
        }
        for (int i6 = 0; i6 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bl); i6++) {
            com.xunmeng.pinduoduo.mall.entity.i iVar = (com.xunmeng.pinduoduo.mall.entity.i) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bl, i6);
            if (iVar != null && i2 > iVar.a()) {
                i3++;
            }
        }
        for (Integer num : this.bC.keySet()) {
            if (num != null && i2 > com.xunmeng.pinduoduo.aop_defensor.p.b(num)) {
                i3++;
            }
        }
        return i2 - i3;
    }

    private int cr(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17405a, false, 9295);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        ArrayList arrayList = new ArrayList(this.bC.keySet());
        Collections.sort(arrayList);
        int b2 = com.xunmeng.pinduoduo.mall.c.ak.b(com.xunmeng.pinduoduo.aop_defensor.l.u(this.bj), com.xunmeng.pinduoduo.aop_defensor.l.u(this.bk), com.xunmeng.pinduoduo.aop_defensor.l.u(this.bl), com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList));
        for (int i2 = 0; i2 < b2; i2++) {
            MallRecommendMallInfo mallRecommendMallInfo = (MallRecommendMallInfo) com.xunmeng.pinduoduo.mall.c.r.a(this.bj, i2);
            if (mallRecommendMallInfo != null && i >= mallRecommendMallInfo.getIndex()) {
                i++;
            }
            MallRecommendProductBoard mallRecommendProductBoard = (MallRecommendProductBoard) com.xunmeng.pinduoduo.mall.c.r.a(this.bk, i2);
            if (mallRecommendProductBoard != null && i >= mallRecommendProductBoard.getIndex()) {
                i++;
            }
            com.xunmeng.pinduoduo.mall.entity.i iVar = (com.xunmeng.pinduoduo.mall.entity.i) com.xunmeng.pinduoduo.mall.c.r.a(this.bl, i2);
            if (iVar != null && i >= iVar.a()) {
                i++;
            }
            Integer num = (Integer) com.xunmeng.pinduoduo.mall.c.r.a(arrayList, i2);
            if (num != null && i >= com.xunmeng.pinduoduo.aop_defensor.p.b(num)) {
                i++;
            }
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity] */
    private void cs(RecyclerView.ViewHolder viewHolder, int i, int i2) {
        int i3;
        MallDynamicViewEntity mallDynamicViewEntity;
        int i4;
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i), new Integer(i2)}, this, f17405a, false, 9302).f1422a && (viewHolder instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b)) {
            int i5 = this.bo;
            if (i5 != 0 && (i > i5 || (com.xunmeng.pinduoduo.mall.c.s.x() && i >= this.bo))) {
                i3 = i - this.bo;
                mallDynamicViewEntity = (DynamicViewEntity) com.xunmeng.pinduoduo.aop_defensor.l.h(this.bC, Integer.valueOf(i3));
            } else {
                ?? r0 = (DynamicViewEntity) com.xunmeng.pinduoduo.aop_defensor.l.h(this.bD, Integer.valueOf(i));
                i3 = -1;
                mallDynamicViewEntity = r0;
            }
            if (mallDynamicViewEntity != null) {
                final com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar = (com.xunmeng.pinduoduo.app_dynamic_view.f.b) viewHolder;
                if (mallDynamicViewEntity instanceof MallDynamicViewEntity) {
                    MallDynamicViewEntity mallDynamicViewEntity2 = mallDynamicViewEntity;
                    if (1 == mallDynamicViewEntity2.getCardType()) {
                        ct(mallDynamicViewEntity2, bVar);
                    } else if (2 == mallDynamicViewEntity2.getCardType() && (bVar instanceof com.xunmeng.pinduoduo.mall.widget.g)) {
                        com.xunmeng.pinduoduo.mall.widget.g gVar = (com.xunmeng.pinduoduo.mall.widget.g) bVar;
                        int b2 = com.xunmeng.pinduoduo.app_dynamic_view.e.d.g(mallDynamicViewEntity, new com.xunmeng.pinduoduo.app_dynamic_view.e.a(cz.b, -1), ILegoModuleService.Biz.MALL, "MallProductListAdapter").b();
                        int a2 = gVar.a();
                        if (b2 > 0 && a2 > 0 && b2 > a2) {
                            gVar.u(cz.b, b2);
                        }
                    } else if (5 == mallDynamicViewEntity2.getCardType() && (bVar instanceof com.xunmeng.pinduoduo.mall.widget.g)) {
                        com.xunmeng.pinduoduo.mall.widget.g gVar2 = (com.xunmeng.pinduoduo.mall.widget.g) bVar;
                        bVar.al(this.bP);
                        mallDynamicViewEntity2.getClientExtraData().remove("dynamic_view_size_width");
                        mallDynamicViewEntity2.getClientExtraData().remove("dynamic_view_size_height");
                        int dip2px = ScreenUtil.dip2px(com.xunmeng.pinduoduo.app_dynamic_view.e.d.g(mallDynamicViewEntity, new com.xunmeng.pinduoduo.app_dynamic_view.e.a(ScreenUtil.px2dip(cz.b), -1), ILegoModuleService.Biz.MALL, "MallProductListAdapter").b());
                        if (dip2px > 0 && (dip2px <= co() - 20 || dip2px >= co() + 20)) {
                            gVar2.u(cz.b, dip2px);
                        } else {
                            bVar.u(cz.b, co());
                        }
                    } else if (i2 % 2 == 0) {
                        if (com.xunmeng.pinduoduo.mall.c.s.W() && com.xunmeng.pinduoduo.aop_defensor.p.b(this.v.a()) <= 0) {
                            this.v.c(new d.a(this, bVar) { // from class: com.xunmeng.pinduoduo.mall.b.k

                                /* renamed from: a  reason: collision with root package name */
                                private final c f17421a;
                                private final com.xunmeng.pinduoduo.app_dynamic_view.f.b b;

                                @Override // com.xunmeng.pinduoduo.mall.t.d.b
                                public void e() {
                                    this.f17421a.aF(this.b);
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f17421a = this;
                                    this.b = bVar;
                                }

                                @Override // com.xunmeng.pinduoduo.mall.t.d.b
                                public void d(Object obj, Object obj2) {
                                    com.xunmeng.pinduoduo.mall.t.e.a(this, obj, obj2);
                                }
                            });
                        }
                        Logger.logI("MallProductAdapter", "[bindRecDyTemp] unknown cardType " + mallDynamicViewEntity2.getCardType(), "0");
                    }
                } else if (com.xunmeng.pinduoduo.mall.c.s.S()) {
                    if (i3 <= 1) {
                        i4 = this.bp;
                    } else {
                        i4 = aP;
                    }
                    bVar.v(cz.b, db.a() + i4, i4);
                }
                bVar.x(i3);
                bVar.bindData(mallDynamicViewEntity);
            }
        }
    }

    private void ct(MallDynamicViewEntity mallDynamicViewEntity, com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        if (com.android.efix.d.c(new Object[]{mallDynamicViewEntity, bVar}, this, f17405a, false, 9315).f1422a) {
            return;
        }
        JsonElement data = mallDynamicViewEntity.getData();
        if (data instanceof JsonObject) {
            ((JsonObject) data).addProperty("is_fav", Boolean.valueOf(this.o));
            mallDynamicViewEntity.setData(mallDynamicViewEntity.getData());
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Td", "0");
        }
        bVar.al(this.bO);
    }

    private void cu(int i, int i2) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f17405a, false, 9321).f1422a) {
            return;
        }
        int i3 = 5;
        if (i != 0) {
            if (i != 5) {
                if (i != 8 && i != 14 && i != 16) {
                    return;
                }
            } else {
                int cq = cq(i2);
                com.xunmeng.pinduoduo.mall.a.f fVar = this.q;
                if (fVar != null) {
                    if (this.aW) {
                        if (cq > 8) {
                            z = true;
                        }
                        fVar.l(z);
                        return;
                    }
                    if (i2 > 8) {
                        z = true;
                    }
                    fVar.l(z);
                    return;
                }
                return;
            }
        }
        int dataPosition = getDataPosition(i2);
        com.xunmeng.pinduoduo.mall.a.f fVar2 = this.q;
        if (fVar2 != null) {
            if (!ao()) {
                i3 = 8;
            }
            if (dataPosition > i3) {
                z = true;
            }
            fVar2.l(z);
        }
    }

    private boolean cv(int i) {
        if (i >= 100000) {
            return false;
        }
        return i >= 10000 ? i % 2 != 0 : (i == 0 || i == 5 || i == 8 || i == 19 || i == 21 || i == 34) ? false : true;
    }

    private boolean cw(MallGoods mallGoods, com.xunmeng.pinduoduo.mall.entity.o oVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{mallGoods, oVar}, this, f17405a, false, 9372);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (mallGoods == null || TextUtils.isEmpty(mallGoods.goods_id) || oVar == null || TextUtils.isEmpty(oVar.b()) || !com.xunmeng.pinduoduo.aop_defensor.l.R(oVar.b(), mallGoods.goods_id)) {
            return false;
        }
        return true;
    }

    private boolean cx(MallGoods mallGoods) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{mallGoods}, this, f17405a, false, 9376);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<String> bigThumbUrlList = mallGoods.getBigThumbUrlList();
        return bigThumbUrlList == null || bigThumbUrlList.isEmpty();
    }

    private boolean cy() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9383);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_NORMAL", this.bu);
    }

    private boolean cz() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9385);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_SINGLE", this.bu);
    }

    public void B() {
        if (!com.android.efix.d.c(new Object[0], this, f17405a, false, 9071).f1422a && !this.bH) {
            this.bH = true;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.bh);
            while (V.hasNext()) {
                int i = ((ai.c) V.next()).c;
                if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) && i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j)) {
                    this.j.remove(i);
                }
            }
            af();
        }
    }

    public RecyclerView.ItemDecoration I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9073);
        if (c.f1422a) {
            return (RecyclerView.ItemDecoration) c.b;
        }
        return new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.mall.b.c.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                if (childAdapterPosition < 0) {
                    return;
                }
                int itemViewType = c.this.getItemViewType(childAdapterPosition);
                if (itemViewType >= 100000) {
                    c.this.K(view, childAdapterPosition, rect);
                } else if (itemViewType >= 10000) {
                    if (itemViewType % 2 == 0) {
                        c.this.J(view, childAdapterPosition, rect);
                        return;
                    }
                    Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(c.this.n, Integer.valueOf(childAdapterPosition + 1));
                    if (num != null && com.xunmeng.pinduoduo.aop_defensor.p.b(num) == 13) {
                        rect.set(0, c.this.l, 0, 0);
                    } else {
                        rect.set(0, c.this.l, 0, c.this.l);
                    }
                } else {
                    if (itemViewType != 0) {
                        if (itemViewType != 5) {
                            if (itemViewType != 8) {
                                if (itemViewType != 14) {
                                    if (itemViewType != 19 && itemViewType != 21) {
                                        if (itemViewType != 31) {
                                            if (itemViewType != 34) {
                                                return;
                                            }
                                        } else {
                                            rect.set(0, ScreenUtil.dip2px(1.0f), 0, c.this.m);
                                            return;
                                        }
                                    }
                                } else {
                                    rect.set(0, c.this.m, 0, 0);
                                    return;
                                }
                            }
                        }
                        c.this.K(view, childAdapterPosition, rect);
                        return;
                    }
                    c.this.J(view, childAdapterPosition, rect);
                }
            }
        };
    }

    public void J(View view, int i, Rect rect) {
        boolean z;
        int i2;
        int i3;
        int i4;
        if (!com.android.efix.d.c(new Object[]{view, new Integer(i), rect}, this, f17405a, false, 9075).f1422a && (view.getLayoutParams() instanceof StaggeredGridLayoutManager.b)) {
            int dataPosition = getDataPosition(i);
            if (((StaggeredGridLayoutManager.b) view.getLayoutParams()).e() % 2 == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i3 = this.bp;
                i2 = 0;
            } else {
                i2 = this.bp;
                i3 = 0;
            }
            if (dataPosition > 1) {
                i4 = this.l;
            } else {
                i4 = 0;
            }
            rect.set(i2, i4, i3, 0);
        }
    }

    public void K(View view, int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        if (com.android.efix.d.c(new Object[]{view, new Integer(i), rect}, this, f17405a, false, 9078).f1422a) {
            return;
        }
        int i5 = i - this.bo;
        if (i5 % 2 == 0) {
            i3 = this.bp;
            i2 = 0;
        } else {
            i2 = this.bp;
            i3 = 0;
        }
        if (i5 >= 2) {
            i4 = this.l;
        } else {
            i4 = this.bp;
        }
        rect.set(i2, i4, i3, 0);
    }

    public Map<Integer, String> M() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9089);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return this.bF.a();
    }

    public Map<Integer, Integer> N() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9090);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return this.bF.b();
    }

    public void O() {
        if (com.android.efix.d.c(new Object[0], this, f17405a, false, 9091).f1422a) {
            return;
        }
        bX(false);
        com.xunmeng.pinduoduo.mall.bg.a().c("MallProductListAdapter#setHasNoGoods", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.b.f

            /* renamed from: a  reason: collision with root package name */
            private final c f17416a;

            @Override // java.lang.Runnable
            public void run() {
                this.f17416a.aK();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17416a = this;
            }
        });
    }

    public void P(List<Integer> list, int i) {
        if (com.android.efix.d.c(new Object[]{list, new Integer(i)}, this, f17405a, false, 9093).f1422a || list.isEmpty()) {
            return;
        }
        this.bv = com.xunmeng.pinduoduo.mall.c.al.e(list);
        if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)) == i && i == 2) {
            ak(null);
        }
    }

    public void Q(com.xunmeng.pinduoduo.mall.entity.j jVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{jVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17405a, false, 9095).f1422a) {
            return;
        }
        List<Integer> b2 = jVar.b();
        if (!b2.isEmpty()) {
            if (z) {
                this.bi.clear();
            }
            this.bi.addAll(b2);
        }
        Map<Integer, DynamicViewEntity> l = jVar.l();
        if (!l.isEmpty()) {
            this.bC.putAll(l);
        }
        MallRecommendMallInfo f = jVar.f();
        if (f != null) {
            if (z) {
                this.bj.clear();
            }
            this.bj.add(f);
        }
        List<MallRecommendProductBoard> h = jVar.h();
        if (z) {
            this.bk.clear();
        }
        this.bk.addAll(h);
        if (z) {
            this.bl.clear();
        }
        this.bl.addAll(jVar.j());
        List<MallRecommendGoods> d = jVar.d();
        if (z) {
            this.k.clear();
        }
        CollectionUtils.removeDuplicate(this.k, d);
        bZ(!d.isEmpty());
        this.k.addAll(d);
        this.aO = jVar.f17602a;
        af();
    }

    public void R(MallDecorationResponse.FavoriteInfo favoriteInfo, boolean z) {
        if (com.android.efix.d.c(new Object[]{favoriteInfo, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17405a, false, 9098).f1422a) {
            return;
        }
        this.o = z;
        if (favoriteInfo != null) {
            af();
        }
    }

    public void S(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17405a, false, 9099).f1422a) {
            return;
        }
        this.aW = z;
        af();
        if (this.aW) {
            bX(false);
            com.xunmeng.pinduoduo.mall.bg.a().b("MallProductListAdapter#setEmpty", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.b.g

                /* renamed from: a  reason: collision with root package name */
                private final c f17417a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17417a.aJ();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17417a = this;
                }
            }, 10L);
        }
    }

    public void U(String str, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17405a, false, 9105).f1422a) {
            return;
        }
        bV(str, z);
        T(str);
    }

    public void V(boolean z, List<MallPageGoods.MallPrioritySortInfo> list) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), list}, this, f17405a, false, 9109).f1422a || list == null) {
            return;
        }
        if (z) {
            this.bf.clear();
            this.bf.addAll(list);
        }
        if (!this.bf.isEmpty()) {
            return;
        }
        this.bf.addAll(list);
    }

    public void W(String str) {
        boolean z;
        if (com.android.efix.d.c(new Object[]{str}, this, f17405a, false, 9111).f1422a || this.bf.isEmpty()) {
            return;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.bf); i++) {
            MallPageGoods.MallPrioritySortInfo mallPrioritySortInfo = (MallPageGoods.MallPrioritySortInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.bf, i);
            if (!TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.aop_defensor.l.R(str, mallPrioritySortInfo.getCondition())) {
                z = true;
            } else {
                z = false;
            }
            mallPrioritySortInfo.setNeedTick(z);
        }
        notifyItemChanged(this.bn - 1);
    }

    public int Y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9113);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        ac(false);
        ad(true);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.bg) != 0) {
            if (com.xunmeng.pinduoduo.mall.c.s.m()) {
                CollectionUtils.removeDuplicate(this.j, this.bg);
            }
            this.j.addAll(this.bg);
            af();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.bg);
    }

    public void aA() {
        if (com.android.efix.d.c(new Object[0], this, f17405a, false, 9451).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.util.page_time.g.d((Activity) this.b).B("mall_page_decorate_fsn_ready") != -1 || !this.u) {
            if (com.xunmeng.pinduoduo.mall.c.s.h()) {
                if (!this.bb && !this.u) {
                    com.xunmeng.pinduoduo.util.page_time.g.d((Activity) this.b).A("not_has_web_home_page");
                    HashMap hashMap = new HashMap();
                    com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mall_submit_source", "1");
                    com.xunmeng.pinduoduo.util.page_time.g.d((Activity) this.b).i(hashMap);
                    com.xunmeng.pinduoduo.util.page_time.g.d((Activity) this.b).C();
                    cD();
                    this.bb = true;
                    return;
                }
                return;
            }
            HashMap hashMap2 = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "mall_submit_source", "2");
            com.xunmeng.pinduoduo.util.page_time.g.d((Activity) this.b).i(hashMap2);
            com.xunmeng.pinduoduo.util.page_time.g.d((Activity) this.b).C();
            cD();
        }
    }

    public JSONArray aC() {
        Integer num;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9458);
        if (c.f1422a) {
            return (JSONArray) c.b;
        }
        JSONArray jSONArray = new JSONArray();
        HashMap hashMap = new HashMap();
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.j);
        int i = u - 1;
        for (int i2 = i; i2 > 0 && i2 > u - GoodsConfig.getPageSize(); i2--) {
            MallGoods mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i2);
            if (mallGoods instanceof ai.c) {
                ai.c cVar = (ai.c) mallGoods;
                int i3 = i - i2;
                if (!hashMap.containsKey(Integer.valueOf(cVar.getType())) || ((num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, Integer.valueOf(cVar.getType()))) != null && com.xunmeng.pinduoduo.aop_defensor.p.b(num) >= i3)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Integer.valueOf(cVar.getType()), Integer.valueOf(i3));
                }
            }
        }
        for (Integer num2 : hashMap.keySet()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("card_type", num2);
                jSONObject.put("card_num", com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, num2));
            } catch (JSONException e) {
                Logger.e("MallProductAdapter", e);
            }
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aI() {
        this.bN = true;
        Context context = this.b;
        if (context instanceof Activity) {
            com.xunmeng.pinduoduo.util.page_time.g.d((Activity) context).p();
            if (NewAppConfig.debuggable()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Ug", "0");
            }
        }
    }

    public boolean ae() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9121);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.aW || !aa() || ab();
    }

    public void af() {
        if (com.android.efix.d.c(new Object[0], this, f17405a, false, 9150).f1422a) {
            return;
        }
        this.bm.clear();
        this.n.clear();
        this.bq = -1;
        cc();
        if (this.aW) {
            cd();
        } else {
            ce();
        }
        notifyDataSetChanged();
    }

    public void ai(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17405a, false, 9319).f1422a) {
            return;
        }
        if (z) {
            if (this.y == 3) {
                af();
                this.y = 4;
            }
        } else if (this.y == 2) {
            this.y = 3;
        }
    }

    public void ak(be beVar) {
        if (com.android.efix.d.c(new Object[]{beVar}, this, f17405a, false, 9362).f1422a) {
            return;
        }
        if (!cy()) {
            this.bu = "TYPE_PRODUCT_NORMAL";
        } else {
            this.bu = this.bv;
        }
        if (ao()) {
            cA(beVar);
        }
        if (!com.xunmeng.pinduoduo.mall.c.ag.e()) {
            if (this.c != null) {
                com.xunmeng.pinduoduo.mmkv.a b2 = com.xunmeng.pinduoduo.ag.a.b("pdd_mall", "Mall");
                b2.putString("Mall_Product_List_Type_" + this.c.mall_id, this.bu);
            }
        } else {
            ThreadPool.getInstance().ioTask(ThreadBiz.Mall, "MallProductListAdapter#changeListType", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.b.l

                /* renamed from: a  reason: collision with root package name */
                private final c f17422a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17422a.aD();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17422a = this;
                }
            });
        }
        af();
        com.xunmeng.pinduoduo.mall.h.b bVar = this.p;
        if (bVar != null) {
            bVar.e();
        }
    }

    public void al(be beVar, boolean z, boolean z2, boolean z3) {
        if (com.android.efix.d.c(new Object[]{beVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f17405a, false, 9366).f1422a || beVar == null) {
            return;
        }
        if (z) {
            ak(beVar);
            return;
        }
        cA(beVar);
        if (z2) {
            af();
            com.xunmeng.pinduoduo.mall.a.f fVar = this.q;
            if (fVar != null) {
                fVar.g(this.aS);
            }
        } else if (z3) {
            af();
        } else {
            List<com.xunmeng.pinduoduo.mall.entity.o> a2 = beVar.a();
            if (a2 != null) {
                for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(a2); i++) {
                    com.xunmeng.pinduoduo.mall.entity.o oVar = (com.xunmeng.pinduoduo.mall.entity.o) com.xunmeng.pinduoduo.aop_defensor.l.y(a2, i);
                    int i2 = 0;
                    while (true) {
                        if (i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j)) {
                            MallGoods mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i2);
                            if (!(mallGoods instanceof ai.c) && cw(mallGoods, oVar)) {
                                notifyItemChanged(this.bn + i2);
                                break;
                            }
                            i2++;
                        }
                    }
                }
            }
        }
    }

    public void am(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17405a, false, 9379).f1422a) {
            return;
        }
        this.bu = com.xunmeng.pinduoduo.mall.c.al.f(i);
    }

    public boolean ao() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9381);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("TYPE_PRODUCT_BIG", this.bu);
    }

    public List<String> ar(int i, int i2, List<MallGoods> list) {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), list}, this, f17405a, false, 9393);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (list == null && i2 > com.xunmeng.pinduoduo.aop_defensor.l.u(this.j)) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.u(this.j);
        }
        ArrayList arrayList = new ArrayList();
        while (i < i2) {
            MallGoods mallGoods = null;
            if (list != null) {
                if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                    mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                }
            } else if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j)) {
                mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i);
            }
            if (mallGoods != null && !(mallGoods instanceof ai.c)) {
                List<String> bigThumbUrlList = mallGoods.getBigThumbUrlList();
                if (!this.by.contains(mallGoods.goods_id) && (bigThumbUrlList == null || bigThumbUrlList.isEmpty())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    this.by.add(mallGoods.goods_id);
                    arrayList.add(mallGoods.goods_id);
                }
            }
            i++;
        }
        return arrayList;
    }

    public List<String> as(int i) {
        MallGoods mallGoods;
        MallGoods mallGoods2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17405a, false, 9397);
        if (c.f1422a) {
            return (List) c.b;
        }
        int dataPosition = getDataPosition(i);
        if (dataPosition >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) || dataPosition < 0 || (mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, dataPosition)) == null || (mallGoods instanceof ai.c)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int max = Math.max(dataPosition - 5, 0);
        int min = Math.min(dataPosition + 5, com.xunmeng.pinduoduo.aop_defensor.l.u(this.j));
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j); i2++) {
            if (i2 >= max && i2 < min && (mallGoods2 = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i2)) != null && !(mallGoods2 instanceof ai.c) && !TextUtils.isEmpty(mallGoods2.goods_id) && !this.by.contains(mallGoods2.goods_id) && cx(mallGoods2)) {
                this.by.add(mallGoods2.goods_id);
                arrayList.add(mallGoods2.goods_id);
            }
        }
        return arrayList;
    }

    public void at(Map<String, PriceInfo> map, boolean z) {
        int i;
        int i2;
        List list;
        Goods goods;
        PriceInfo priceInfo;
        if (com.android.efix.d.c(new Object[]{map, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17405a, false, 9401).f1422a) {
            return;
        }
        if (z) {
            i = this.bn;
        } else {
            i = this.bo;
        }
        if (z) {
            i2 = this.bn;
            list = this.j;
        } else {
            i2 = this.bo;
            list = this.k;
        }
        int u = i2 + com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        while (i < u) {
            if (z) {
                int dataPosition = getDataPosition(i);
                if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) && (goods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, dataPosition)) != null) {
                    if (goods instanceof ai.c) {
                        ai.c cVar = (ai.c) goods;
                        cVar.f(map);
                        MallDynamicViewEntity mallDynamicViewEntity = (MallDynamicViewEntity) com.xunmeng.pinduoduo.aop_defensor.l.h(this.bD, Integer.valueOf(i));
                        if (mallDynamicViewEntity != null) {
                            mallDynamicViewEntity.setData(cVar.b);
                        }
                        notifyItemChanged(i);
                    }
                    if (goods != null && map.containsKey(goods.goods_id) && (priceInfo = (PriceInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, goods.goods_id)) != null) {
                        goods.setPriceType(priceInfo.getPriceType());
                        goods.setPriceInfo(priceInfo.getPriceInfo());
                        notifyItemChanged(i);
                    }
                }
            } else {
                int cq = cq(i);
                if (cq >= 0 && cq < com.xunmeng.pinduoduo.aop_defensor.l.u(this.k)) {
                    goods = (Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, cq);
                    if (goods != null) {
                        goods.setPriceType(priceInfo.getPriceType());
                        goods.setPriceInfo(priceInfo.getPriceInfo());
                        notifyItemChanged(i);
                    }
                }
            }
            i++;
        }
    }

    public void au(List<String> list, boolean z) {
        MallGoods mallGoods;
        if (!com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17405a, false, 9408).f1422a && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0 && this.bG) {
            int i = this.bn;
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) + i;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (aw().contains(str)) {
                    for (int i2 = i; i2 < u; i2++) {
                        int dataPosition = getDataPosition(i2);
                        if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) && (mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, dataPosition)) != null && !(mallGoods instanceof ai.c) && mallGoods.goods_id != null && com.xunmeng.pinduoduo.aop_defensor.l.R(mallGoods.goods_id, str)) {
                            mallGoods.setFav(z);
                            notifyItemChanged(i2);
                        }
                    }
                }
            }
            cB(list, z, this.k, this.bo);
        }
    }

    public void av(List<String> list) {
        MallGoods mallGoods;
        if (!com.android.efix.d.c(new Object[]{list}, this, f17405a, false, 9421).f1422a && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0 && this.bG) {
            int i = this.bn;
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) + i;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (aw().contains(str)) {
                    for (int i2 = i; i2 < u; i2++) {
                        int dataPosition = getDataPosition(i2);
                        if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) && (mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, dataPosition)) != null && !(mallGoods instanceof ai.c) && mallGoods.goods_id != null && com.xunmeng.pinduoduo.aop_defensor.l.R(mallGoods.goods_id, str)) {
                            notifyItemChanged(i2);
                        }
                    }
                }
            }
        }
    }

    public HashSet<String> aw() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9427);
        if (c.f1422a) {
            return (HashSet) c.b;
        }
        HashSet<String> hashSet = new HashSet<>();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.j);
        while (V.hasNext()) {
            MallGoods mallGoods = (MallGoods) V.next();
            if (mallGoods != null) {
                if (mallGoods instanceof ai.c) {
                    ai.c cVar = (ai.c) mallGoods;
                    cVar.e();
                    hashSet.addAll(cVar.d());
                } else if (!TextUtils.isEmpty(mallGoods.goods_id)) {
                    hashSet.add(mallGoods.goods_id);
                }
            }
        }
        return hashSet;
    }

    public HashSet<String> ax() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9432);
        if (c.f1422a) {
            return (HashSet) c.b;
        }
        HashSet<String> hashSet = new HashSet<>();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.k);
        while (V.hasNext()) {
            MallRecommendGoods mallRecommendGoods = (MallRecommendGoods) V.next();
            if (mallRecommendGoods != null) {
                hashSet.add(mallRecommendGoods.goods_id);
            }
        }
        return hashSet;
    }

    @Override // com.xunmeng.pinduoduo.mall.b.m
    public void ay(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f17405a, false, 9437).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.bx, Integer.valueOf(i), Integer.valueOf(i2));
    }

    public int az(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17405a, false, 9439);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int i2 = this.bn + i;
        if (i2 >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.j)) {
            return 0;
        }
        return i2;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void checkLoading() {
        if (com.android.efix.d.c(new Object[0], this, f17405a, false, 9116).f1422a) {
            return;
        }
        if (aa() && !isFirstPageLoaded()) {
            return;
        }
        super.checkLoading();
        onBindLoadingFooter(this.loadingFooterHolder);
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0108, code lost:
        r4 = r12.bL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x010a, code lost:
        if (r4 == null) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x010c, code lost:
        r4.K();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0111, code lost:
        if (r12.y != 1) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0113, code lost:
        r12.y = 2;
     */
    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List<com.xunmeng.pinduoduo.util.impr.Trackable> findTrackables(java.util.List<java.lang.Integer> r13) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.b.c.findTrackables(java.util.List):java.util.List");
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public boolean getHasMorePage() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9118);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return aa() || bY();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9145);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.bm);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f17405a, false, 9193);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.n.containsKey(Integer.valueOf(i))) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(this.n, Integer.valueOf(i)));
            if (b2 == 0 || b2 == 8 || b2 == 14 || b2 == 16) {
                if (this.s == -1) {
                    this.s = i;
                }
                this.t = i;
            }
            return b2;
        }
        return 9997;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public boolean isFirstPageLoaded() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f17405a, false, 9101);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !this.j.isEmpty();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, f17405a, false, 9128).f1422a) {
            return;
        }
        int itemViewType = getItemViewType(i);
        if (viewHolder.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) viewHolder.itemView.getLayoutParams()).c(cv(itemViewType));
        }
        if (!com.xunmeng.pinduoduo.mall.c.s.bL()) {
            ca(viewHolder);
        }
        if (itemViewType < 10000 && itemViewType < 100000) {
            cb(viewHolder);
            if (itemViewType != 0) {
                if (itemViewType != 2) {
                    if (itemViewType != 8) {
                        if (itemViewType != 14) {
                            if (itemViewType != 16) {
                                if (itemViewType != 19) {
                                    if (itemViewType != 21) {
                                        if (itemViewType != 31) {
                                            if (itemViewType != 4) {
                                                if (itemViewType != 5) {
                                                    if (itemViewType != 33) {
                                                        if (itemViewType == 34) {
                                                            ch(viewHolder, i);
                                                            ca(viewHolder);
                                                        }
                                                    } else {
                                                        cj(viewHolder);
                                                    }
                                                } else {
                                                    cm(viewHolder, i);
                                                    ca(viewHolder);
                                                }
                                            } else {
                                                ((com.xunmeng.pinduoduo.mall.recommend.b) viewHolder).b(this.aO);
                                            }
                                        } else {
                                            ((com.xunmeng.pinduoduo.mall.holder.z) viewHolder).b(this.bM);
                                        }
                                    } else {
                                        cn(viewHolder, i);
                                    }
                                } else {
                                    ca(viewHolder);
                                    cp(viewHolder, i);
                                }
                            } else {
                                ci(viewHolder, i);
                                ca(viewHolder);
                            }
                        } else {
                            ch(viewHolder, i);
                            ca(viewHolder);
                        }
                    }
                } else {
                    ck(viewHolder);
                }
                cu(itemViewType, i);
                return;
            }
            cg(viewHolder, i, itemViewType);
            ca(viewHolder);
            cu(itemViewType, i);
            return;
        }
        cs(viewHolder, i, itemViewType);
        ca(viewHolder);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, f17405a, false, 9133);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        LayoutInflater layoutInflater = this.br;
        if (layoutInflater == null) {
            return null;
        }
        if (i < 10000 && i < 100000) {
            String str = com.pushsdk.a.d;
            if (i != 0) {
                if (i != 2) {
                    if (i != 8) {
                        if (i != 10) {
                            if (i != 16) {
                                if (i != 19) {
                                    if (i != 21) {
                                        if (i != 31) {
                                            if (i != 4) {
                                                if (i != 5) {
                                                    if (i != 6) {
                                                        if (i != 13) {
                                                            if (i != 14) {
                                                                if (i != 33) {
                                                                    if (i != 34) {
                                                                        return onCreateEmptyHolder(viewGroup);
                                                                    }
                                                                    View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0311, viewGroup, false);
                                                                    com.xunmeng.pinduoduo.mall.a.i cC = cC();
                                                                    com.xunmeng.pinduoduo.mall.h.b bVar = this.p;
                                                                    CustomMallInfo customMallInfo = this.c;
                                                                    if (customMallInfo != null) {
                                                                        str = customMallInfo.mall_id;
                                                                    }
                                                                    com.xunmeng.pinduoduo.mall.holder.y yVar = new com.xunmeng.pinduoduo.mall.holder.y(inflate, cC, bVar, str, this.w, this.bJ);
                                                                    this.bL = yVar;
                                                                    return yVar;
                                                                }
                                                                return new com.xunmeng.pinduoduo.mall.o.f(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0341, viewGroup, false), this.aS, this.bz, "mall_fragment_page");
                                                            }
                                                            View inflate2 = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0310, viewGroup, false);
                                                            com.xunmeng.pinduoduo.mall.a.i cC2 = cC();
                                                            com.xunmeng.pinduoduo.mall.h.b bVar2 = this.p;
                                                            CustomMallInfo customMallInfo2 = this.c;
                                                            if (customMallInfo2 != null) {
                                                                str = customMallInfo2.mall_id;
                                                            }
                                                            return new com.xunmeng.pinduoduo.mall.holder.v(inflate2, cC2, bVar2, str, this.w, this.bJ);
                                                        }
                                                        return com.xunmeng.pinduoduo.mall.holder.r.a(layoutInflater, viewGroup);
                                                    }
                                                    return com.xunmeng.pinduoduo.mall.recommend.a.a(viewGroup);
                                                } else if (this.w.d()) {
                                                    LayoutInflater layoutInflater2 = this.br;
                                                    CustomMallInfo customMallInfo3 = this.c;
                                                    if (customMallInfo3 != null) {
                                                        str = customMallInfo3.mall_id;
                                                    }
                                                    return cz.c(layoutInflater2, viewGroup, str, this.w, this.bJ);
                                                } else {
                                                    return com.xunmeng.pinduoduo.mall.holder.ad.a(this.br, viewGroup);
                                                }
                                            }
                                        } else {
                                            com.xunmeng.pinduoduo.mall.holder.z a2 = com.xunmeng.pinduoduo.mall.holder.z.a(layoutInflater, viewGroup, this.onLoadMoreListener, this, this.bJ, this.x);
                                            this.r = a2;
                                            return a2;
                                        }
                                    } else {
                                        return new com.xunmeng.pinduoduo.mall.holder.ab(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0337, viewGroup, false), cC());
                                    }
                                } else {
                                    return new com.xunmeng.pinduoduo.mall.holder.af(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0339, viewGroup, false), cC());
                                }
                            } else {
                                CustomMallInfo customMallInfo4 = this.c;
                                if (customMallInfo4 != null) {
                                    str = customMallInfo4.mall_id;
                                }
                                return com.xunmeng.pinduoduo.mall.holder.ak.a(layoutInflater, viewGroup, str, this.w, this.bJ);
                            }
                        }
                        return com.xunmeng.pinduoduo.mall.recommend.b.a(layoutInflater, viewGroup);
                    }
                } else {
                    return new com.xunmeng.pinduoduo.mall.holder.s(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0313, viewGroup, false), this.q);
                }
            }
            Context context = this.b;
            if (context instanceof Activity) {
                com.xunmeng.pinduoduo.util.page_time.g.d((Activity) context).y("mall_product_first_create_holder");
            }
            LayoutInflater layoutInflater3 = this.br;
            CustomMallInfo customMallInfo5 = this.c;
            if (customMallInfo5 != null) {
                str = customMallInfo5.mall_id;
            }
            return cz.c(layoutInflater3, viewGroup, str, this.w, this.bJ);
        }
        com.xunmeng.pinduoduo.mall.widget.g b2 = com.xunmeng.pinduoduo.mall.widget.g.b(layoutInflater, viewGroup);
        if (10001 == i) {
            b2.u(ScreenUtil.getDisplayWidth(this.b), ScreenUtil.dip2px(78.0f));
        } else if (i == 10005) {
            b2.u(ScreenUtil.getDisplayWidth(this.b), ScreenUtil.dip2px(225.0f));
        } else {
            b2.u(cz.b, co());
        }
        return b2;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateLoadingHeader(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, this, f17405a, false, 9141);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        RecyclerView.ViewHolder onCreateLoadingHeader = super.onCreateLoadingHeader(viewGroup);
        onCreateLoadingHeader.itemView.setBackgroundColor(-1);
        return onCreateLoadingHeader;
    }

    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
    public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj, obj2, target, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f17405a, false, 9446);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.util.page_time.g.d((Activity) this.b).q();
        if (NewAppConfig.debuggable()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073TK", "0");
        }
        long B = com.xunmeng.pinduoduo.util.page_time.g.d((Activity) this.b).B("has_pic");
        long B2 = com.xunmeng.pinduoduo.util.page_time.g.d((Activity) this.b).B("no_pic");
        if (B > 0 && B2 > 0 && B > B2) {
            aA();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f17405a, false, 9465).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    static {
        int dip2px = ScreenUtil.dip2px(((-ScreenUtil.getDisplayDensity()) * 88.0f) + 516.0f);
        double d = cz.b;
        Double.isNaN(d);
        double d2 = d * 1.3725d;
        double d3 = cz.b;
        Double.isNaN(d3);
        double d4 = d3 * 1.3897d;
        double d5 = dip2px;
        if (d5 > d4) {
            aQ = (int) d4;
        } else if (d5 < d2) {
            aQ = (int) d2;
        } else {
            aQ = dip2px;
        }
    }

    private boolean bR() {
        int i = this.y;
        if (i != 0 && i != 2) {
            return false;
        }
        return true;
    }

    private void cg(final RecyclerView.ViewHolder viewHolder, int i, int i2) {
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i), new Integer(i2)}, this, f17405a, false, 9224).f1422a && cz.d(viewHolder)) {
            com.xunmeng.pinduoduo.mall.holder.n nVar = (com.xunmeng.pinduoduo.mall.holder.n) viewHolder;
            int dataPosition = getDataPosition(i);
            if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j)) {
                Context context = this.b;
                if (context instanceof Activity) {
                    com.xunmeng.pinduoduo.util.page_time.g.d((Activity) context).y("mall_product_first_bind_holder");
                }
                if (i2 == 8) {
                    z = true;
                } else {
                    z = false;
                }
                if (!this.bs) {
                    this.bs = z;
                }
                if (bU()) {
                    int i4 = dataPosition - 1;
                    if (i4 >= 0) {
                        z3 = ((MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i4)) instanceof ai.c;
                    } else {
                        z3 = false;
                    }
                    int i5 = dataPosition + 1;
                    if (i5 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j)) {
                        z4 = ((MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i5)) instanceof ai.c;
                    } else {
                        z4 = false;
                    }
                    if (dataPosition % 2 == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    i3 = dataPosition;
                    cz.e(viewHolder, dataPosition, this.j, z, this.bs, z3, z4, z5, this, this.bG);
                } else {
                    i3 = dataPosition;
                    if (i3 % 2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    cz.f(viewHolder, i3, this.j, z, this.bs, z2, this, this.bG);
                }
                viewHolder.itemView.setTag(com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i3));
                if (!this.bI && i2 == 0) {
                    this.bI = true;
                    viewHolder.itemView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.xunmeng.pinduoduo.mall.b.c.3

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f17408a;

                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public void onGlobalLayout() {
                            if (com.android.efix.d.c(new Object[0], this, f17408a, false, 9001).f1422a) {
                                return;
                            }
                            c.this.v.b(Integer.valueOf(viewHolder.itemView.getMeasuredHeight())).c(null);
                            viewHolder.itemView.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                        }
                    });
                }
                viewHolder.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.b.i

                    /* renamed from: a  reason: collision with root package name */
                    private final c f17419a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f17419a.aH(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17419a = this;
                    }
                });
                if (i2 == 0 && com.xunmeng.pinduoduo.mall.c.s.X()) {
                    MallGoods mallGoods = (MallGoods) com.xunmeng.pinduoduo.mall.c.r.a(this.j, i3);
                    if (nVar.b != null) {
                        if (mallGoods != null && !com.xunmeng.pinduoduo.mall.c.r.b(mallGoods.getTagList())) {
                            com.xunmeng.pinduoduo.aop_defensor.l.T(nVar.b, 0);
                        } else {
                            com.xunmeng.pinduoduo.aop_defensor.l.T(nVar.b, 8);
                        }
                    }
                }
            }
        }
    }

    public void G(CustomMallInfo customMallInfo, String str) {
        this.c = customMallInfo;
        this.aV = str;
    }

    public void L(boolean z, String str, boolean z2, List<MallGoods> list, List<Integer> list2, boolean z3, int i, List<ai.c> list3) {
        com.xunmeng.pinduoduo.mall.a.f fVar;
        boolean z4 = false;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str, new Byte(z2 ? (byte) 1 : (byte) 0), list, list2, new Byte(z3 ? (byte) 1 : (byte) 0), new Integer(i), list3}, this, f17405a, false, 9079).f1422a) {
            return;
        }
        this.ba = z;
        this.bM = str;
        if (list != null) {
            if (z3) {
                bT();
                if (!list2.isEmpty()) {
                    this.bv = com.xunmeng.pinduoduo.mall.c.al.e(list2);
                }
                if (!ao() && (fVar = this.q) != null) {
                    fVar.g(this.aS);
                }
            }
            if (ab() && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list) && i > 0) {
                while (i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                    this.bg.add((MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i));
                    i++;
                }
                CollectionUtils.removeDuplicate(this.bg, list);
            }
            ArrayList arrayList = new ArrayList(list);
            if (!list3.isEmpty()) {
                int u = com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList);
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(bS(list3));
                while (V.hasNext()) {
                    ai.c cVar = (ai.c) V.next();
                    if (cVar != null) {
                        if (cVar.getType() == 1) {
                            this.bh.add(cVar);
                        }
                        if (cVar.c != -1 && cVar.c < u) {
                            if (cVar.c >= 0) {
                                com.xunmeng.pinduoduo.aop_defensor.l.C(arrayList, cVar.c, cVar);
                            }
                        } else {
                            arrayList.add(cVar);
                        }
                        u++;
                    }
                }
            }
            CollectionUtils.removeDuplicate(this.j, arrayList);
            if (!this.bK) {
                bX(!arrayList.isEmpty());
            } else {
                if (z2 && !arrayList.isEmpty()) {
                    z4 = true;
                }
                bX(z4);
            }
            this.j.addAll(arrayList);
            com.xunmeng.pinduoduo.mall.c.ae.a(list);
            af();
            if (!this.bK && !aa() && this.k.isEmpty()) {
                com.xunmeng.pinduoduo.mall.bg.a().c("MallProductListAdapter#setProducts", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.b.e

                    /* renamed from: a  reason: collision with root package name */
                    private final c f17415a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f17415a.aL();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17415a = this;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aD() {
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.Mall, "pdd_mall").a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        f.putString("Mall_Product_List_Type_" + this.c.mall_id, this.bu);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aE(int i, Object obj) {
        int i2;
        if (i == 0) {
            boolean z = !this.o;
            this.o = z;
            if (z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073TO", "0");
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073TP", "0");
            }
            if (!this.o) {
                ToastUtil.showCustomToast(ImString.get(R.string.app_mall_attention_cancel), 17);
                return;
            }
            return;
        }
        if (this.o) {
            i2 = R.string.app_mall_unattention_failed;
        } else {
            i2 = R.string.app_mall_attention_failed;
        }
        ToastUtil.showCustomToast(ImString.get(i2), 17);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Uf", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aF(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        bVar.u(cz.b, co());
        notifyDataSetChanged();
    }

    public boolean ab() {
        if (this.ba && !this.g) {
            return true;
        }
        return false;
    }

    public int aq() {
        return this.be + aN;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getDataPosition(int i) {
        return i - this.bn;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        EventStat.Event event;
        BaseFragment cE;
        WeakReference<BaseFragment> weakReference;
        List<String> list2;
        if (!com.android.efix.d.c(new Object[]{list}, this, f17405a, false, 9342).f1422a && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.mall.q.d) {
                    com.xunmeng.pinduoduo.mall.q.d dVar = (com.xunmeng.pinduoduo.mall.q.d) trackable;
                    NewEventTrackerUtils.with(this.b).pageElSn(2134543).append("num", dVar.b()).append("pos", dVar.a()).impr().track();
                } else {
                    String str = "1";
                    if (trackable instanceof GoodsTrackable) {
                        GoodsTrackable goodsTrackable = (GoodsTrackable) trackable;
                        Goods goods = (Goods) goodsTrackable.t;
                        if (goods instanceof MallRecommendGoods) {
                            HashMap hashMap = new HashMap();
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "97696");
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "rec_goods_id", goods.goods_id);
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "idx", String.valueOf(goodsTrackable.idx));
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "list_id", this.f);
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "cat_id", this.aU);
                            com.xunmeng.android_ui.util.l.a(goods, hashMap);
                            NewEventTrackerUtils.appendTrans(hashMap, "ad", goods.ad);
                            NewEventTrackerUtils.appendTrans(hashMap, "p_rec", goods.p_rec);
                            NewEventTrackerUtils.appendTrans(hashMap, "p_search", goods.p_search);
                            if (com.xunmeng.pinduoduo.util.c.b(goods)) {
                                event = EventStat.Event.GENERAL_IMPR_AD;
                            } else {
                                event = EventStat.Event.GENERAL_IMPR;
                            }
                            EventTrackSafetyUtils.trackEvent(this.b, event, hashMap);
                            if (this.bQ && ((MallRecommendGoods) goods).isCombinedMode && (cE = cE()) != null) {
                                NewEventTrackerUtils.with(cE).pageElSn(4781974).impr().track();
                            }
                        } else if ((goods instanceof MallGoods) && !(goods instanceof ai.c)) {
                            MallGoods mallGoods = (MallGoods) goods;
                            HashMap hashMap2 = new HashMap();
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "page_el_sn", "99755");
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "goods_id", mallGoods.goods_id);
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "idx", String.valueOf(goodsTrackable.idx));
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "page_section", "goods_list");
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "page_element", "goods");
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "list_id", this.e);
                            com.xunmeng.android_ui.util.l.a(goods, hashMap2);
                            String tagTrackList = MallGoods.getTagTrackList(mallGoods.getTagList());
                            if (!TextUtils.isEmpty(tagTrackList)) {
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "tag_id_list", tagTrackList);
                            }
                            if (!ao()) {
                                str = "0";
                            }
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "big_pic", str);
                            String str2 = mallGoods.flip;
                            if (!TextUtils.isEmpty(str2)) {
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "flip", str2);
                            }
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "rec_goods_id", mallGoods.goods_id);
                            if (mallGoods.isVideoGoods() && this.y == 1) {
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "play_photo_or_video", "video");
                            } else if (mallGoods.isCyclePicGoods() && this.y == 1) {
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "play_photo_or_video", "photo");
                            }
                            NewEventTrackerUtils.appendTrans(hashMap2, "p_rec", mallGoods.p_rec);
                            WeakReference<BaseFragment> weakReference2 = this.bJ;
                            if (weakReference2 != null && weakReference2.get() != null) {
                                EventTrackSafetyUtils.trackEvent(this.bJ.get(), EventStat.Event.GENERAL_IMPR, hashMap2);
                            }
                            MallTabInfo c = this.w.c();
                            if (c != null) {
                                String type = c.getType();
                                String promotionDetailType = c.getPromotionDetailType();
                                if (!TextUtils.isEmpty(type) && !TextUtils.isEmpty(promotionDetailType)) {
                                    type = type + '_' + promotionDetailType;
                                }
                                if (!TextUtils.isEmpty(type)) {
                                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "tab_type", type);
                                }
                            }
                            if (mallGoods.isUsePromotion == 1) {
                                EventTrackSafetyUtils.with(this.b).pageElSn(49820).impr().track();
                            }
                            if (this.bG) {
                                if (this.bQ) {
                                    BaseFragment cE2 = cE();
                                    if (cE2 != null) {
                                        NewEventTrackerUtils.with(cE2).pageElSn(4781974).impr().track();
                                    }
                                } else {
                                    NewEventTrackerUtils.with(this.b).pageElSn(4781974).impr().append("goods_id", mallGoods.goods_id).track();
                                }
                            }
                            MallGoods.d dVar2 = mallGoods.skuOverlayVo;
                            if (dVar2 != null && (weakReference = this.bJ) != null && (weakReference.get() instanceof MallFragment) && (list2 = dVar2.b) != null && !list2.isEmpty()) {
                                MallFragment mallFragment = (MallFragment) this.bJ.get();
                                Map<String, String> dl = mallFragment.dl();
                                if (dl != null) {
                                    dl.remove("page_id");
                                }
                                NewEventTrackerUtils.with(mallFragment).pageElSn(7045468).append("goods_id", goods.goods_id).impr().track();
                            }
                        }
                    } else if (trackable instanceof com.xunmeng.pinduoduo.mall.q.g) {
                        NewEventTrackerUtils.with(this.b).pageElSn(1859267).impr().track();
                    } else if (trackable instanceof com.xunmeng.pinduoduo.mall.q.a) {
                        com.xunmeng.pinduoduo.mall.q.a aVar = (com.xunmeng.pinduoduo.mall.q.a) trackable;
                        if (aVar.t != 0) {
                            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) aVar.t);
                            EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this.b).pageElSn(2182914);
                            if (!g) {
                                str = "0";
                            }
                            pageElSn.append("is_like", str).impr().track();
                        }
                    } else if (trackable instanceof com.xunmeng.pinduoduo.mall.q.f) {
                        MallRecommendProductBoard mallRecommendProductBoard = (MallRecommendProductBoard) ((com.xunmeng.pinduoduo.mall.q.f) trackable).t;
                        if (mallRecommendProductBoard != null) {
                            EventTrackSafetyUtils.with(this.b).pageElSn(2196574).append("goods_id", mallRecommendProductBoard.getGoodsId()).append("billboard_id", mallRecommendProductBoard.getBoardId()).append("idx", mallRecommendProductBoard.getIndex()).impr().track();
                        }
                    } else if (trackable instanceof com.xunmeng.pinduoduo.mall.q.b) {
                        NewEventTrackerUtils.with(this.b).pageElSn(4806973).impr().track();
                    } else if (trackable != null) {
                        trackable.track();
                    }
                }
            }
        }
    }

    public c(Context context, com.xunmeng.pinduoduo.mall.entity.g gVar, MallProductPageView mallProductPageView, com.xunmeng.pinduoduo.mall.h.b bVar, String str, String str2) {
        this.b = context;
        this.br = LayoutInflater.from(context);
        this.d = gVar.q();
        this.aS = mallProductPageView;
        this.q = gVar.A();
        this.p = bVar;
        this.bE = gVar.z();
        this.bJ = gVar.p();
        this.h = str;
        this.i = str2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aG(View view) {
        cC().c(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aH(View view) {
        cC().a(view);
    }

    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
    public boolean onException(Exception exc, Object obj, Target target, boolean z) {
        return false;
    }

    private void bX(boolean z) {
        this.aX = z;
    }

    private void bZ(boolean z) {
        this.aY = z;
    }

    public void C(com.xunmeng.pinduoduo.mall.entity.p pVar) {
        this.w = pVar;
    }

    public void D(com.xunmeng.pinduoduo.mall.a.k kVar) {
        this.bB = kVar;
    }

    public void E(String str) {
        this.e = str;
    }

    public void F(String str) {
        this.f = str;
    }

    public void H(MallCombinationInfo mallCombinationInfo) {
    }

    public void T(String str) {
        this.aT = str;
    }

    public void X(String str) {
        this.aU = str;
    }

    public void Z(RecyclerView.ViewHolder viewHolder) {
        this.aR = viewHolder;
    }

    @Deprecated
    public void ac(boolean z) {
        this.bc = z;
    }

    public void ad(boolean z) {
        this.bd = z;
    }

    public void ag(boolean z) {
        this.bG = z;
    }

    public void aj(ba baVar) {
        this.bz = baVar;
    }

    public void an(String str) {
        this.bu = str;
    }

    private boolean bY() {
        return this.aY;
    }

    public List<MallRecommendGoods> aB() {
        return this.k;
    }

    public boolean aa() {
        return this.aX;
    }

    public int ah() {
        return this.bq;
    }

    public String ap() {
        return this.bu;
    }
}
