package com.xunmeng.pinduoduo.friend.adapter;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class q extends l {
    private OnFriendsItemClickListener<FriendInfo> i;

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            if (i != 4) {
                if (i != 5) {
                    return null;
                }
                return com.xunmeng.pinduoduo.friend.j.l.c(viewGroup);
            }
            return com.xunmeng.pinduoduo.friend.j.k.b(viewGroup);
        }
        com.xunmeng.pinduoduo.friend.j.al e = com.xunmeng.pinduoduo.friend.j.al.e(viewGroup);
        IconView iconView = e.b;
        if (iconView != null) {
            iconView.setVisibility(8);
        }
        TextView textView = e.f15476a;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_friend_search_no_contacts_friends));
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#58595B"));
        return e;
    }

    @Override // com.xunmeng.pinduoduo.friend.adapter.l, android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int i2;
        int positionStart = this.d.getPositionStart(3);
        if (this.d.getItemViewType(i) == 3 && (i2 = i - positionStart) >= 0 && i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b)) {
            if (TextUtils.isEmpty(((FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i2)).getScid())) {
                return 5;
            }
            return 4;
        }
        return super.getItemViewType(i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        boolean z2;
        int positionStart = i - this.d.getPositionStart(3);
        if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.k) {
            com.xunmeng.pinduoduo.friend.j.k kVar = (com.xunmeng.pinduoduo.friend.j.k) viewHolder;
            FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, positionStart);
            if (positionStart == e() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            kVar.d(friendInfo, z2, false, null, this.i);
            kVar.c(this.f15360a);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.friend.j.l) {
            com.xunmeng.pinduoduo.friend.j.l lVar = (com.xunmeng.pinduoduo.friend.j.l) viewHolder;
            FriendInfo friendInfo2 = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, positionStart);
            if (positionStart == e() - 1) {
                z = true;
            } else {
                z = false;
            }
            lVar.e(friendInfo2, z, false, null, this.i);
            lVar.d(this.f15360a);
        }
    }

    public void h(OnFriendsItemClickListener<FriendInfo> onFriendsItemClickListener) {
        this.i = onFriendsItemClickListener;
    }
}
