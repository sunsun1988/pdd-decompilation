package com.xunmeng.pinduoduo.web_network_tool.rule;

import android.text.TextUtils;
import com.pushsdk.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.web_network_tool.rule.WebNetToolRuleConfigInfo;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WebNetToolRuleMatcher {
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("EEE, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
    private static Map<String, Pattern> patternCache = new HashMap();

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface Rule {
    }

    private static boolean checkTime(String str, long j) {
        try {
            return Long.parseLong(str.split("=")[1]) > j;
        } catch (Exception e) {
            Logger.e("WebNetTool.WebNetToolRuleMatcher", "checkTime: ", e);
            return false;
        }
    }

    public static boolean isMatchClearCache(WebNetToolRuleConfigInfo webNetToolRuleConfigInfo, String str, String str2, int i, Map<String, String> map) {
        if (webNetToolRuleConfigInfo == null) {
            Logger.logI(a.d, "\u0005\u00076bt", "0");
            return false;
        }
        WebNetToolRuleConfigInfo.InterceptRuleBean interceptRule = webNetToolRuleConfigInfo.getInterceptRule();
        if (interceptRule == null) {
            Logger.logI(a.d, "\u0005\u00076bu", "0");
            return false;
        }
        WebNetToolRuleConfigInfo.InterceptRuleBean.ClearCacheBean clearCache = interceptRule.getClearCache();
        if (clearCache == null) {
            Logger.logI(a.d, "\u0005\u00076bL", "0");
            return false;
        } else if (!isMatchPattern(clearCache.getMainUrlRegex(), str)) {
            Logger.logI(a.d, "\u0005\u00076bM", "0");
            return false;
        } else if (!isMatchPattern(clearCache.getFailUrlRegex(), str2)) {
            Logger.logI(a.d, "\u0005\u00076bN", "0");
            return false;
        } else if (!isMatchStatusCode(clearCache.getStatusCode(), i)) {
            Logger.logI(a.d, "\u0005\u00076c8", "0");
            return false;
        } else if (map == null) {
            Logger.logI(a.d, "\u0005\u00076c9", "0");
            return false;
        } else if (!isMatchCacheControl(map, clearCache.getMaxAge())) {
            Logger.logI(a.d, "\u0005\u00076ck", "0");
            return false;
        } else {
            return true;
        }
    }

    private static boolean isMatchOnlyInterceptResource(WebNetToolRuleConfigInfo webNetToolRuleConfigInfo, String str, String str2, String str3, boolean z) {
        if (webNetToolRuleConfigInfo == null) {
            Logger.logW(a.d, "\u0005\u00076a3", "0");
            return false;
        }
        WebNetToolRuleConfigInfo.InterceptRuleBean interceptRule = webNetToolRuleConfigInfo.getInterceptRule();
        if (interceptRule == null) {
            Logger.logW(a.d, "\u0005\u00076aj", "0");
            return false;
        }
        WebNetToolRuleConfigInfo.InterceptRuleBean.OnlyInterceptResourceBean onlyInterceptResource = interceptRule.getOnlyInterceptResource();
        if (onlyInterceptResource == null) {
            Logger.logW(a.d, "\u0005\u00076ak", "0");
            return false;
        } else if (!z && onlyInterceptResource.getMatchInvisibleUrl() != 1) {
            Logger.logW(a.d, "\u0005\u00076al", "0");
            return false;
        } else if (!isMatchPattern(onlyInterceptResource.getMainUrlRegex(), str)) {
            Logger.logW(a.d, "\u0005\u00076aN", "0");
            return false;
        } else if (!isMatchPattern(onlyInterceptResource.getFailUrlRegex(), str2)) {
            Logger.logW(a.d, "\u0005\u00076b0", "0");
            return false;
        } else if (!isMatchErrCode(onlyInterceptResource.getErrMsg(), str3)) {
            Logger.logW(a.d, "\u0005\u00076b1", "0");
            return false;
        } else {
            Logger.logI(a.d, "\u0005\u00076bs\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, str3);
            return true;
        }
    }

    private static boolean isMatchReload(WebNetToolRuleConfigInfo webNetToolRuleConfigInfo, String str, String str2, String str3, boolean z) {
        if (webNetToolRuleConfigInfo == null) {
            Logger.logW(a.d, "\u0005\u000768N", "0");
            return false;
        }
        WebNetToolRuleConfigInfo.InterceptRuleBean interceptRule = webNetToolRuleConfigInfo.getInterceptRule();
        if (interceptRule == null) {
            Logger.logW(a.d, "\u0005\u000768Y", "0");
            return false;
        }
        WebNetToolRuleConfigInfo.InterceptRuleBean.ReloadBean reload = interceptRule.getReload();
        if (reload == null) {
            Logger.logW(a.d, "\u0005\u000768Z", "0");
            return false;
        } else if (!z && reload.getMatchInvisibleUrl() != 1) {
            Logger.logW(a.d, "\u0005\u0007690", "0");
            return false;
        } else if (!isMatchPattern(reload.getMainUrlRegex(), str)) {
            Logger.logW(a.d, "\u0005\u000769q", "0");
            return false;
        } else if (!isMatchPattern(reload.getFailUrlRegex(), str2)) {
            Logger.logW(a.d, "\u0005\u000769r", "0");
            return false;
        } else if (!isMatchErrCode(reload.getErrMsg(), str3)) {
            Logger.logW(a.d, "\u0005\u000769H", "0");
            return false;
        } else {
            Logger.logI(a.d, "\u0005\u000769I\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, str3);
            return true;
        }
    }

    private static long getDate2Long(String str) {
        try {
            Date parse = dateFormat.parse(str);
            if (parse != null) {
                Logger.logI(a.d, "\u0005\u00076cZ\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(parse.getTime()), Long.valueOf(System.currentTimeMillis()));
                return parse.getTime();
            }
            return 0L;
        } catch (Exception e) {
            Logger.e("WebNetTool.WebNetToolRuleMatcher", "getDate2Long: ", e);
            return 0L;
        }
    }

    private static Pattern getPattern(String str) {
        Pattern pattern = (Pattern) l.h(patternCache, str);
        if (pattern == null) {
            Pattern compile = Pattern.compile(str);
            l.I(patternCache, str, compile);
            return compile;
        }
        return pattern;
    }

    private static boolean isMatchCacheControl(Map<String, String> map, long j) {
        if (map.containsValue("cache-control") && ((String) l.h(map, "cache-control")).contains("no-store")) {
            Logger.logI(a.d, "\u0005\u00076cL", "0");
            return false;
        } else if (!isMatchMaxAge(map, j)) {
            Logger.logI(a.d, "\u0005\u00076cM", "0");
            return false;
        } else {
            return true;
        }
    }

    private static boolean isMatchErrCode(List<String> list, String str) {
        if (list == null) {
            Logger.logW(a.d, "\u0005\u00076cl", "0");
            return false;
        }
        return list.contains(str);
    }

    private static boolean isMatchMaxAge(Map<String, String> map, long j) {
        String[] k;
        String str = (String) l.h(map, "cache-control");
        if (str != null && (k = l.k(str, ",")) != null) {
            for (String str2 : k) {
                if (str2.contains("max-age")) {
                    return checkTime(str2, j);
                }
            }
        }
        if (!map.containsKey("Expires") || (getDate2Long((String) l.h(map, "Expires")) - System.currentTimeMillis()) / 1000 <= j) {
            return false;
        }
        return true;
    }

    private static boolean isMatchStatusCode(List<Integer> list, int i) {
        if (list == null) {
            Logger.logW(a.d, "\u0005\u00076cm", "0");
            return false;
        }
        return list.contains(Integer.valueOf(i));
    }

    private static boolean isMatchPattern(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Pattern pattern = getPattern(str);
            if (pattern == null) {
                Logger.logW(a.d, "\u0005\u00076co", "0");
                return false;
            }
            return pattern.matcher(str2).matches();
        }
        Logger.logW(a.d, "\u0005\u00076cn", "0");
        return false;
    }

    public static int matchRule(WebNetToolRuleConfigInfo webNetToolRuleConfigInfo, String str, String str2, String str3, boolean z) {
        if (isMatchReload(webNetToolRuleConfigInfo, str, str2, str3, z)) {
            return 1;
        }
        if (isMatchOnlyInterceptResource(webNetToolRuleConfigInfo, str, str2, str3, z)) {
            return 2;
        }
        return 0;
    }
}
