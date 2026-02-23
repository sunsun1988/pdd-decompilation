package com.xunmeng.pinduoduo.index.ui;

import android.content.Context;
import android.graphics.Rect;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.bumptech.glide.request.target.Target;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.android_ui.util.DoubleHolderDefaultHelper;
import com.xunmeng.basiccomponent.pnet.jni.struct.StQuicConfig;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_category.back.a;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.BackCommentTagEntity;
import com.xunmeng.pinduoduo.entity.DisplayedTagEntity;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.index.c.a;
import com.xunmeng.pinduoduo.index.entity.FirstCategoryApi;
import com.xunmeng.pinduoduo.index.entity.FirstCategoryOpt;
import com.xunmeng.pinduoduo.index.entity.HeaderContent;
import com.xunmeng.pinduoduo.index.ui.e;
import com.xunmeng.pinduoduo.index.ui.v;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.GoodsTrackable;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends com.xunmeng.pinduoduo.b.b implements com.xunmeng.pinduoduo.index.a.b.c, ITrack {
    private a.C0690a P;
    private Runnable Q;
    private com.xunmeng.pinduoduo.index.b.d R;
    private boolean S;
    private boolean T;
    private List<FirstCategoryOpt> U;
    private com.xunmeng.pinduoduo.index.entity.a V;
    private FirstCategoryApi W;
    private LayoutInflater X;
    private final List<Integer> Y;
    private int Z;
    private int aa;
    private com.xunmeng.pinduoduo.app_dynamic_view.c.a ab;
    private com.xunmeng.pinduoduo.app_dynamic_view.c.a ac;
    private com.xunmeng.android_ui.c.a.c ad;
    private int ae;
    private com.xunmeng.pinduoduo.app_base_category.back.a af;
    private Goods ag;
    private com.xunmeng.pinduoduo.app_dynamic_view.b.a ah;
    private com.xunmeng.pinduoduo.app_dynamic_view.b.a ai;
    private View.OnClickListener aj;
    private View.OnClickListener ak;
    private GlideUtils.Listener al;
    private View.OnClickListener am;
    private com.xunmeng.android_ui.b.c an;
    private com.xunmeng.android_ui.b.a ao;
    public FirstCategoryFragment i;
    public RecyclerView l;
    public r o;
    private boolean N = false;
    private String O = com.pushsdk.a.d;
    public int f = 9997;
    public int g = 0;
    public int h = 0;
    public List<Object> j = new ArrayList(0);
    public List<Pair<String, Object>> k = new ArrayList();
    public int m = ScreenUtil.dip2px(1.5f);
    public final Map<Integer, Integer> n = new HashMap(5);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.index.ui.e$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.app_dynamic_view.b.a {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
            if (e.this.i.isAdded() && bVar != null) {
                int y = bVar.y();
                if (y >= 0 && y < com.xunmeng.pinduoduo.aop_defensor.l.u(e.this.k)) {
                    int B = e.this.B(y);
                    int itemViewType = e.this.getItemViewType(B);
                    if (itemViewType >= 20000 && itemViewType < 30000) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(e.this.n, Integer.valueOf(B), 9997);
                        e.this.k.remove(y);
                        e.this.notifyItemChanged(B);
                        PLog.logI("PddHome.FirstCategoryAdapter", "mHeaderRenderCallBack, onFailed, lego itemRemove. adapterPosition = " + B + ", itemViewType = " + itemViewType, "0");
                    } else {
                        PLog.logE("PddHome.FirstCategoryAdapter", "mHeaderRenderCallBack, onFailed(), is not lego. adapterPosition = " + B + ", itemViewType = " + itemViewType, "0");
                        e.this.notifyDataSetChanged();
                    }
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00073Mf", "0");
                    return;
                }
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073M6", "0");
                e.this.notifyDataSetChanged();
                return;
            }
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073LN", "0");
        }

        @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.a
        public void b(int i, String str, Exception exc, final com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
            if (!com.xunmeng.pinduoduo.index.d.a.a()) {
                return;
            }
            ThreadPool.getInstance().uiTask(ThreadBiz.Home, "FirstCategoryAdapter#mHeaderRenderCallBack", new Runnable(this, bVar) { // from class: com.xunmeng.pinduoduo.index.ui.l

                /* renamed from: a  reason: collision with root package name */
                private final e.AnonymousClass1 f16702a;
                private final com.xunmeng.pinduoduo.app_dynamic_view.f.b b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16702a.c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16702a = this;
                    this.b = bVar;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.a
        public void d(View view, com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
            com.xunmeng.pinduoduo.app_dynamic_view.b.b.a(this, view, bVar);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.index.ui.e$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.app_dynamic_view.b.a {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
            if (e.this.i.isAdded() && bVar != null) {
                int y = bVar.y();
                if (y >= 0 && y < com.xunmeng.pinduoduo.aop_defensor.l.u(e.this.j)) {
                    int z = e.this.z(y);
                    int itemViewType = e.this.getItemViewType(z);
                    if (itemViewType >= 30000) {
                        e.this.j.remove(y);
                        e.this.notifyItemRemoved(z);
                        PLog.logI("PddHome.FirstCategoryAdapter", "mGoodsRenderCallBack, onFailed, lego itemRemove. adapterPosition = " + z + ", itemViewType = " + itemViewType, "0");
                        PLog.logE(com.pushsdk.a.d, "\u0005\u00073Ma", "0");
                        return;
                    }
                    PLog.logE("PddHome.FirstCategoryAdapter", "mGoodsRenderCallBack, onFailed(), is not lego. adapterPosition = " + z + ", itemViewType = " + itemViewType, "0");
                    e.this.s(true);
                    return;
                }
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073LJ", "0");
                e.this.s(true);
                return;
            }
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073LI", "0");
        }

        @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.a
        public void b(int i, String str, Exception exc, final com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
            if (!com.xunmeng.pinduoduo.index.d.a.a()) {
                return;
            }
            ThreadPool.getInstance().uiTask(ThreadBiz.Home, "FirstCategoryAdapter#mGoodsRenderCallBack", new Runnable(this, bVar) { // from class: com.xunmeng.pinduoduo.index.ui.m

                /* renamed from: a  reason: collision with root package name */
                private final e.AnonymousClass2 f16703a;
                private final com.xunmeng.pinduoduo.app_dynamic_view.f.b b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16703a.c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16703a = this;
                    this.b = bVar;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.a
        public void d(View view, com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
            com.xunmeng.pinduoduo.app_dynamic_view.b.b.a(this, view, bVar);
        }
    }

    private int ap(Goods goods) {
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j); i++) {
            if ((com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i) instanceof Goods) && goods.equals(com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i))) {
                return i;
            }
        }
        return -1;
    }

    public int A(int i) {
        if (i < 4 || i >= this.Z) {
            PLog.logE("PddHome.FirstCategoryAdapter", "getHeaderListPosition(), check position is valid. position = " + i + ", headerCount = " + this.Z, "0");
        }
        return i - 4;
    }

    public void G(Map<String, PriceInfo> map) {
        PriceInfo priceInfo;
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j); i++) {
            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i);
            if (y instanceof com.xunmeng.pinduoduo.app_base_category.entity.a) {
                com.xunmeng.pinduoduo.app_base_category.entity.a aVar = (com.xunmeng.pinduoduo.app_base_category.entity.a) y;
                if (map.containsKey(aVar.goods_id) && (priceInfo = (PriceInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, aVar.goods_id)) != null) {
                    aVar.setPricePrefix(priceInfo.getPricePrefix());
                    aVar.setPriceType(priceInfo.getPriceType());
                    aVar.setPriceInfo(priceInfo.getPriceInfo());
                    notifyItemChanged(z(i));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H() {
        notifyItemChanged(2);
    }

    @Override // com.xunmeng.pinduoduo.index.a.b.c
    public String b(int i) {
        if (i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.j)) {
            return null;
        }
        Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, i);
        String str = y instanceof Goods ? ((Goods) y).goods_id : null;
        if (y instanceof DynamicViewEntity) {
            return com.xunmeng.pinduoduo.basekit.util.l.i(((DynamicViewEntity) y).getData(), "feeds_id");
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aq */
    public void M(Goods goods) {
        int ap;
        Goods goods2 = this.ag;
        if (goods2 != null && (ap = ap(goods2)) >= 0) {
            this.ag.setDisplayedTagEntity(DisplayedTagEntity.getBuilder().setDisplayedTagType(0).setSwitchDisplayedTagTypeAnim(0).build());
            BackCommentTagEntity backCommentTagEntity = this.ag.getBackCommentTagEntity();
            if (backCommentTagEntity != null) {
                backCommentTagEntity.setShowingBackCommentTag(false);
            }
            notifyItemChanged(z(ap));
        }
        this.ag = goods;
    }

    private List<Object> ar(List<Object> list) {
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Object next = V.next();
            if (!(next instanceof DynamicViewEntity) || !com.xunmeng.pinduoduo.home.base.util.i.b((DynamicViewEntity) next)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    private void at() {
        this.Y.add(3);
        this.Y.add(4);
        this.Y.add(5);
    }

    public boolean F() {
        int i = s.i(this.l);
        if (i != -1 && getItemViewType(i) == 9998) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ com.xunmeng.pinduoduo.app_base_category.entity.a K(Integer num) {
        if (num != null && com.xunmeng.pinduoduo.aop_defensor.p.b(num) >= 0 && com.xunmeng.pinduoduo.aop_defensor.p.b(num) < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j)) {
            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, com.xunmeng.pinduoduo.aop_defensor.p.b(num));
            if (y instanceof com.xunmeng.pinduoduo.app_base_category.entity.a) {
                return (com.xunmeng.pinduoduo.app_base_category.entity.a) y;
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void L(Integer num) {
        if (num != null) {
            notifyItemChanged(z(com.xunmeng.pinduoduo.aop_defensor.p.b(num)));
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            String listId = this.i.getListId();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                int itemViewType = getItemViewType(b);
                if (itemViewType == this.f) {
                    a.C0690a c0690a = this.P;
                    if (c0690a != null && c0690a.f16670a != null) {
                        DynamicViewEntity dynamicViewEntity = this.P.f16670a;
                        RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.l.findViewHolderForAdapterPosition(b);
                        if (findViewHolderForAdapterPosition instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b) {
                            arrayList.add(new com.xunmeng.pinduoduo.app_dynamic_view.d.a(this.l.getContext(), dynamicViewEntity, ((com.xunmeng.pinduoduo.app_dynamic_view.f.b) findViewHolderForAdapterPosition).af(), null, -1, listId));
                        }
                    }
                } else {
                    boolean z2 = false;
                    if (itemViewType >= 20000) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (itemViewType < 30000) {
                        z2 = true;
                    }
                    if (z & z2) {
                        int A = A(b);
                        if (A >= 0 && A < com.xunmeng.pinduoduo.aop_defensor.l.u(this.k)) {
                            Object obj = ((Pair) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, A)).second;
                            if (obj instanceof DynamicViewEntity) {
                                DynamicViewEntity dynamicViewEntity2 = (DynamicViewEntity) obj;
                                RecyclerView.ViewHolder findViewHolderForAdapterPosition2 = this.l.findViewHolderForAdapterPosition(b);
                                if (findViewHolderForAdapterPosition2 instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b) {
                                    arrayList.add(new com.xunmeng.pinduoduo.app_dynamic_view.d.a(this.l.getContext(), dynamicViewEntity2, ((com.xunmeng.pinduoduo.app_dynamic_view.f.b) findViewHolderForAdapterPosition2).af(), s.k(dynamicViewEntity2, this.o.c()), A, listId));
                                }
                            }
                        }
                    } else if (itemViewType >= 30000) {
                        int dataPosition = getDataPosition(b);
                        if (dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) && dataPosition >= 0) {
                            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, dataPosition);
                            if (y instanceof DynamicViewEntity) {
                                DynamicViewEntity dynamicViewEntity3 = (DynamicViewEntity) y;
                                RecyclerView.ViewHolder findViewHolderForAdapterPosition3 = this.l.findViewHolderForAdapterPosition(b);
                                if (findViewHolderForAdapterPosition3 instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b) {
                                    arrayList.add(new com.xunmeng.pinduoduo.app_dynamic_view.d.a(this.l.getContext(), dynamicViewEntity3, ((com.xunmeng.pinduoduo.app_dynamic_view.f.b) findViewHolderForAdapterPosition3).af(), s.k(dynamicViewEntity3, this.o.c()), dataPosition, listId));
                                }
                            }
                        }
                    } else {
                        int dataPosition2 = getDataPosition(b);
                        if (itemViewType != 0) {
                            if (itemViewType != 1) {
                                if (itemViewType != 2) {
                                    if (itemViewType != 200) {
                                        if (itemViewType != 201) {
                                        }
                                    }
                                }
                                arrayList.add(new u(this.o.c()));
                            } else {
                                arrayList.add(new com.xunmeng.pinduoduo.index.b.g("SecondCategory", listId));
                            }
                        }
                        if (dataPosition2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) && dataPosition2 >= 0) {
                            Object y2 = com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, dataPosition2);
                            if (y2 instanceof Goods) {
                                GoodsTrackable goodsTrackable = new GoodsTrackable((Goods) y2, dataPosition2, listId);
                                goodsTrackable.setGoodsViewTrackInfo(com.xunmeng.android_ui.util.m.c(this.l, b));
                                arrayList.add(goodsTrackable);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getDataPosition(int i) {
        return i - this.Z;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.Z + com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) + 1;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == 0) {
            return 9999;
        }
        if (i == 1) {
            if (!com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.index.d.a.f()) || !this.N) {
                return 9997;
            }
            if (!com.aimi.android.common.auth.b.S()) {
                return 2;
            }
            return 201;
        } else if (i == 2) {
            a.C0690a c0690a = this.P;
            if (c0690a == null || c0690a.f16670a == null || !this.P.f16670a.isValidTime()) {
                return 9997;
            }
            return this.f;
        } else if (i == 3) {
            if (this.S) {
                return 1;
            }
            return 9997;
        } else if (i < this.Z) {
            return ax(i);
        } else {
            if (i == getItemCount() - 1) {
                if (!isFirstPageLoaded()) {
                    return 9997;
                }
                return 9998;
            }
            int dataPosition = getDataPosition(i);
            if (dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) && dataPosition >= 0) {
                Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, dataPosition);
                if (y instanceof Goods) {
                    if (com.aimi.android.common.auth.b.S()) {
                        return CommandConfig.VIDEO_DUMP;
                    }
                    return 0;
                } else if (!(y instanceof DynamicViewEntity)) {
                    return 9997;
                } else {
                    return this.ac.b((DynamicViewEntity) y);
                }
            }
            String str = "getItemViewType invalid position " + dataPosition + " size=" + com.xunmeng.pinduoduo.aop_defensor.l.u(this.j);
            PLog.logE("PddHome.FirstCategoryAdapter", str, "0");
            s.a(203, str, Arrays.toString(Thread.currentThread().getStackTrace()));
            return 9997;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public boolean isFirstPageLoaded() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) > 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        if (i == this.Z) {
            com.xunmeng.pinduoduo.home.base.d.a.c("impr_ratio_cat_" + this.o.c(), this.l, i);
        }
        if (viewHolder instanceof com.xunmeng.pinduoduo.app_base_category.a.a) {
            au((com.xunmeng.pinduoduo.app_base_category.a.a) viewHolder, i);
        } else if (viewHolder instanceof com.xunmeng.android_ui.c) {
            av((com.xunmeng.android_ui.c) viewHolder, i);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.index.b.d) {
            ((com.xunmeng.pinduoduo.index.b.d) viewHolder).a(this.o.c(), this.o.d(), this.U, this.V, this.T);
        } else if (viewHolder instanceof v.a) {
            ((v.a) viewHolder).c(this.aj, this.O);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b) {
            int itemViewType = getItemViewType(i);
            int i3 = 0;
            if (i == 2 && itemViewType != 9997) {
                a.C0690a c0690a = this.P;
                if (c0690a != null && c0690a.f16670a != null) {
                    com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar = (com.xunmeng.pinduoduo.app_dynamic_view.f.b) viewHolder;
                    bVar.v(ScreenUtil.getDisplayWidth(viewHolder.itemView.getContext()), com.xunmeng.pinduoduo.app_dynamic_view.e.d.g(this.P.f16670a, new com.xunmeng.pinduoduo.app_dynamic_view.e.a(ScreenUtil.getDisplayWidth(viewHolder.itemView.getContext()), 0), ILegoModuleService.Biz.HOME, this.P.f16670a.getTemplateSn()).b() + ScreenUtil.dip2px(8.0f), ScreenUtil.dip2px(8.0f));
                    bVar.bindData(this.P.f16670a);
                }
            } else if (itemViewType >= 20000 && itemViewType < 30000) {
                com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar2 = (com.xunmeng.pinduoduo.app_dynamic_view.f.b) viewHolder;
                int A = A(i);
                DynamicViewEntity dynamicViewEntity = (DynamicViewEntity) ((Pair) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, A)).second;
                if (dynamicViewEntity.getDynamicTemplateEntity() != null) {
                    i3 = ScreenUtil.dip2px(com.xunmeng.pinduoduo.basekit.util.l.q(com.xunmeng.pinduoduo.basekit.util.l.a(dynamicViewEntity.getDynamicTemplateEntity().getFileInfo()), "card_height"));
                }
                int l = s.l(dynamicViewEntity, com.xunmeng.pinduoduo.app_search_common.b.a.m);
                bVar2.v(ScreenUtil.getDisplayWidth(bVar2.itemView.getContext()), i3 + l, l);
                bVar2.x(A);
                bVar2.ad(this.ah);
                bVar2.G(s.k(dynamicViewEntity, this.o.c()));
                bVar2.bindData(dynamicViewEntity);
            } else if (itemViewType >= 30000) {
                com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar3 = (com.xunmeng.pinduoduo.app_dynamic_view.f.b) viewHolder;
                int dataPosition = getDataPosition(i);
                int displayWidth = (ScreenUtil.getDisplayWidth(bVar3.itemView.getContext()) - com.xunmeng.pinduoduo.app_search_common.b.a.e) / 2;
                int e = com.xunmeng.pinduoduo.app_dynamic_view.e.d.e(displayWidth, (DynamicViewEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, dataPosition));
                if (e == 0) {
                    e = ScreenUtil.dip2px(76.0f) + displayWidth;
                }
                if (this.l.getLayoutManager() == null) {
                    return;
                }
                if (dataPosition > 1) {
                    i2 = com.xunmeng.pinduoduo.app_search_common.b.a.e;
                } else {
                    i2 = com.xunmeng.pinduoduo.app_search_common.b.a.m;
                }
                bVar3.v(displayWidth, e + i2, i2);
                bVar3.x(dataPosition);
                bVar3.ad(this.ai);
                bVar3.bindData((DynamicViewEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, dataPosition));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i >= 20000) {
            com.xunmeng.pinduoduo.app_dynamic_view.f.b aa = com.xunmeng.pinduoduo.app_dynamic_view.f.b.aa(this.X, viewGroup, R.layout.pdd_res_0x7f0c01cd, this.i);
            if (i < 30000) {
                aw(aa.itemView);
            }
            final com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar = aa;
            bVar.am();
            bVar.ai(39002, new com.xunmeng.pinduoduo.lego.service.a(this, bVar) { // from class: com.xunmeng.pinduoduo.index.ui.j
                private final e b;
                private final com.xunmeng.pinduoduo.app_dynamic_view.f.b c;

                @Override // com.xunmeng.pinduoduo.lego.service.a
                public Object a(List list, Context context) {
                    return this.b.I(this.c, list, context);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = bVar;
                }
            });
            return aa;
        } else if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 200) {
                        if (i != 201) {
                            return null;
                        }
                        RecyclerView.ViewHolder b = v.b(this.X, viewGroup);
                        if (b != null) {
                            aw(b.itemView);
                            return b;
                        }
                        return b;
                    }
                    return t.b(this.X, viewGroup);
                }
                RecyclerView.ViewHolder a2 = v.a(this.X, viewGroup);
                if (a2 != null) {
                    aw(a2.itemView);
                    return a2;
                }
                return a2;
            }
            com.xunmeng.pinduoduo.index.b.d dVar = new com.xunmeng.pinduoduo.index.b.d(this.X.inflate(R.layout.pdd_res_0x7f0c02ad, viewGroup, false), this.l, this.i);
            this.R = dVar;
            aw(dVar.itemView);
            return dVar;
        } else {
            return t.a(this.X, viewGroup);
        }
    }

    public void p(String str) {
        this.N = this.o.h();
        if (!TextUtils.isEmpty(str)) {
            this.O = str;
        }
        notifyItemChanged(1);
    }

    public com.xunmeng.pinduoduo.app_base_category.back.a r() {
        if (this.af == null) {
            this.af = new com.xunmeng.pinduoduo.app_base_category.back.a(this.i, new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.index.ui.f
                private final e b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.L((Integer) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }, new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.index.ui.g

                /* renamed from: a  reason: collision with root package name */
                private final e f16699a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return this.f16699a.K((Integer) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16699a = this;
                }
            }, new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.index.ui.h
                private final e b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.M((Goods) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
        return this.af;
    }

    public void s(boolean z) {
        com.xunmeng.android_ui.c.a.c cVar;
        if (z && (cVar = this.ad) != null) {
            cVar.i();
        }
        notifyDataSetChanged();
    }

    public RecyclerView.ItemDecoration t() {
        return new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.index.ui.e.8
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int i;
                int i2;
                int dip2px;
                int i3;
                int i4;
                int dip2px2;
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                int itemViewType = e.this.getItemViewType(childAdapterPosition);
                if (itemViewType != 9997 && itemViewType == e.this.f) {
                    rect.set(0, 0, 0, ScreenUtil.dip2px(8.0f));
                } else if (itemViewType >= 20000 && itemViewType < 30000) {
                    int i5 = com.xunmeng.pinduoduo.app_search_common.b.a.m;
                    int A = e.this.A(childAdapterPosition);
                    if (A >= 0 && A < com.xunmeng.pinduoduo.aop_defensor.l.u(e.this.k)) {
                        Object obj = ((Pair) com.xunmeng.pinduoduo.aop_defensor.l.y(e.this.k, A)).second;
                        if (obj instanceof DynamicViewEntity) {
                            i5 = s.l((DynamicViewEntity) obj, com.xunmeng.pinduoduo.app_search_common.b.a.m);
                        }
                    }
                    rect.set(0, i5, 0, 0);
                } else if (itemViewType >= 30000) {
                    int dataPosition = e.this.getDataPosition(childAdapterPosition);
                    if (e.this.o.x()) {
                        if (((StaggeredGridLayoutManager.b) view.getLayoutParams()).e() == 0) {
                            i4 = e.this.m;
                            i3 = 0;
                        } else {
                            i3 = e.this.m;
                            i4 = 0;
                        }
                    } else if (dataPosition % 2 == 0) {
                        i4 = e.this.m;
                        i3 = 0;
                    } else {
                        i3 = e.this.m;
                        i4 = 0;
                    }
                    if (dataPosition >= 2) {
                        dip2px2 = ScreenUtil.dip2px(3.0f);
                    } else {
                        dip2px2 = ScreenUtil.dip2px(8.0f);
                    }
                    rect.set(i3, dip2px2, i4, 0);
                } else if (itemViewType != 0 && itemViewType != 200) {
                    rect.set(0, 0, 0, 0);
                } else {
                    int dataPosition2 = e.this.getDataPosition(childAdapterPosition);
                    if (e.this.o.x()) {
                        if (((StaggeredGridLayoutManager.b) view.getLayoutParams()).e() == 0) {
                            i2 = e.this.m;
                            i = 0;
                        } else {
                            i = e.this.m;
                            i2 = 0;
                        }
                    } else if (dataPosition2 % 2 == 0) {
                        i2 = e.this.m;
                        i = 0;
                    } else {
                        i = e.this.m;
                        i2 = 0;
                    }
                    if (dataPosition2 >= 2) {
                        dip2px = ScreenUtil.dip2px(3.0f);
                    } else if (com.aimi.android.common.auth.b.S()) {
                        dip2px = ScreenUtil.dip2px(3.0f);
                    } else {
                        dip2px = ScreenUtil.dip2px(8.0f);
                    }
                    rect.set(i, dip2px, i2, 0);
                }
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        String c;
        if (list != null && !list.isEmpty()) {
            String listId = this.i.getListId();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof GoodsTrackable) {
                    com.xunmeng.pinduoduo.app_base_category.entity.a aVar = null;
                    GoodsTrackable goodsTrackable = (GoodsTrackable) trackable;
                    if (goodsTrackable.t instanceof com.xunmeng.pinduoduo.app_base_category.entity.a) {
                        aVar = (com.xunmeng.pinduoduo.app_base_category.entity.a) goodsTrackable.t;
                    }
                    if (aVar != null && aVar.rankingListTag != null) {
                        NewEventTrackerUtils.with(this.i).pageElSn(2005583).append("tag_goods_idx", goodsTrackable.idx).append("tag_goods_id", aVar.getGoodsId()).append("ranking_list_tag", aVar.rankingListTagTrackInfo).impr().track();
                    } else if (aVar != null && aVar.b != null) {
                        EventTrackSafetyUtils.with(this.i).pageElSn(3260651).impr().track();
                    }
                    this.aa = goodsTrackable.idx;
                    if (aVar != null) {
                        HashMap hashMap = new HashMap();
                        String str = aVar.goods_id;
                        String valueOf = String.valueOf(goodsTrackable.idx);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", str);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "idx", valueOf);
                        NewEventTrackerUtils.appendTrans(hashMap, "ad", aVar.ad);
                        NewEventTrackerUtils.appendTrans(hashMap, "p_rec", aVar.p_rec);
                        NewEventTrackerUtils.appendTrans(hashMap, "p_search", aVar.p_search);
                        s.e(hashMap, goodsTrackable.getGoodsViewTrackInfo());
                        if (this.o.c() == null) {
                            c = com.pushsdk.a.d;
                        } else {
                            c = this.o.c();
                        }
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "opt_id", c);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "opt_type", "1");
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "99740");
                        s.f(hashMap, "list_id", listId);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_section", "opt_goods_list");
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_element", "goods");
                        com.xunmeng.android_ui.util.l.a(aVar, hashMap);
                        EventTrackSafetyUtils.trackEvent(this.i, EventWrapper.wrap(EventStat.Op.IMPR), hashMap);
                    }
                } else if (trackable instanceof com.xunmeng.pinduoduo.app_dynamic_view.d.a) {
                    trackable.track();
                } else if (trackable instanceof u) {
                    EventTrackSafetyUtils.with(this.i).pageElSn(8594706).append("opt_id", this.o.c()).impr().track();
                }
            }
        }
    }

    public void u(List<Object> list, boolean z, boolean z2, int i, boolean z3) {
        boolean z4;
        if (list != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z) {
                this.j.clear();
                this.aa = -1;
            }
            setHasMorePage(z2);
            if (i > 0) {
                setPreLoadingOffset(i);
            }
            CollectionUtils.removeDuplicate(this.j, list);
            if (list.isEmpty() && com.xunmeng.pinduoduo.index.d.a.c()) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073LP", "0");
                HashMap hashMap = new HashMap(3);
                HashMap hashMap2 = new HashMap(1);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "org", this.o.J());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "opt_id", this.o.c());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "list_id", this.o.O());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "offset", Long.valueOf(this.o.b()));
                s.c(205, "empty after remove duplicate", hashMap, hashMap2);
            }
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.j);
            if (z3 && com.xunmeng.pinduoduo.home.base.util.i.a()) {
                this.j.addAll(ar(list));
            } else {
                this.j.addAll(list);
            }
            if (com.xunmeng.pinduoduo.index.d.a.b()) {
                if (z && !z4) {
                    s(z);
                    return;
                }
                int z5 = z(u);
                int u2 = com.xunmeng.pinduoduo.aop_defensor.l.u(this.j) - u;
                PLog.logI("PddHome.FirstCategoryAdapter", "notifyItemRangeInserted, start = " + z5 + ", itemCount = " + u2, "0");
                notifyItemRangeInserted(z5, u2);
                return;
            }
            s(z);
        }
    }

    public void v(FirstCategoryApi firstCategoryApi) {
        boolean z;
        if (firstCategoryApi == null) {
            return;
        }
        this.W = firstCategoryApi;
        this.U = firstCategoryApi.getOptList();
        this.V = firstCategoryApi.getAllEntryInfo();
        List<FirstCategoryOpt> list = this.U;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            z = true;
        } else {
            z = false;
        }
        this.S = z;
        this.T = firstCategoryApi.isExpanded();
        as(firstCategoryApi);
        notifyDataSetChanged();
    }

    public void w(a.C0690a c0690a) {
        if (c0690a != null && c0690a.f16670a != null) {
            this.P = c0690a;
            this.f = this.ab.b(c0690a.f16670a);
            notifyItemChanged(2);
        }
    }

    public int z(int i) {
        return i + this.Z;
    }

    public e(FirstCategoryFragment firstCategoryFragment, RecyclerView recyclerView, r rVar) {
        ArrayList arrayList = new ArrayList();
        this.Y = arrayList;
        this.Z = 0;
        this.aa = -1;
        this.ab = new com.xunmeng.pinduoduo.app_dynamic_view.c.a(20000, 100);
        this.ac = new com.xunmeng.pinduoduo.app_dynamic_view.c.a(StQuicConfig.PNET_QUIC_DEFAULT_IDLE_TIMEOUT, 100);
        this.ae = 8;
        this.ag = null;
        this.ah = new AnonymousClass1();
        this.ai = new AnonymousClass2();
        this.aj = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.index.ui.e.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (aa.a()) {
                    return;
                }
                EventTrackSafetyUtils.with(e.this.i).pageElSn(8594706).append("opt_id", e.this.o.c()).click().track();
                e.this.i.v();
            }
        };
        this.ak = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.index.ui.e.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Goods goods;
                int indexOf;
                if (aa.a() || !(view.getTag() instanceof Goods) || (indexOf = e.this.j.indexOf((goods = (Goods) view.getTag()))) < 0) {
                    return;
                }
                Map<String, String> indexCategoryGoodsMap = NewEventTrackerUtils.getIndexCategoryGoodsMap(e.this.o.c(), goods.goods_id, String.valueOf(indexOf));
                s.e(indexCategoryGoodsMap, com.xunmeng.android_ui.util.m.d(e.this.l, view));
                NewEventTrackerUtils.appendTrans(indexCategoryGoodsMap, "ad", goods.ad);
                NewEventTrackerUtils.appendTrans(indexCategoryGoodsMap, "p_rec", goods.p_rec);
                NewEventTrackerUtils.appendTrans(indexCategoryGoodsMap, "p_search", goods.p_search);
                com.xunmeng.pinduoduo.aop_defensor.l.I(indexCategoryGoodsMap, "list_id", e.this.i.getListId());
                com.xunmeng.pinduoduo.aop_defensor.l.I(indexCategoryGoodsMap, "refer_idx", String.valueOf(indexOf));
                com.xunmeng.android_ui.util.l.a(goods, indexCategoryGoodsMap);
                s.f(indexCategoryGoodsMap, "refer_opt_id", e.this.o.c());
                a.C0392a g = e.this.r().g(goods, indexCategoryGoodsMap);
                if (com.xunmeng.pinduoduo.util.c.b(goods)) {
                    EventTrackSafetyUtils.trackEvent(e.this.i, EventStat.Event.INDEX_OPT_DETAIL_CLICK_AD, indexCategoryGoodsMap);
                } else {
                    EventTrackSafetyUtils.trackEvent(e.this.i, EventStat.Event.INDEX_OPT_DETAIL_CLICK, indexCategoryGoodsMap);
                }
                String str = goods.link_url;
                if (!TextUtils.isEmpty(str)) {
                    if (!TextUtils.isEmpty(g.b)) {
                        str = g.b;
                    }
                    ForwardProps C = com.xunmeng.pinduoduo.router.e.C(str);
                    String props = C.getProps();
                    if (TextUtils.isEmpty(props) && com.xunmeng.pinduoduo.home.base.util.c.c()) {
                        props = "{}";
                    }
                    if (!TextUtils.isEmpty(props)) {
                        try {
                            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(props);
                            a2.put("thumb_url", view.getTag(R.id.pdd_res_0x7f09023b));
                            a2.put("thumbViewWidth", e.this.g);
                            a2.put("thumbViewHeight", e.this.h);
                            a2.put("page_from", "24");
                            if (g.f6946a && TextUtils.isEmpty(g.b)) {
                                a2.put("show_sku_selector", 1);
                            }
                            C.setProps(a2.toString());
                        } catch (JSONException e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                    }
                    com.xunmeng.pinduoduo.router.e.a(view.getContext(), C, indexCategoryGoodsMap);
                } else {
                    Postcard postcard = new Postcard();
                    postcard.setPage_from("24");
                    com.xunmeng.pinduoduo.router.e.o(view.getContext(), goods, postcard, indexCategoryGoodsMap);
                }
                ((BaseActivity) view.getContext()).updatePageStackTitle(ImString.format(R.string.app_index_first_category_title, "-" + e.this.o.d()));
                DoubleHolderDefaultHelper.setClickedTitleTextColor(goods, e.this.l.findContainingViewHolder(view));
                e.this.r().f(indexOf, goods.getGoodsId());
            }
        };
        this.al = new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.index.ui.e.5
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                if ((e.this.g == 0 || e.this.h == 0) && target != null) {
                    target.getSize(new com.bumptech.glide.request.target.i() { // from class: com.xunmeng.pinduoduo.index.ui.e.5.1
                        @Override // com.bumptech.glide.request.target.i
                        public void q(int i, int i2) {
                            e.this.g = i;
                            e.this.h = i2;
                        }
                    });
                }
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                return false;
            }
        };
        this.am = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.index.ui.i

            /* renamed from: a  reason: collision with root package name */
            private final e f16700a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f16700a.J(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16700a = this;
            }
        };
        this.an = new com.xunmeng.android_ui.b.c() { // from class: com.xunmeng.pinduoduo.index.ui.e.6
            @Override // com.xunmeng.android_ui.b.c
            public int c(int i) {
                return e.this.getDataPosition(i);
            }

            @Override // com.xunmeng.android_ui.b.c
            public Goods d(int i) {
                int dataPosition = e.this.getDataPosition(i);
                if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(e.this.j)) {
                    Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(e.this.j, dataPosition);
                    if (!(y instanceof com.xunmeng.pinduoduo.app_base_category.entity.a)) {
                        PLog.logE(com.pushsdk.a.d, "\u0005\u00073M9", "0");
                        return null;
                    }
                    return (com.xunmeng.pinduoduo.app_base_category.entity.a) y;
                }
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073M8", "0");
                return null;
            }

            @Override // com.xunmeng.android_ui.b.c
            public com.xunmeng.android_ui.a e() {
                return com.xunmeng.android_ui.b.d.a(this);
            }

            @Override // com.xunmeng.android_ui.b.c
            public boolean f() {
                return com.xunmeng.android_ui.b.d.b(this);
            }

            @Override // com.xunmeng.android_ui.b.c
            public boolean h(RecyclerView.ViewHolder viewHolder) {
                return com.xunmeng.android_ui.b.d.d(this, viewHolder);
            }

            @Override // com.xunmeng.android_ui.b.c
            public void g(ViewGroup viewGroup) {
                com.xunmeng.android_ui.b.d.c(this, viewGroup);
            }
        };
        this.ao = new com.xunmeng.android_ui.b.a() { // from class: com.xunmeng.pinduoduo.index.ui.e.7
            @Override // com.xunmeng.android_ui.b.a
            public void a(int i, String str, Goods goods) {
                if (e.this.i.isAdded()) {
                    e.this.y(i, goods);
                    ToastUtil.showActivityToast((FragmentActivity) e.this.l.getContext(), str);
                }
            }

            @Override // com.xunmeng.android_ui.b.a
            public void b(int i, String str, Goods goods) {
                if (e.this.i.isAdded()) {
                    ToastUtil.showActivityToast((FragmentActivity) e.this.l.getContext(), str);
                }
            }
        };
        this.i = firstCategoryFragment;
        this.l = recyclerView;
        this.o = rVar;
        this.X = LayoutInflater.from(firstCategoryFragment.getContext());
        at();
        this.Z = com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) + 4;
        com.xunmeng.android_ui.c.a.c cVar = new com.xunmeng.android_ui.c.a.c(recyclerView, this, this.an, this.ao, "fenlei_gyl");
        this.ad = cVar;
        cVar.h(0);
        this.ad.h(CommandConfig.VIDEO_DUMP);
    }

    private void as(FirstCategoryApi firstCategoryApi) {
        HeaderContent v2TabContent = firstCategoryApi.getV2TabContent();
        if (v2TabContent == null) {
            return;
        }
        this.k.clear();
        this.k.addAll(v2TabContent.getHeaderList());
        int i = 4;
        this.Z = com.xunmeng.pinduoduo.aop_defensor.l.u(this.k) + 4;
        this.n.clear();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.k);
        while (V.hasNext()) {
            Pair pair = (Pair) V.next();
            int i2 = 9997;
            String str = (String) pair.first;
            char c = 65535;
            if (com.xunmeng.pinduoduo.aop_defensor.l.i(str) == 3317793 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "lego")) {
                c = 0;
            }
            if (c == 0) {
                DynamicViewEntity dynamicViewEntity = (DynamicViewEntity) pair.second;
                if (!firstCategoryApi.fromCache || dynamicViewEntity == null || !com.xunmeng.pinduoduo.home.base.util.i.b(dynamicViewEntity)) {
                    i2 = this.ab.b(dynamicViewEntity);
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, Integer.valueOf(i), Integer.valueOf(i2));
            i++;
        }
    }

    private void au(com.xunmeng.pinduoduo.app_base_category.a.a aVar, int i) {
        int dataPosition = getDataPosition(i);
        if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j)) {
            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, dataPosition);
            if (!(y instanceof com.xunmeng.pinduoduo.app_base_category.entity.a)) {
                return;
            }
            aVar.J(this.am);
            t.c(aVar, (com.xunmeng.pinduoduo.app_base_category.entity.a) y, true, this.al, this.o.x(), this.ak);
        }
    }

    private void av(com.xunmeng.android_ui.c cVar, int i) {
        int dataPosition = getDataPosition(i);
        if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j)) {
            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, dataPosition);
            if (!(y instanceof com.xunmeng.pinduoduo.app_base_category.entity.a)) {
                return;
            }
            t.d(cVar, (com.xunmeng.pinduoduo.app_base_category.entity.a) y, this.ak);
        }
    }

    private void aw(View view) {
        if (view.getLayoutParams() instanceof StaggeredGridLayoutManager.b) {
            ((StaggeredGridLayoutManager.b) view.getLayoutParams()).c(true);
        }
    }

    private int ax(int i) {
        Integer num;
        int A = A(i);
        if (A < 0 || A >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.k) || (num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(this.n, Integer.valueOf(i))) == null) {
            return 9997;
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(num);
    }

    private void ay(List<Object> list, Context context, com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar) {
        JSONObject j = com.xunmeng.pinduoduo.app_dynamic_view.e.e.j(list);
        if (j != null) {
            String optString = j.optString("event_name");
            PLog.logI("PddHome.FirstCategoryAdapter", "eventName = " + optString, "0");
            char c = 65535;
            int i = com.xunmeng.pinduoduo.aop_defensor.l.i(optString);
            if (i != -1121856160) {
                if (i != -966249144) {
                    if (i == 248322462 && com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "pop_window")) {
                        c = 0;
                    }
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "top_list")) {
                    c = 1;
                }
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString, "delete_self")) {
                c = 2;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c == 2) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Mj\u0005\u0007%s", "0", this.o.d());
                        this.P = null;
                        if (this.l.isComputingLayout()) {
                            ThreadPool.getInstance().uiTask(ThreadBiz.Home, "FirstCategoryAdapter#onReceiveHomeNotification", new Runnable(this) { // from class: com.xunmeng.pinduoduo.index.ui.k

                                /* renamed from: a  reason: collision with root package name */
                                private final e f16701a;

                                @Override // java.lang.Runnable
                                public void run() {
                                    this.f16701a.H();
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.f16701a = this;
                                }
                            });
                        } else {
                            notifyItemChanged(2);
                        }
                        Runnable runnable = this.Q;
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    return;
                }
                RecyclerView recyclerView = this.l;
                if (recyclerView != null) {
                    s.j(recyclerView, D());
                    return;
                }
                return;
            }
            DialogHelper.showTitleContentWithBottomBtn(this.i.getActivity(), j.optString("content_title"), j.optString("content_text"), j.optString("btn_title"), null, null, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object I(com.xunmeng.pinduoduo.app_dynamic_view.f.b bVar, List list, Context context) throws Exception {
        ay(list, context, bVar);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J(View view) {
        Object tag = view.getTag();
        if (tag instanceof com.xunmeng.android_ui.entity.d) {
            com.xunmeng.android_ui.entity.d dVar = (com.xunmeng.android_ui.entity.d) tag;
            if (dVar.rankingListTag == null) {
                return;
            }
            RouterService.getInstance().go(view.getContext(), dVar.rankingListTag.getLinkUrl(), com.xunmeng.pinduoduo.index.d.b.a(view.getContext(), this.j.indexOf(dVar), dVar, true));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getPreLoadingOffset() {
        int itemCount = getItemCount();
        int i = this.ae;
        if (itemCount <= i) {
            return getItemCount();
        }
        return i;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        try {
            super.onBindViewHolder(viewHolder, i);
        } catch (Exception e) {
            if (!NewAppConfig.debuggable()) {
                PLog.e("PddHome.FirstCategoryAdapter", e);
                ITracker.error().e(30018).b(true).d(1).f(com.xunmeng.pinduoduo.aop_defensor.l.s(e)).l();
                return;
            }
            throw e;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        if (list.isEmpty()) {
            super.onBindViewHolder(viewHolder, i, list);
        }
    }

    public void y(int i, Goods goods) {
        int dataPosition = getDataPosition(i);
        if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.j)) {
            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(this.j, dataPosition);
            if ((y instanceof Goods) && y.equals(goods)) {
                PLog.logI("PddHome.FirstCategoryAdapter", "deleteGoods is dataPosition = " + dataPosition + ", goodsId = " + goods.goods_id, "0");
                this.j.remove(dataPosition);
                notifyDataSetChanged();
                return;
            }
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073M3", "0");
    }

    public int B(int i) {
        return i + 4;
    }

    public void q(Runnable runnable) {
        this.Q = runnable;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void setPreLoadingOffset(int i) {
        this.ae = i;
    }

    public int C() {
        return this.aa;
    }

    public int D() {
        return this.Z;
    }

    public int E() {
        return this.Z;
    }

    @Override // com.xunmeng.pinduoduo.index.a.b.c
    public List<Object> a() {
        return this.j;
    }

    public com.xunmeng.android_ui.c.a.c x() {
        return this.ad;
    }
}
