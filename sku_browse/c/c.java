package com.xunmeng.pinduoduo.sku_browse.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.image_search.api.entity.JumpProps;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.util.ImString;
import java.nio.ByteBuffer;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static Bitmap c(View view) {
        Bitmap bitmap = null;
        if (view == null) {
            return null;
        }
        try {
            bitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
            view.draw(new Canvas(bitmap));
            return bitmap;
        } catch (Exception e) {
            Logger.e("ShareUtils", e);
            return bitmap;
        }
    }

    public static void b(Context context, Bitmap bitmap, String str, boolean z) {
        String str2;
        if (bitmap != null) {
            ByteBuffer allocate = ByteBuffer.allocate(bitmap.getByteCount());
            bitmap.copyPixelsToBuffer(allocate);
            JumpProps imageDimension = com.xunmeng.pinduoduo.image_search.api.a.c.a().setImageDimension(bitmap.getWidth(), bitmap.getHeight());
            if (z) {
                str2 = "goods_dtl_screenshot";
            } else {
                str2 = "goods_dtl_pic_storage";
            }
            com.xunmeng.pinduoduo.image_search.api.a.c.b(context, allocate, imageDimension.setSearchMet(str2).setGoodsId(str).setSource("10057"));
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        String N = com.aimi.android.common.auth.b.N();
        String str2 = ImString.get(R.string.app_base_goods_detail_share_url_path) + "?goods_id=" + str + "&ts=" + TimeStamp.getRealLocalTime();
        if (!TextUtils.isEmpty(N)) {
            str2 = str2 + "&share_uin=" + N;
        }
        return ShareService.getInstance().handleShareUrlDomain(str2);
    }
}
