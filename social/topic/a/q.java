package com.xunmeng.pinduoduo.social.topic.a;

import android.support.v7.widget.RecyclerView;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentInfo;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class q extends RecyclerView.Adapter<com.xunmeng.pinduoduo.social.topic.c.a> {
    private com.xunmeng.pinduoduo.chat.api.foundation.c<Comment> g;
    private CommentInfo h;
    private int i;
    private List<Comment> f = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public int f22356a = 2;

    public void b(TopicMoment topicMoment) {
        this.f = com.xunmeng.pinduoduo.social.topic.b.e.l(topicMoment, 2);
        notifyDataSetChanged();
    }

    public void c(CommentInfo commentInfo, com.xunmeng.pinduoduo.chat.api.foundation.c<Comment> cVar, int i) {
        this.g = cVar;
        this.h = commentInfo;
        this.i = i;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: d */
    public com.xunmeng.pinduoduo.social.topic.c.a onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 104) {
            return com.xunmeng.pinduoduo.social.topic.c.x.q(viewGroup);
        }
        return com.xunmeng.pinduoduo.social.topic.c.y.m(viewGroup, this.f22356a);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: e */
    public void onBindViewHolder(com.xunmeng.pinduoduo.social.topic.c.a aVar, int i) {
        if (aVar instanceof com.xunmeng.pinduoduo.social.topic.c.y) {
            ((com.xunmeng.pinduoduo.social.topic.c.y) aVar).a(i, this.f, this.g);
        } else if (aVar instanceof com.xunmeng.pinduoduo.social.topic.c.x) {
            ((com.xunmeng.pinduoduo.social.topic.c.x) aVar).p(i, this.h, this.g, this.i);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.f);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return ((Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, i)).getCommentType();
    }
}
