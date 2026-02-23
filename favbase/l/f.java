package com.xunmeng.pinduoduo.favbase.l;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.favbase.n.n;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f extends SimpleHolder<Goods> {
    private final ImageView d;
    private final TextView e;

    public static f a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new f(layoutInflater.inflate(R.layout.pdd_res_0x7f0c01fe, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(Goods goods, String str, View view) {
        com.xunmeng.pinduoduo.router.e.a(this.itemView.getContext(), com.xunmeng.pinduoduo.router.e.C(n.r(goods.link_url + "&thumb_url=" + str)), EventTrackSafetyUtils.with(this.itemView.getContext()).append("goods_id", goods.goods_id).pageElSn(5309840).click().track());
    }

    public f(View view) {
        super(view);
        this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
    }

    public void b(final Goods goods, boolean z) {
        super.bindData(goods);
        final String str = goods.hd_url;
        if (TextUtils.isEmpty(str)) {
            str = goods.hd_thumb_url;
        }
        if (TextUtils.isEmpty(str)) {
            str = goods.thumb_url;
        }
        int i = 0;
        GlideUtils.with(this.itemView.getContext()).load(str).transform(new com.xunmeng.android_ui.transforms.d(this.itemView.getContext(), com.xunmeng.pinduoduo.favbase.f.a.f, -328966)).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).into(this.d);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(ScreenUtil.dip2px(10.0f));
        gradientDrawable.setColor(-1291845632);
        this.e.setBackgroundDrawable(gradientDrawable);
        this.e.setPadding(ScreenUtil.dip2px(6.0f), 0, ScreenUtil.dip2px(6.0f), 0);
        TextView textView = this.e;
        l.O(textView, "¥" + com.xunmeng.android_ui.util.d.d(goods));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.itemView.getLayoutParams();
        if (z) {
            i = ScreenUtil.dip2px(12.0f);
        }
        marginLayoutParams.leftMargin = i;
        this.itemView.setLayoutParams(marginLayoutParams);
        this.itemView.setOnClickListener(new View.OnClickListener(this, goods, str) { // from class: com.xunmeng.pinduoduo.favbase.l.g

            /* renamed from: a  reason: collision with root package name */
            private final f f15160a;
            private final Goods b;
            private final String c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15160a.c(this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15160a = this;
                this.b = goods;
                this.c = str;
            }
        });
    }
}
