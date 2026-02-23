package com.xunmeng.pinduoduo.friend.j;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.view.GenderTextView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ah extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public View f15472a;
    private ImageView e;
    private TextView f;
    private TextView g;
    private GenderTextView h;
    private TextView i;
    private View j;
    private FriendInfo k;

    private boolean m(FriendInfo friendInfo) {
        if (friendInfo == null) {
            return false;
        }
        return !TextUtils.equals(friendInfo.getDisplayName(), friendInfo.getNickname()) || n(friendInfo);
    }

    private boolean n(FriendInfo friendInfo) {
        if (friendInfo == null) {
            return false;
        }
        String displayName = friendInfo.getDisplayName();
        String contact_name = friendInfo.getContact_name();
        if (TextUtils.isEmpty(contact_name)) {
            return false;
        }
        return !TextUtils.equals(displayName, contact_name);
    }

    public static ah b(ViewGroup viewGroup) {
        return new ah(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c027d, viewGroup, false));
    }

    public void c(String str) {
        l(this.i, this.k.getDisplayName(), this.k.getMatchedWord().getMatchedDisplayWord());
        if (m(this.k)) {
            l(this.f, ImString.format(R.string.app_friend_nick_name_text, this.k.getNickname()), this.k.getMatchedWord().getMatchedNicknameWord());
        }
        if (n(this.k)) {
            l(this.g, ImString.format(R.string.app_friend_contact_name_text, this.k.getContact_name()), this.k.getMatchedWord().getMatchedContactWord());
        }
    }

    public void d(FriendInfo friendInfo, boolean z) {
        if (friendInfo != null) {
            this.k = friendInfo;
            if (m(friendInfo)) {
                this.f.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, ImString.format(R.string.app_friend_nick_name_text, friendInfo.getNickname()));
            } else {
                this.f.setVisibility(8);
            }
            String contact_name = friendInfo.getContact_name();
            if (n(friendInfo)) {
                this.g.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, ImString.format(R.string.app_friend_contact_name_text, contact_name));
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
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, friendInfo.getDisplayName());
            if (z) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f15472a, 8);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.f15472a, 0);
            }
        }
    }

    private ah(View view) {
        super(view);
        this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c8);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f0917e1);
        this.h = (GenderTextView) view.findViewById(R.id.pdd_res_0x7f090a9c);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091bcb);
        this.f15472a = view.findViewById(R.id.pdd_res_0x7f091cd2);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0913f7);
        this.j = findViewById;
        findViewById.setOnClickListener(this);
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
            com.xunmeng.pinduoduo.social.common.b.f(this.itemView.getContext(), com.xunmeng.pinduoduo.friend.i.f.f(this.k, true));
        }
    }
}
