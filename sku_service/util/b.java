package com.xunmeng.pinduoduo.sku_service.util;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static String a(CharSequence charSequence) {
        try {
            if (!TextUtils.isEmpty(charSequence)) {
                Matcher matcher = Pattern.compile("(?<=¥\\s{0,10})[0-9]+.?[0-9]+").matcher(charSequence);
                if (matcher.find()) {
                    String group = matcher.group();
                    if (!TextUtils.isEmpty(group)) {
                        return group;
                    }
                    return null;
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            Logger.e("PriceTextUtils", th);
            return null;
        }
    }
}
