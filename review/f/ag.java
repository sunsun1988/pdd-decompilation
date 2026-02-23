package com.xunmeng.pinduoduo.review.f;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ag extends RecyclerView.ViewHolder {
    private int c;
    private TextView d;
    private TextView e;
    private TextView f;
    private TextView g;
    private ImageView h;
    private int i;
    private int j;

    public void a(Comment comment) {
        if (comment == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, comment.name);
        GlideUtils.Builder load = GlideUtils.with(this.itemView.getContext()).load(comment.avatar);
        int i = this.c;
        load.override(i, i).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.h);
        if (TextUtils.isEmpty(comment.specs)) {
            this.f.setVisibility(8);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, comment.specs);
            this.f.setVisibility(0);
        }
        com.xunmeng.pinduoduo.review.utils.p.a(this.e, this.g, comment.comment, this.i);
    }

    private ag(View view) {
        super(view);
        this.c = ScreenUtil.dip2px(24.0f);
        this.i = 5;
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        this.h = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.e = (TextView) view.findViewById(R.id.tv_content);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091b9d);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091889);
        this.j = ScreenUtil.getDisplayWidth(view.getContext()) - ScreenUtil.dip2px(24.0f);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.d);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.e);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, this.f);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.g);
    }

    public static ag b(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new ag(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0445, viewGroup, false));
    }
}
