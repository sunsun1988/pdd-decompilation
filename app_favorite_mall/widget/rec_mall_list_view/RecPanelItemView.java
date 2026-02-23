package com.xunmeng.pinduoduo.app_favorite_mall.widget.rec_mall_list_view;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.adapter.am;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.s;
import com.xunmeng.pinduoduo.app_favorite_mall.f.o;
import com.xunmeng.pinduoduo.app_favorite_mall.f.w;
import com.xunmeng.pinduoduo.app_favorite_mall.f.y;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.ui.widget.RatioRoundedImageView;
import com.xunmeng.pinduoduo.util.aa;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RecPanelItemView extends ConstraintLayout {
    private static final int p = ScreenUtil.dip2px(8.0f);
    private RatioRoundedImageView q;
    private TextView r;
    private View s;

    public void n(FavoriteMallInfo favoriteMallInfo, final FavoriteMallInfo.Goods goods, int i, int i2) {
        int i3;
        final EventTrackSafetyUtils.Builder appendSafely = o.b(getContext()).idx(i2).pageElSn(601178).appendSafely("publisher_id", favoriteMallInfo.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(favoriteMallInfo.getPublisherType())).appendSafely("view_element_type", favoriteMallInfo.getViewElementType()).appendSafely("feeds_type", favoriteMallInfo.getFeedsType()).appendSafely("goods_id", goods.getGoodsId()).appendSafely("p_rec", (Object) goods.getPRec());
        PLog.logD(com.pushsdk.a.d, "\u0005\u000725c", "0");
        appendSafely.impr().track();
        String hdUrl = goods.getHdUrl();
        String waterMarkUrl = goods.getWaterMarkUrl();
        if (hdUrl != null) {
            GlideUtils.Builder build = GlideUtils.with(getContext()).load(hdUrl).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).build();
            if (!TextUtils.isEmpty(waterMarkUrl)) {
                build = build.watermark(waterMarkUrl).wmSize(400);
            }
            build.into(this.q);
        }
        s priceSection = goods.getPriceSection();
        if (priceSection != null) {
            String a2 = priceSection.a();
            SpannableString spannableString = new SpannableString(a2 + " ¥ " + SourceReFormat.formatPrice(priceSection.b(), false, false));
            if (a2 != null) {
                i3 = l.m(a2);
            } else {
                i3 = 0;
            }
            int i4 = 11;
            spannableString.setSpan(new am.a(11), 0, i3, 33);
            int i5 = 13;
            spannableString.setSpan(new AbsoluteSizeSpan(13, true), l.m(" ¥") + i3, spannableString.length(), 33);
            spannableString.setSpan(new AbsoluteSizeSpan(6, true), l.m(" ¥") + i3, l.m(" ¥") + i3 + l.m(" "), 33);
            spannableString.setSpan(new AbsoluteSizeSpan(9, true), i3, l.m(" ¥") + i3, 33);
            TextPaint paint = this.r.getPaint();
            l.O(this.r, spannableString);
            float measureText = paint.measureText(this.r.getText().toString());
            if (a2 != null) {
                i3 = l.m(a2);
            }
            int displayWidth = ScreenUtil.getDisplayWidth(getContext());
            int i6 = 6;
            for (int i7 = 6; measureText > displayWidth && i5 > i7; i7 = 6) {
                i4--;
                i5--;
                i6--;
                this.r.setTextSize(1, i5);
                spannableString.setSpan(new am.d(i4), 0, i3, 33);
                spannableString.setSpan(new AbsoluteSizeSpan(i5, true), i3 + l.m(" ¥"), spannableString.length(), 33);
                spannableString.setSpan(new AbsoluteSizeSpan(i4, true), i3, l.m(" ¥") + i3, 33);
                spannableString.setSpan(new AbsoluteSizeSpan(i6, true), l.m(" ¥") + i3, l.m(" ¥") + i3 + l.m(" "), 33);
                l.O(this.r, spannableString);
                measureText = paint.measureText(this.r.getText().toString());
            }
        } else {
            l.O(this.r, w.a(getContext(), goods.getPrice()));
        }
        setOnClickListener(new View.OnClickListener(appendSafely, goods) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.widget.rec_mall_list_view.a

            /* renamed from: a  reason: collision with root package name */
            private final EventTrackSafetyUtils.Builder f7472a;
            private final FavoriteMallInfo.Goods b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RecPanelItemView.o(this.f7472a, this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7472a = appendSafely;
                this.b = goods;
            }
        });
    }

    public RecPanelItemView(Context context) {
        super(context);
        t(context);
    }

    public RecPanelItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        t(context);
    }

    public RecPanelItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        t(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void o(EventTrackSafetyUtils.Builder builder, FavoriteMallInfo.Goods goods, View view) {
        if (aa.a()) {
            return;
        }
        builder.click().track();
        PLog.logD(com.pushsdk.a.d, "\u0005\u000725q", "0");
        y.a(view.getContext(), goods.getGoodsUrl(), null);
    }

    private void t(Context context) {
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0223, (ViewGroup) this, true);
        this.q = (RatioRoundedImageView) findViewById(R.id.pdd_res_0x7f090aa4);
        this.r = (TextView) findViewById(R.id.pdd_res_0x7f0918b5);
        this.s = findViewById(R.id.pdd_res_0x7f09030d);
    }
}
