package com.xunmeng.pinduoduo.social.common.i;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.util.al;
import com.xunmeng.pinduoduo.social.common.util.e;
import com.xunmeng.pinduoduo.social.common.view.GenderTextView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public ImageView f21828a;
    public TextView b;
    public GenderTextView c;
    public FlexibleLinearLayout d;
    public View e;
    public LinearLayout f;
    public TextView g;
    public IconView h;
    public TextView i;
    public FlexibleIconView j;
    public FlexibleView k;
    public View l;
    public TextView m;
    public View n;
    public TextView o;
    public View p;
    public TextView q;
    private TextView v;
    private ViewGroup.LayoutParams w;

    public void s() {
        this.i.setVisibility(8);
        l.T(this.l, 8);
        this.k.setVisibility(8);
        this.m.setVisibility(8);
        this.d.setOnClickListener(null);
    }

    public void t(FriendInfo friendInfo) {
        if (friendInfo != null) {
            this.b.setLayoutParams(this.w);
            this.b.setSingleLine();
            this.b.setEllipsize(TextUtils.TruncateAt.END);
            l.O(this.b, friendInfo.getDisplayName());
            this.b.setTextColor(-15395562);
            this.b.setIncludeFontPadding(false);
            e.e(this.itemView.getContext()).load(f.c(friendInfo.getAvatar()).j(com.pushsdk.a.d)).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.f21828a);
            this.d.setTag(friendInfo);
            if (friendInfo.getGender() != 0) {
                this.c.setVisibility(0);
                this.c.setGender(friendInfo.getGender());
            }
            this.d.getRender().as().f(-1).j(335544320).o();
            u(null, friendInfo.getUserTag());
        }
    }

    public a(View view) {
        super(view);
        this.w = new LinearLayout.LayoutParams(0, -2, 1.0f);
        this.f21828a = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c8);
        this.c = (GenderTextView) view.findViewById(R.id.pdd_res_0x7f090a9c);
        this.d = (FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f090f1d);
        this.e = view.findViewById(R.id.pdd_res_0x7f091cd2);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091884);
        this.f = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e52);
        this.h = (IconView) view.findViewById(R.id.pdd_res_0x7f0908ce);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091bba);
        this.j = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f09067b);
        this.k = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f0909d7);
        this.l = view.findViewById(R.id.pdd_res_0x7f091df6);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f091c1c);
        this.v = (TextView) view.findViewById(R.id.pdd_res_0x7f0912cf);
        this.n = view.findViewById(R.id.pdd_res_0x7f090e64);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0907dc);
        this.o = textView;
        l.O(textView, ImString.getString((int) R.string.app_social_common_contact_friend_selector_unmatched_hint));
        this.p = view.findViewById(R.id.pdd_res_0x7f09153d);
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f09195c);
        al.a(view.getContext()).c(R.color.pdd_res_0x7f060363).e(R.color.pdd_res_0x7f060362).q(this.q);
    }

    public static a r(ViewGroup viewGroup) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0554, viewGroup, false));
    }

    public void u(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            l.O(this.v, str);
            this.v.setTextSize(1, 12.0f);
            this.v.setVisibility(0);
        } else if (!TextUtils.isEmpty(str2)) {
            this.v.setTextSize(1, 14.0f);
            l.O(this.v, str2);
            this.v.setVisibility(0);
        } else {
            this.v.setVisibility(8);
        }
    }
}
