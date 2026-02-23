package com.xunmeng.pinduoduo.image_search.a;

import android.content.Context;
import android.net.Uri;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener;
import com.xunmeng.android_ui.util.BottomRecPriceInfoTitan;
import com.xunmeng.android_ui.util.DoubleHolderDefaultHelper;
import com.xunmeng.android_ui.util.m;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_search_common.price_info.SearchPriceInfo;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.common.c.a;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.image_search.ImageSearchResultTabFragment;
import com.xunmeng.pinduoduo.image_search.a.g;
import com.xunmeng.pinduoduo.image_search.entity.ImageSearchResultEntity;
import com.xunmeng.pinduoduo.image_search.h.k;
import com.xunmeng.pinduoduo.image_search.j.j;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends BaseLoadingListAdapter implements BottomRecTitanPushListener, com.xunmeng.pinduoduo.app_search_common.price_info.a, j.a, ITrack {

    /* renamed from: a  reason: collision with root package name */
    public Context f16408a;
    public RecyclerView b;
    public PddHandler c;
    private final WeakReference<BaseFragment> s;
    private final LayoutInflater t;
    private j u;
    private List<ImageSearchResultEntity> v;
    private com.xunmeng.pinduoduo.app_search_common.d.g w;
    private final com.xunmeng.pinduoduo.app_search_common.price_info.b x;
    private View.OnClickListener y = new AnonymousClass1();
    private BottomRecPriceInfoTitan z;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.image_search.a.g$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements View.OnClickListener {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(int i) {
            g.this.notifyItemRangeChanged(i, 1, 131072);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            final int b;
            int dataPosition;
            Goods g;
            if (aa.a() || view.getTag() == null || !(view.getTag() instanceof Integer) || (g = g.this.g((dataPosition = g.this.getDataPosition((b = p.b((Integer) view.getTag())))))) == null) {
                return;
            }
            String goodsId = g.getGoodsId();
            if (TextUtils.isEmpty(goodsId)) {
                return;
            }
            if (g instanceof ImageSearchResultEntity) {
                ImageSearchResultEntity imageSearchResultEntity = (ImageSearchResultEntity) g;
                if (!imageSearchResultEntity.a()) {
                    imageSearchResultEntity.b(true);
                    if (k.q()) {
                        if (g.this.c == null) {
                            g.this.c = HandlerBuilder.getMainHandler(ThreadBiz.Search);
                        }
                        g.this.c.post("ImgSearchRetAdapter#onClick", new Runnable(this, b) { // from class: com.xunmeng.pinduoduo.image_search.a.i

                            /* renamed from: a  reason: collision with root package name */
                            private final g.AnonymousClass1 f16411a;
                            private final int b;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f16411a.b(this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f16411a = this;
                                this.b = b;
                            }
                        });
                    } else {
                        g.this.notifyItemRangeChanged(b, 1, 131072);
                    }
                }
            }
            Object[] objArr = {Integer.valueOf(dataPosition)};
            String str = com.pushsdk.a.d;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073HX\u0005\u0007%d", "0", objArr);
            Map<String, String> b2 = com.xunmeng.pinduoduo.image_search.g.a.b(g.this.f16408a, g, dataPosition, m.b(g.this.b, view));
            String str2 = g.link_url;
            if (!TextUtils.isEmpty(str2)) {
                if (!str2.contains("?")) {
                    str = "?";
                }
                String concat = str2.concat(str).concat("&page_from=").concat("23");
                if (!TextUtils.isEmpty(g.hd_url)) {
                    concat = concat.concat("&thumb_url=").concat(Uri.encode(g.hd_url));
                }
                Logger.logI("PDD.ImageSearchResultAdapter", "linkUrl=" + concat, "0");
                com.xunmeng.pinduoduo.router.e.a(g.this.f16408a, RouterService.getInstance().url2ForwardProps(concat), b2);
                return;
            }
            Postcard postcard = new Postcard();
            postcard.setPage_from("23").setGoods_id(goodsId);
            com.xunmeng.pinduoduo.router.e.p(g.this.f16408a, goodsId, postcard, b2);
        }
    }

    private void C(Map<String, PriceInfo> map) {
        ImageSearchResultEntity imageSearchResultEntity;
        PriceInfo priceInfo;
        for (int i = 0; i < getItemCount(); i++) {
            int dataPosition = getDataPosition(i);
            if (dataPosition >= 0 && dataPosition < l.u(this.v) && (imageSearchResultEntity = (ImageSearchResultEntity) l.y(this.v, dataPosition)) != null && map.containsKey(imageSearchResultEntity.goods_id) && (priceInfo = (PriceInfo) l.h(map, imageSearchResultEntity.goods_id)) != null) {
                imageSearchResultEntity.setPriceType(priceInfo.getPriceType());
                imageSearchResultEntity.setPriceInfo(priceInfo.getPriceInfo());
                imageSearchResultEntity.d(1);
                imageSearchResultEntity.setPricePrefix(priceInfo.getPricePrefix());
                notifyItemChanged(i);
            }
        }
    }

    public boolean l(boolean z, int i) {
        int i2;
        if (z) {
            i2 = i + 1;
        } else {
            i2 = i - 1;
        }
        if (!m(i2)) {
            return false;
        }
        int itemViewType = getItemViewType(i2);
        return itemViewType == 100 || itemViewType == 101 || itemViewType == 103;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            switch (i) {
                case 101:
                    return com.xunmeng.pinduoduo.image_search.d.g.b(this.t, viewGroup, this.w);
                case 102:
                    return com.xunmeng.pinduoduo.image_search.d.a.c(this.t, viewGroup);
                case 103:
                    return com.xunmeng.pinduoduo.image_search.d.f.b(this.t, this.w);
                default:
                    return null;
            }
        }
        return com.xunmeng.pinduoduo.image_search.d.h.a(this.t, viewGroup, DoubleHolderDefaultHelper.b);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.b = null;
        super.onDetachedFromRecyclerView(recyclerView);
    }

    private void B() {
        BaseFragment baseFragment = this.s.get();
        if (baseFragment != null && (baseFragment instanceof ImageSearchResultTabFragment)) {
            ImageSearchResultTabFragment imageSearchResultTabFragment = (ImageSearchResultTabFragment) baseFragment;
            if (!imageSearchResultTabFragment.l()) {
                imageSearchResultTabFragment.k();
                return;
            }
            HashSet hashSet = new HashSet();
            for (int i = 0; i < l.u(this.v); i++) {
                ImageSearchResultEntity imageSearchResultEntity = (ImageSearchResultEntity) l.y(this.v, i);
                if (imageSearchResultEntity != null) {
                    hashSet.add(imageSearchResultEntity.goods_id);
                }
            }
            if (hashSet.size() == 0) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("merchant_tag", 41017);
                jSONObject.put("goods_id_list", new JSONArray((Collection) hashSet));
                jSONObject.put("exclude_min_price_enable", this.u.y());
                jSONObject.put("price_str_support_type", new JSONArray().put(1));
                this.x.d(baseFragment.getTag(), jSONObject);
            } catch (Exception e) {
                PLog.logI("PDD.ImageSearchResultAdapter", l.s(e), "0");
            }
        }
    }

    public List<String> d(List<ImageSearchResultEntity.SearchPropTag> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                ImageSearchResultEntity.SearchPropTag searchPropTag = (ImageSearchResultEntity.SearchPropTag) V.next();
                if (searchPropTag != null && !TextUtils.isEmpty(searchPropTag.getText())) {
                    arrayList.add(searchPropTag.getText());
                }
            }
        }
        return arrayList;
    }

    public boolean e() {
        return this.v.isEmpty();
    }

    public void f(j jVar) {
        this.u.w();
        this.u = jVar;
        jVar.v(this);
        this.v = jVar.d();
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                int b = p.b((Integer) V.next());
                int itemViewType = getItemViewType(b);
                if (itemViewType != 1) {
                    if (itemViewType == 101 || itemViewType == 103) {
                        arrayList.add(new com.xunmeng.pinduoduo.image_search.g.b(this.u.p(), this.u.t().K()));
                    }
                } else {
                    int dataPosition = getDataPosition(b);
                    Goods g = g(dataPosition);
                    if (g != null && !TextUtils.isEmpty(g.getGoodsId())) {
                        com.xunmeng.pinduoduo.app_search_common.f.b bVar = new com.xunmeng.pinduoduo.app_search_common.f.b(g, dataPosition, this.u.p());
                        bVar.d = m.a(this.b, b);
                        arrayList.add(bVar);
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    public Goods g(int i) {
        if (i >= 0 && i < l.u(this.v)) {
            return (Goods) l.y(this.v, i);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getDataPosition(int i) {
        return this.u.g(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.u.r();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.u.s(i);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.price_info.a
    public void i(SearchPriceInfo searchPriceInfo) {
        BaseFragment baseFragment = this.s.get();
        if (baseFragment == null || !baseFragment.isAdded()) {
            return;
        }
        Map<String, PriceInfo> priceInfoMap = searchPriceInfo.getPriceInfoMap();
        if (l.M(priceInfoMap) > 0) {
            C(priceInfoMap);
        } else if (baseFragment instanceof ImageSearchResultTabFragment) {
            ((ImageSearchResultTabFragment) baseFragment).k();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.price_info.a
    public void j(int i) {
        BaseFragment baseFragment = this.s.get();
        if (baseFragment != null && baseFragment.isAdded() && (baseFragment instanceof ImageSearchResultTabFragment)) {
            ((ImageSearchResultTabFragment) baseFragment).k();
        }
    }

    @Override // com.xunmeng.pinduoduo.image_search.j.j.a
    public void k(List<ImageSearchResultEntity> list, final boolean z, final int i, final int i2) {
        Logger.logI("PDD.ImageSearchResultAdapter", "onSearchResultListChanged isAdd=" + z + " start=" + i + " itemCount=" + i2, "0");
        if (z) {
            if (i2 != 0) {
                notifyItemRangeInserted(i, i2);
            }
        } else {
            notifyDataSetChanged();
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.scrollToPosition(0);
            }
        }
        BaseFragment baseFragment = this.s.get();
        if (baseFragment != null && i2 > 0) {
            com.xunmeng.pinduoduo.common.c.a.b(baseFragment, list, new a.b(this, z, i, i2) { // from class: com.xunmeng.pinduoduo.image_search.a.h

                /* renamed from: a  reason: collision with root package name */
                private final g f16410a;
                private final boolean b;
                private final int c;
                private final int d;

                @Override // com.xunmeng.pinduoduo.common.c.a.b
                public void g(List list2) {
                    this.f16410a.r(this.b, this.c, this.d, list2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16410a = this;
                    this.b = z;
                    this.c = i;
                    this.d = i2;
                }
            }, com.xunmeng.pinduoduo.t.a.p());
        }
    }

    public boolean m(int i) {
        if (i >= 0 && i < getItemCount()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        A(viewHolder.itemView, o(i));
        if (viewHolder instanceof com.xunmeng.pinduoduo.image_search.d.d) {
            int dataPosition = getDataPosition(i);
            if (dataPosition >= 0 && dataPosition < l.u(this.v)) {
                com.xunmeng.pinduoduo.image_search.d.h.b(viewHolder, dataPosition, this.v, (ImageSearchResultEntity) l.y(this.v, dataPosition), this, i, n(i), this.t, this.u.z());
                viewHolder.itemView.setOnClickListener(this.y);
                viewHolder.itemView.setTag(Integer.valueOf(i));
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.image_search.d.g) {
            ((com.xunmeng.pinduoduo.image_search.d.g) viewHolder).a(this.u.t());
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.image_search.d.f) {
            ((com.xunmeng.pinduoduo.image_search.d.f) viewHolder).a(this.u.t());
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.image_search.d.a) {
            ((com.xunmeng.pinduoduo.image_search.d.a) viewHolder).b(this.u.t());
        }
    }

    public void p() {
        if (this.z == null) {
            BottomRecPriceInfoTitan bottomRecPriceInfoTitan = new BottomRecPriceInfoTitan(this);
            this.z = bottomRecPriceInfoTitan;
            bottomRecPriceInfoTitan.d();
        }
    }

    public void q() {
        BottomRecPriceInfoTitan bottomRecPriceInfoTitan = this.z;
        if (bottomRecPriceInfoTitan != null) {
            bottomRecPriceInfoTitan.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(boolean z, int i, int i2, List list) {
        PLog.logI("PDD.ImageSearchResultAdapter", "requestNearby isAdd=" + z + " start=" + i + " itemCount=" + i2, "0");
        if (z) {
            notifyItemRangeChanged(i, i2);
        } else {
            notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.app_search_common.f.b) {
                    com.xunmeng.pinduoduo.image_search.g.a.a(this.f16408a, (com.xunmeng.pinduoduo.app_search_common.f.b) trackable);
                } else if (trackable instanceof com.xunmeng.pinduoduo.app_search_common.f.a) {
                    ((com.xunmeng.pinduoduo.app_search_common.f.a) trackable).a(this.f16408a);
                }
            }
        }
    }

    public g(RecyclerView recyclerView, BaseFragment baseFragment, j jVar) {
        this.b = recyclerView;
        this.f16408a = baseFragment.getContext();
        this.s = new WeakReference<>(baseFragment);
        this.u = jVar;
        this.t = LayoutInflater.from(this.f16408a);
        this.v = jVar.d();
        this.hasMorePage = true;
        this.x = new com.xunmeng.pinduoduo.app_search_common.price_info.b(this);
    }

    private void A(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) layoutParams).c(z);
        }
    }

    public boolean n(int i) {
        if (o(i)) {
            return true;
        }
        getDataPosition(i);
        if ((i - (this.u.t().M() ? 1 : 0)) % 2 == 0) {
            return true;
        }
        return false;
    }

    public boolean o(int i) {
        int itemViewType = getItemViewType(i);
        if (itemViewType != 9998) {
            switch (itemViewType) {
                case 101:
                case 102:
                case 103:
                    return true;
                default:
                    return false;
            }
        }
        return true;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.b = recyclerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @Override // android.support.v7.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(android.support.v7.widget.RecyclerView.ViewHolder r6, int r7, java.util.List<java.lang.Object> r8) {
        /*
            r5 = this;
            boolean r0 = r8.isEmpty()
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L47
            java.lang.Object r0 = com.xunmeng.pinduoduo.aop_defensor.l.y(r8, r2)
            int r3 = r5.getDataPosition(r7)
            if (r3 < 0) goto L46
            java.util.List<com.xunmeng.pinduoduo.image_search.entity.ImageSearchResultEntity> r4 = r5.v
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.u(r4)
            if (r3 < r4) goto L1b
            goto L46
        L1b:
            java.util.List<com.xunmeng.pinduoduo.image_search.entity.ImageSearchResultEntity> r4 = r5.v
            java.lang.Object r3 = com.xunmeng.pinduoduo.aop_defensor.l.y(r4, r3)
            com.xunmeng.pinduoduo.image_search.entity.ImageSearchResultEntity r3 = (com.xunmeng.pinduoduo.image_search.entity.ImageSearchResultEntity) r3
            boolean r4 = r6 instanceof com.xunmeng.pinduoduo.image_search.d.d
            if (r4 == 0) goto L47
            boolean r4 = r0 instanceof java.lang.Integer
            if (r4 == 0) goto L47
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = com.xunmeng.pinduoduo.aop_defensor.p.b(r0)
            r4 = 131072(0x20000, float:1.83671E-40)
            if (r0 == r4) goto L36
            goto L47
        L36:
            r0 = r6
            com.xunmeng.android_ui.j r0 = (com.xunmeng.android_ui.j) r0
            if (r3 == 0) goto L42
            boolean r3 = r3.a()
            if (r3 == 0) goto L42
            r2 = 1
        L42:
            r0.setTitleBrowsed(r2)
            goto L48
        L46:
            return
        L47:
            r1 = 0
        L48:
            if (r1 != 0) goto L4d
            super.onBindViewHolder(r6, r7, r8)
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.image_search.a.g.onBindViewHolder(android.support.v7.widget.RecyclerView$ViewHolder, int, java.util.List):void");
    }

    public void h(com.xunmeng.pinduoduo.app_search_common.d.g gVar) {
        this.w = gVar;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    @Override // com.xunmeng.android_ui.smart_list.interfacecs.BottomRecTitanPushListener
    public void priceInfoChangeListener() {
        B();
    }
}
