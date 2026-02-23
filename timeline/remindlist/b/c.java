package com.xunmeng.pinduoduo.timeline.remindlist.b;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c extends RecyclerView.ViewHolder {
    private User d;
    private final TextView e;
    private final FlexibleIconView f;
    private final ImageView g;

    public static c a(ViewGroup viewGroup) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c066b, viewGroup, false));
    }

    private Map<String, String> h() {
        String str;
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(this.itemView.getContext());
        User user = this.d;
        if (user != null) {
            str = user.getScid();
        } else {
            str = com.pushsdk.a.d;
        }
        return with.append("friend_scid", str).pageElSn(6700595).click().track();
    }

    private void i() {
        User user = this.d;
        if (user != null) {
            if (user.isSelected()) {
                this.f.setText(ImString.getString((int) R.string.app_timeline_interaction_friend_select));
            } else {
                this.f.setText(com.pushsdk.a.d);
            }
        }
    }

    public void b(User user, boolean z, boolean z2) {
        int dip2px;
        int dip2px2;
        if (user != null) {
            this.d = user;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.itemView.getLayoutParams();
            if (z) {
                dip2px = ScreenUtil.dip2px(12.0f);
            } else {
                dip2px = ScreenUtil.dip2px(10.0f);
            }
            marginLayoutParams.leftMargin = dip2px;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.itemView.getLayoutParams();
            if (z2) {
                dip2px2 = ScreenUtil.dip2px(12.0f);
            } else {
                dip2px2 = ScreenUtil.dip2px(10.0f);
            }
            marginLayoutParams2.rightMargin = dip2px2;
            com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).transform(new com.xunmeng.pinduoduo.glide.a(this.itemView.getContext(), ScreenUtil.dip2px(0.5f), 167772160)).load(user.getAvatar()).into(this.g);
            i();
            if (user.isFriend()) {
                this.f.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, ImString.getString((int) R.string.app_timeline_interaction_friend_already));
                this.e.setTextColor(-6513508);
                return;
            }
            this.f.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, user.getDisplayName());
            this.e.setTextColor(-10849383);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view, View view2) {
        User user = this.d;
        if (user != null) {
            if (user.isFriend()) {
                if (com.xunmeng.pinduoduo.util.aa.a()) {
                    return;
                }
                com.xunmeng.pinduoduo.timeline.b.ar.h(view.getContext(), this.d.getScid(), this.d.getDisplayName(), this.d.getAvatar(), h());
                return;
            }
            h();
            User user2 = this.d;
            user2.setSelected(!user2.isSelected());
            i();
        }
    }

    private c(final View view) {
        super(view);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f0918a0);
        this.g = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.f = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f091b2d);
        view.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.d

            /* renamed from: a  reason: collision with root package name */
            private final c f24577a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f24577a.c(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24577a = this;
                this.b = view;
            }
        });
    }
}
