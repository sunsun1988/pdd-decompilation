package com.xunmeng.pinduoduo.social.topic.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.Pair;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentInfo;
import com.xunmeng.pinduoduo.social.topic.c.bi;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.Collection;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class m extends r {
    protected final Context w;
    public boolean x;
    protected final ItemFlex y;
    public boolean z;

    public void A(TopicMoment topicMoment, String str, boolean z) {
        if (topicMoment == null) {
            return;
        }
        this.K = topicMoment;
        CommentInfo commentInfo = topicMoment.getCommentInfo();
        if (commentInfo.getCommentInfoList().isEmpty()) {
            return;
        }
        this.O = str;
        this.x = z;
        D(commentInfo.getCommentInfoList(), com.xunmeng.pinduoduo.social.topic.b.e.f(commentInfo.getCommentInfoList(), true));
    }

    protected Comment B(int i) {
        int positionStart = i - this.y.getPositionStart(4);
        if (positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.L) && positionStart >= 0) {
            return (Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.L, positionStart);
        }
        return null;
    }

    protected int C(int i) {
        int positionStart = i - this.y.getPositionStart(4);
        if (positionStart >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.L)) {
            return ((Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.L, positionStart)).getCommentType();
        }
        return 9997;
    }

    public void D(List<Comment> list, Pair<List<Comment>, Comment> pair) {
        if (list != null && pair != null) {
            this.L.clear();
            this.M.clear();
            this.M.addAll(list);
            this.L.addAll((Collection) pair.first);
            notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.r
    void E(Comment comment, List<Comment> list, int i) {
        if (this.K != null) {
            com.xunmeng.pinduoduo.timeline.work.c.c().i(comment.getCommentSn());
            com.xunmeng.pinduoduo.social.topic.b.e.j(comment, this.K.getPostSn(), this.K.getTopicId(), "moments_delete");
        }
    }

    public void F() {
        notifyItemChanged(this.y.getPositionStart(7));
    }

    public boolean G() {
        return this.L.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean I() {
        return !this.L.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int J() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.L);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.y.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int itemViewType = this.y.getItemViewType(i);
        if (itemViewType == 4) {
            return C(i);
        }
        return itemViewType;
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e
    public void k(WorkSpec workSpec) {
        if (workSpec == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000752W", "0");
        } else {
            com.xunmeng.pinduoduo.social.topic.b.e.u(workSpec, this.L);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof com.xunmeng.pinduoduo.social.topic.c.p) {
            ((com.xunmeng.pinduoduo.social.topic.c.p) viewHolder).G(B(i), this, this.K, i, this.O);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.social.topic.c.r) {
            ((com.xunmeng.pinduoduo.social.topic.c.r) viewHolder).F(B(i), this, this.K, i, this.O);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.social.topic.c.v) {
            ((com.xunmeng.pinduoduo.social.topic.c.v) viewHolder).q(B(i), i, this);
        } else if (viewHolder instanceof bi) {
            ((bi) viewHolder).m(ImString.getString((int) R.string.app_social_topic_banner_hint_v1));
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i == 8) {
            return bi.a(viewGroup);
        }
        if (i == 102) {
            return com.xunmeng.pinduoduo.social.topic.c.r.E(viewGroup);
        }
        if (i == 103) {
            return com.xunmeng.pinduoduo.social.topic.c.v.p(viewGroup);
        }
        if (i == 7) {
            return com.xunmeng.pinduoduo.social.topic.c.w.a(viewGroup);
        }
        return com.xunmeng.pinduoduo.social.topic.c.p.F(viewGroup);
    }

    public m(Context context) {
        ItemFlex itemFlex = new ItemFlex();
        this.y = itemFlex;
        itemFlex.add(8, new ICondition() { // from class: com.xunmeng.pinduoduo.social.topic.a.m.1
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return m.this.x;
            }
        }).add(4, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.n
            private final m b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.J();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(9998, new ICondition(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.o

            /* renamed from: a  reason: collision with root package name */
            private final m f22354a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f22354a.I();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22354a = this;
            }
        }).add(7, new ICondition(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.p

            /* renamed from: a  reason: collision with root package name */
            private final m f22355a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f22355a.H();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22355a = this;
            }
        }).build();
        this.w = context;
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        super.onBindLoadingFooter(viewHolder);
        if (viewHolder instanceof LoadingFooterHolder) {
            ((LoadingFooterHolder) viewHolder).setNoMoreViewText(ImString.get(R.string.app_social_topic_detail_more_comment_text));
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e
    public void f(RecyclerView.ViewHolder viewHolder, int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean H() {
        return this.z;
    }
}
