package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.view.View;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.SocialFriendOperatorRecord;
import com.xunmeng.pinduoduo.social.common.view.RecommendFriendItemLayout;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService;
import com.xunmeng.router.Router;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ax extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.q> {

    /* renamed from: a  reason: collision with root package name */
    public IMService f24325a;
    private RecommendFriendItemLayout g;
    private RecommendFriendItemLayout.b h;
    private RecommendFriendItemLayout.a l;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.q qVar) {
        FriendInfo friendInfo = qVar.f24309a;
        this.itemView.setTag(friendInfo);
        RecommendFriendItemLayout recommendFriendItemLayout = this.g;
        if (recommendFriendItemLayout != null) {
            recommendFriendItemLayout.n(friendInfo);
        }
    }

    public ax(final View view) {
        super(view);
        this.g = (RecommendFriendItemLayout) view.findViewById(R.id.pdd_res_0x7f091302);
        this.f24325a = (IMService) Router.build("route_app_im_service").getModuleService(IMService.class);
        this.h = new RecommendFriendItemLayout.b() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.ax.1
            @Override // com.xunmeng.pinduoduo.social.common.view.RecommendFriendItemLayout.b
            public void a(View view2) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075l0", "0");
                FriendInfo friendInfo = (FriendInfo) view.getTag();
                if (friendInfo != null) {
                    EventTrackSafetyUtils.with(view2.getContext()).pageElSn(7219966).append("scid", friendInfo.getScid()).append("pmkt", friendInfo.getPmkt()).impr().track();
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.RecommendFriendItemLayout.b
            public void b(View view2) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075l6", "0");
                FriendInfo friendInfo = (FriendInfo) view.getTag();
                if (friendInfo != null) {
                    EventTrackSafetyUtils.with(view2.getContext()).pageElSn(7219965).append("scid", friendInfo.getScid()).append("pmkt", friendInfo.getPmkt()).impr().track();
                }
            }
        };
        this.l = new RecommendFriendItemLayout.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.ax.2
            @Override // com.xunmeng.pinduoduo.social.common.view.RecommendFriendItemLayout.a
            public void c(View view2) {
                if (view.getTag() instanceof FriendInfo) {
                    FriendInfo friendInfo = (FriendInfo) view.getTag();
                    SocialFriendOperatorRecord.a().b(friendInfo.getScid(), "ignore", "recommend");
                    ax.this.f24325a.ignoreRecFriend(view.getContext(), friendInfo.getScid(), "HOME_PAGE");
                    EventTrackSafetyUtils.with(view2.getContext()).pageElSn(7219925).append("scid", friendInfo.getScid()).append("pmkt", friendInfo.getPmkt()).click().track();
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.RecommendFriendItemLayout.a
            public void d(View view2) {
                if (view.getTag() instanceof FriendInfo) {
                    FriendInfo friendInfo = (FriendInfo) view.getTag();
                    SocialFriendOperatorRecord.a().b(friendInfo.getScid(), "accept", "recommend");
                    ax.this.f24325a.acceptFriend(view.getContext(), friendInfo.getScid(), friendInfo.getAvatar(), friendInfo.getNickname(), friendInfo.getDisplayName(), "HOME_PAGE", null);
                    EventTrackSafetyUtils.with(view2.getContext()).pageElSn(7219966).append("scid", friendInfo.getScid()).append("pmkt", friendInfo.getPmkt()).click().track();
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.RecommendFriendItemLayout.a
            public void e(View view2) {
                if (view.getTag() instanceof FriendInfo) {
                    FriendInfo friendInfo = (FriendInfo) view.getTag();
                    SocialFriendOperatorRecord.a().b(friendInfo.getScid(), "add", "recommend");
                    ax.this.f24325a.showAddFriendDialog(view.getContext(), friendInfo.getScid(), "HOME_PAGE");
                    EventTrackSafetyUtils.with(view2.getContext()).pageElSn(7219965).append("scid", friendInfo.getScid()).append("pmkt", friendInfo.getPmkt()).click().track();
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.RecommendFriendItemLayout.a
            public void f(View view2) {
                FriendInfo friendInfo = (FriendInfo) view.getTag();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("other_scid", friendInfo.getScid());
                    jSONObject.put("display_name", friendInfo.getDisplayName());
                    jSONObject.put("avatar", friendInfo.getAvatar());
                    jSONObject.put("rela_type", friendInfo.getRelaType());
                    jSONObject.put("pmkt", friendInfo.getPmkt());
                    com.xunmeng.pinduoduo.social.common.b.f(view2.getContext(), jSONObject);
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
                NewEventTrackerUtils.with(view2.getContext()).pageElSn(7219924).appendSafely("scid", friendInfo.getScid()).appendSafely("pmkt", friendInfo.getPmkt()).click().track();
            }
        };
        RecommendFriendItemLayout recommendFriendItemLayout = this.g;
        if (recommendFriendItemLayout != null) {
            recommendFriendItemLayout.p(this.h);
            this.g.q(this.l);
        }
    }
}
