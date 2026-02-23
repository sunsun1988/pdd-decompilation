package com.xunmeng.pinduoduo.social.mall.a.b;

import android.net.Uri;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.mall.entity.Comment;
import com.xunmeng.pinduoduo.social.mall.entity.CommentInfo;
import com.xunmeng.pinduoduo.social.mall.entity.CommentUser;
import com.xunmeng.pinduoduo.social.mall.entity.ConversationInfo;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.social.mall.base.a.a.c<com.xunmeng.pinduoduo.social.mall.a.c.a> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22254a;
    private static final int h = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(44.0f);
    private final LinearLayout A;
    private final TextView B;
    private final FlexibleTextView C;
    private final TextView D;
    private final LinearLayout E;
    private final TextView F;
    private final FlexibleLinearLayout i;
    private final LinearLayout j;
    private final TextView x;
    private final FlexibleTextView y;
    private final TextView z;

    private void G(Comment comment, LinearLayout linearLayout, TextView textView, FlexibleTextView flexibleTextView, TextView textView2) {
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[]{comment, linearLayout, textView, flexibleTextView, textView2}, this, f22254a, false, 14139).f1422a) {
            return;
        }
        int i3 = 8;
        if (comment != null && comment.getFromUser() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(comment.getConversationInfoList()) > 0) {
            linearLayout.setVisibility(0);
            CommentUser fromUser = comment.getFromUser();
            String e = com.xunmeng.pinduoduo.social.common.util.ar.e(fromUser.getDisplayName(), 12);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, e);
            if (!TextUtils.isEmpty(e)) {
                i = (int) textView.getPaint().measureText(e);
            } else {
                i = 0;
            }
            if (fromUser.getIdType() == 1) {
                i3 = 0;
            }
            flexibleTextView.setVisibility(i3);
            if (fromUser.getIdType() == 1) {
                i2 = ((int) flexibleTextView.getPaint().measureText(ImString.get(R.string.app_social_mall_name))) + ScreenUtil.dip2px(10.0f);
            } else {
                i2 = 0;
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(comment.getConversationInfoList());
            while (V.hasNext()) {
                ConversationInfo conversationInfo = (ConversationInfo) V.next();
                if (conversationInfo.getType() == 1 && !TextUtils.isEmpty(conversationInfo.getContent())) {
                    textView2.setMaxWidth((h - i) - i2);
                    textView2.setText(com.xunmeng.pinduoduo.rich.g.a(com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.get(R.string.app_social_mall_reply_comments), conversationInfo.getContent())).a(com.xunmeng.pinduoduo.rich.d.m()).r(), TextView.BufferType.SPANNABLE);
                    return;
                }
            }
            return;
        }
        linearLayout.setVisibility(8);
    }

    private void H(int i) {
        int i2;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f22254a, false, 14141).f1422a) {
            return;
        }
        LinearLayout linearLayout = this.E;
        if (i > 2) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.F, com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.get(R.string.app_social_mall_view_all_comments), Integer.valueOf(i)));
    }

    private void I(View view, int i) {
        String str;
        if (com.android.efix.d.c(new Object[]{view, new Integer(i)}, this, f22254a, false, 14142).f1422a) {
            return;
        }
        PLog.logI("Mall.CommentInfoCell", "onClickComment position = " + i, "0");
        if (this.s != null && !TextUtils.isEmpty(this.s.getJumpUrl())) {
            CommentInfo commentInfo = this.s.getCommentInfo();
            String str2 = com.pushsdk.a.d;
            if (commentInfo != null && com.xunmeng.pinduoduo.aop_defensor.l.u(commentInfo.getCommentList()) > i) {
                str = ((Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(commentInfo.getCommentList(), i)).getCommentSn();
            } else {
                str = com.pushsdk.a.d;
            }
            Map<String, String> track = com.xunmeng.pinduoduo.social.mall.c.c.b(view.getContext(), this.s, this.o).pageElSn(8542277).click().track();
            if (this.s.getType() == 508) {
                v(view, track);
                return;
            }
            Uri.Builder appendQueryParameter = com.xunmeng.pinduoduo.aop_defensor.r.a(this.s.getJumpUrl()).buildUpon().appendQueryParameter(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, "scroll_target_comment");
            if (!TextUtils.isEmpty(str)) {
                str2 = str;
            }
            w(view, appendQueryParameter.appendQueryParameter("comment_sn", str2).toString(), track);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void g(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f22254a, false, 14143).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000752A", "0");
        if (this.s != null && !TextUtils.isEmpty(this.s.getJumpUrl())) {
            Map<String, String> track = com.xunmeng.pinduoduo.social.mall.c.c.b(view.getContext(), this.s, this.o).pageElSn(8542279).click().track();
            if (this.s.getType() == 508) {
                v(view, track);
            } else {
                w(view, com.xunmeng.pinduoduo.aop_defensor.r.a(this.s.getJumpUrl()).buildUpon().appendQueryParameter(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, "scroll_comment_top").toString(), track);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.mall.base.a.a.c, com.xunmeng.pinduoduo.social.mall.base.a.a.a
    /* renamed from: b */
    public void d(com.xunmeng.pinduoduo.social.mall.a.c.a aVar) {
        Comment comment;
        if (com.android.efix.d.c(new Object[]{aVar}, this, f22254a, false, 14136).f1422a) {
            return;
        }
        super.d(aVar);
        if (this.i.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.i.getLayoutParams();
            marginLayoutParams.topMargin = aVar.b;
            this.i.setLayoutParams(marginLayoutParams);
        }
        CommentInfo commentInfo = aVar.f22279a;
        List<Comment> commentList = commentInfo.getCommentList();
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(commentInfo.getCommentList());
        Comment comment2 = null;
        if (u > 0) {
            comment = (Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(commentList, 0);
        } else {
            comment = null;
        }
        G(comment, this.j, this.x, this.y, this.z);
        if (u > 1) {
            comment2 = (Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(commentList, 1);
        }
        G(comment2, this.A, this.B, this.C, this.D);
        H(commentInfo.getCommentCount());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        I(view, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        I(view, 0);
    }

    public a(View view, RecyclerView recyclerView) {
        super(view, recyclerView);
        this.i = (FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f0907a1);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e03);
        this.j = linearLayout;
        this.x = (TextView) view.findViewById(R.id.pdd_res_0x7f091c38);
        this.y = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0907e3);
        this.z = (TextView) view.findViewById(R.id.pdd_res_0x7f0917aa);
        linearLayout.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.b
            private final a b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.f(view2);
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
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e04);
        this.A = linearLayout2;
        this.B = (TextView) view.findViewById(R.id.pdd_res_0x7f091c39);
        this.C = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0907e4);
        this.D = (TextView) view.findViewById(R.id.pdd_res_0x7f0917ab);
        linearLayout2.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.c
            private final a b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.e(view2);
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
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e22);
        this.E = linearLayout3;
        this.F = (TextView) view.findViewById(R.id.pdd_res_0x7f0917d9);
        linearLayout3.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.d
            private final a b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.g(view2);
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
}
