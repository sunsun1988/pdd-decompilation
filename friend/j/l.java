package com.xunmeng.pinduoduo.friend.j;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.friend.adapter.OnFriendsItemClickListener;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.side.IndexLineLayout;
import com.xunmeng.pinduoduo.social.common.side.SideBarIndex;
import com.xunmeng.pinduoduo.ui.widget.helper.IExtendHolder;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l extends RecyclerView.ViewHolder implements View.OnClickListener, IExtendHolder {

    /* renamed from: a  reason: collision with root package name */
    public ImageView f15490a;
    public View b;
    private TextView f;
    private FlexibleTextView g;
    private View h;
    private OnFriendsItemClickListener<FriendInfo> i;
    private FriendInfo j;
    private IndexLineLayout k;

    public void d(String str) {
        l(this.f, this.j.getContact_name(), this.j.getMatchedWord().getMatchedContactWord());
    }

    public void e(FriendInfo friendInfo, boolean z, boolean z2, SideBarIndex.IBarIndex iBarIndex, OnFriendsItemClickListener<FriendInfo> onFriendsItemClickListener) {
        if (friendInfo != null) {
            this.i = onFriendsItemClickListener;
            this.j = friendInfo;
            this.g.setText(ImString.get(R.string.app_friend_contact_invite));
            this.g.getRender().as().f(-1).j(-134158).o();
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, friendInfo.getContact_name());
            com.xunmeng.pinduoduo.friend.i.c.a(this.itemView.getContext(), friendInfo.getAvatar(), this.f15490a);
            if (z) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.b, 8);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.b, 0);
            }
            if (z2) {
                this.k.setVisibility(0);
                this.k.a(iBarIndex);
                return;
            }
            this.k.setVisibility(8);
        }
    }

    private l(View view) {
        super(view);
        this.f15490a = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c8);
        this.b = view.findViewById(R.id.pdd_res_0x7f091cd2);
        this.h = view.findViewById(R.id.pdd_res_0x7f0913f7);
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f090c1e);
        this.g = flexibleTextView;
        flexibleTextView.setVisibility(8);
        this.k = (IndexLineLayout) view.findViewById(R.id.pdd_res_0x7f090908);
        this.h.setOnClickListener(this);
    }

    public static l c(ViewGroup viewGroup) {
        return new l(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c026e, viewGroup, false));
    }

    private void l(TextView textView, String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            int indexOf = str.toLowerCase().indexOf(str2);
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str2) + indexOf;
            if (indexOf >= 0 && m <= com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
                com.xunmeng.pinduoduo.rich.g.a(str).f(indexOf, m, -16746753).q(textView);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && view.getId() == R.id.pdd_res_0x7f0913f7) {
            ToastUtil.showCustomToast(ImString.get(R.string.app_friend_contact_unmatched_hint_v2));
        }
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.helper.Extension
    public float getActionWidth() {
        return 0.0f;
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.helper.IExtendHolder
    public View getNormalView() {
        return this.h;
    }
}
