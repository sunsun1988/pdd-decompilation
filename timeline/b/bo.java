package com.xunmeng.pinduoduo.timeline.b;

import android.text.TextUtils;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.timeline.entity.MomentsProfileMessage;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bo {
    public static void a(MomentsProfileMessage momentsProfileMessage, String str, String str2) {
        if (momentsProfileMessage != null) {
            if (!TextUtils.isEmpty(momentsProfileMessage.getToast())) {
                ToastUtil.showCustomToast(momentsProfileMessage.getToast());
                return;
            } else if (momentsProfileMessage.isSuccess()) {
                ToastUtil.showCustomToast(str);
                return;
            } else {
                ToastUtil.showCustomToast(str2);
                return;
            }
        }
        ToastUtil.showCustomToast(str2);
    }

    public static void b() {
        ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_base_request_fail));
    }
}
