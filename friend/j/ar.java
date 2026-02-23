package com.xunmeng.pinduoduo.friend.j;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.SocialFriendOperatorRecord;
import com.xunmeng.pinduoduo.social.common.view.RecommendFriendItemLayout;
import com.xunmeng.pinduoduo.ui.widget.helper.IExtendHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ar extends com.xunmeng.pinduoduo.dialog.b implements IExtendHolder {

    /* renamed from: a  reason: collision with root package name */
    public View f15480a;
    public View b;
    private RecommendFriendItemLayout e;
    private RecommendFriendItemLayout.a f;

    public void d(FriendInfo friendInfo) {
        this.itemView.setTag(friendInfo);
        RecommendFriendItemLayout recommendFriendItemLayout = this.e;
        if (recommendFriendItemLayout != null) {
            recommendFriendItemLayout.n(friendInfo);
        }
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.helper.Extension
    public float getActionWidth() {
        return this.b.getWidth();
    }

    public ar(final View view) {
        super(view);
        this.e = (RecommendFriendItemLayout) view.findViewById(R.id.pdd_res_0x7f091302);
        RecommendFriendItemLayout.a aVar = new RecommendFriendItemLayout.a() { // from class: com.xunmeng.pinduoduo.friend.j.ar.1
            @Override // com.xunmeng.pinduoduo.social.common.view.RecommendFriendItemLayout.a
            public void c(View view2) {
                FriendInfo friendInfo = (FriendInfo) view.getTag();
                SocialFriendOperatorRecord.a().b(friendInfo.getScid(), "ignore", "recommend");
                com.xunmeng.pinduoduo.friend.d.a.b().j(view2.getContext(), friendInfo, "RECOMMEND_LIST");
                EventTrackSafetyUtils.with(view2.getContext()).pageElSn(99079).append("scid", friendInfo.getScid()).append("pmkt", friendInfo.getPmkt()).click().track();
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.RecommendFriendItemLayout.a
            public void d(View view2) {
                FriendInfo friendInfo = (FriendInfo) view.getTag();
                SocialFriendOperatorRecord.a().b(friendInfo.getScid(), "accept", "recommend");
                com.xunmeng.pinduoduo.friend.d.a.b().g(view2.getContext(), friendInfo, "RECOMMEND_LIST");
                EventTrackSafetyUtils.with(view2.getContext()).pageElSn(3886216).append("scid", friendInfo.getScid()).append("pmkt", friendInfo.getPmkt()).click().track();
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.RecommendFriendItemLayout.a
            public void e(View view2) {
                FriendInfo friendInfo = (FriendInfo) view.getTag();
                SocialFriendOperatorRecord.a().b(friendInfo.getScid(), "add", "recommend");
                com.xunmeng.pinduoduo.friend.d.a.b().d(view2.getContext(), friendInfo, "RECOMMEND_LIST");
                EventTrackSafetyUtils.with(view2.getContext()).pageElSn(99802).append("scid", friendInfo.getScid()).append("pmkt", friendInfo.getPmkt()).click().track();
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.RecommendFriendItemLayout.a
            public void f(View view2) {
                FriendInfo friendInfo = (FriendInfo) view.getTag();
                com.xunmeng.pinduoduo.social.common.b.g(view2.getContext(), com.xunmeng.pinduoduo.friend.i.f.g(friendInfo, "10102"), EventTrackSafetyUtils.with(view2.getContext()).pageElSn(521113).append("p_rec", friendInfo.getpRec().toString()).append("rec_data_id", friendInfo.getRecDataId()).append("scid", friendInfo.getScid()).append("pmkt", friendInfo.getPmkt()).click().track());
            }
        };
        this.f = aVar;
        RecommendFriendItemLayout recommendFriendItemLayout = this.e;
        if (recommendFriendItemLayout != null) {
            recommendFriendItemLayout.q(aVar);
        }
    }

    public static ar c(ViewGroup viewGroup) {
        return new ar(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0279, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.helper.IExtendHolder
    public View getNormalView() {
        return this.f15480a;
    }
}
