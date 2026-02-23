package com.xunmeng.pinduoduo.social.mall.a.b;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.amui.flexibleview.a.b;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.social.common.entity.MallFeedVideo;
import com.xunmeng.pinduoduo.social.mall.entity.CommentInfo;
import com.xunmeng.pinduoduo.social.mall.entity.LikeInfo;
import com.xunmeng.pinduoduo.social.mall.entity.MallInfo;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class p extends com.xunmeng.pinduoduo.social.mall.base.a.a.c<com.xunmeng.pinduoduo.social.mall.a.c.d> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22272a;
    private final FlexibleTextView A;
    private final TextView x;
    private final FlexibleTextView y;
    private final FlexibleIconView z;

    private void B() {
        String string;
        int i;
        int i2;
        int i3;
        if (!com.android.efix.d.c(new Object[0], this, f22272a, false, 14148).f1422a && this.s != null) {
            LikeInfo likeInfo = this.s.getLikeInfo();
            FlexibleTextView flexibleTextView = this.y;
            if (likeInfo != null && likeInfo.getLikeCount() > 0) {
                string = String.valueOf(likeInfo.getLikeCount());
            } else {
                string = ImString.getString((int) R.string.app_social_mall_like_text);
            }
            flexibleTextView.setText(string);
            b.a aN = this.y.getRender().aN();
            Context context = this.itemView.getContext();
            int i4 = R.color.pdd_res_0x7f06023f;
            if (likeInfo != null && likeInfo.isLikeMember()) {
                i = R.color.pdd_res_0x7f06023f;
            } else {
                i = R.color.pdd_res_0x7f06023a;
            }
            b.a a2 = aN.a(ContextCompat.getColor(context, i));
            Context context2 = this.itemView.getContext();
            int i5 = R.color.pdd_res_0x7f06023d;
            if (likeInfo != null && likeInfo.isLikeMember()) {
                i2 = R.color.pdd_res_0x7f06023d;
            } else {
                i2 = R.color.pdd_res_0x7f060237;
            }
            a2.b(ContextCompat.getColor(context2, i2)).c();
            FlexibleIconView flexibleIconView = this.z;
            if (likeInfo != null && likeInfo.isLikeMember()) {
                i3 = R.string.app_social_mall_liked_icon;
            } else {
                i3 = R.string.app_social_mall_like_icon;
            }
            flexibleIconView.setText(ImString.get(i3));
            b.a aN2 = this.z.getRender().aN();
            Context context3 = this.itemView.getContext();
            if (likeInfo == null || !likeInfo.isLikeMember()) {
                i4 = R.color.pdd_res_0x7f06023a;
            }
            b.a a3 = aN2.a(ContextCompat.getColor(context3, i4));
            Context context4 = this.itemView.getContext();
            if (likeInfo == null || !likeInfo.isLikeMember()) {
                i5 = R.color.pdd_res_0x7f060237;
            }
            a3.b(ContextCompat.getColor(context4, i5)).c();
        }
    }

    private void C() {
        if (!com.android.efix.d.c(new Object[0], this, f22272a, false, 14150).f1422a && this.s != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.x, com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.get(R.string.app_social_mall_publish_time), com.xunmeng.pinduoduo.social.topic.b.a.a(this.s.getTimestamp(), com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000)));
        }
    }

    private void D() {
        String string;
        if (!com.android.efix.d.c(new Object[0], this, f22272a, false, 14151).f1422a && this.s != null) {
            CommentInfo commentInfo = this.s.getCommentInfo();
            FlexibleTextView flexibleTextView = this.A;
            if (commentInfo != null && commentInfo.getCommentCount() > 0) {
                string = String.valueOf(commentInfo.getCommentCount());
            } else {
                string = ImString.getString((int) R.string.app_social_mall_comment_text);
            }
            flexibleTextView.setText(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public void i(View view) {
        boolean z;
        if (!com.android.efix.d.c(new Object[]{view}, this, f22272a, false, 14155).f1422a && this.s != null && this.s.getMallInfo() != null) {
            MallInfo mallInfo = this.s.getMallInfo();
            LikeInfo likeInfo = this.s.getLikeInfo();
            if (likeInfo != null && likeInfo.isLikeMember()) {
                z = true;
            } else {
                z = false;
            }
            PLog.logI("Mall.InteractionCell", "onLikeClick isLikeMember = " + z, "0");
            com.xunmeng.pinduoduo.social.mall.c.c.b(this.itemView.getContext(), this.s, this.o).append("like_member", String.valueOf(z ^ true)).pageElSn(8542274).click().track();
            if (z) {
                int likeCount = likeInfo.getLikeCount();
                likeInfo.setLikeCount(Math.max(likeCount - 1, 0));
                likeInfo.setLikeMember(false);
                if (this.s.getType() == 508) {
                    H(this.s.getFeedVideo(), likeCount);
                } else {
                    F(mallInfo.getMallId(), this.s.getBroadcastSn());
                }
            } else {
                if (likeInfo == null) {
                    likeInfo = new LikeInfo();
                }
                int likeCount2 = likeInfo.getLikeCount();
                likeInfo.setLikeCount(likeCount2 + 1);
                likeInfo.setLikeMember(true);
                if (this.s.getType() == 508) {
                    I(this.s.getFeedVideo(), likeCount2);
                } else {
                    G(mallInfo.getMallId(), this.s.getBroadcastSn());
                }
            }
            this.s.setLikeInfo(likeInfo);
            B();
        }
    }

    private void F(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, f22272a, false, 14159).f1422a) {
            return;
        }
        PLog.logI("Mall.InteractionCell", "cancelLike mallId = " + str + ", broadcastSn = " + str2, "0");
        t().d(this.itemView.getContext(), str, str2, s.f22273a);
    }

    private void G(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, f22272a, false, 14160).f1422a) {
            return;
        }
        PLog.logI("Mall.InteractionCell", "triggerLike mallId = " + str + ", broadcastSn = " + str2, "0");
        t().c(this.itemView.getContext(), str, str2, 10, 10, t.f22274a);
    }

    private void H(MallFeedVideo mallFeedVideo, int i) {
        if (!com.android.efix.d.c(new Object[]{mallFeedVideo, new Integer(i)}, this, f22272a, false, 14161).f1422a && mallFeedVideo != null) {
            PLog.logI("Mall.InteractionCell", "cancelPddVideoLike feedId = " + mallFeedVideo.getFeedId() + ", likeCount = " + i, "0");
            t().f(this.itemView.getContext(), mallFeedVideo.getFeedId(), i, u.f22275a);
        }
    }

    private void I(MallFeedVideo mallFeedVideo, int i) {
        if (!com.android.efix.d.c(new Object[]{mallFeedVideo, new Integer(i)}, this, f22272a, false, 14162).f1422a && mallFeedVideo != null) {
            PLog.logI("Mall.InteractionCell", "triggerPddVideoLike feedId = " + mallFeedVideo.getFeedId() + ", likeCount = " + i, "0");
            t().e(this.itemView.getContext(), mallFeedVideo.getFeedId(), i, v.f22276a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void j(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f22272a, false, 14165).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000752q", "0");
        if (this.s != null && !TextUtils.isEmpty(this.s.getJumpUrl())) {
            Map<String, String> track = com.xunmeng.pinduoduo.social.mall.c.c.b(view.getContext(), this.s, this.o).pageElSn(8604396).click().track();
            String builder = com.xunmeng.pinduoduo.aop_defensor.r.a(this.s.getJumpUrl()).buildUpon().appendQueryParameter(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, "scroll_comment_top").toString();
            if (this.s.getType() == 508) {
                v(view, track);
            } else {
                w(view, builder, track);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.mall.base.a.a.c, com.xunmeng.pinduoduo.social.mall.base.a.a.a
    /* renamed from: b */
    public void d(com.xunmeng.pinduoduo.social.mall.a.c.d dVar) {
        if (com.android.efix.d.c(new Object[]{dVar}, this, f22272a, false, 14147).f1422a) {
            return;
        }
        super.d(dVar);
        C();
        B();
        D();
    }

    public p(View view, RecyclerView recyclerView) {
        super(view, recyclerView);
        this.x = (TextView) view.findViewById(R.id.pdd_res_0x7f091be2);
        this.y = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0907df);
        this.z = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f090677);
        this.A = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0907d9);
        ((LinearLayout) view.findViewById(R.id.pdd_res_0x7f090eb4)).setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.q
            private final p b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.i(view2);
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
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        });
        ((LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e02)).setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.r
            private final p b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.j(view2);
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
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(String str) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(String str) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(String str) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(String str) {
    }
}
