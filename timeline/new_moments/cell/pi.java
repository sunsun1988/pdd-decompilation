package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.RoundedCornersTransformation;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.timeline.entity.RecentLockedTrendData;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class pi extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.b.l> {
    private final RoundedImageView h;
    private final TextView l;
    private final TextView m;
    private final TextView n;
    private final ImageView o;
    private final TextView p;
    private RecentLockedTrendData q;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.b.l lVar) {
        RecentLockedTrendData recentLockedTrendData = lVar.f23874a;
        this.q = recentLockedTrendData;
        if (recentLockedTrendData == null) {
            z(false);
            return;
        }
        z(true);
        User user = (User) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.q.getLockedModule()).h(pl.f24222a).j(null);
        if (user != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, user.getDisplayName());
            com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(user.getAvatar()).centerCrop().build().into(this.h);
        }
        ViewGroup.LayoutParams layoutParams = this.o.getLayoutParams();
        int displayWidth = (int) (ScreenUtil.getDisplayWidth(this.o.getContext()) * 0.48f);
        layoutParams.width = displayWidth;
        layoutParams.height = displayWidth;
        this.o.setLayoutParams(layoutParams);
        com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load("https://commimg.pddpic.com/upload/huaishi/84a811ce-e64b-4ae5-aa68-5c3f722194a0.png.slim.png").centerCrop().transform(new CenterCrop(this.itemView.getContext()), new RoundedCornersTransformation(this.itemView.getContext(), ScreenUtil.dip2px(2.0f), 0)).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.o);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, ImString.get(R.string.app_timeline_recent_locked_trend_tip));
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, ImString.get(R.string.app_timeline_recent_locked_trend_description));
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, ImString.get(R.string.app_timeline_recent_locked_trend_background_tip));
        this.p.setShadowLayer(2.0f, ScreenUtil.dip2px(0.0f), ScreenUtil.dip2px(0.5f), 939524096);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        User user = (User) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.q).h(pm.f24223a).h(pn.f24224a).j(null);
        if (user != null) {
            Map<String, String> track = EventTrackSafetyUtils.with(this.h.getContext()).pageElSn(7513536).click().track();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("other_scid", user.getScid());
                jSONObject.put("display_name", user.getDisplayName());
                jSONObject.put("avatar", user.getAvatar());
                com.xunmeng.pinduoduo.social.common.b.g(this.h.getContext(), jSONObject, track);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        User user = (User) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.q).h(po.f24225a).h(pp.f24226a).j(null);
        if (user != null) {
            Map<String, String> track = EventTrackSafetyUtils.with(this.h.getContext()).pageElSn(7513535).click().track();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("other_scid", user.getScid());
                jSONObject.put("display_name", user.getDisplayName());
                jSONObject.put("avatar", user.getAvatar());
                com.xunmeng.pinduoduo.social.common.b.g(this.h.getContext(), jSONObject, track);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    public pi(View view) {
        super(view);
        TextPaint paint;
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909ba);
        this.h = roundedImageView;
        if (roundedImageView != null) {
            roundedImageView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.pj
                private final pi b;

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
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f09171f);
        this.l = textView;
        if (textView != null) {
            textView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.pk
                private final pi b;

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
        }
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f09171e);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f09171c);
        this.o = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909bb);
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f09171d);
        this.p = textView2;
        if (textView2 != null && (paint = textView2.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
    }
}
