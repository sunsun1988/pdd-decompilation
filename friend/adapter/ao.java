package com.xunmeng.pinduoduo.friend.adapter;

import android.support.v7.widget.RecyclerView;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ao extends l {
    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            if (i != 3) {
                return null;
            }
            return com.xunmeng.pinduoduo.friend.j.ah.b(viewGroup);
        }
        com.xunmeng.pinduoduo.friend.j.al e = com.xunmeng.pinduoduo.friend.j.al.e(viewGroup);
        IconView iconView = e.b;
        if (iconView != null) {
            iconView.setVisibility(8);
        }
        TextView textView = e.f15476a;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_friend_search_no_friends));
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(-10987173);
        return e;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.ah) {
            int positionStart = i - this.d.getPositionStart(3);
            com.xunmeng.pinduoduo.friend.j.ah ahVar = (com.xunmeng.pinduoduo.friend.j.ah) viewHolder;
            FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, positionStart);
            boolean z = true;
            if (positionStart != e() - 1) {
                z = false;
            }
            ahVar.d(friendInfo, z);
            ahVar.c(this.f15360a);
        }
    }
}
