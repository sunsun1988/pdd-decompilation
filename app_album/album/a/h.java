package com.xunmeng.pinduoduo.app_album.album.a;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.Base64;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public static String f6842a = "data:image/gif;base64,";
    public static String b = "data:image/png;base64,";
    public static String c = "data:image/jpeg;base64,";
    public static String d = "data:image/x-icon;base64,";
    public static String e = "data:";

    public static String g(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        byte[] decode = Base64.decode(h(str), 0);
        BitmapFactory.decodeByteArray(decode, 0, decode.length, options);
        PLog.logD(com.pushsdk.a.d, "\u0005\u00071Yx\u0005\u0007%s", "0", options.outMimeType);
        return options.outMimeType;
    }

    public static void i(Fragment fragment, int i, int i2, String str, String str2) {
        if (fragment != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("show_camera", false);
            bundle.putInt("max_select_count", i);
            bundle.putInt("select_count_mode", 1);
            bundle.putBoolean("upload_result", true);
            bundle.putString("bucket_tag", str);
            bundle.putInt("theme_color", i2);
            bundle.putString(BaseFragment.EXTRA_KEY_SCENE, str2);
            Router.build("MultiImageSelectorActivity").with(bundle).requestCode(1001).go(fragment);
        }
    }

    public static String f(String str) {
        String g = g(str);
        if (!TextUtils.isEmpty(str)) {
            if (l.R(g, "image/gif")) {
                return "gif";
            }
            if (l.R(g, "image/png")) {
                return "png";
            }
            if (l.R(g, "image/jpg") || !l.R(g, "image/icon")) {
                return "jpg";
            }
            return PayChannel.IconContentVO.TYPE_ICON;
        }
        return com.pushsdk.a.d;
    }

    public static String h(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith(f6842a)) {
                return str.replace(f6842a, com.pushsdk.a.d);
            }
            if (str.startsWith(b)) {
                return str.replace(b, com.pushsdk.a.d);
            }
            if (str.startsWith(c)) {
                return str.replace(c, com.pushsdk.a.d);
            }
            if (str.startsWith(d)) {
                return str.replace(d, com.pushsdk.a.d);
            }
            if (str.contains("base64,")) {
                return com.xunmeng.pinduoduo.aop_defensor.i.a(str, str.indexOf("base64,") + 7);
            }
            return str;
        }
        return str;
    }
}
