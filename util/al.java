package com.xunmeng.pinduoduo.util;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;
import java.io.File;
import java.text.DecimalFormat;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class al {

    /* renamed from: a  reason: collision with root package name */
    public static int f25190a = 0;
    public static int b = 1;
    public static int c = 2;

    public static String g(long j) {
        return new DecimalFormat("0.0").format(j / 1048576) + "MB";
    }

    public static BitmapFactory.Options i(String str, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        Logger.logD("calcMaxOptions", options.outWidth + LivePlayUrlEntity.PLUS_SIGN + options.outHeight, "0");
        if (options.outWidth <= i && options.outHeight <= i2) {
            options.inJustDecodeBounds = false;
            options.inSampleSize = 1;
        } else {
            options.inJustDecodeBounds = false;
            options.inSampleSize = (int) Math.pow(2.0d, Math.ceil(Math.log(Math.max((options.outWidth * 1.0f) / i, (options.outHeight * 1.0f) / i2)) / Math.log(2.0d)));
        }
        Logger.logD("calcMaxOptions", "inSampleSize " + options.inSampleSize, "0");
        return options;
    }

    public static int d(String str) {
        String lowerCase = str.toLowerCase();
        if (lowerCase.endsWith("mp4")) {
            return c;
        }
        if (!lowerCase.endsWith("png") && !lowerCase.endsWith("jpeg")) {
            return f25190a;
        }
        return b;
    }

    public static boolean e(String str) {
        if (str.toLowerCase().endsWith("mp4")) {
            return true;
        }
        return false;
    }

    public static String f(long j) {
        if (j <= 0) {
            return ImString.getString(R.string.app_base_util_seconds, 0);
        }
        long j2 = j / 1000;
        long j3 = j2 % 60;
        long j4 = (j2 / 60) % 60;
        long j5 = j2 / 3600;
        if (j5 > 0) {
            return ImString.getString(R.string.app_base_util_minutes_and_seconds, Long.valueOf((j5 * 60) + j4), Long.valueOf(j3));
        }
        if (j4 > 0) {
            return ImString.getString(R.string.app_base_util_minutes_and_seconds, Long.valueOf(j4), Long.valueOf(j3));
        }
        return ImString.getString(R.string.app_base_util_seconds, Long.valueOf(j3));
    }

    public static boolean h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.G(new File(str));
    }
}
