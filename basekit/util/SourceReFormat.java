package com.xunmeng.pinduoduo.basekit.util;

import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SourceReFormat {
    private static DecimalFormat priceFormat;

    public static String formatGroupSales(long j, long j2) {
        String string = StringUtil.getString(R.string.rom_utils_people_share_bill, Long.valueOf(j));
        if (j2 != 0) {
            String string2 = StringUtil.getString(R.string.rom_utils_has_shared_picecs, normalReFormatSales(j2));
            return string + " • " + string2;
        }
        return string;
    }

    @Deprecated
    public static SpannableString formatPriceWithRMBSign(long j, long j2) {
        return formatPriceWithRMBSign(j, j2, true);
    }

    public static String normalReFormatPrice(long j) {
        return normalReFormatPrice(j, true);
    }

    public static String normalReFormatPrice(String str) {
        return normalReFormatPrice(str, true);
    }

    public static String formatGroupSales(long j) {
        if (j != 0) {
            return StringUtil.getString(R.string.rom_utils_has_shared_picecs, normalReFormatSales(j));
        }
        return com.pushsdk.a.d;
    }

    public static String formatPrice(long j, boolean z, boolean z2) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("¥");
        }
        if (z2) {
            sb.append(" ");
        }
        String sb2 = sb.toString();
        String valueOf = String.valueOf(j);
        StringBuilder sb3 = new StringBuilder(valueOf);
        if (j == 0) {
            return sb2 + "0";
        }
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(valueOf);
        int i = 1;
        if (m < 1) {
            return "error";
        }
        if (m == 1) {
            sb3.insert(0, "0.0");
            sb3.insert(0, sb2);
            return sb3.toString();
        }
        if (m == 2) {
            sb3.insert(0, "0.");
        } else {
            sb3.insert(com.xunmeng.pinduoduo.aop_defensor.l.m(valueOf) - 2, ".");
        }
        sb3.insert(0, sb2);
        String sb4 = sb3.toString();
        int m2 = com.xunmeng.pinduoduo.aop_defensor.l.m(sb4);
        if ('0' == sb4.charAt(m2 - 1)) {
            if ('0' == sb4.charAt(m2 - 2)) {
                i = 3;
            }
        } else {
            i = 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.i.b(sb4, 0, m2 - i);
    }

    @Deprecated
    public static SpannableString formatPriceWithRMBSign(long j) {
        return formatPriceWithRMBSign(j, 10L);
    }

    @Deprecated
    public static SpannableString formatPriceWithRMBSign(long j, long j2, boolean z) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("¥");
        if (z) {
            str = " 0.##";
        } else {
            str = "0.##";
        }
        sb.append(str);
        DecimalFormat decimalFormat = new DecimalFormat(sb.toString());
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String formatPriceAb = formatPriceAb(j, decimalFormat, 100L, true, z);
        int indexOf = formatPriceAb.indexOf("¥");
        SpannableString spannableString = new SpannableString(formatPriceAb);
        if (indexOf != -1) {
            spannableString.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px((float) j2)), 0, indexOf + 1, 33);
        }
        return spannableString;
    }

    @Deprecated
    public static SpannableString formatPriceWithSmallSign(long j) {
        DecimalFormat decimalFormat = new DecimalFormat("¥ 0.##");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String formatPriceAb = formatPriceAb(j, decimalFormat, 100L, true, true);
        SpannableString spannableString = new SpannableString(formatPriceAb);
        int indexOf = formatPriceAb.indexOf("¥");
        if (indexOf != -1) {
            spannableString.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(11.0f)), indexOf, indexOf + 1, 33);
        }
        return spannableString;
    }

    @Deprecated
    public static String normalReFormatPrice(long j, boolean z) {
        String str;
        StringBuilder sb = new StringBuilder();
        if (z) {
            str = "¥";
        } else {
            str = com.pushsdk.a.d;
        }
        sb.append(str);
        sb.append(" 0.##");
        DecimalFormat decimalFormat = new DecimalFormat(sb.toString());
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        return formatPriceAb(j, decimalFormat, 100L, z, true);
    }

    public static String normalReFormatSales(long j) {
        if (0 <= j && j < VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT) {
            return String.valueOf(j);
        }
        if (VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT <= j && j < 100000) {
            DecimalFormat decimalFormat = new DecimalFormat("0.#");
            decimalFormat.setRoundingMode(RoundingMode.FLOOR);
            String formatPriceAb = formatPriceAb(j, decimalFormat, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT, false, false);
            return formatPriceAb + StringUtil.getString(R.string.rom_utils_ten_thousand);
        } else if (100000 <= j) {
            String valueOf = String.valueOf(j / VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
            return valueOf + StringUtil.getString(R.string.rom_utils_ten_thousand);
        } else {
            return com.pushsdk.a.d;
        }
    }

    public static String regularFormatPrice(long j) {
        if (priceFormat == null) {
            DecimalFormat decimalFormat = new DecimalFormat("0.##");
            priceFormat = decimalFormat;
            decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        }
        return formatPriceAb(j, priceFormat, 100L, false, false);
    }

    @Deprecated
    public static SpannableString regularReFormatPrice(long j, long j2) {
        DecimalFormat decimalFormat = new DecimalFormat("¥0.##");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String formatPriceAb = formatPriceAb(j, decimalFormat, 100L, true, false);
        int indexOf = formatPriceAb.indexOf("¥");
        SpannableString spannableString = new SpannableString(formatPriceAb);
        if (indexOf != -1) {
            spannableString.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px((float) j2)), 0, indexOf + 1, 33);
        }
        return spannableString;
    }

    public static String regularReFormatPrice(long j) {
        if (priceFormat == null) {
            DecimalFormat decimalFormat = new DecimalFormat("0.##");
            priceFormat = decimalFormat;
            decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        }
        return formatPriceAb(j, priceFormat, 100L, false, false);
    }

    @Deprecated
    public static SpannableString spannableReFormatPrice(long j) {
        DecimalFormat decimalFormat = new DecimalFormat("0.##");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        String formatPriceAb = formatPriceAb(j, decimalFormat, 100L, false, false);
        int indexOf = formatPriceAb.indexOf(".");
        AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(ScreenUtil.dip2px(12.0f));
        SpannableString spannableString = new SpannableString(formatPriceAb);
        if (indexOf != -1) {
            spannableString.setSpan(absoluteSizeSpan, indexOf + 1, com.xunmeng.pinduoduo.aop_defensor.l.m(formatPriceAb), 33);
        }
        return spannableString;
    }

    public static String formatPriceAb(long j, DecimalFormat decimalFormat, long j2, boolean z, boolean z2) {
        return formatPrice(j, z, z2);
    }

    @Deprecated
    public static SpannableString formatPriceWithRMBSign(String str) {
        try {
            return formatPriceWithRMBSign(Integer.parseInt(str));
        } catch (NumberFormatException e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    public static String normalReFormatPrice(String str, boolean z) {
        try {
            return normalReFormatPrice(Integer.parseInt(str), z);
        } catch (NumberFormatException e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    public static String normalReFormatSales(String str) {
        try {
            return normalReFormatSales(Integer.parseInt(str));
        } catch (NumberFormatException e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    @Deprecated
    public static SpannableString spannableReFormatPrice(String str) {
        try {
            return spannableReFormatPrice(Integer.parseInt(str));
        } catch (NumberFormatException e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }
}
