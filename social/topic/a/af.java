package com.xunmeng.pinduoduo.social.topic.a;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import com.xunmeng.pinduoduo.social.common.entity.UniversalTemplateTrackInfo;
import com.xunmeng.pinduoduo.social.common.j.a;
import com.xunmeng.pinduoduo.social.common.media_browser.gv;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.ui.widget.RatioImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class af extends com.xunmeng.pinduoduo.social.common.j.a {
    private TopicMoment B;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public class a extends a.C0879a {
        a(View view) {
            super(view);
            RatioImageView ratioImageView = (RatioImageView) view.findViewById(R.id.pdd_res_0x7f090b93);
            if (ratioImageView != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ratioImageView.getLayoutParams();
                layoutParams.width = ScreenUtil.dip2px(44.0f);
                layoutParams.height = ScreenUtil.dip2px(44.0f);
                ratioImageView.setLayoutParams(layoutParams);
            }
        }
    }

    private JsonObject C(int i) {
        if (i == 0) {
            if (this.f21830a) {
                if (this.d == null) {
                    return null;
                }
                return this.d.getTrackInfo();
            }
            ReviewPicInfo n = n(false, this.b, i);
            if (n == null) {
                return null;
            }
            return n.getTrackInfo();
        }
        ReviewPicInfo n2 = n(false, this.b, i);
        if (n2 == null) {
            return null;
        }
        return n2.getTrackInfo();
    }

    @Override // com.xunmeng.pinduoduo.social.common.j.a, android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: j */
    public a.C0879a onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return p(viewGroup);
        }
        return new a.C0879a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c066e, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.social.common.j.a
    public void i(Map<String, Object> map) {
        TopicMoment topicMoment;
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(map, "moment");
        if (h instanceof TopicMoment) {
            topicMoment = (TopicMoment) h;
        } else {
            topicMoment = null;
        }
        this.B = topicMoment;
        super.i(map);
    }

    @Override // com.xunmeng.pinduoduo.social.common.j.a
    public boolean o(Review.ReviewVideo reviewVideo) {
        if (reviewVideo != null && !TextUtils.isEmpty(reviewVideo.getUrl())) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.social.common.j.a
    public a.C0879a p(ViewGroup viewGroup) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c066f, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.social.common.j.a
    public void q(int i, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        JsonObject C = C(i);
        if (C != null) {
            UniversalTemplateTrackInfo d = com.xunmeng.pinduoduo.social.common.util.ae.d(C);
            if (d != null && d.clickTrackRequired()) {
                com.xunmeng.pinduoduo.social.topic.b.al.a(view.getContext(), this.B).pageElSn(d.getPageElSn()).append(com.xunmeng.pinduoduo.social.common.util.ae.e(d.getParams())).click().track();
            }
        } else {
            com.xunmeng.pinduoduo.social.topic.b.al.a(view.getContext(), this.B).pageElSn(6565119).click().track();
        }
        if (this.B == null) {
            return;
        }
        boolean z = true;
        gv.a.L().ah(true).R(i).T(false).Q(this.e).O(com.xunmeng.pinduoduo.social.common.util.w.b(this.h)).M("xqq_media_browser").N("pxq_topic").ab(this.B.isEnableCommentAutoQuote()).ac(this.B.getItemPosition()).U(this.B.getSelectedFriendList()).ad(this.B.getUser()).aa(this.B.getPostSn()).V(this.B.getTopicId()).W(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.B.getLikeInfo()).h(ag.f22331a).j(0))).X((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.B.getLikeInfo()).h(ah.f22332a).j(com.pushsdk.a.d)).Y(this.B.getCommentInfo().getTopicCommentText()).Z(this.B.getCommentInfo().getTopicCommentEmoji()).ae((this.B.getLikeInfo() == null || !this.B.getLikeInfo().isLiked()) ? false : false).af((List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.B.getLikeInfo()).h(ai.f22333a).j(new ArrayList(0))).ag(this.B.getPostText()).ak().e(view.getContext());
        com.xunmeng.pinduoduo.social.topic.b.c.h(view.getContext(), this.B.getPostSn());
    }
}
