package com.xunmeng.pinduoduo.social.common.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class RecommendFriendItemLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public ImageView f22167a;
    public TextView b;
    public GenderTextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public TagCloudLayout h;
    public View i;
    public TextView j;
    public TextView k;
    public TextView l;
    private b r;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void c(View view);

        void d(View view);

        void e(View view);

        void f(View view);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void a(View view);

        void b(View view);
    }

    public RecommendFriendItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void o(FriendInfo friendInfo, TextView textView) {
        if (friendInfo != null && textView != null) {
            if (!TextUtils.isEmpty(friendInfo.getReason())) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, friendInfo.getReason());
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.im_label_recommend_hint));
            }
        }
    }

    private void s() {
        TextView textView = this.e;
        if (textView != null) {
            textView.setVisibility(8);
        }
        this.f.setVisibility(8);
        TextView textView2 = this.k;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        this.l.setVisibility(8);
    }

    public void q(a aVar) {
        TextView textView = this.e;
        if (textView != null) {
            aVar.getClass();
            textView.setOnClickListener(u.b(aVar));
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            aVar.getClass();
            textView2.setOnClickListener(v.b(aVar));
        }
        TextView textView3 = this.g;
        if (textView3 != null) {
            aVar.getClass();
            textView3.setOnClickListener(w.b(aVar));
        }
        aVar.getClass();
        setOnClickListener(x.b(aVar));
    }

    public RecommendFriendItemLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m();
    }

    private void t(FriendInfo friendInfo) {
        if (friendInfo.getFriendShipStatus() != 5 && friendInfo.getFriendShipStatus() != 1) {
            if (!friendInfo.isSent()) {
                TextView textView = this.e;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                if (friendInfo.getFriendShipStatusDesc() != null && !TextUtils.isEmpty(friendInfo.getFriendShipStatusDesc())) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, friendInfo.getFriendShipStatusDesc());
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, ImString.get(R.string.im_btn_add));
                }
                b bVar = this.r;
                if (bVar != null) {
                    bVar.b(this.e);
                    return;
                }
                return;
            }
            this.f.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, ImString.get(R.string.im_btn_add_done));
        } else if (!friendInfo.isPass()) {
            TextView textView2 = this.k;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            if (friendInfo.getFriendShipStatusDesc() != null && !TextUtils.isEmpty(friendInfo.getFriendShipStatusDesc())) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, friendInfo.getFriendShipStatusDesc());
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, ImString.get(R.string.im_btn_rec_friend_passed));
            }
            b bVar2 = this.r;
            if (bVar2 != null) {
                bVar2.a(this.k);
            }
        } else {
            this.l.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, ImString.get(R.string.im_btn_rec_state_be_friend));
        }
    }

    protected void m() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c056e, (ViewGroup) this, true);
        this.f22167a = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f091388);
        this.b = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0918a0);
        this.c = (GenderTextView) inflate.findViewById(R.id.pdd_res_0x7f090a9c);
        this.d = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091bcb);
        this.e = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0916b4);
        this.f = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09182a);
        this.g = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0917a5);
        this.h = (TagCloudLayout) inflate.findViewById(R.id.tv_tag);
        this.i = inflate.findViewById(R.id.pdd_res_0x7f091d56);
        this.j = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09179f);
        this.k = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a21);
        this.l = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a22);
    }

    public void n(FriendInfo friendInfo) {
        s();
        t(friendInfo);
        TextView textView = this.g;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_social_common_close));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, ImString.get(R.string.im_btn_add_done));
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, ImString.get(R.string.im_btn_rec_state_be_friend));
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, friendInfo.getDisplayName());
        if (friendInfo.getGender() != 2 && friendInfo.getGender() != 1) {
            this.c.setVisibility(8);
        } else {
            this.c.setVisibility(0);
        }
        this.c.c(friendInfo.getGender(), friendInfo.getBirthDay());
        com.xunmeng.pinduoduo.social.common.util.e.e(getContext()).transform(new com.xunmeng.pinduoduo.glide.a(getContext(), ScreenUtil.dip2px(0.5f), 167772160)).load(friendInfo.getAvatar()).into(this.f22167a);
        o(friendInfo, this.d);
        if (!TextUtils.isEmpty(friendInfo.getRecommendLocation())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, friendInfo.getRecommendLocation());
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 0);
            this.j.setVisibility(0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.i, 8);
            this.j.setVisibility(8);
        }
        com.xunmeng.pinduoduo.social.common.util.ad.a(this.h, friendInfo.getRecommendTagList());
    }

    public void p(b bVar) {
        this.r = bVar;
    }
}
