package com.xunmeng.pinduoduo.goods.util;

import android.app.Activity;
import com.aimi.android.common.util.ActivityToastUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l {
    public static void a(Activity activity) {
        if (!com.xunmeng.pinduoduo.util.x.a(activity)) {
            return;
        }
        ActivityToastUtil.showActivityToast(activity, (int) R.string.goods_detail_save_images_success);
    }

    public static void b(Activity activity) {
        if (!com.xunmeng.pinduoduo.util.x.a(activity)) {
            return;
        }
        if (!com.aimi.android.common.util.i.d()) {
            ActivityToastUtil.showActivityToast(activity, (int) R.string.goods_detail_save_images_failed_network_reason);
        } else {
            ActivityToastUtil.showActivityToast(activity, (int) R.string.goods_detail_save_images_failed);
        }
    }

    public static void c(Activity activity) {
        if (!com.xunmeng.pinduoduo.util.x.a(activity)) {
            return;
        }
        ActivityToastUtil.showActivityToast(activity, (int) R.string.goods_detail_text_network_timeout);
    }
}
