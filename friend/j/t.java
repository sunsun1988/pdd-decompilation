package com.xunmeng.pinduoduo.friend.j;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.view.GenderTextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t extends p {

    /* renamed from: a  reason: collision with root package name */
    public RoundedImageView f15499a;
    public TextView b;
    public GenderTextView c;
    public LinearLayout d;
    public LinearLayout e;
    public TextView f;
    public View g;
    private View j;
    private View.OnClickListener k;

    public void i(FriendInfo friendInfo) {
        if (friendInfo != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, friendInfo.getDisplayName());
            com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(friendInfo.getAvatar()).centerCrop().build().into(this.f15499a);
            this.c.c(friendInfo.getGender(), friendInfo.getBirthDay());
            this.e.setTag(friendInfo);
        }
    }

    public t(View view) {
        super(view);
        this.k = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.friend.j.t.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (view2.getTag() instanceof FriendInfo) {
                    FriendInfo friendInfo = (FriendInfo) view2.getTag();
                    com.xunmeng.pinduoduo.social.common.b.f(view2.getContext(), com.xunmeng.pinduoduo.friend.i.f.f(friendInfo, true));
                    EventTrackSafetyUtils.with(view2.getContext()).pageElSn(1840116).append("scid", friendInfo.getScid()).append("friend_type", friendInfo.getFriendType()).click().track();
                }
            }
        };
        this.f15499a = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c8);
        this.c = (GenderTextView) view.findViewById(R.id.pdd_res_0x7f090a9c);
        this.d = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f6d);
        this.e = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f1d);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091b8f);
        this.g = view.findViewById(R.id.pdd_res_0x7f091cd2);
        this.j = view.findViewById(R.id.pdd_res_0x7f090072);
        this.e.setOnClickListener(this.k);
    }

    public static t h(ViewGroup viewGroup) {
        return new t(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c027e, viewGroup, false));
    }
}
