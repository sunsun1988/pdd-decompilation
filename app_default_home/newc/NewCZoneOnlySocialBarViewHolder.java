package com.xunmeng.pinduoduo.app_default_home.newc;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.app_default_home.header.AbsHeaderViewHolder;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class NewCZoneOnlySocialBarViewHolder extends AbsHeaderViewHolder {
    private RoundedImageView avatar1;
    private RoundedImageView avatar2;
    private PDDFragment fragment;
    private JsonObject mData;
    private TextView title1;
    private TextView title2;

    public void bindData(JsonObject jsonObject) {
        this.mData = jsonObject;
        showView();
        JsonObject g = l.g(this.mData, "social_info");
        if (g != null) {
            String j = l.j(g, "friend_tips");
            if (!TextUtils.isEmpty(j)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.title1, j);
            }
            String j2 = l.j(g, "goods_tips");
            if (!TextUtils.isEmpty(j2)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.title2, j2);
            }
            com.google.gson.g k = l.k(g, "avatars");
            if (k != null) {
                i.a(this.fragment.getContext(), this.avatar1, l.a.a(k, 0));
                i.a(this.fragment.getContext(), this.avatar2, l.a.a(k, 1));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.header.AbsHeaderViewHolder
    public void impr() {
        JsonObject jsonObject = this.mData;
        if (jsonObject == null) {
            return;
        }
        com.xunmeng.pinduoduo.app_default_home.header.c.m(jsonObject, this.fragment);
    }

    public NewCZoneOnlySocialBarViewHolder(View view, PDDFragment pDDFragment) {
        super(view);
        view.setTag(R.id.pdd_res_0x7f091126, "32827");
        this.fragment = pDDFragment;
        initView(view);
    }

    public static NewCZoneOnlySocialBarViewHolder create(LayoutInflater layoutInflater, ViewGroup viewGroup, PDDFragment pDDFragment) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c01c4, viewGroup, false);
        ((ViewGroup.MarginLayoutParams) inflate.getLayoutParams()).topMargin = ScreenUtil.dip2px(8.0f);
        return new NewCZoneOnlySocialBarViewHolder(inflate, pDDFragment);
    }

    public void initView(View view) {
        this.avatar1 = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f09156a);
        this.avatar2 = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f09156b);
        this.title1 = (TextView) view.findViewById(R.id.pdd_res_0x7f09156e);
        this.title2 = (TextView) view.findViewById(R.id.pdd_res_0x7f09156f);
    }
}
