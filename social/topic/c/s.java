package com.xunmeng.pinduoduo.social.topic.c;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentInfo;
import com.xunmeng.pinduoduo.social.topic.entity.CommentReadyResource;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class s extends a {

    /* renamed from: a  reason: collision with root package name */
    protected final com.xunmeng.pinduoduo.social.topic.a.q f22454a;
    private final RecyclerView p;
    private TopicMoment q;
    private int r;

    public static s m(ViewGroup viewGroup) {
        return new s(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05af, viewGroup, false));
    }

    private void s() {
        if (this.q != null) {
            CommentReadyResource commentReadyResource = new CommentReadyResource();
            commentReadyResource.setTopicMoment(this.q).setKeyboardPop(false).setShowMask(true).setInitShowEmojiPanel(false).setScene(this.r).setCommentLevel(1);
            commentReadyResource.setKeyboardPop(false);
            com.xunmeng.pinduoduo.social.topic.d.d.b().c(new com.xunmeng.pinduoduo.social.topic.dialog.o(l(), commentReadyResource)).d(this.itemView.getContext());
        }
    }

    public void n(final TopicMoment topicMoment, int i, int i2) {
        if (topicMoment == null) {
            return;
        }
        topicMoment.setCurrentCommentPosition(i);
        CommentInfo commentInfo = topicMoment.getCommentInfo();
        List<Comment> commentInfoList = commentInfo.getCommentInfoList();
        if (this.p == null) {
            return;
        }
        if (commentInfoList.isEmpty()) {
            this.p.setVisibility(8);
            return;
        }
        this.q = topicMoment;
        this.r = i2;
        this.p.setVisibility(0);
        this.f22454a.c(commentInfo, new com.xunmeng.pinduoduo.chat.api.foundation.c(this, topicMoment) { // from class: com.xunmeng.pinduoduo.social.topic.c.t

            /* renamed from: a  reason: collision with root package name */
            private final s f22455a;
            private final TopicMoment b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f22455a.o(this.b, (Comment) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22455a = this;
                this.b = topicMoment;
            }
        }, R.string.app_social_topic_comment_more);
        this.f22454a.b(topicMoment);
    }

    protected s(View view) {
        super(view);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091462);
        this.p = recyclerView;
        com.xunmeng.pinduoduo.social.topic.a.q qVar = new com.xunmeng.pinduoduo.social.topic.a.q();
        this.f22454a = qVar;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext()));
            recyclerView.setAdapter(qVar);
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setFocusableInTouchMode(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(TopicMoment topicMoment, Comment comment) {
        String str;
        s();
        Context context = this.itemView.getContext();
        if (comment == null) {
            str = "comment_end";
        } else {
            str = "comment_item";
        }
        com.xunmeng.pinduoduo.social.topic.b.c.i(context, str, topicMoment.getPostSn(), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(comment).h(u.f22456a).j(com.pushsdk.a.d));
    }
}
