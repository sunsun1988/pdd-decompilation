package com.xunmeng.pinduoduo.social.topic.c;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.util.ActivityToastUtil;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.view.FlexiblePxqIconView;
import com.xunmeng.pinduoduo.social.topic.c.au;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.social.topic.view.TopicTextWrapperView;
import com.xunmeng.pinduoduo.timeline.a.h;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.util.ImString;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class au extends a implements com.xunmeng.pinduoduo.social.common.view.q {
    private View A;
    private TopicTextWrapperView B;
    private final RoundedImageView m;
    public TopicMoment p;
    protected ViewGroup q;
    protected FlexibleTextView r;
    private final FlexibleTextView u;
    private final FlexiblePxqIconView v;
    private final Context w;
    private final FlexibleIconView x;
    private final FlexibleIconView y;
    private int z;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.topic.c.au$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements h.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.social.topic.dialog.p f22428a;

        AnonymousClass1(com.xunmeng.pinduoduo.social.topic.dialog.p pVar) {
            this.f22428a = pVar;
        }

        @Override // com.xunmeng.pinduoduo.timeline.a.h.a
        public void d(boolean z) {
            if (!au.this.L_()) {
                return;
            }
            AlertDialogHelper.Builder onConfirm = AlertDialogHelper.build(au.this.itemView.getContext()).showCloseBtn(true).title(ImString.get(R.string.app_social_topic_post_delete_title)).content(ImString.get(R.string.app_social_topic_post_delete_sub_title)).confirm(ImString.get(R.string.app_social_topic_moment_delete_confirm)).cancel(ImString.get(R.string.app_social_topic_reset_answer_cancel)).onConfirm(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.topic.c.bb

                /* renamed from: a  reason: collision with root package name */
                private final au.AnonymousClass1 f22436a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f22436a.e(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22436a = this;
                }
            });
            final com.xunmeng.pinduoduo.social.topic.dialog.p pVar = this.f22428a;
            onConfirm.onDismiss(new DialogInterface.OnDismissListener(pVar) { // from class: com.xunmeng.pinduoduo.social.topic.c.bc

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.social.topic.dialog.p f22437a;

                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    this.f22437a.dismiss();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22437a = pVar;
                }
            }).canceledOnTouchOutside(false).show();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(View view) {
            com.xunmeng.pinduoduo.social.topic.b.ai.a(au.this.p, au.this.L_(), "TopicUserInfoHolder", au.this.itemView.getContext());
        }
    }

    public void n(TopicMoment topicMoment, UniversalDetailConDef universalDetailConDef, int i) {
        String displayName;
        if (topicMoment == null) {
            g(false);
            return;
        }
        g(true);
        this.p = topicMoment;
        this.z = i;
        this.itemView.setTag(universalDetailConDef);
        this.x.setTag(topicMoment);
        FlexibleIconView flexibleIconView = this.y;
        if (flexibleIconView != null) {
            flexibleIconView.setVisibility(0);
        }
        User user = topicMoment.getUser();
        if (user != null) {
            if (TextUtils.isEmpty(user.getDisplayName())) {
                displayName = ImString.get(R.string.im_default_nickname);
            } else {
                displayName = user.getDisplayName();
            }
            C(user);
            com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(user.getAvatar()).centerCrop().into(this.m);
            if (displayName != null) {
                this.u.setText(displayName);
            }
        }
        o();
    }

    private void D(View view, TopicMoment topicMoment) {
        if (view != null && topicMoment != null && topicMoment.getUser() != null) {
            User user = topicMoment.getUser();
            if (TextUtils.isEmpty(user.getLinkUrl())) {
                return;
            }
            RouterService.getInstance().builder(view.getContext(), user.getLinkUrl()).t(com.xunmeng.pinduoduo.social.topic.b.al.a(view.getContext(), topicMoment).pageElSn(6565116).click().track()).r();
        }
    }

    private void F() {
        User user;
        if (this.p == null || !L_() || (user = this.p.getUser()) == null) {
            return;
        }
        if (k(user)) {
            com.xunmeng.pinduoduo.social.topic.dialog.p pVar = new com.xunmeng.pinduoduo.social.topic.dialog.p(this.itemView.getContext(), R.layout.pdd_res_0x7f0c072c);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.social.topic.dialog.b_3");
            pVar.a(new AnonymousClass1(pVar));
            pVar.show();
            return;
        }
        com.xunmeng.pinduoduo.social.topic.dialog.q qVar = new com.xunmeng.pinduoduo.social.topic.dialog.q(this.itemView.getContext(), R.layout.pdd_res_0x7f0c072c, this.p);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.social.topic.dialog.c_3");
        qVar.show();
    }

    public static au s(ViewGroup viewGroup) {
        return new au(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05c3, viewGroup, false));
    }

    protected void o() {
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.p).h(av.f22429a).h(aw.f22430a).j(com.pushsdk.a.d);
        UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.p).h(ax.f22431a).j(null);
        boolean z = !TextUtils.isEmpty(str);
        ViewGroup viewGroup = this.q;
        if (viewGroup != null) {
            if (z) {
                this.B.setVisibility(8);
                this.q.setVisibility(0);
                this.r.setVisibility(0);
                this.r.setText(str);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.A, 0);
            } else if (universalDetailConDef != null) {
                viewGroup.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.A, 8);
                this.r.setVisibility(8);
                this.B.setVisibility(0);
                this.B.b(universalDetailConDef);
            } else {
                viewGroup.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.optBoolean("executed")) {
            MessageCenter.getInstance().send(new Message0("PDDMomentsDelayRefreshOnShareSucc"));
            ActivityToastUtil.showActivityToast((Activity) this.w, ImString.get(R.string.app_social_topic_share_success));
            return;
        }
        ActivityToastUtil.showActivityToast((Activity) this.w, ImString.get(R.string.app_social_topic_network_error));
    }

    public au(View view) {
        super(view);
        this.w = view.getContext();
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909d4);
        this.m = roundedImageView;
        if (roundedImageView != null) {
            roundedImageView.setOnClickListener(this);
        }
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091c3f);
        this.u = flexibleTextView;
        if (flexibleTextView != null) {
            flexibleTextView.setOnClickListener(this);
        }
        FlexiblePxqIconView flexiblePxqIconView = (FlexiblePxqIconView) view.findViewById(R.id.pdd_res_0x7f091c96);
        this.v = flexiblePxqIconView;
        if (flexiblePxqIconView != null) {
            flexiblePxqIconView.setOnClickListener(this);
        }
        FlexibleIconView flexibleIconView = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f0908f5);
        this.x = flexibleIconView;
        if (flexibleIconView != null) {
            flexibleIconView.setOnClickListener(this);
        }
        FlexibleIconView flexibleIconView2 = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f0908f6);
        this.y = flexibleIconView2;
        if (flexibleIconView2 != null) {
            flexibleIconView2.setOnClickListener(this);
        }
        this.A = view.findViewById(R.id.pdd_res_0x7f091b61);
        this.B = (TopicTextWrapperView) view.findViewById(R.id.pdd_res_0x7f091642);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090f78);
        this.q = viewGroup;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(this);
        }
        this.r = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091c3d);
    }

    private void C(User user) {
        if (!user.getUserTagList().isEmpty()) {
            this.v.setVisibility(0);
            this.v.setText((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(user.getUserTagList(), 0));
        } else if (!k(user) && user.isFriend) {
            this.v.setVisibility(0);
            this.v.setText(ImString.getString((int) R.string.app_social_topic_friend));
        } else {
            this.v.setVisibility(8);
        }
    }

    private void E() {
        com.xunmeng.pinduoduo.social.topic.e.g.a().d(this.itemView.getContext(), this.p, this.z, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.social.topic.c.ba

            /* renamed from: a  reason: collision with root package name */
            private final au f22435a;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                this.f22435a.t((JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22435a = this;
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str, String str2) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        if (view.getId() == R.id.pdd_res_0x7f0908f5) {
            F();
        } else if (view.getId() == R.id.pdd_res_0x7f0908f6) {
            E();
            com.xunmeng.pinduoduo.social.topic.b.al.a(this.w, this.p).pageElSn(6565118).click().track();
        } else if (view.getId() != R.id.pdd_res_0x7f0909d4 && view.getId() != R.id.pdd_res_0x7f091c3f) {
            if (view.getId() == R.id.pdd_res_0x7f090f78) {
                String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.p).h(ay.f22432a).h(az.f22433a).j(com.pushsdk.a.d);
                if (!TextUtils.isEmpty(str)) {
                    RouterService.getInstance().builder(this.itemView.getContext(), str).t(com.xunmeng.pinduoduo.social.topic.b.al.a(this.w, this.p).pageElSn(7081144).click().track()).r();
                }
            }
        } else {
            D(view, this.p);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        return com.xunmeng.pinduoduo.social.common.view.r.b(this);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
    }
}
