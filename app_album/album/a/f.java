package com.xunmeng.pinduoduo.app_album.album.a;

import android.app.Activity;
import android.media.MediaMetadataRetriever;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.al;
import java.text.DecimalFormat;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    public static boolean b(BaseMedia baseMedia, int i, int i2) {
        if (baseMedia instanceof com.xunmeng.pinduoduo.app_album_resource.entity.d) {
            com.xunmeng.pinduoduo.app_album_resource.entity.d dVar = (com.xunmeng.pinduoduo.app_album_resource.entity.d) baseMedia;
            return f(dVar.f(), dVar.getSizeValue(), i, i2);
        }
        return true;
    }

    public static String c(int i, int i2) {
        int i3;
        if (i != 0) {
            if (i != 2) {
                i3 = R.string.app_album_msg_amount_limit;
            } else {
                i3 = R.string.app_album_msg_amount_video_limit;
            }
        } else {
            i3 = R.string.app_album_msg_amount_image_limit;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.getString(i3), Integer.valueOf(i2));
    }

    public static String d(int i) {
        int i2;
        if (i != 0) {
            if (i != 2) {
                i2 = R.string.app_album_none_selected;
            } else {
                i2 = R.string.app_album_none_video_selected;
            }
        } else {
            i2 = R.string.app_album_none_image_selected;
        }
        return ImString.getString(i2);
    }

    public static String e(long j) {
        return new DecimalFormat("0.0").format(((float) j) / 1048576.0f) + "MB";
    }

    private static boolean f(long j, long j2, int i, int i2) {
        String g;
        if (i <= 0) {
            i = com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.apollo.a.l().y("video.gallery_video_select_duration_limit", "15"), 15);
        }
        if (j / 1000 <= i && j != 0) {
            if (i2 <= 0) {
                i2 = com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.apollo.a.l().y("video.gallery_video_select_size_limit", "40"), 40);
            }
            if (j2 <= i2 * 1024 * 1024 && j2 != 0) {
                return true;
            }
            Activity g2 = com.xunmeng.pinduoduo.util.a.f().g();
            String string = ImString.getString((int) R.string.app_album_msg_video_size_limit);
            Object[] objArr = new Object[2];
            if (a.i()) {
                g = e(j2);
            } else {
                g = al.g(j2);
            }
            objArr[0] = g;
            objArr[1] = Integer.valueOf(i2);
            ActivityToastUtil.showActivityToast(g2, com.xunmeng.pinduoduo.aop_defensor.h.h(string, objArr));
            return false;
        }
        ActivityToastUtil.showActivityToast(com.xunmeng.pinduoduo.util.a.f().g(), com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.getString((int) R.string.app_album_msg_video_duration_limit), al.f(j), Integer.valueOf(i)));
        return false;
    }

    public static boolean a(String str, int i, int i2) {
        try {
            if (al.e(str)) {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                com.xunmeng.pinduoduo.sensitive_api.c.q(mediaMetadataRetriever, str);
                long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(mediaMetadataRetriever.extractMetadata(9));
                long j = 0;
                if (com.xunmeng.pinduoduo.sensitive_api.c.l(str)) {
                    j = com.xunmeng.pinduoduo.sensitive_api.c.n(str);
                }
                return f(b, j, i, i2);
            }
            return true;
        } catch (Exception e) {
            Logger.e("GalleryUtils", e);
            return false;
        }
    }
}
