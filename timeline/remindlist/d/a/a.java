package com.xunmeng.pinduoduo.timeline.remindlist.d.a;

import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.view.View;
import android.view.ViewStub;
import com.aimi.android.common.auth.PDDUserGender;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.timeline.remindlist.constant.RemindListConsts;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.Remind;
import com.xunmeng.pinduoduo.timeline.service.di;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends d {
    private void D(FlexibleTextView flexibleTextView) {
        android.support.constraint.a aVar = new android.support.constraint.a();
        aVar.a(this.r);
        aVar.f(flexibleTextView.getId(), 3, R.id.pdd_res_0x7f0904bf, 3);
        aVar.f(flexibleTextView.getId(), 4, R.id.pdd_res_0x7f0904bf, 4);
        aVar.e(flexibleTextView.getId(), 2, R.id.pdd_res_0x7f0904bf, 1, RemindListConsts.g);
        aVar.f(R.id.pdd_res_0x7f09047c, 2, flexibleTextView.getId(), 1);
        aVar.c(this.r);
    }

    private void F(final FlexibleTextView flexibleTextView, final Remind remind, final View.OnClickListener onClickListener, final Fragment fragment) {
        flexibleTextView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this, flexibleTextView, remind, fragment, onClickListener) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.d.a.b
            private final a b;
            private final FlexibleTextView c;
            private final Remind d;
            private final Fragment e;
            private final View.OnClickListener f;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view) {
                this.b.o(this.c, this.d, this.e, this.f, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = flexibleTextView;
                this.d = remind;
                this.e = fragment;
                this.f = onClickListener;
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

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.d.a.d
    protected int m() {
        return ScreenUtil.dip2px(12.0f);
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.d.a.d
    protected int n() {
        return ScreenUtil.dip2px(6.0f);
    }

    private void E(FlexibleTextView flexibleTextView, Remind remind, g.a aVar, StringBuilder sb) {
        sb.append(ImString.format(R.string.app_timeline_interaction_comment_on_keyboard, com.xunmeng.pinduoduo.timeline.remindlist.d.d.f(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(Integer.valueOf(remind.getGender())).j(Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.h.c(PDDUserGender.UNKNOWN.code)))))));
        flexibleTextView.setText(aVar.d(sb.toString()).c().r());
        this.s = y(flexibleTextView, sb.toString());
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.d.a.d
    protected void i(FlexibleTextView flexibleTextView, Remind remind, g.a aVar, StringBuilder sb) {
        sb.append(ImString.get(R.string.app_timeline_interaction_comment_on_keyboard_for_success));
        flexibleTextView.setText(aVar.d(sb.toString()).c().r());
        this.s = y(flexibleTextView, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(FlexibleTextView flexibleTextView, final Remind remind, final Fragment fragment, final View.OnClickListener onClickListener, View view) {
        com.xunmeng.pinduoduo.timeline.remindlist.d.c.a(flexibleTextView.getContext(), remind.getRemindSn(), remind.getInteractionStorageType()).pageElSn(7561363).click().track();
        com.xunmeng.pinduoduo.timeline.remindlist.d.d.d(this.r, (PDDFragment) fragment, remind.getReplyBtnJumpUrl(), null, remind, "InteractionCommentOnKeyboardDataLoader", new com.xunmeng.pinduoduo.arch.foundation.a.a(this, fragment, remind, onClickListener) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.d.a.c
            private final a b;
            private final Fragment c;
            private final Remind d;
            private final View.OnClickListener e;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.p(this.c, this.d, this.e, (JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = fragment;
                this.d = remind;
                this.e = onClickListener;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(Fragment fragment, Remind remind, View.OnClickListener onClickListener, JSONObject jSONObject) {
        if (x.c(fragment) && jSONObject.optBoolean("success")) {
            remind.setQuickCommentState(2);
            di.A(remind.getRemindSn(), 2);
            t(remind, fragment, onClickListener);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.d.a.d
    protected void g(FlexibleTextView flexibleTextView, Remind remind, g.a aVar, StringBuilder sb) {
        E(flexibleTextView, remind, aVar, sb);
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.d.a.d
    protected void h(FlexibleTextView flexibleTextView, Remind remind, g.a aVar, StringBuilder sb) {
        E(flexibleTextView, remind, aVar, sb);
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.d.a.d
    protected void j(FlexibleTextView flexibleTextView, Remind remind, View.OnClickListener onClickListener, Fragment fragment) {
        F(flexibleTextView, remind, onClickListener, fragment);
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.d.a.d
    protected void k(FlexibleTextView flexibleTextView, Remind remind, View.OnClickListener onClickListener, Fragment fragment) {
        F(flexibleTextView, remind, onClickListener, fragment);
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.d.a.d
    protected void l(FlexibleTextView flexibleTextView, Remind remind, View.OnClickListener onClickListener, Fragment fragment) {
        G(flexibleTextView, onClickListener);
    }

    public a(ViewStub viewStub, ConstraintLayout constraintLayout) {
        super(viewStub, constraintLayout);
    }

    private void G(FlexibleTextView flexibleTextView, View.OnClickListener onClickListener) {
        flexibleTextView.setOnClickListener(onClickListener);
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.d.a.d
    protected void d(FlexibleTextView flexibleTextView) {
        D(flexibleTextView);
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.d.a.d
    protected void e(FlexibleTextView flexibleTextView) {
        D(flexibleTextView);
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.d.a.d
    protected void f(FlexibleTextView flexibleTextView) {
        D(flexibleTextView);
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.d.a.d
    protected boolean a() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.d.a.d
    protected boolean b() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.d.a.d
    protected boolean c() {
        return true;
    }
}
