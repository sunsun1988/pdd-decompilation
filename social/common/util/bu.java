package com.xunmeng.pinduoduo.social.common.util;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.social.common.entity.Review;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bu {
    public static boolean a(Review.ReviewVideo reviewVideo) {
        if (reviewVideo != null && !TextUtils.isEmpty(reviewVideo.getUrl())) {
            return true;
        }
        return false;
    }
}
