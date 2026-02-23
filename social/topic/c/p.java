package com.xunmeng.pinduoduo.social.topic.c;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class p extends g {
    protected final FlexibleTextView E;
    private final FlexibleTextView I;
    private final View J;

    public void G(Comment comment, com.xunmeng.pinduoduo.social.topic.service.m mVar, TopicMoment topicMoment, int i, String str) {
        String displayName;
        if (comment == null) {
            g(false);
            return;
        }
        this.o = comment;
        this.p = topicMoment;
        this.m = mVar;
        if (i == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.J, 8);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.J, 0);
        }
        User fromUser = comment.getFromUser();
        if (fromUser != null) {
            if (TextUtils.isEmpty(fromUser.getScid()) && fromUser.isPostOwner()) {
                this.E.setText(ImString.getString((int) R.string.app_social_topic_author));
                this.E.setVisibility(0);
            } else if (fromUser.isFriend()) {
                this.E.setText(ImString.getString((int) R.string.app_social_topic_friend));
                this.E.setVisibility(0);
            } else {
                this.E.setVisibility(8);
            }
            if (TextUtils.isEmpty(fromUser.getDisplayName())) {
                displayName = ImString.get(R.string.im_default_nickname);
            } else {
                displayName = fromUser.getDisplayName();
            }
            this.I.setText(com.xunmeng.pinduoduo.social.common.util.ar.e(displayName, 12));
            this.I.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.topic.c.q
                private final p b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view) {
                    this.b.H(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view) {
                    com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
                }
            });
        }
        u(i, true, str);
    }

    public static p F(ViewGroup viewGroup) {
        return new p(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05ae, viewGroup, false));
    }

    protected p(View view) {
        super(view);
        this.I = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091c3f);
        this.J = view.findViewById(R.id.pdd_res_0x7f091e1f);
        this.E = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091c97);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(View view) {
        x();
    }
}
