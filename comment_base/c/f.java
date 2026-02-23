package com.xunmeng.pinduoduo.comment_base.c;

import android.media.MediaMetadataRetriever;
import android.os.Build;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    public static boolean a() {
        if (Build.VERSION.SDK_INT >= 21) {
            return true;
        }
        return false;
    }

    public static void b(MediaMetadataRetriever mediaMetadataRetriever) {
        if (mediaMetadataRetriever == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            mediaMetadataRetriever.close();
        } else {
            mediaMetadataRetriever.release();
        }
    }
}
