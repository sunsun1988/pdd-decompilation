package com.xunmeng.pinduoduo.search.search_mall;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.graphics.Rect;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.app_search_common.price_info.SearchPriceInfo;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.search.common_mall.ui_tag.MallHeaderTagManager;
import com.xunmeng.pinduoduo.search.holder.q;
import com.xunmeng.pinduoduo.search.search_mall.f;
import com.xunmeng.pinduoduo.search.search_mall.j;
import com.xunmeng.pinduoduo.search.sort.p;
import com.xunmeng.pinduoduo.search.widgets.AnchorView;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.ListIdProvider;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.util.x;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends BaseLoadingListAdapter implements com.xunmeng.pinduoduo.app_search_common.price_info.a, com.xunmeng.pinduoduo.search.k.a, ITrack {
    private static final int q = ScreenUtil.getDisplayWidth();
    private com.xunmeng.pinduoduo.search.search_mall.b.f B;
    private View.OnLayoutChangeListener C;
    private p D;
    private String E;
    private b H;
    private AnchorView I;
    private f.d J;
    private com.xunmeng.pinduoduo.app_search_common.price_info.b K;
    private List<com.xunmeng.pinduoduo.app_search_common.filter.entity.e> L;

    /* renamed from: a  reason: collision with root package name */
    public int f20419a;
    private Context r;
    private LayoutInflater s;
    private ListIdProvider t;
    private MallHeaderTagManager v;
    private com.xunmeng.pinduoduo.search.viewmodel.a x;
    private RecyclerView y;
    private final WeakReference<PDDFragment> z;
    private RecyclerView.j u = new RecyclerView.j();
    private final List<a> w = new ArrayList();
    private boolean A = false;
    private final com.xunmeng.pinduoduo.app_dynamic_view.c.a G = new com.xunmeng.pinduoduo.app_dynamic_view.c.a(40000, 100);
    private RecyclerView.ItemDecoration M = new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.search.search_mall.e.1
        @Override // android.support.v7.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            RecyclerView.ViewHolder findContainingViewHolder = recyclerView.findContainingViewHolder(view);
            if (findContainingViewHolder == null) {
                return;
            }
            if (findContainingViewHolder.getAdapterPosition() == 0) {
                rect.top = e.this.f20419a;
            } else if (findContainingViewHolder instanceof f) {
                f fVar = (f) findContainingViewHolder;
                if (e.this.e(findContainingViewHolder.getAdapterPosition()) != 0 && fVar.e()) {
                    rect.top = com.xunmeng.android_ui.a.a.j;
                }
            } else if (findContainingViewHolder instanceof b) {
                rect.top = com.xunmeng.android_ui.a.a.j;
            } else if (findContainingViewHolder instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b) {
                rect.top = com.xunmeng.android_ui.a.a.j;
            }
        }
    };

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String O = O();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
            int itemViewType = getItemViewType(b);
            int e = e(b);
            a P = P(e);
            if (itemViewType == 110) {
                if (P != null) {
                    arrayList.add(new i(P.h(), e, O));
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074LZ", "0");
                }
            } else if (itemViewType == 152) {
                arrayList.add(new com.xunmeng.pinduoduo.search.search_mall.b.e(this.L));
            } else if (itemViewType == 159) {
                arrayList.add(new com.xunmeng.pinduoduo.search.r.p(null));
            } else if (itemViewType >= 40000) {
                if (P != null) {
                    RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.y.findViewHolderForAdapterPosition(b);
                    if (findViewHolderForAdapterPosition != null) {
                        arrayList.add(new com.xunmeng.pinduoduo.app_dynamic_view.d.a(this.r, P.f(), ((com.xunmeng.pinduoduo.app_dynamic_view.f.b) findViewHolderForAdapterPosition).af(), null, e));
                    }
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074M0", "0");
                }
            }
        }
        return arrayList;
    }

    private boolean N() {
        if (this.w.isEmpty() && !this.loadingMore) {
            return true;
        }
        return false;
    }

    private String O() {
        ListIdProvider listIdProvider = this.t;
        if (listIdProvider != null) {
            return listIdProvider.getListId();
        }
        return null;
    }

    private a P(int i) {
        if (i >= 0 && i < l.u(this.w)) {
            return (a) l.y(this.w, i);
        }
        return null;
    }

    private Object Q() {
        Context context = this.r;
        if (context instanceof BaseActivity) {
            return ((BaseActivity) context).requestTag();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.search.k.a
    public AnchorView F() {
        if (!this.x.ai() && this.x.J().z().c()) {
            return this.I;
        }
        return null;
    }

    public void b(List<a> list, boolean z) {
        if (list == null) {
            list = new ArrayList<>();
        }
        list.removeAll(Collections.singletonList(null));
        if (!z) {
            this.w.clear();
            this.w.addAll(list);
            notifyDataSetChanged();
        } else {
            CollectionUtils.removeDuplicate(this.w, list);
            this.w.addAll(list);
            notifyItemRangeInserted(getItemCount() - 1, l.u(list));
            notifyItemChanged(getItemCount() - 1);
        }
        setHasMorePage(!list.isEmpty());
        stopLoadingMore(true);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.w.isEmpty()) {
            return 1;
        }
        return l.u(this.w) + 3;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.price_info.a
    public void i(SearchPriceInfo searchPriceInfo) {
        j.a h;
        List<Goods> i;
        PriceInfo priceInfo;
        if (searchPriceInfo == null || !x.c(this.z.get())) {
            return;
        }
        Map<String, PriceInfo> priceInfoMap = searchPriceInfo.getPriceInfoMap();
        if (priceInfoMap.isEmpty()) {
            return;
        }
        Iterator V = l.V(this.w);
        while (V.hasNext()) {
            a aVar = (a) V.next();
            if (aVar != null && (h = aVar.h()) != null && (i = h.i()) != null && !i.isEmpty()) {
                Iterator V2 = l.V(i);
                while (V2.hasNext()) {
                    Goods goods = (Goods) V2.next();
                    if (goods != null && priceInfoMap.containsKey(goods.goods_id) && (priceInfo = (PriceInfo) l.h(priceInfoMap, goods.goods_id)) != null) {
                        goods.setPriceInfo(priceInfo.getPriceInfo());
                        goods.setPriceType(priceInfo.getPriceType());
                    }
                }
            }
        }
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.price_info.a
    public void j(int i) {
        Logger.logE("SearchGeneralMallAdapter", "failure is " + i, "0");
    }

    public boolean n() {
        if (this.f20419a != 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        boolean z;
        if (viewHolder instanceof f) {
            int e = e(i);
            f fVar = (f) viewHolder;
            MallHeaderTagManager mallHeaderTagManager = this.v;
            j.a h = ((a) l.y(this.w, e)).h();
            String O = O();
            if (e == l.u(this.w) - 1) {
                z = true;
            } else {
                z = false;
            }
            fVar.g(mallHeaderTagManager, h, O, z, e, this.E);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.search.search_mall.b.c) {
            ((com.xunmeng.pinduoduo.search.search_mall.b.c) viewHolder).bindData(this.L);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b) {
            DynamicViewEntity f = ((a) l.y(this.w, e(i))).f();
            int displayWidth = ScreenUtil.getDisplayWidth(this.r);
            String str2 = com.pushsdk.a.d;
            if (f != null) {
                str = f.getTemplateSn();
            } else {
                str = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.app_dynamic_view.e.a aVar = new com.xunmeng.pinduoduo.app_dynamic_view.e.a(displayWidth, 0);
            ILegoModuleService.Biz biz = ILegoModuleService.Biz.SEARCH;
            if (str != null) {
                str2 = str;
            }
            com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar = (com.xunmeng.pinduoduo.app_dynamic_view.f.b) viewHolder;
            bVar.v(displayWidth, com.xunmeng.pinduoduo.app_dynamic_view.e.d.g(f, aVar, biz, str2).b(), 0);
            bVar.x(getDataPosition(i));
            bVar.bindData(f);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.search.n.c) {
            ((com.xunmeng.pinduoduo.search.n.c) viewHolder).b(this.E);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.search.n.g) {
            ((com.xunmeng.pinduoduo.search.n.g) viewHolder).bindData(null);
        } else if (viewHolder instanceof SimpleHolder) {
            SimpleHolder simpleHolder = (SimpleHolder) viewHolder;
            TextView textView = (TextView) simpleHolder.findById(R.id.pdd_res_0x7f091b22);
            textView.setVisibility(0);
            simpleHolder.setText(R.id.pdd_res_0x7f091b22, ImString.format(R.string.app_search_mall_search_result_empty_hint, TextUtils.ellipsize(this.E, textView.getPaint(), q - textView.getPaint().measureText(ImString.get(R.string.app_search_mall_search_result_empty_hint)), TextUtils.TruncateAt.END).toString()));
        } else if (viewHolder instanceof b) {
            ((b) viewHolder).b();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof LoadingFooterHolder) {
            LoadingFooterHolder loadingFooterHolder = (LoadingFooterHolder) viewHolder;
            if (this.loadingFooterHolder == null) {
                this.loadingFooterHolder = loadingFooterHolder;
            }
            if (this.hasMorePage) {
                loadingFooterHolder.noMoreView.setVisibility(8);
                l.T(loadingFooterHolder.loadingView, 0);
                if (!this.A && l.u(this.w) > 4) {
                    Animation loadAnimation = AnimationUtils.loadAnimation(viewHolder.itemView.getContext(), R.anim.pdd_res_0x7f01002c);
                    if (loadingFooterHolder.loadingImage.getVisibility() != 0) {
                        l.U(loadingFooterHolder.loadingImage, 0);
                    }
                    loadingFooterHolder.loadingImage.startAnimation(loadAnimation);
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
            l.T(loadingFooterHolder.loadingView, 8);
            if (loadingFooterHolder.loadingImage.getAnimation() != null) {
                loadingFooterHolder.loadingImage.getAnimation().cancel();
            }
            loadingFooterHolder.noMoreView.setVisibility(0);
            loadingFooterHolder.setNoMoreViewText(ImString.get(R.string.app_search_result_no_more));
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i != 110) {
            if (i != 111) {
                if (i != 152) {
                    if (i != 159) {
                        if (i != 164) {
                            if (i != 165) {
                                if (i >= 40000) {
                                    return com.xunmeng.pinduoduo.app_dynamic_view.f.b.Z(this.s, viewGroup);
                                }
                                return null;
                            }
                            return com.xunmeng.pinduoduo.search.n.g.a(this.s, viewGroup);
                        }
                        return com.xunmeng.pinduoduo.search.n.c.a(this.s, viewGroup);
                    }
                    View inflate = this.s.inflate(R.layout.pdd_res_0x7f0c049e, viewGroup, false);
                    b bVar = new b(inflate, this.x);
                    this.H = bVar;
                    this.I = bVar.a();
                    View.OnLayoutChangeListener onLayoutChangeListener = this.C;
                    if (onLayoutChangeListener != null) {
                        inflate.addOnLayoutChangeListener(onLayoutChangeListener);
                    }
                    return this.H;
                }
                com.xunmeng.pinduoduo.search.search_mall.b.c a2 = com.xunmeng.pinduoduo.search.search_mall.b.c.a(this.s, viewGroup);
                a2.b(this.B);
                return a2;
            }
            return new SimpleHolder(this.s.inflate(R.layout.pdd_res_0x7f0c049d, viewGroup, false));
        }
        return f.f(this.s, viewGroup, this.u, this.y, this.z.get(), this.J);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateLoadingFooter(ViewGroup viewGroup) {
        this.loadingFooterHolder = q.a(this.s, viewGroup);
        return this.loadingFooterHolder;
    }

    public void p() {
        j.a h;
        List<Goods> i;
        JSONArray jSONArray = new JSONArray();
        Iterator V = l.V(new ArrayList(this.w));
        while (V.hasNext()) {
            a aVar = (a) V.next();
            if (aVar != null && (h = aVar.h()) != null && (i = h.i()) != null && !i.isEmpty()) {
                Iterator V2 = l.V(i);
                while (V2.hasNext()) {
                    Goods goods = (Goods) V2.next();
                    if (goods != null) {
                        jSONArray.put(goods.getGoodsId());
                    }
                }
            }
        }
        if (jSONArray.length() == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("merchant_tag", 41017);
            jSONObject.put("goods_id_list", jSONArray);
        } catch (Exception e) {
            Logger.e("SearchGeneralMallAdapter", e);
        }
        this.K.c(Q(), jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof i) {
                    i iVar = (i) trackable;
                    com.xunmeng.pinduoduo.search.r.c.l(this.r, (j.a) iVar.t, iVar.a());
                } else if (trackable instanceof com.xunmeng.pinduoduo.search.search_mall.b.e) {
                    ((com.xunmeng.pinduoduo.search.search_mall.b.e) trackable).a(this.r);
                } else if (trackable instanceof com.xunmeng.pinduoduo.app_dynamic_view.d.a) {
                    trackable.track();
                } else if (trackable instanceof com.xunmeng.pinduoduo.search.r.p) {
                    ((com.xunmeng.pinduoduo.search.r.p) trackable).a(this.r);
                }
            }
        }
    }

    public e(Context context, PDDFragment pDDFragment, RecyclerView recyclerView, com.xunmeng.pinduoduo.search.viewmodel.a aVar, int i) {
        this.f20419a = i;
        this.r = context;
        this.x = aVar;
        this.s = LayoutInflater.from(context);
        this.z = new WeakReference<>(pDDFragment);
        FragmentActivity activity = pDDFragment.getActivity();
        if (activity != null) {
            this.v = (MallHeaderTagManager) ViewModelProviders.of(activity).get(MallHeaderTagManager.class);
        }
        this.y = recyclerView;
        this.hasMorePage = true;
        this.loadingMore = true;
        this.K = new com.xunmeng.pinduoduo.app_search_common.price_info.b(this);
    }

    public void c(List<a> list, int i) {
        int i2;
        notifyItemChanged(i);
        if (list != null && i <= getItemCount()) {
            int e = e(i);
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                i2 = e + 1;
                if (i4 >= i2) {
                    break;
                }
                arrayList.add((a) l.y(this.w, i4));
                i4++;
            }
            arrayList.addAll(list);
            while (i2 < l.u(this.w)) {
                arrayList.add((a) l.y(this.w, i2));
                i3++;
                i2++;
            }
            this.w.clear();
            this.w.addAll(arrayList);
            notifyItemRangeInserted(i + 1, i3 + l.u(list));
            notifyItemChanged(getItemCount() - 1);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (N()) {
            return 111;
        }
        if (i == 0) {
            return 159;
        }
        if (i == 1) {
            return 152;
        }
        if (i < getItemCount() - 1) {
            a aVar = (a) l.y(this.w, e(i));
            if (aVar.e()) {
                return this.G.b(aVar.f());
            }
            if (aVar.a()) {
                return 164;
            }
            if (aVar.c()) {
                return 165;
            }
            return 110;
        }
        return 9998;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addItemDecoration(this.M);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        recyclerView.removeItemDecoration(this.M);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        p pVar = this.D;
        if (pVar != null && (viewHolder instanceof b)) {
            pVar.b(viewHolder.itemView);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        p pVar = this.D;
        if (pVar != null && (viewHolder instanceof b)) {
            pVar.c(viewHolder.itemView);
        }
    }

    public void d(ListIdProvider listIdProvider) {
        this.t = listIdProvider;
    }

    public int e(int i) {
        return i - 2;
    }

    public void f(String str) {
        this.E = str;
    }

    public void g(boolean z) {
        this.A = z;
    }

    public void h(f.d dVar) {
        this.J = dVar;
    }

    public void k(com.xunmeng.pinduoduo.search.search_mall.b.f fVar) {
        this.B = fVar;
    }

    public void l(View.OnLayoutChangeListener onLayoutChangeListener) {
        this.C = onLayoutChangeListener;
    }

    public void m(p pVar) {
        this.D = pVar;
    }

    public void o(List<com.xunmeng.pinduoduo.app_search_common.filter.entity.e> list) {
        this.L = list;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    @Override // com.xunmeng.pinduoduo.search.k.a
    public int Z() {
        return 0;
    }
}
