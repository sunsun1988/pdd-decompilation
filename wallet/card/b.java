package com.xunmeng.pinduoduo.wallet.card;

import android.graphics.Rect;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.CommonListIdProvider;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.ListIdProvider;
import com.xunmeng.pinduoduo.util.impr.SimpleTrackable;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import com.xunmeng.pinduoduo.wallet.common.util.DynamicImageRegistry;
import com.xunmeng.pinduoduo.wallet.common.widget.SafeSupportView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements ITrack, com.xunmeng.pinduoduo.wallet.common.fastbind.a.d {

    /* renamed from: a  reason: collision with root package name */
    public final ItemFlex f25309a;
    private final WeakReference<BankListFragment> h;
    private com.xunmeng.pinduoduo.wallet.a.c i;
    private final ListIdProvider j = new CommonListIdProvider();
    private final List<CardInfo> k;
    private final List<com.xunmeng.pinduoduo.wallet.a.a> l;
    private boolean m;
    private final LayoutInflater n;
    private final com.xunmeng.pinduoduo.wallet.common.fastbind.a.c o;
    private final View.OnClickListener p;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        this.m = false;
        int u = l.u(this.k);
        com.xunmeng.pinduoduo.wallet.a.c cVar = this.i;
        if (cVar != null && cVar.f25290a != null) {
            this.k.clear();
            this.k.addAll(this.i.f25290a);
        }
        int positionStart = this.f25309a.getPositionStart(2);
        notifyItemRangeChanged(positionStart, l.u(this.k));
        int u2 = (l.u(this.k) - u) - 1;
        if (u2 > 0) {
            notifyItemRangeInserted(positionStart + u, u2);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        switch (i) {
            case 1:
            case 4:
            case 7:
                return com.xunmeng.pinduoduo.wallet.card.a.f.a(this.n, viewGroup);
            case 2:
                return new com.xunmeng.pinduoduo.wallet.card.a.d(this.n.inflate(R.layout.pdd_res_0x7f0c06ef, viewGroup, false), this.h);
            case 3:
                return new com.xunmeng.pinduoduo.wallet.card.a.e(this.n.inflate(R.layout.pdd_res_0x7f0c06e6, viewGroup, false), this.p);
            case 5:
                return this.o.f(viewGroup, this);
            case 6:
                return new com.xunmeng.pinduoduo.wallet.card.a.c(this.n.inflate(R.layout.pdd_res_0x7f0c06f0, viewGroup, false), this.h);
            case 8:
                return new com.xunmeng.pinduoduo.wallet.card.a.b(this.n.inflate(R.layout.pdd_res_0x7f0c06f1, viewGroup, false), this.h);
            case 9:
                SimpleHolder simpleHolder = new SimpleHolder(new SafeSupportView(viewGroup.getContext()));
                RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -2);
                layoutParams.topMargin = ScreenUtil.dip2px(24.0f);
                layoutParams.bottomMargin = ScreenUtil.dip2px(12.0f);
                simpleHolder.itemView.setLayoutParams(layoutParams);
                return simpleHolder;
            case 10:
                SimpleHolder simpleHolder2 = new SimpleHolder(this.n.inflate(R.layout.pdd_res_0x7f0c06f3, viewGroup, false));
                DynamicImageRegistry.buildGlide(viewGroup.getContext(), DynamicImageRegistry.DynamicImage.CARD_LIST_EMPTY_SECURITY).into((ImageView) simpleHolder2.findById(R.id.pdd_res_0x7f0908c5));
                DynamicImageRegistry.buildGlide(viewGroup.getContext(), DynamicImageRegistry.DynamicImage.CARD_LIST_EMPTY_CONVENIENCE).into((ImageView) simpleHolder2.findById(R.id.pdd_res_0x7f0908b1));
                DynamicImageRegistry.buildGlide(viewGroup.getContext(), DynamicImageRegistry.DynamicImage.CARD_LIST_EMPTY_PROMPT).into((ImageView) simpleHolder2.findById(R.id.pdd_res_0x7f0908be));
                return simpleHolder2;
            default:
                return com.xunmeng.pinduoduo.wallet.common.widget.f.a();
        }
    }

    public void b(com.xunmeng.pinduoduo.wallet.a.c cVar) {
        this.k.clear();
        this.l.clear();
        this.i = cVar;
        this.j.generateListId();
        boolean z = false;
        if (cVar.f25290a != null) {
            CollectionUtils.removeNull(cVar.f25290a);
            Iterator V = l.V(cVar.f25290a);
            while (V.hasNext()) {
                CardInfo cardInfo = (CardInfo) V.next();
                if (!cardInfo.isFold) {
                    this.k.add(cardInfo);
                }
            }
            if (l.u(cVar.f25290a) > l.u(this.k)) {
                z = true;
            }
            this.m = z;
        } else {
            this.m = false;
        }
        this.o.a(cVar.c, true);
        if (cVar.d != null) {
            this.l.addAll(cVar.d);
        }
        notifyDataSetChanged();
    }

    public GridLayoutManager.SpanSizeLookup c() {
        return new GridLayoutManager.SpanSizeLookup() { // from class: com.xunmeng.pinduoduo.wallet.card.b.1
            @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i) {
                if (b.this.getItemViewType(i) == 8) {
                    return 1;
                }
                return 2;
            }
        };
    }

    public RecyclerView.ItemDecoration d() {
        return new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.wallet.card.b.2

            /* renamed from: a  reason: collision with root package name */
            final float f25310a = ScreenUtil.getDisplayDensity();

            private int c(float f) {
                return (int) ((f * this.f25310a) + 0.5f);
            }

            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int c;
                int i;
                int i2;
                float f;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
                int viewLayoutPosition = layoutParams.getViewLayoutPosition();
                int itemViewType = b.this.getItemViewType(viewLayoutPosition);
                int i3 = 0;
                if (itemViewType != 1) {
                    if (itemViewType != 2) {
                        if (itemViewType != 4) {
                            if (itemViewType != 5) {
                                if (itemViewType != 7) {
                                    if (itemViewType != 8) {
                                        if (itemViewType == 9 && viewLayoutPosition > 0 && recyclerView.getChildCount() > 1) {
                                            c = Math.max((recyclerView.getHeight() - recyclerView.getChildAt(Math.min(viewLayoutPosition - 1, recyclerView.getChildCount() - 2)).getBottom()) - c(74.0f), 0);
                                        }
                                        c = 0;
                                    } else {
                                        int c2 = c(7.0f);
                                        if (((GridLayoutManager.b) layoutParams).c() == 0) {
                                            i = 0;
                                            i2 = c(3.5f);
                                            c = c2;
                                        } else {
                                            i3 = c(3.5f);
                                            c = c2;
                                        }
                                    }
                                } else {
                                    c = c(40.0f);
                                    i = c(4.0f);
                                    i2 = 0;
                                }
                            } else {
                                if (viewLayoutPosition == b.this.f25309a.getPositionStart(5)) {
                                    c = c(10.0f);
                                }
                                c = 0;
                            }
                            rect.set(i3, c, i2, i);
                        }
                        if (b.this.getItemViewType(viewLayoutPosition - 1) == 3) {
                            f = 25.0f;
                        } else {
                            f = 36.0f;
                        }
                        c = c(f);
                    } else {
                        c = c(8.0f);
                    }
                } else {
                    c = c(12.0f);
                }
                i2 = 0;
                i = 0;
                rect.set(i3, c, i2, i);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean f() {
        if (this.o.d() > 0 && !this.k.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                int itemViewType = getItemViewType(p.b((Integer) V.next()));
                if (itemViewType == 5 || itemViewType == 6) {
                    arrayList.add(new SimpleTrackable(Integer.valueOf(itemViewType), this.j.getListId()));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f25309a.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.f25309a.getItemViewType(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<CardInfo> list;
        int i2 = 0;
        r1 = false;
        boolean z = false;
        i2 = 0;
        if (viewHolder instanceof com.xunmeng.pinduoduo.wallet.card.a.d) {
            com.xunmeng.pinduoduo.wallet.card.a.d dVar = (com.xunmeng.pinduoduo.wallet.card.a.d) viewHolder;
            CardInfo cardInfo = (CardInfo) com.xunmeng.pinduoduo.wallet.common.util.f.a(this.k, i - this.f25309a.getPositionStart(2));
            com.xunmeng.pinduoduo.wallet.a.c cVar = this.i;
            if (cVar != null && cVar.m) {
                z = true;
            }
            dVar.b(cardInfo, z);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.wallet.card.a.f) {
            ((com.xunmeng.pinduoduo.wallet.card.a.f) viewHolder).b(this.i, getItemViewType(i));
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.wallet.common.fastbind.a.b) {
            this.o.e((com.xunmeng.pinduoduo.wallet.common.fastbind.a.b) viewHolder, i - this.f25309a.getPositionStart(5));
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.wallet.card.a.c) {
            ((com.xunmeng.pinduoduo.wallet.card.a.c) viewHolder).b(this.i);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.wallet.card.a.b) {
            ((com.xunmeng.pinduoduo.wallet.card.a.b) viewHolder).b((com.xunmeng.pinduoduo.wallet.a.a) com.xunmeng.pinduoduo.wallet.common.util.f.a(this.l, i - this.f25309a.getPositionStart(8)));
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.wallet.card.a.e) {
            com.xunmeng.pinduoduo.wallet.card.a.e eVar = (com.xunmeng.pinduoduo.wallet.card.a.e) viewHolder;
            com.xunmeng.pinduoduo.wallet.a.c cVar2 = this.i;
            if (cVar2 != null && cVar2.f25290a != null) {
                list = this.i.f25290a;
            } else {
                list = this.k;
            }
            eVar.a(l.u(list));
        } else if (viewHolder.itemView instanceof SafeSupportView) {
            View view = viewHolder.itemView;
            com.xunmeng.pinduoduo.wallet.a.c cVar3 = this.i;
            if (cVar3 != null && cVar3.m) {
                i2 = 8;
            }
            l.T(view, i2);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.fastbind.a.d
    public void onSelectBank(com.xunmeng.pinduoduo.wallet.common.card.entity.a aVar, int i) {
        BankListFragment bankListFragment = this.h.get();
        if (bankListFragment != null) {
            ITracker.event().with(bankListFragment).pageElSn(6408375).click().track();
            if (!aVar.j() && aVar.k()) {
                bankListFragment.a(aVar);
            } else {
                f.b(bankListFragment, true, bankListFragment.d());
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if ((trackable instanceof SimpleTrackable) && (trackable.t instanceof Integer)) {
                    int b = p.b((Integer) trackable.t);
                    if (b != 5) {
                        if (b == 6) {
                            ITracker.event().with(this.h.get()).pageElSn(4016919).impr().track();
                        }
                    } else {
                        ITracker.event().with(this.h.get()).pageElSn(6408374).impr().track();
                    }
                }
            }
        }
    }

    public b(BankListFragment bankListFragment) {
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.l = arrayList2;
        this.m = false;
        ItemFlex itemFlex = new ItemFlex();
        this.f25309a = itemFlex;
        this.p = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.card.c

            /* renamed from: a  reason: collision with root package name */
            private final b f25311a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f25311a.e(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25311a = this;
            }
        };
        LayoutInflater from = LayoutInflater.from(bankListFragment.getContext());
        this.n = from;
        this.h = new WeakReference<>(bankListFragment);
        com.xunmeng.pinduoduo.wallet.common.fastbind.a.c cVar = new com.xunmeng.pinduoduo.wallet.common.fastbind.a.c(from, 1);
        this.o = cVar;
        itemFlex.addAndType(1, 2).addOrType(10, 2).add(2, arrayList).add(3, new ICondition(this) { // from class: com.xunmeng.pinduoduo.wallet.card.d

            /* renamed from: a  reason: collision with root package name */
            private final b f25312a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f25312a.g();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25312a = this;
            }
        }).add(4, new ICondition(this) { // from class: com.xunmeng.pinduoduo.wallet.card.e

            /* renamed from: a  reason: collision with root package name */
            private final b f25313a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f25313a.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25313a = this;
            }
        }).add(5, cVar.c()).add(6).addAndType(7, 8).add(8, arrayList2).add(9).build();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean g() {
        return this.m;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.fastbind.a.d
    public String getBtnContent() {
        return com.pushsdk.a.d;
    }
}
