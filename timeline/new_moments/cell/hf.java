package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Space;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.rich.span.j;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class hf extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.k> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24048a;
    public final FlexibleLinearLayout f;
    private final TextView n;
    private final TextView o;
    private final View p;
    private final Space q;

    private void P(Moment moment, List<User> list) {
        if (!com.android.efix.d.c(new Object[]{moment, list}, this, f24048a, false, 23752).f1422a && moment.isShowQuoter() && com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 1 && com.xunmeng.pinduoduo.aop_defensor.l.u(moment.getComments()) == 0 && this.o.getVisibility() != 0) {
            moment.setShowQuoter(false);
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setDuration(300L);
            valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
            int dip2px = ScreenUtil.dip2px(48.0f);
            final RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) this.itemView.getLayoutParams();
            valueAnimator.setValues(PropertyValuesHolder.ofInt("height", 0, dip2px));
            this.f.getLayoutParams().height = ScreenUtil.dip2px(32.0f);
            this.f.requestLayout();
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this, layoutParams) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.hi

                /* renamed from: a  reason: collision with root package name */
                private final hf f24052a;
                private final RecyclerView.LayoutParams b;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    this.f24052a.h(this.b, valueAnimator2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24052a = this;
                    this.b = layoutParams;
                }
            });
            valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.hf.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f24049a;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (com.android.efix.d.c(new Object[]{animator}, this, f24049a, false, 23729).f1422a) {
                        return;
                    }
                    hf.this.itemView.getLayoutParams().height = -2;
                    hf.this.f.getLayoutParams().height = -2;
                    hf.this.f.requestLayout();
                }
            });
            valueAnimator.start();
        }
    }

    private void r() {
        if (com.android.efix.d.c(new Object[0], this, f24048a, false, 23731).f1422a) {
            return;
        }
        this.q.setVisibility(8);
        this.n.setVisibility(8);
        this.o.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 8);
        this.f.setVisibility(8);
        this.f.getRender().as().d(0.0f).e(0.0f).o();
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: g */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.k kVar) {
        Moment moment;
        boolean z;
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{kVar}, this, f24048a, false, 23740).f1422a || (moment = kVar.f22316a) == null) {
            return;
        }
        r();
        if (!moment.getQuoters().isEmpty()) {
            this.n.setVisibility(0);
            t(moment.getQuoters());
            z = true;
        } else {
            z = false;
        }
        if (this.x != null && this.x.u() && !moment.getFollowBuyFriend().isEmpty()) {
            this.o.setVisibility(0);
            s(moment.getFollowBuyFriend());
        } else {
            z2 = z;
        }
        if (z2) {
            this.f.setVisibility(0);
            if (moment.getComments().isEmpty()) {
                this.f.getRender().as().a(ScreenUtil.dip2px(3.0f)).o();
                this.q.setVisibility(0);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 0);
            }
        }
        P(moment, moment.getQuoters());
    }

    private void s(List<User> list) {
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[]{list}, this, f24048a, false, 23741).f1422a) {
            return;
        }
        g.a d = com.xunmeng.pinduoduo.rich.g.d(this.itemView.getContext());
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        Drawable mutate = this.itemView.getContext().getResources().getDrawable(R.drawable.pdd_res_0x7f07044c).mutate();
        mutate.setBounds(0, 0, ScreenUtil.dip2px(18.0f), ScreenUtil.dip2px(18.0f));
        Drawable o = android.support.v4.graphics.drawable.a.o(mutate);
        android.support.v4.graphics.drawable.a.f(o, this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f060212));
        com.xunmeng.pinduoduo.rich.span.f fVar = new com.xunmeng.pinduoduo.rich.span.f(o);
        fVar.a(0, ScreenUtil.dip2px(4.0f));
        d.n(0, sb.length(), fVar);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        boolean z = true;
        while (V.hasNext()) {
            final User user = (User) V.next();
            if (user != null) {
                if (z) {
                    z = false;
                } else {
                    sb.append("，");
                    d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("，"), sb.length(), new ForegroundColorSpan(-15395562));
                }
                if (TextUtils.isEmpty(user.getDisplayName())) {
                    user.setDisplayName(ImString.get(R.string.im_default_nickname));
                }
                String displayName = user.getDisplayName();
                if (!TextUtils.isEmpty(displayName)) {
                    i = com.xunmeng.pinduoduo.aop_defensor.l.m(displayName);
                } else {
                    i = 0;
                }
                sb.append(user.getDisplayName());
                String tag = user.getTag();
                if (!TextUtils.isEmpty(tag)) {
                    sb.append(" ");
                    d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(" "), sb.length(), new AbsoluteSizeSpan(3, true));
                    sb.append("#");
                    d.i(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), this.n, new j.a().c(tag).d(ScreenUtil.dip2px(15.0f)).e(ScreenUtil.dip2px(15.0f)).o());
                }
                if (!TextUtils.isEmpty(tag)) {
                    i2 = com.xunmeng.pinduoduo.aop_defensor.l.m(" ") + com.xunmeng.pinduoduo.aop_defensor.l.m("#");
                } else {
                    i2 = 0;
                }
                int color = this.itemView.getResources().getColor(R.color.pdd_res_0x7f060212);
                d.n((sb.length() - i) - i2, sb.length(), new com.xunmeng.pinduoduo.rich.span.r(color, color, 0, new View.OnClickListener(this, user) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.hg

                    /* renamed from: a  reason: collision with root package name */
                    private final hf f24050a;
                    private final User b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f24050a.m(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24050a = this;
                        this.b = user;
                    }
                }));
            }
        }
        d.n(0, sb.length(), new StyleSpan(1));
        String string = ImString.getString((int) R.string.app_timeline_moment_cell_follow_buy);
        sb.append(string);
        d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(string), sb.length(), new ForegroundColorSpan(-15395562));
        d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(string), sb.length(), new StyleSpan(0));
        d.l(new com.xunmeng.pinduoduo.social.common.s.f());
        d.c().d(sb.toString()).q(this.o);
    }

    private void t(List<User> list) {
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[]{list}, this, f24048a, false, 23742).f1422a) {
            return;
        }
        g.a d = com.xunmeng.pinduoduo.rich.g.d(this.itemView.getContext());
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        Drawable mutate = this.itemView.getContext().getResources().getDrawable(R.drawable.pdd_res_0x7f070458).mutate();
        mutate.setBounds(0, 0, ScreenUtil.dip2px(18.0f), ScreenUtil.dip2px(18.0f));
        Drawable o = android.support.v4.graphics.drawable.a.o(mutate);
        android.support.v4.graphics.drawable.a.f(o, this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f060212));
        com.xunmeng.pinduoduo.rich.span.f fVar = new com.xunmeng.pinduoduo.rich.span.f(o);
        fVar.a(0, ScreenUtil.dip2px(4.0f));
        d.n(0, sb.length(), fVar);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        boolean z = true;
        while (V.hasNext()) {
            final User user = (User) V.next();
            if (user != null) {
                if (z) {
                    z = false;
                } else {
                    sb.append("，");
                    d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("，"), sb.length(), new ForegroundColorSpan(-15395562));
                }
                if (TextUtils.isEmpty(user.getDisplayName())) {
                    user.setDisplayName(ImString.get(R.string.im_default_nickname));
                }
                String displayName = user.getDisplayName();
                if (!TextUtils.isEmpty(displayName)) {
                    i = com.xunmeng.pinduoduo.aop_defensor.l.m(displayName);
                } else {
                    i = 0;
                }
                sb.append(user.getDisplayName());
                String tag = user.getTag();
                if (!TextUtils.isEmpty(tag)) {
                    sb.append(" ");
                    d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(" "), sb.length(), new AbsoluteSizeSpan(3, true));
                    sb.append("#");
                    d.i(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), this.n, new j.a().c(tag).d(ScreenUtil.dip2px(15.0f)).e(ScreenUtil.dip2px(15.0f)).o());
                }
                if (!TextUtils.isEmpty(tag)) {
                    i2 = com.xunmeng.pinduoduo.aop_defensor.l.m(" ") + com.xunmeng.pinduoduo.aop_defensor.l.m("#");
                } else {
                    i2 = 0;
                }
                int color = this.itemView.getResources().getColor(R.color.pdd_res_0x7f060212);
                d.n((sb.length() - i) - i2, sb.length(), new com.xunmeng.pinduoduo.rich.span.r(color, color, 0, new View.OnClickListener(this, user) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.hh

                    /* renamed from: a  reason: collision with root package name */
                    private final hf f24051a;
                    private final User b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f24051a.l(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24051a = this;
                        this.b = user;
                    }
                }));
            }
        }
        d.l(new com.xunmeng.pinduoduo.social.common.s.f());
        d.n(0, sb.length(), new StyleSpan(1));
        d.c().d(sb.toString()).q(this.n);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(RecyclerView.LayoutParams layoutParams, ValueAnimator valueAnimator) {
        layoutParams.height = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) valueAnimator.getAnimatedValue("height"));
        this.itemView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(User user, View view) {
        if (user != null) {
            String linkUrl = user.getLinkUrl();
            if (!TextUtils.isEmpty(linkUrl)) {
                RouterService.getInstance().go(view.getContext(), linkUrl, null);
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("other_scid", user.getScid());
                jSONObject.put("display_name", user.getDisplayName());
                jSONObject.put("avatar", user.getAvatar());
                com.xunmeng.pinduoduo.social.common.b.f(this.itemView.getContext(), jSONObject);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(User user, View view) {
        if (user != null) {
            String linkUrl = user.getLinkUrl();
            if (!TextUtils.isEmpty(linkUrl)) {
                RouterService.getInstance().go(view.getContext(), linkUrl, null);
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("other_scid", user.getScid());
                jSONObject.put("display_name", user.getDisplayName());
                jSONObject.put("avatar", user.getAvatar());
                com.xunmeng.pinduoduo.social.common.b.f(this.itemView.getContext(), jSONObject);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    public hf(View view) {
        super(view);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091aa8);
        this.n = textView;
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f091892);
        this.o = textView2;
        this.p = view.findViewById(R.id.pdd_res_0x7f091dd2);
        this.q = (Space) view.findViewById(R.id.pdd_res_0x7f091585);
        this.f = (FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f0907a7);
        if (Build.VERSION.SDK_INT >= 17) {
            textView.setTextDirection(3);
            textView2.setTextDirection(3);
        }
    }
}
