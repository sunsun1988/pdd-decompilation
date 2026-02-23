package com.xunmeng.pinduoduo.category.c;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.home.base.util.f;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends com.xunmeng.pinduoduo.app_base_category.a.a {
    public ImageView K;

    public String M(Goods goods, BitmapTransformation bitmapTransformation, boolean z) {
        String bindLongImage;
        long quality = goods.getQuality();
        if (!TextUtils.isEmpty(goods.long_thumb_url) && z) {
            goods.setDisplayedImageUrl(goods.long_thumb_url);
            if (p.g(com.xunmeng.pinduoduo.category.e.a.a()) && quality != 0) {
                bindLongImage(goods.long_thumb_url, goods.long_thumb_wm, (GlideUtils.Listener) null, bitmapTransformation, true, quality);
                return com.pushsdk.a.d;
            }
            bindLongImage(goods.long_thumb_url, goods.long_thumb_wm, null, bitmapTransformation, true);
            return com.pushsdk.a.d;
        }
        String[] c = f.c(goods);
        goods.setDisplayedImageUrl(c[0]);
        if (p.g(com.xunmeng.pinduoduo.category.e.a.a()) && quality != 0) {
            bindLongImage = bindLongImage(c[0], c[1], (GlideUtils.Listener) null, bitmapTransformation, false, goods.getHdUrlInfo(), quality);
        } else {
            bindLongImage = bindLongImage(c[0], c[1], (GlideUtils.Listener) null, bitmapTransformation, false, goods.getHdUrlInfo());
        }
        if (!TextUtils.isEmpty(c[1])) {
            return com.pushsdk.a.d;
        }
        return bindLongImage;
    }

    public b(View view, int i) {
        super(view, i);
        this.K = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
    }

    public static b L(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        return new b(layoutInflater.inflate(R.layout.pdd_res_0x7f0c00a1, viewGroup, false), i);
    }
}
