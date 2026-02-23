package com.xunmeng.pinduoduo.deprecated.commonChat.common.viewholder;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageActionViewHolder extends RecyclerView.ViewHolder {
    IconSVGView ivActionImage;
    ImageView ivIcon;
    TextView tvActionName;

    public void bindData(ImageAction imageAction) {
        l.O(this.tvActionName, imageAction.getName());
        if (!TextUtils.isEmpty(imageAction.getLogoRes())) {
            this.ivActionImage.setVisibility(0);
            this.ivActionImage.setUseNormalSVG(!imageAction.isUseLocalIconFont());
            this.ivActionImage.edit().f(ScreenUtil.dip2px(imageAction.getLogoResSize())).b(imageAction.getLogoRes()).g();
        } else if (imageAction.getLogoDrawableRes() > 0) {
            this.ivActionImage.setVisibility(0);
            this.ivActionImage.setImageResource(imageAction.getLogoDrawableRes());
        }
        if (imageAction.getIcon() != 0) {
            GlideUtils.with(this.ivIcon.getContext()).load(Integer.valueOf(imageAction.getIcon())).into(this.ivIcon);
        }
    }

    public ImageActionViewHolder(View view) {
        super(view);
        this.tvActionName = (TextView) view.findViewById(R.id.pdd_res_0x7f0916ad);
        this.ivActionImage = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f09098f);
        this.ivIcon = (ImageView) view.findViewById(R.id.pdd_res_0x7f09268c);
    }

    public static ImageActionViewHolder create(ViewGroup viewGroup, int i) {
        return new ImageActionViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
    }
}
