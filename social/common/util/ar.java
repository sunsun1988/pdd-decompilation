package com.xunmeng.pinduoduo.social.common.util;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ar {

    /* renamed from: a  reason: collision with root package name */
    public static final String f22121a;
    public static final Pattern b;
    public static final Pattern c;

    public static CharSequence d(CharSequence charSequence) {
        if (charSequence != null && com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence) != 0) {
            int t = com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence) - 1;
            while (t > 0 && Character.isWhitespace(charSequence.charAt(t))) {
                t--;
            }
            if (t >= 0) {
                return com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, 0, t + 1);
            }
        }
        return com.pushsdk.a.d;
    }

    public static String e(String str, int i) {
        boolean z;
        String str2;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            List<String> g = g(str);
            if (g.size() != 0) {
                str2 = f(str);
                z = true;
            } else {
                z = false;
                str2 = str;
            }
            PLog.logD("CharSequenceUtils", "content = " + str2 + ", maxLen = " + i + ", isContainsEmoji = " + z, "0");
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i2 < str2.length()) {
                    char charAt = str2.charAt(i2);
                    if (charAt == '\n' || charAt >= 128) {
                        i3 += 2;
                    } else {
                        i3++;
                    }
                    if (i3 > i) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = 0;
                    break;
                }
            }
            if (i3 > i) {
                str2 = str2.substring(0, i2) + "...";
            }
            if (z) {
                StringBuilder sb = new StringBuilder();
                int i4 = 0;
                for (int i5 = 0; i5 < str2.length(); i5++) {
                    if (str2.charAt(i5) == '\n') {
                        if (i4 < g.size()) {
                            sb.append(g.get(i4));
                            i4++;
                        }
                    } else {
                        sb.append(str2.charAt(i5));
                    }
                }
                PLog.logD("CharSequenceUtils", "result = " + str2 + ", real result = " + sb.toString(), "0");
                return sb.toString();
            }
            PLog.logD("CharSequenceUtils", "result = " + str2, "0");
            return str2;
        } catch (Exception unused) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) >= i) {
                str = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, i);
            }
            PLog.logD("CharSequenceUtils", "catch result = " + str, "0");
            return str;
        }
    }

    public static String f(CharSequence charSequence) {
        return b.matcher(charSequence).replaceAll(String.valueOf('\n'));
    }

    public static List<String> g(String str) {
        Matcher matcher = b.matcher(str);
        ArrayList arrayList = new ArrayList();
        while (matcher.find()) {
            arrayList.add(matcher.group());
        }
        return arrayList;
    }

    static {
        String configuration = Configuration.getInstance().getConfiguration("timeline.praise_input_emoji_filter_regex", "(?:[🌀-🗿]️?|[\u1f900-\u1f9ff]️?|[😀-🙏]️?|[🚀-\u1f6ff]️?|[☀-⛿]️?|[\u2700-➿]️?|Ⓜ️?|[🇦-🇿]{1,2}️?|[🅰🅱🅾🅿🆎🆑-🆚]️?|[#*0-9]️?⃣|[↔-↙↩-↪]️?|[⬅-⬇⬛⬜⭐⭕]️?|[⤴⤵]️?|[〰〽]️?|[㊗㊙]️?|[🈁🈂🈚🈯🈲-🈺🉐🉑]️?|[‼⁉]️?|[▪▫▶◀◻-◾]️?|[©®]️?|[™ℹ]️?|🀄️?|🃏️?|[⌚⌛⌨⏏⏩-⏳\u23f8-\u23fa]️?)(\u200d(?:[🌀-🗿]️?|[\u1f900-\u1f9ff]️?|[😀-🙏]️?|[🚀-\u1f6ff]️?|[☀-⛿]️?|[\u2700-➿]️?|Ⓜ️?|[🇦-🇿]{1,2}️?|[🅰🅱🅾🅿🆎🆑-🆚]️?|[#*0-9]️?⃣|[↔-↙↩-↪]️?|[⬅-⬇⬛⬜⭐⭕]️?|[⤴⤵]️?|[〰〽]️?|[㊗㊙]️?|[🈁🈂🈚🈯🈲-🈺🉐🉑]️?|[‼⁉]️?|[▪▫▶◀◻-◾]️?|[©®]️?|[™ℹ]️?|🀄️?|🃏️?|[⌚⌛⌨⏏⏩-⏳\u23f8-\u23fa]️?))*");
        f22121a = configuration;
        b = Pattern.compile(configuration, 66);
        c = Pattern.compile("\t|\r|\n");
    }
}
