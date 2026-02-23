package com.xunmeng.pinduoduo.friend.i;

import android.content.Context;
import android.widget.ImageView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static void a(Context context, String str, ImageView imageView) {
        if (context != null && imageView != null) {
            com.xunmeng.pinduoduo.social.common.util.e.e(context).load(str).build().into(imageView);
        }
    }
}
