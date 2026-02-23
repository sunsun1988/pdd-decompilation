package com.xunmeng.pinduoduo.review.a;

import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.review.f.ax;
import com.xunmeng.pinduoduo.review.fragment.CommentPgcFragment;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class af extends BaseLoadingListAdapter implements com.xunmeng.pinduoduo.review.a.a.a, ITrack {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.review.h.c f19710a;
    private LayoutInflater f;
    private CommentPgcFragment g;
    private com.xunmeng.pinduoduo.review.a.a.b h = new com.xunmeng.pinduoduo.review.a.a.b(this).add(9999).f(32).f(1).f(17).f(16).f(9998);

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            if (i != 32) {
                if (i != 16) {
                    if (i != 17) {
                        return new EmptyHolder(viewGroup);
                    }
                    return com.xunmeng.pinduoduo.review.f.as.a(viewGroup, this.f);
                }
                return com.xunmeng.pinduoduo.review.f.ap.b(viewGroup, this.f);
            }
            return com.xunmeng.pinduoduo.review.f.at.b(viewGroup, this.f);
        }
        return com.xunmeng.pinduoduo.review.f.ak.d(viewGroup, this.f);
    }

    private boolean i(int i) {
        if (i == 16) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.review.a.a.a
    public int b(int i) {
        com.xunmeng.pinduoduo.review.h.c cVar = this.f19710a;
        if (cVar == null) {
            return 0;
        }
        if (i != 1) {
            if (i != 32) {
                if (i != 9998) {
                    if (i != 16) {
                        if (i != 17 || cVar.A() == 0) {
                            return 0;
                        }
                        return 1;
                    }
                    return cVar.A();
                } else if (cVar.A() == 0 && this.f19710a.z() == 0) {
                    return 0;
                } else {
                    return 1;
                }
            }
            return com.xunmeng.pinduoduo.review.f.at.a(cVar) ? 1 : 0;
        }
        return cVar.z();
    }

    public int c() {
        return this.h.getPositionStart(1);
    }

    public int d() {
        return this.h.getPositionStart(16);
    }

    public int e() {
        return Math.max(this.h.getPositionStart(9998), 0);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int positionStart;
        com.xunmeng.pinduoduo.review.entity.j C;
        if (list != null && this.f19710a != null) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                int itemViewType = getItemViewType(b);
                if (itemViewType != 1) {
                    if (itemViewType == 16 && (C = this.f19710a.C((positionStart = b - this.h.getPositionStart(16)))) != null) {
                        arrayList.add(new com.xunmeng.pinduoduo.review.k.a(C, this.f19710a.f19866a, positionStart));
                    }
                } else {
                    int positionStart2 = b - this.h.getPositionStart(1);
                    com.xunmeng.pinduoduo.review.entity.h B = this.f19710a.B(positionStart2);
                    if (B != null) {
                        arrayList.add(new com.xunmeng.pinduoduo.review.k.b(B, this.f19710a.f19866a, positionStart2));
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.h.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.h.getItemViewType(i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof ax) {
            ((ax) viewHolder).c(this.f19710a, this.g, i - this.h.getPositionStart(viewHolder.getItemViewType()));
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.review.k.b) {
                    if (!com.xunmeng.pinduoduo.review.c.a.l()) {
                        ((com.xunmeng.pinduoduo.review.k.b) trackable).a(this.g);
                    }
                } else if (trackable instanceof com.xunmeng.pinduoduo.review.k.a) {
                    ((com.xunmeng.pinduoduo.review.k.a) trackable).b(this.g);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List<Trackable> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if ((trackable instanceof com.xunmeng.pinduoduo.review.k.b) && com.xunmeng.pinduoduo.review.c.a.l()) {
                    ((com.xunmeng.pinduoduo.review.k.b) trackable).a(this.g);
                }
            }
        }
    }

    public af(CommentPgcFragment commentPgcFragment) {
        this.g = commentPgcFragment;
        this.f = LayoutInflater.from(commentPgcFragment.getContext());
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        super.onBindLoadingFooter(viewHolder);
        this.loadingFooterHolder.setNoMoreViewText(ImString.getString((int) R.string.app_review_pgc_footer));
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateLoadingFooter(ViewGroup viewGroup) {
        RecyclerView.ViewHolder onCreateLoadingFooter = super.onCreateLoadingFooter(viewGroup);
        onCreateLoadingFooter.itemView.getLayoutParams().height = ScreenUtil.dip2px(68.0f);
        return onCreateLoadingFooter;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            try {
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i));
                if (childViewHolder instanceof ax) {
                    ((ax) childViewHolder).e();
                }
            } catch (Exception e) {
                Logger.e("CommentPgcAdapter", e);
                return;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
        int itemViewType = viewHolder.getItemViewType();
        if (layoutParams instanceof StaggeredGridLayoutManager.b) {
            StaggeredGridLayoutManager.b bVar = (StaggeredGridLayoutManager.b) layoutParams;
            if (i(itemViewType)) {
                bVar.c(false);
            } else {
                bVar.c(true);
            }
            viewHolder.itemView.setLayoutParams(bVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        if (viewHolder instanceof ax) {
            ((ax) viewHolder).h();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        super.onViewRecycled(viewHolder);
        if (viewHolder instanceof ax) {
            ((ax) viewHolder).e();
        }
    }
}
