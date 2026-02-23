package com.xunmeng.pinduoduo.friend.j;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.friend.adapter.OnFriendsItemClickListener;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.side.IndexLineLayout;
import com.xunmeng.pinduoduo.social.common.side.SideBarIndex;
import com.xunmeng.pinduoduo.social.common.view.GenderTextView;
import com.xunmeng.pinduoduo.ui.widget.helper.IExtendHolder;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k extends RecyclerView.ViewHolder implements View.OnClickListener, IExtendHolder {

    /* renamed from: a  reason: collision with root package name */
    public View f15489a;
    private ImageView e;
    private TextView f;
    private TextView g;
    private GenderTextView h;
    private TextView i;
    private View j;
    private IndexLineLayout k;
    private TextView l;
    private TextView m;
    private OnFriendsItemClickListener<FriendInfo> n;
    private FriendInfo o;

    private String s(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return com.pushsdk.a.d;
                }
                return ImString.getString((int) R.string.app_friend_ignore);
            }
            return ImString.getString((int) R.string.app_friend_already_be_friend);
        }
        return ImString.getString((int) R.string.app_friend_wait_pass);
    }

    public void c(String str) {
        r(this.i, this.o.getContact_name(), this.o.getMatchedWord().getMatchedContactWord());
        r(this.f, ImString.format(R.string.app_friend_nick_name_text, this.o.getNickname()), this.o.getMatchedWord().getMatchedNicknameWord());
        String remarkName = this.o.getRemarkName();
        if (!TextUtils.isEmpty(remarkName)) {
            r(this.g, ImString.format(R.string.app_friend_remark_name_text_v2, remarkName), this.o.getMatchedWord().getMatchedRemarkWord());
        }
    }

    public void d(FriendInfo friendInfo, boolean z, boolean z2, SideBarIndex.IBarIndex iBarIndex, OnFriendsItemClickListener<FriendInfo> onFriendsItemClickListener) {
        if (friendInfo != null) {
            this.n = onFriendsItemClickListener;
            this.o = friendInfo;
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, ImString.format(R.string.app_friend_nick_name_text, friendInfo.getNickname()));
            String remarkName = friendInfo.getRemarkName();
            if (!TextUtils.isEmpty(remarkName) && !TextUtils.equals(remarkName, friendInfo.getNickname()) && !TextUtils.equals(remarkName, friendInfo.getContact_name())) {
                this.g.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, ImString.format(R.string.app_friend_remark_name_text_v2, remarkName));
            } else {
                this.g.setVisibility(8);
            }
            if (friendInfo.getGender() != 1 && friendInfo.getGender() != 2) {
                this.h.setVisibility(8);
            } else {
                this.h.setVisibility(0);
            }
            this.h.c(friendInfo.getGender(), 0L);
            com.xunmeng.pinduoduo.friend.i.c.a(this.itemView.getContext(), friendInfo.getAvatar(), this.e);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, friendInfo.getContact_name());
            if (z) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f15489a, 8);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f15489a, 0);
            }
            if (z2) {
                this.k.setVisibility(0);
                this.k.a(iBarIndex);
            } else {
                this.k.setVisibility(8);
            }
            t(friendInfo);
        }
    }

    private k(View view) {
        super(view);
        this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c8);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091add);
        this.h = (GenderTextView) view.findViewById(R.id.pdd_res_0x7f090a9c);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091bcb);
        this.f15489a = view.findViewById(R.id.pdd_res_0x7f091cd2);
        this.j = view.findViewById(R.id.pdd_res_0x7f0913f7);
        this.k = (IndexLineLayout) view.findViewById(R.id.pdd_res_0x7f090908);
        this.j.setOnClickListener(this);
        this.l = (TextView) view.findViewById(R.id.pdd_res_0x7f0916a3);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f09182a);
        this.l.setOnClickListener(this);
        this.m.setOnClickListener(this);
    }

    public static k b(ViewGroup viewGroup) {
        return new k(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c027c, viewGroup, false));
    }

    private boolean p(FriendInfo friendInfo) {
        if (friendInfo.getFriendShipStatus() == 5) {
            return true;
        }
        return false;
    }

    private boolean q(FriendInfo friendInfo) {
        int friendShipStatus = friendInfo.getFriendShipStatus();
        if (friendShipStatus != 6 && friendShipStatus != 3 && friendShipStatus != 4) {
            return false;
        }
        return true;
    }

    private void r(TextView textView, String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            int indexOf = str.toLowerCase().indexOf(str2);
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str2) + indexOf;
            if (indexOf >= 0 && m <= com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
                com.xunmeng.pinduoduo.rich.g.a(str).f(indexOf, m, -16746753).q(textView);
            }
        }
    }

    private void t(FriendInfo friendInfo) {
        switch (friendInfo.getFriendShipStatus()) {
            case 0:
            case 1:
            case 2:
                this.l.setVisibility(8);
                this.m.setVisibility(0);
                String friendShipStatusDesc = friendInfo.getFriendShipStatusDesc();
                if (TextUtils.isEmpty(friendShipStatusDesc)) {
                    friendShipStatusDesc = s(friendInfo.getFriendShipStatus());
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, friendShipStatusDesc);
                return;
            case 3:
            case 4:
            case 6:
                this.l.setVisibility(0);
                this.m.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, ImString.get(R.string.im_btn_add));
                return;
            case 5:
                this.l.setVisibility(0);
                this.m.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, ImString.get(R.string.im_btn_accept_friend));
                return;
            default:
                return;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FriendInfo friendInfo;
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0916a3) {
            if (this.n != null && (friendInfo = this.o) != null) {
                if (p(friendInfo)) {
                    this.n.a(OnFriendsItemClickListener.CLICK_TYPE.TYPE_AGREE, this.o);
                } else if (q(this.o)) {
                    this.n.a(OnFriendsItemClickListener.CLICK_TYPE.TYPE_ADD, this.o);
                }
            }
        } else if (id == R.id.pdd_res_0x7f0913f7) {
            this.n.a(OnFriendsItemClickListener.CLICK_TYPE.TYPE_GO_PROFILE, this.o);
        }
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.helper.Extension
    public float getActionWidth() {
        return 0.0f;
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.helper.IExtendHolder
    public View getNormalView() {
        return this.j;
    }
}
