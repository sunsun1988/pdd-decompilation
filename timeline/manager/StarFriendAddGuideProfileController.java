package com.xunmeng.pinduoduo.timeline.manager;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.timeline.b.ai;
import com.xunmeng.pinduoduo.timeline.b.bj;
import com.xunmeng.pinduoduo.timeline.entity.ExtUserInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import java.util.Arrays;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class StarFriendAddGuideProfileController extends BaseStarFriendAddGuideController {
    public MomentsUserProfileInfo profileInfo;

    @Override // com.xunmeng.pinduoduo.timeline.manager.BaseStarFriendAddGuideController
    protected void initView(View view, ViewGroup viewGroup) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        viewGroup.getLocationOnScreen(iArr2);
        int measuredWidth = view.getMeasuredWidth() / 2;
        int i = iArr[0] - iArr2[0];
        int dip2px = (iArr[1] - iArr2[1]) - ScreenUtil.dip2px(40.0f);
        PLog.logI("StarFriendAddGuideProfileController", "anchorView location is " + Arrays.toString(iArr) + "container location is " + Arrays.toString(iArr2), "0");
        this.popupView = LayoutInflater.from(this.bindFragment.getContext()).inflate(R.layout.pdd_res_0x7f0c06cf, (ViewGroup) null);
        this.popupView.setPadding(ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(6.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(11.0f));
        FlexibleTextView flexibleTextView = (FlexibleTextView) this.popupView.findViewById(R.id.pdd_res_0x7f091c12);
        flexibleTextView.setText(this.tipText);
        flexibleTextView.getRender().aN().a(-1).b(android.support.v4.app.a.getColor(this.context, R.color.pdd_res_0x7f060220)).c();
        FlexibleIconView flexibleIconView = (FlexibleIconView) this.popupView.findViewById(R.id.pdd_res_0x7f090c3d);
        flexibleIconView.getRender().aN().a(-1).b(android.support.v4.app.a.getColor(this.context, R.color.pdd_res_0x7f060220)).c();
        flexibleIconView.setVisibility(8);
        com.xunmeng.pinduoduo.amui.popupwindow.c j = ai.j(this.popupView);
        if (j == null) {
            return;
        }
        j.c = 80;
        j.d = measuredWidth;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.topMargin = dip2px;
        marginLayoutParams.leftMargin = i;
        viewGroup.addView(this.popupView, marginLayoutParams);
    }

    @Override // com.xunmeng.pinduoduo.timeline.manager.BaseStarFriendAddGuideController
    protected boolean canShowTipFromChild(View view, ViewGroup viewGroup) {
        MomentsUserProfileInfo momentsUserProfileInfo = this.profileInfo;
        if (momentsUserProfileInfo == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075g0", "0");
            return false;
        }
        return bj.k(momentsUserProfileInfo.getOtherScid(), 1);
    }

    public boolean findTargetView(RecyclerView recyclerView) {
        if (recyclerView != null && isActive()) {
            Context context = recyclerView.getContext();
            if (context != null && !com.xunmeng.pinduoduo.util.a.c(context)) {
                LinearLayoutManager linearLayoutManager = null;
                if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
                    linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
                }
                if (linearLayoutManager != null) {
                    int findLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                    for (int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition(); findFirstVisibleItemPosition <= findLastVisibleItemPosition; findFirstVisibleItemPosition++) {
                        RecyclerView.ViewHolder findViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(findFirstVisibleItemPosition);
                        if (findViewHolderForLayoutPosition instanceof com.xunmeng.pinduoduo.timeline.guidance.a.c) {
                            com.xunmeng.pinduoduo.timeline.guidance.a.c cVar = (com.xunmeng.pinduoduo.timeline.guidance.a.c) findViewHolderForLayoutPosition;
                            View b = cVar.b();
                            ViewGroup J_ = cVar.J_();
                            if (b == null || J_ == null || b.getVisibility() != 0) {
                                return false;
                            }
                            return show(b, J_);
                        }
                    }
                }
                return false;
            }
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075fM", "0");
            return false;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00075fr", "0");
        return false;
    }

    @Override // com.xunmeng.pinduoduo.timeline.manager.BaseStarFriendAddGuideController
    protected FriendInfo getCurrentFriendInfo() {
        ExtUserInfo extUserInfo;
        MomentsUserProfileInfo momentsUserProfileInfo = this.profileInfo;
        if (momentsUserProfileInfo != null) {
            extUserInfo = momentsUserProfileInfo.getUserInfo();
        } else {
            extUserInfo = null;
        }
        if (extUserInfo == null) {
            return null;
        }
        FriendInfo friendInfo = new FriendInfo();
        friendInfo.setScid(this.profileInfo.getOtherScid());
        friendInfo.setDisplayName(extUserInfo.getDisplayName());
        friendInfo.setGender(extUserInfo.getGender());
        friendInfo.setAvatar(extUserInfo.getAvatar());
        return friendInfo;
    }

    public StarFriendAddGuideProfileController(Fragment fragment, Context context) {
        super(fragment, context);
    }

    @Override // com.xunmeng.pinduoduo.timeline.manager.BaseStarFriendAddGuideController
    public boolean enableClickAdd() {
        return false;
    }
}
