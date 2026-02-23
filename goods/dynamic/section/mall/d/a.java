package com.xunmeng.pinduoduo.goods.dynamic.section.mall.d;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.xunmeng.android_ui.transforms.b;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.util.ae;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static void a(ImageView imageView, Goods goods, int i) {
        if (imageView != null && goods != null) {
            Context context = imageView.getContext();
            b bVar = new b(context, 0.0f, false, -1, com.pushsdk.a.d, com.pushsdk.a.d, false, 0, goods.getGoodsSpecialText());
            String str = goods.hd_thumb_url;
            String str2 = goods.hd_thumb_wm;
            if (TextUtils.isEmpty(str)) {
                str = goods.thumb_url;
                str2 = goods.thumb_wm;
            }
            if (str2 == null) {
                str2 = com.pushsdk.a.d;
            }
            goods.setDisplayedImageUrl(str);
            GlideUtils.with(context).load(str).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).watermark(ae.k(str2)).decodeDesiredSize(i, i).transform(bVar).into(imageView);
        }
    }
}
