package com.xunmeng.pinduoduo.review.a;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.review.fragment.CommentChosenPicsFragment;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j extends BaseLoadingListAdapter implements ITrack {
    public String b;
    private final LayoutInflater f;
    private final CommentChosenPicsFragment h;
    private com.xunmeng.pinduoduo.review.d.a l;

    /* renamed from: a  reason: collision with root package name */
    public int f19745a = 0;
    private final List<Comment> g = new ArrayList();
    private boolean i = true;
    private int j = 10;
    private ICommentTrack k = (ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class);

    public void c(List<Comment> list) {
        boolean z = true;
        if (list != null && !list.isEmpty()) {
            setHasMorePage(true);
        } else {
            setHasMorePage(false);
        }
        if (list != null) {
            this.g.addAll(list);
        }
        this.f19745a = com.xunmeng.pinduoduo.aop_defensor.l.u(this.g);
        this.i = (list == null || list.isEmpty()) ? false : false;
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            return null;
        }
        return com.xunmeng.pinduoduo.review.f.f.a(this.f, viewGroup, this.l.f19758a, this.b, this.k, this.h);
    }

    private Comment m(int i) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.g)) {
            return (Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.g, i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e() {
        if (this.onLoadMoreListener != null) {
            this.onLoadMoreListener.onLoadMore();
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && !this.g.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                Comment m = m(b);
                if (m != null) {
                    arrayList.add(new com.xunmeng.pinduoduo.review.k.d(m, m.review_id, b));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i = this.f19745a;
        if (i > 1) {
            return i + 1;
        }
        return i;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        int i3;
        if (viewHolder instanceof com.xunmeng.pinduoduo.review.f.f) {
            ((com.xunmeng.pinduoduo.review.f.f) viewHolder).b(m(i), this.l.b);
        }
        if (this.i && (i2 = this.f19745a) > (i3 = this.j) && i2 - i < i3) {
            this.i = false;
            this.h.e(new Runnable(this) { // from class: com.xunmeng.pinduoduo.review.a.k

                /* renamed from: a  reason: collision with root package name */
                private final j f19746a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19746a.e();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19746a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        if (this.loadingFooterHolder != null) {
            this.loadingFooterHolder.setNoMoreViewText(ImString.get(R.string.app_review_no_more_comments_chosen_pics_hint));
        }
        super.onBindLoadingFooter(viewHolder);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && !list.isEmpty()) {
            String extraParams = this.k.getExtraParams();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.review.k.d) {
                    ((com.xunmeng.pinduoduo.review.k.d) trackable).b(this.h, extraParams);
                }
            }
        }
    }

    public j(CommentChosenPicsFragment commentChosenPicsFragment) {
        this.h = commentChosenPicsFragment;
        this.l = commentChosenPicsFragment.f();
        this.f = LayoutInflater.from(commentChosenPicsFragment.getContext());
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i != getItemCount() - 1) {
            return 1;
        }
        return 9998;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public List<Comment> d() {
        return this.g;
    }
}
