package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.view.AvatarListLayoutV2;
import com.xunmeng.pinduoduo.social.new_moments.event.SectionEvent;
import com.xunmeng.pinduoduo.timeline.entity.ModuleGuideStarFriendData;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.extension.utils.ExtensionMeasureUtils;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class oa extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.b.h> implements com.xunmeng.pinduoduo.social.common.view.q {
    private static final int t = ScreenUtil.dip2px(75.0f);
    private ModuleGuideStarFriendData P;
    private final RoundedImageView m;
    private final TextView n;
    private final TextView o;
    private final FlexibleTextView p;
    private boolean q;
    private ValueAnimator r;
    private AvatarListLayoutV2 s;

    private void S() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.r = ofFloat;
        ofFloat.setInterpolator(new DecelerateInterpolator());
        this.r.setDuration(200L);
        final ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        this.r.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this, layoutParams) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.oc

            /* renamed from: a  reason: collision with root package name */
            private final oa f24192a;
            private final ViewGroup.LayoutParams b;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f24192a.l(this.b, valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24192a = this;
                this.b = layoutParams;
            }
        });
        this.r.start();
    }

    private void Q(ModuleGuideStarFriendData moduleGuideStarFriendData) {
        float f;
        float f2;
        float f3;
        this.s.setVisibility(0);
        this.s.setImages(a.b.h(moduleGuideStarFriendData.getOtherFrdList()).m(ob.f24191a).j());
        TextView textView = this.n;
        float f4 = 15.0f;
        if (this.q) {
            f = 11.0f;
        } else {
            f = 15.0f;
        }
        textView.setTextSize(1, f);
        TextView textView2 = this.o;
        if (this.q) {
            f2 = 10.0f;
        } else {
            f2 = 13.0f;
        }
        textView2.setTextSize(1, f2);
        String string = ImString.getString((int) R.string.app_timeline_guide_star_friend_cell_title_v2);
        com.xunmeng.pinduoduo.rich.g.a(string).f(com.xunmeng.pinduoduo.aop_defensor.l.m(string) - 2, com.xunmeng.pinduoduo.aop_defensor.l.m(string), -2085340).q(this.n);
        Drawable drawable = android.support.v4.app.a.getDrawable(this.itemView.getContext(), R.drawable.pdd_res_0x7f07045c);
        if (drawable != null) {
            if (this.q) {
                f3 = 12.0f;
            } else {
                f3 = 14.0f;
            }
            int dip2px = ScreenUtil.dip2px(f3);
            if (!this.q) {
                f4 = 18.0f;
            }
            drawable.setBounds(0, 0, dip2px, ScreenUtil.dip2px(f4));
            this.n.setCompoundDrawables(null, null, drawable, null);
            this.n.setCompoundDrawablePadding(ScreenUtil.dip2px(4.0f));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, ImString.getString((int) R.string.app_timeline_guide_star_friend_cell_sub_title_v2));
        this.o.setCompoundDrawables(null, null, null, null);
    }

    private void R(ModuleGuideStarFriendData moduleGuideStarFriendData) {
        int i;
        this.s.setVisibility(8);
        this.n.setTextSize(1, 15.0f);
        this.o.setTextSize(1, 13.0f);
        int i2 = 0;
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, ImString.getString(R.string.app_timeline_guide_star_friend_cell_title, ExtensionMeasureUtils.ellipsizeWithPointer(this.n.getPaint(), Math.max(0.0f, Math.max(0, ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(160.0f)) - ExtensionMeasureUtils.measureTextWidth(this.n.getPaint(), ImString.getString((int) R.string.app_timeline_guide_star_friend_cell_title_extra))), moduleGuideStarFriendData.getDisplayName(), false)));
        this.n.setCompoundDrawables(null, null, null, null);
        Object[] objArr = new Object[1];
        if (moduleGuideStarFriendData.getGender() == 1) {
            i = R.string.app_timeline_male;
        } else {
            i = R.string.app_timeline_female;
        }
        objArr[0] = ImString.getString(i);
        String string = ImString.getString(R.string.app_timeline_guide_star_friend_cell_sub_title, objArr);
        com.xunmeng.pinduoduo.rich.g.a(string).f(com.xunmeng.pinduoduo.aop_defensor.l.m(string) - 2, com.xunmeng.pinduoduo.aop_defensor.l.m(string), -2085340).q(this.o);
        Drawable drawable = android.support.v4.app.a.getDrawable(this.itemView.getContext(), R.drawable.pdd_res_0x7f07045c);
        if (drawable != null) {
            drawable.setBounds(0, 0, ScreenUtil.dip2px(11.0f), ScreenUtil.dip2px(15.0f));
            this.o.setCompoundDrawables(null, null, drawable, null);
            TextView textView = this.o;
            if (!this.q) {
                i2 = ScreenUtil.dip2px(2.0f);
            }
            textView.setCompoundDrawablePadding(i2);
        }
    }

    private boolean U() {
        ModuleGuideStarFriendData moduleGuideStarFriendData = this.P;
        if (moduleGuideStarFriendData != null && com.xunmeng.pinduoduo.aop_defensor.l.u(moduleGuideStarFriendData.getOtherFrdList()) > 0) {
            return true;
        }
        return false;
    }

    private void V(final ModuleGuideStarFriendData moduleGuideStarFriendData) {
        if (moduleGuideStarFriendData == null) {
            return;
        }
        FriendInfo convertToFriendInfo = moduleGuideStarFriendData.convertToFriendInfo();
        final Activity d = com.xunmeng.pinduoduo.util.x.d(this.itemView.getContext());
        if (d instanceof BaseActivity) {
            com.xunmeng.pinduoduo.social.common.star_friend.d.e(((BaseActivity) d).requestTag(), true, convertToFriendInfo, new com.xunmeng.pinduoduo.social.common.service.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.oa.1
                @Override // com.xunmeng.pinduoduo.social.common.service.a
                public void a(int i, JSONObject jSONObject) {
                    if (!com.xunmeng.pinduoduo.util.x.a(oa.this.itemView.getContext())) {
                        return;
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075jD", "0");
                    ActivityToastUtil.showActivityToast(d, (int) R.string.app_timeline_guide_star_friend_cell_confirm_success);
                    oa.this.g(moduleGuideStarFriendData);
                }

                @Override // com.xunmeng.pinduoduo.social.common.service.a
                public void b(String str) {
                    if (!com.xunmeng.pinduoduo.util.x.a(oa.this.itemView.getContext())) {
                        return;
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075k8", "0");
                    if (TextUtils.isEmpty(str)) {
                        com.xunmeng.pinduoduo.timeline.b.bo.b();
                    } else {
                        ActivityToastUtil.showActivityToast(d, str);
                    }
                }
            });
        }
    }

    private void W(final ModuleGuideStarFriendData moduleGuideStarFriendData) {
        if (moduleGuideStarFriendData == null) {
            return;
        }
        List<StarFriendEntity> friendInfoList = moduleGuideStarFriendData.getFriendInfoList();
        final Activity d = com.xunmeng.pinduoduo.util.x.d(this.itemView.getContext());
        if (d instanceof BaseActivity) {
            com.xunmeng.pinduoduo.social.common.star_friend.d.g(((BaseActivity) d).requestTag(), true, friendInfoList, new ModuleServiceCallback(this, d, moduleGuideStarFriendData) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.od

                /* renamed from: a  reason: collision with root package name */
                private final oa f24193a;
                private final Activity b;
                private final ModuleGuideStarFriendData c;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f24193a.h(this.b, this.c, (String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24193a = this;
                    this.b = d;
                    this.c = moduleGuideStarFriendData;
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
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.b.h hVar) {
        boolean z;
        if (ScreenUtil.getDisplayWidth(this.itemView.getContext()) < ScreenUtil.dip2px(360.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.q = z;
        ModuleGuideStarFriendData moduleGuideStarFriendData = hVar.f23870a;
        this.P = moduleGuideStarFriendData;
        if (moduleGuideStarFriendData == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(moduleGuideStarFriendData.getAvatar()).centerCrop().into(this.m);
        if (U()) {
            Q(moduleGuideStarFriendData);
        } else {
            R(moduleGuideStarFriendData);
        }
        if (!moduleGuideStarFriendData.isHasShowAnimator()) {
            moduleGuideStarFriendData.setHasShowAnimator(true);
            S();
        } else if (!T()) {
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            layoutParams.height = t;
            this.itemView.setAlpha(1.0f);
            this.itemView.setLayoutParams(layoutParams);
        }
    }

    public void g(ModuleGuideStarFriendData moduleGuideStarFriendData) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("broadcast_sn", moduleGuideStarFriendData.getBroadcastSn());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        if (this.y != null) {
            this.y.h(SectionEvent.obtain("cell_action_remove_one_guide_star_friend_multi", jSONObject));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(Activity activity, ModuleGuideStarFriendData moduleGuideStarFriendData, String str) {
        if (!com.xunmeng.pinduoduo.util.x.a(this.itemView.getContext())) {
            return;
        }
        if (str != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075jI", "0");
            ActivityToastUtil.showActivityToast(activity, (int) R.string.app_timeline_guide_star_friend_cell_confirm_success);
            g(moduleGuideStarFriendData);
            return;
        }
        com.xunmeng.pinduoduo.timeline.b.bo.b();
    }

    public oa(View view) {
        super(view);
        view.setOnClickListener(this);
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090691);
        this.m = roundedImageView;
        roundedImageView.setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        this.n = textView;
        textView.getPaint().setFakeBoldText(true);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f091bbe);
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0917df);
        this.p = flexibleTextView;
        this.s = (AvatarListLayoutV2) view.findViewById(R.id.pdd_res_0x7f090303);
        flexibleTextView.setOnClickListener(this);
        FlexibleIconView flexibleIconView = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f090674);
        if (flexibleIconView != null) {
            flexibleIconView.setOnClickListener(this);
        }
        flexibleTextView.setText(ImString.getString((int) R.string.app_timeline_guide_star_friend_cell_confirm_text));
    }

    private boolean T() {
        ValueAnimator valueAnimator;
        if (AbTest.instance().isFlowControl("ab_timeline_check_star_friend_cell_animator_6510", true) && (valueAnimator = this.r) != null && valueAnimator.isRunning()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090674) {
            if (this.P != null) {
                com.xunmeng.pinduoduo.timeline.service.di.aa(com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()));
                EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(7827295).appendSafely("module_type", (Object) Integer.valueOf(U() ? 1 : 0)).click().track();
                g(this.P);
            }
        } else if (id == R.id.pdd_res_0x7f0917df) {
            EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(7827294).appendSafely("module_type", (Object) Integer.valueOf(U() ? 1 : 0)).click().track();
            if (U()) {
                W(this.P);
            } else {
                V(this.P);
            }
        } else if (id == R.id.pdd_res_0x7f090691 && this.P != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("other_scid", this.P.getScid());
                jSONObject.put("display_name", this.P.getDisplayName());
                jSONObject.put("avatar", this.P.getAvatar());
                com.xunmeng.pinduoduo.social.common.b.f(this.itemView.getContext(), jSONObject);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        return com.xunmeng.pinduoduo.social.common.view.r.b(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(ViewGroup.LayoutParams layoutParams, ValueAnimator valueAnimator) {
        float d = com.xunmeng.pinduoduo.aop_defensor.p.d((Float) valueAnimator.getAnimatedValue());
        this.itemView.setAlpha(d);
        layoutParams.height = (int) (d * t);
        this.itemView.setLayoutParams(layoutParams);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
    }
}
