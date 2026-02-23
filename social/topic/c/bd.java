package com.xunmeng.pinduoduo.social.topic.c;

import android.content.DialogInterface;
import android.support.v4.content.ContextCompat;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.topic.c.bd;
import com.xunmeng.pinduoduo.social.topic.entity.FriendZoneInfo;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.timeline.a.h;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bd extends aa {
    private final boolean u;
    private final FlexibleIconView v;
    private boolean w;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.topic.c.bd$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements h.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.social.topic.dialog.p f22438a;

        AnonymousClass1(com.xunmeng.pinduoduo.social.topic.dialog.p pVar) {
            this.f22438a = pVar;
        }

        @Override // com.xunmeng.pinduoduo.timeline.a.h.a
        public void d(boolean z) {
            if (!bd.this.L_() || bd.this.o == null) {
                return;
            }
            AlertDialogHelper.Builder onConfirm = AlertDialogHelper.build(bd.this.itemView.getContext()).showCloseBtn(true).title(ImString.get(R.string.app_social_topic_post_delete_title)).content(ImString.get(R.string.app_social_topic_post_delete_sub_title)).confirm(ImString.get(R.string.app_social_topic_moment_delete_confirm)).cancel(ImString.get(R.string.app_social_topic_reset_answer_cancel)).onConfirm(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.topic.c.bg

                /* renamed from: a  reason: collision with root package name */
                private final bd.AnonymousClass1 f22441a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f22441a.e(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22441a = this;
                }
            });
            final com.xunmeng.pinduoduo.social.topic.dialog.p pVar = this.f22438a;
            onConfirm.onDismiss(new DialogInterface.OnDismissListener(pVar) { // from class: com.xunmeng.pinduoduo.social.topic.c.bh

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.social.topic.dialog.p f22442a;

                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    this.f22442a.dismiss();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22442a = pVar;
                }
            }).canceledOnTouchOutside(false).show();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(View view) {
            com.xunmeng.pinduoduo.social.topic.b.ai.a(bd.this.o, bd.this.L_(), "TopicUserProfileInfoHolder", bd.this.itemView.getContext());
        }
    }

    public static bd r(ViewGroup viewGroup) {
        return new bd(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05c4, viewGroup, false));
    }

    private void x() {
        if (this.o == null || !L_() || this.o.getUser() == null) {
            return;
        }
        com.xunmeng.pinduoduo.social.topic.dialog.p pVar = new com.xunmeng.pinduoduo.social.topic.dialog.p(this.itemView.getContext(), R.layout.pdd_res_0x7f0c072c);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.social.topic.dialog.b_3");
        pVar.a(new AnonymousClass1(pVar));
        pVar.show();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.c.aa
    protected void q(FriendZoneInfo friendZoneInfo) {
        int i;
        if (this.v != null) {
            User user = (User) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.o).h(be.f22439a).j(null);
            FlexibleIconView flexibleIconView = this.v;
            if (this.w && k(user) && friendZoneInfo.getActionType() == 1) {
                i = 0;
            } else {
                i = 8;
            }
            flexibleIconView.setVisibility(i);
            this.v.setOnClickListener(this);
        }
        if (this.n == null) {
            return;
        }
        String topicName = friendZoneInfo.getTopicName();
        final String topicLinkUrl = friendZoneInfo.getTopicLinkUrl();
        int color = ContextCompat.getColor(this.itemView.getContext(), R.color.pdd_res_0x7f060258);
        int color2 = ContextCompat.getColor(this.itemView.getContext(), R.color.pdd_res_0x7f060247);
        if (topicName == null) {
            this.n.setVisibility(8);
            return;
        }
        if (this.u) {
            this.n.setMovementMethod(new com.xunmeng.pinduoduo.social.common.s.e());
        } else {
            this.n.setMovementMethod(new com.xunmeng.pinduoduo.rich.span.p(null));
        }
        this.n.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ImString.getString((int) R.string.app_social_topic_topic_name_pre));
        spannableStringBuilder.append((CharSequence) topicName);
        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.rich.span.r(color, color2, 0, new View.OnClickListener(this, topicLinkUrl) { // from class: com.xunmeng.pinduoduo.social.topic.c.bf

            /* renamed from: a  reason: collision with root package name */
            private final bd f22440a;
            private final String b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22440a.t(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22440a = this;
                this.b = topicLinkUrl;
            }
        }), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(topicName), spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) friendZoneInfo.getActionText());
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, spannableStringBuilder);
    }

    public void s(TopicMoment topicMoment, boolean z) {
        this.w = z;
        p(topicMoment);
    }

    public bd(View view) {
        super(view);
        this.u = ci.af();
        this.v = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f0908f5);
        if (this.n != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.n.getLayoutParams();
            marginLayoutParams.leftMargin = ScreenUtil.dip2px(10.0f);
            this.n.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        if (view.getId() == R.id.pdd_res_0x7f0908f5) {
            x();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(String str, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (str != null) {
            RouterService.getInstance().go(this.itemView.getContext(), str, null);
        }
        com.xunmeng.pinduoduo.social.topic.b.al.a(this.itemView.getContext(), this.o).pageElSn(7354734).click().track();
    }
}
