package com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments;

import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_favorite_mall.c.aa;
import com.xunmeng.pinduoduo.app_favorite_mall.c.z;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.tabs.BestGoodsResult;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.interfaces.FavoriteService;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends BaseLoadingListAdapter implements ITrack {
    private com.xunmeng.pinduoduo.app_favorite_mall.b.e A;
    private boolean B;
    private boolean C;
    private String D;

    /* renamed from: a  reason: collision with root package name */
    public Set<String> f7440a;
    public PDDFragment b;
    public List<com.xunmeng.pinduoduo.app_favorite_mall.entity.c> c = new ArrayList();
    public List<FavoriteMallInfo> d = new ArrayList();
    public ItemFlex e = new ItemFlex();
    public ItemFlex f = new ItemFlex();
    public boolean g = false;
    public FavoriteService h;
    public String i;
    public String j;
    public String k;
    private ProductListView x;
    private int y;
    private LayoutInflater z;

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            if (i != 7) {
                                return null;
                            }
                            return com.xunmeng.pinduoduo.app_favorite_mall.tabs.a.e.a(this.z, viewGroup);
                        }
                        return com.xunmeng.pinduoduo.app_favorite_mall.tabs.a.c.a(this.z, viewGroup);
                    }
                    return z.a(this.z, viewGroup);
                }
                return com.xunmeng.pinduoduo.app_favorite_mall.tabs.a.b.b(this.z, viewGroup, this.y);
            }
            return aa.b(this.z, viewGroup, this.x, this.b, true);
        }
        return com.xunmeng.pinduoduo.app_favorite_mall.tabs.a.d.f(this.z, viewGroup);
    }

    public void s(List<FavoriteMallInfo> list, boolean z) {
        if (z) {
            this.g = true;
        }
        if (list != null) {
            if (z) {
                this.d.clear();
            }
            int itemCount = getItemCount() - 1;
            CollectionUtils.removeDuplicate(list);
            CollectionUtils.removeDuplicate(this.d, list);
            this.d.addAll(list);
            if (z) {
                notifyDataSetChanged();
            } else if (l.u(list) > 0) {
                notifyItemRangeInserted(itemCount, l.u(list));
                notifyItemChanged(getItemCount() - 1);
            }
        }
    }

    public void t(List<com.xunmeng.pinduoduo.app_favorite_mall.entity.c> list, boolean z) {
        if (z) {
            this.g = true;
        }
        if (list != null) {
            if (z) {
                this.c.clear();
                this.d.clear();
            }
            int itemCount = getItemCount() - 1;
            CollectionUtils.removeDuplicate(list);
            CollectionUtils.removeDuplicate(this.c, list);
            this.c.addAll(list);
            if (z) {
                notifyDataSetChanged();
            } else if (l.u(list) > 0) {
                notifyItemRangeInserted(itemCount, l.u(list));
                notifyItemRangeChanged(itemCount, l.u(list));
            }
        }
    }

    private int E() {
        return this.f.getPositionStart(3);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                int b = p.b((Integer) V.next());
                int itemViewType = getItemViewType(b);
                if (itemViewType != 1) {
                    if (itemViewType != 7) {
                        if (itemViewType != 3) {
                            if (itemViewType == 4) {
                                arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.tabs.b.a(this.b.getContext(), this.y));
                            }
                        } else {
                            int i = this.y;
                            if (i != 2 && i != 1) {
                                if (i == 3) {
                                    arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.tabs.b.d(this.y, this.b.getContext(), (FavoriteMallInfo) l.y(this.d, b), b, this.b.getListId()));
                                }
                            } else {
                                ItemFlex itemFlex = this.f;
                                int positionStart = b - itemFlex.getPositionStart(itemFlex.getItemViewType(b));
                                arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.tabs.b.d(this.y, this.b.getContext(), (FavoriteMallInfo) l.y(this.d, positionStart), positionStart, this.b.getListId()));
                            }
                        }
                    } else {
                        arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.tabs.b.b(this.b.getContext(), this.y, this.b.getListId()));
                    }
                } else {
                    ItemFlex itemFlex2 = this.f;
                    int positionStart2 = b - itemFlex2.getPositionStart(itemFlex2.getItemViewType(b));
                    arrayList.add(new com.xunmeng.pinduoduo.app_favorite_mall.tabs.b.c(this.b.getContext(), (com.xunmeng.pinduoduo.app_favorite_mall.entity.c) l.y(this.c, positionStart2), this.y, positionStart2));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i = this.y;
        if (i != 2 && i != 1) {
            if (i == 3) {
                return this.e.getCount();
            }
            return 0;
        }
        return this.f.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.y == 3) {
            return this.e.getItemViewType(i);
        }
        return this.f.getItemViewType(i);
    }

    public void l(int i) {
        if (i >= 0 && i < getItemCount()) {
            notifyItemChanged(i, new a());
        }
    }

    public boolean m() {
        if (l.u(this.d) <= 0 && l.u(this.c) <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.tabs.a.d) {
            ItemFlex itemFlex = this.f;
            int positionStart = i - itemFlex.getPositionStart(itemFlex.getItemViewType(i));
            if (positionStart >= 0 && positionStart < l.u(this.c)) {
                ((com.xunmeng.pinduoduo.app_favorite_mall.tabs.a.d) viewHolder).g((com.xunmeng.pinduoduo.app_favorite_mall.entity.c) l.y(this.c, positionStart), this.y, positionStart);
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.tabs.a.a) {
            ItemFlex itemFlex2 = this.f;
            int positionStart2 = i - itemFlex2.getPositionStart(itemFlex2.getItemViewType(i));
            if (positionStart2 >= 0 && positionStart2 < l.u(this.c)) {
                ((com.xunmeng.pinduoduo.app_favorite_mall.tabs.a.a) viewHolder).a((com.xunmeng.pinduoduo.app_favorite_mall.entity.c) l.y(this.c, positionStart2));
            }
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.tabs.a.b) {
            F(viewHolder.itemView);
            ((com.xunmeng.pinduoduo.app_favorite_mall.tabs.a.b) viewHolder).c(this.b, this.D, this.y);
        } else if (viewHolder instanceof z) {
            F(viewHolder.itemView);
            ((z) viewHolder).bindData(this.i);
        } else if (viewHolder instanceof aa) {
            F(viewHolder.itemView);
            int i2 = this.y;
            if (i2 != 2 && i2 != 1) {
                if (i2 == 3) {
                    ((aa) viewHolder).e((FavoriteMallInfo) l.y(this.d, i), this.A, this.f7440a, null, this.y, i);
                    return;
                }
                return;
            }
            ItemFlex itemFlex3 = this.f;
            int positionStart3 = i - itemFlex3.getPositionStart(itemFlex3.getItemViewType(i));
            ((aa) viewHolder).e((FavoriteMallInfo) l.y(this.d, positionStart3), this.A, this.f7440a, null, this.y, positionStart3);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.tabs.a.c) {
            F(viewHolder.itemView);
            ((com.xunmeng.pinduoduo.app_favorite_mall.tabs.a.c) viewHolder).b(this.j);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.tabs.a.e) {
            F(viewHolder.itemView);
            ((com.xunmeng.pinduoduo.app_favorite_mall.tabs.a.e) viewHolder).b(this.k);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        if ((viewHolder instanceof aa) && !list.isEmpty() && (l.y(list, 0) instanceof a)) {
            ((aa) viewHolder).h();
        } else {
            super.onBindViewHolder(viewHolder, i, list);
        }
    }

    public FavoriteMallInfo p(int i) {
        int i2 = this.y;
        if (i2 != 2 && i2 != 1) {
            if (i2 == 3 && i < l.u(this.d) && i >= 0) {
                return (FavoriteMallInfo) l.y(this.d, i);
            }
            return null;
        }
        ItemFlex itemFlex = this.f;
        int positionStart = i - itemFlex.getPositionStart(itemFlex.getItemViewType(i));
        if (positionStart < l.u(this.d) && positionStart >= 0) {
            return (FavoriteMallInfo) l.y(this.d, positionStart);
        }
        return null;
    }

    public e(ProductListView productListView, DynamicFragment dynamicFragment, int i, Set<String> set) {
        this.e.add(4, new ICondition() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments.e.1
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (e.this.g && l.u(e.this.d) == 0) {
                    return true;
                }
                return false;
            }
        });
        this.e.add(3, new ItemFlex.b() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments.e.6
            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return l.u(e.this.d);
            }
        });
        this.e.add(9998, new ICondition() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments.e.7
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (l.u(e.this.d) > 0 && e.this.g) {
                    return true;
                }
                return false;
            }
        });
        this.f.add(6, new ItemFlex.b() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments.e.8
            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                if (e.this.g && !TextUtils.isEmpty(e.this.j) && l.u(e.this.c) > 0) {
                    return 1;
                }
                return 0;
            }
        });
        this.f.add(1, new ItemFlex.b() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments.e.9
            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return l.u(e.this.c);
            }
        });
        this.f.add(7, new ItemFlex.b() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments.e.10
            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                if (!TextUtils.isEmpty(e.this.k) && l.u(e.this.c) > 0 && !e.this.u()) {
                    return 1;
                }
                return 0;
            }
        });
        this.f.add(4, new ICondition() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments.e.11
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (e.this.g && l.u(e.this.c) == 0) {
                    return true;
                }
                return false;
            }
        });
        this.f.add(5, new ICondition() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments.e.2
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (e.this.g && !TextUtils.isEmpty(e.this.i) && !e.this.u() && l.u(e.this.d) > 0) {
                    return true;
                }
                return false;
            }
        });
        this.f.add(3, new ItemFlex.b() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments.e.3
            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                if (e.this.g && !e.this.u()) {
                    return l.u(e.this.d);
                }
                return 0;
            }
        });
        this.f.add(9998, new ICondition() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments.e.4
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (e.this.g && (e.this.u() || e.this.q())) {
                    return true;
                }
                return false;
            }
        });
        this.A = new com.xunmeng.pinduoduo.app_favorite_mall.b.e() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.tabs.fragments.e.5
            @Override // com.xunmeng.pinduoduo.app_favorite_mall.b.e
            public void b(int i2, ICommonCallBack iCommonCallBack) {
                if (e.this.h != null) {
                    FavoriteMallInfo p = e.this.p(i2);
                    if (p != null) {
                        HashMap hashMap = new HashMap();
                        l.I(hashMap, "like_from", String.valueOf(100601));
                        e.this.h.put(e.this.b.requestTag(), 1, p.getPublisherId(), iCommonCallBack, hashMap);
                        return;
                    }
                    PLog.logE(com.pushsdk.a.d, "\u0005\u000724Q", "0");
                }
            }

            @Override // com.xunmeng.pinduoduo.app_favorite_mall.b.e
            public void c(int i2, ICommonCallBack iCommonCallBack) {
                if (e.this.h != null) {
                    FavoriteMallInfo p = e.this.p(i2);
                    if (p != null) {
                        HashMap hashMap = new HashMap();
                        l.I(hashMap, "like_from", String.valueOf(100601));
                        e.this.h.cancel(e.this.b.requestTag(), 1, p.getPublisherId(), iCommonCallBack, hashMap);
                        return;
                    }
                    PLog.logE(com.pushsdk.a.d, "\u0005\u000725h", "0");
                }
            }

            @Override // com.xunmeng.pinduoduo.app_favorite_mall.b.e
            public void d(int i2, boolean z) {
                FavoriteMallInfo p;
                if (e.this.b.isAdded() && (p = e.this.p(i2)) != null && !TextUtils.isEmpty(p.getPublisherId())) {
                    if (z) {
                        ToastUtil.showCustomToast(ImString.getString((int) R.string.app_favorite_mall_collect_success_4880));
                        e.this.f7440a.add(p.getPublisherId());
                        Message0 message0 = new Message0(BotMessageConstants.FAVORITE_CHANED);
                        message0.put("type", Integer.valueOf(com.xunmeng.pinduoduo.favorite.a.c.f(1, -1)));
                        message0.put("mall_id", p.getPublisherId());
                        MessageCenter.getInstance().send(message0);
                        return;
                    }
                    e.this.f7440a.remove(p.getPublisherId());
                    e.this.l(i2);
                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_favorite_mall_collect_failure_4880));
                }
            }

            @Override // com.xunmeng.pinduoduo.app_favorite_mall.b.e
            public void e(int i2, boolean z) {
                FavoriteMallInfo p;
                if (e.this.b.isAdded() && (p = e.this.p(i2)) != null && !TextUtils.isEmpty(p.getPublisherId())) {
                    if (z) {
                        e.this.f7440a.remove(p.getPublisherId());
                        ToastUtil.showCustomToast(ImString.getString((int) R.string.app_favorite_mall_cancel_collect_4880));
                        return;
                    }
                    e.this.f7440a.add(p.getPublisherId());
                    e.this.l(i2);
                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_favorite_mall_cancel_collect_failure_4880));
                }
            }
        };
        this.B = false;
        this.C = true;
        this.x = productListView;
        this.b = dynamicFragment;
        this.y = i;
        this.z = LayoutInflater.from(dynamicFragment.getContext());
        if (this.h == null) {
            this.h = (FavoriteService) Router.build("route_module_service_favorite").getModuleService(FavoriteService.class);
        }
        this.f7440a = set;
    }

    private void F(View view) {
        if (view.getLayoutParams() instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) view.getLayoutParams()).c(true);
        }
    }

    public void n(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator V = l.V(this.d);
        boolean z = false;
        int i = 0;
        while (true) {
            if (!V.hasNext()) {
                break;
            }
            FavoriteMallInfo favoriteMallInfo = (FavoriteMallInfo) V.next();
            if (favoriteMallInfo != null && l.R(str, favoriteMallInfo.getPublisherId())) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            int i2 = this.y;
            if (i2 != 2 && i2 != 1) {
                if (i2 == 3) {
                    l(i);
                    return;
                }
                return;
            }
            l(i + E());
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable != null) {
                trackable.track();
            }
        }
    }

    public void w(BestGoodsResult bestGoodsResult) {
        this.i = bestGoodsResult.getSectionTitle();
        this.j = bestGoodsResult.getHeadContent();
        this.k = bestGoodsResult.getNoMoreContent();
        this.D = bestGoodsResult.getNoContent();
    }

    public void o(String str) {
        this.i = str;
    }

    public void r(boolean z) {
        this.B = z;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public void v(boolean z) {
        this.C = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        private a() {
        }
    }

    public boolean q() {
        return this.B;
    }

    public boolean u() {
        return this.C;
    }
}
