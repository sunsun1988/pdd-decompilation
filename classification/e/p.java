package com.xunmeng.pinduoduo.classification.e;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.classification.entity.TitleHeaderEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p extends o<TitleHeaderEntity> {
    private TitleHeaderEntity c;
    private TextView d;
    private ImageView e;
    private TextView f;
    private IconSVGView g;
    private IconSVGView h;

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: b */
    public void bindData(TitleHeaderEntity titleHeaderEntity) {
        String linkText;
        this.c = titleHeaderEntity;
        this.itemView.setTag(titleHeaderEntity);
        if (titleHeaderEntity == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, titleHeaderEntity.getOptName());
        if (titleHeaderEntity.getOptType() == 2) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.e, 8);
            this.g.setVisibility(8);
            this.f.setVisibility(8);
            this.h.setVisibility(0);
            return;
        }
        this.h.setVisibility(8);
        if (!TextUtils.isEmpty(titleHeaderEntity.getIconUrl())) {
            GlideUtils.with(this.itemView.getContext()).load(titleHeaderEntity.getIconUrl()).isWebp(true).build().into(this.e);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.e, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.e, 8);
        }
        if (TextUtils.isEmpty(titleHeaderEntity.getLinkUrl())) {
            this.f.setVisibility(8);
            this.g.setVisibility(8);
            return;
        }
        this.f.setVisibility(0);
        this.g.setVisibility(0);
        if (TextUtils.isEmpty(titleHeaderEntity.getLinkText())) {
            linkText = ImString.getString((int) R.string.app_classification_see_all);
        } else {
            linkText = titleHeaderEntity.getLinkText();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, linkText);
    }

    public p(View view, View.OnClickListener onClickListener) {
        super(view, onClickListener);
        this.d = (TextView) findById(R.id.tv_title);
        this.e = (ImageView) findById(R.id.pdd_res_0x7f09268c);
        this.f = (TextView) findById(R.id.pdd_res_0x7f09184f);
        this.g = (IconSVGView) findById(R.id.pdd_res_0x7f091848);
        this.h = (IconSVGView) findById(R.id.pdd_res_0x7f0908d0);
    }

    public static p a(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
        return new p(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0180, viewGroup, false), onClickListener);
    }
}
