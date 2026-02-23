package com.xunmeng.pinduoduo.classification.g;

import android.support.v7.widget.AppCompatTextView;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.xunmeng.android_ui.DoubleColumnCommonProductViewHolder;
import com.xunmeng.android_ui.util.DoubleHolderDefaultHelper;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.ui.widget.RatioImageView;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends RecyclerView.ViewHolder implements com.xunmeng.android_ui.b.e {
    private static final int i = ScreenUtil.dip2px(39.0f);
    private static final int j = ScreenUtil.dip2px(23.0f);

    /* renamed from: a  reason: collision with root package name */
    public DoubleColumnCommonProductViewHolder f13312a;
    public RatioImageView b;
    private final AppCompatTextView e;
    private final AppCompatTextView f;
    private final AppCompatTextView g;
    private final AppCompatTextView h;

    public void c(Goods goods, BitmapTransformation bitmapTransformation, boolean z) {
        float f;
        RatioImageView ratioImageView = this.b;
        float width = ratioImageView.getWidth();
        if (z) {
            f = 1.5f;
        } else {
            f = 1.0f;
        }
        ratioImageView.setBottom((int) (width * f));
        if (z) {
            this.b.setRatio(1.5f);
            goods.setDisplayedImageUrl(goods.long_thumb_url);
            this.f13312a.bindLongImage(goods.long_thumb_url, goods.long_thumb_wm, null, bitmapTransformation, true);
            return;
        }
        this.b.setRatio(1.0f);
        this.f13312a.bindImage(goods, null, bitmapTransformation);
    }

    public void d(Goods goods, String str, String str2) {
        String string;
        if (goods == null) {
            return;
        }
        AppCompatTextView appCompatTextView = this.h;
        if (appCompatTextView != null) {
            if (!TextUtils.isEmpty(goods.getPricePrefix())) {
                string = goods.getPricePrefix();
            } else {
                string = ImString.getString((int) R.string.app_classification_operation_pre_price_content);
            }
            appCompatTextView.setText(string);
        }
        int i2 = 0;
        if (goods.getPriceType() != 2 && goods.nearbyGroup != null && goods.nearbyGroup.list != null && l.u(goods.nearbyGroup.list) > 0) {
            i2 = l.u(goods.nearbyGroup.list) >= 2 ? i : j;
        }
        DoubleHolderDefaultHelper.setPriceAndSalesDynamically(goods, str, str2, (DoubleHolderDefaultHelper.b - i2) - j, this.f, this.g, this.e, 17.0f, 12.0f, 11.0f);
    }

    @Override // com.xunmeng.android_ui.b.e
    public String getTagTrackInfo() {
        return this.f13312a.getTagTrackInfo();
    }

    public g(View view, int i2) {
        super(view);
        this.f13312a = new DoubleColumnCommonProductViewHolder(view, i2);
        this.b = (RatioImageView) view.findViewById(R.id.pdd_res_0x7f090034);
        this.e = (AppCompatTextView) view.findViewById(R.id.pdd_res_0x7f091b03);
        this.f = (AppCompatTextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
        this.g = (AppCompatTextView) view.findViewById(R.id.pdd_res_0x7f091b0c);
        this.h = (AppCompatTextView) view.findViewById(R.id.pdd_res_0x7f091a79);
    }

    @Override // com.xunmeng.android_ui.b.e
    public String getDisplayTitle() {
        return com.xunmeng.android_ui.b.f.a(this);
    }

    @Override // com.xunmeng.android_ui.b.e
    public Map getGoodsViewTrackInfo() {
        return com.xunmeng.android_ui.b.f.b(this);
    }
}
