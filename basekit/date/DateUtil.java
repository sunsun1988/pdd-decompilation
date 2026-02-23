package com.xunmeng.pinduoduo.basekit.date;

import android.app.PddActivityThread;
import android.content.Context;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class DateUtil {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {
        private static final Object b = new Object();
        private static Map<String, ThreadLocal<SimpleDateFormat>> c = new HashMap();

        public static SimpleDateFormat a(final String str) {
            ThreadLocal<SimpleDateFormat> threadLocal = (ThreadLocal) l.h(c, str);
            if (threadLocal == null) {
                synchronized (b) {
                    threadLocal = (ThreadLocal) l.h(c, str);
                    if (threadLocal == null) {
                        threadLocal = new ThreadLocal<SimpleDateFormat>() { // from class: com.xunmeng.pinduoduo.basekit.date.DateUtil.a.1
                            /* JADX INFO: Access modifiers changed from: protected */
                            @Override // java.lang.ThreadLocal
                            /* renamed from: b */
                            public SimpleDateFormat initialValue() {
                                return new SimpleDateFormat(str);
                            }
                        };
                        l.I(c, str, threadLocal);
                    }
                }
            }
            return threadLocal.get();
        }
    }

    public static int differentDaysByMillisecond(long j, long j2) {
        return (int) ((j - j2) / 86400000);
    }

    public static String[] getSpikeTime(long j, long j2) {
        String[] strArr = new String[2];
        long mills = getMills(j);
        long mills2 = getMills(j2);
        if (isSameDay(mills, mills2)) {
            strArr[0] = "1";
            strArr[1] = getHourAndMin(mills);
            return strArr;
        } else if (isSameDay(mills, 86400000 + mills2)) {
            strArr[0] = "4";
            strArr[1] = StringUtil.getString(R.string.utils_tomorrow) + getHourAndMin(mills);
            return strArr;
        } else if (isSameDay(mills, mills2 + 172800000)) {
            strArr[0] = GalerieService.APPID_C;
            strArr[1] = StringUtil.getString(R.string.utils_after_tomorrow) + getHourAndMin(mills);
            return strArr;
        } else {
            strArr[0] = "5";
            strArr[1] = dateToString(new Date(mills), BotDateUtil.FORMAT_MONTH_DAY);
            return strArr;
        }
    }

    public static boolean isSameDay(Date date, Date date2) {
        if (date == null || date2 == null) {
            return false;
        }
        Calendar calendar = getCalendar(date);
        Calendar calendar2 = getCalendar(date2);
        return calendar.get(0) == calendar2.get(0) && calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public static String formatDate(long j) {
        return longToString(j, BotDateUtil.FORMAT_DATE_2);
    }

    public static String getChatTime(long j) {
        long j2 = j * 1000;
        int i = getCalendar(System.currentTimeMillis()).get(6) - getCalendar(j2).get(6);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return getTime(j2);
                }
                return StringUtil.getString(R.string.utils_before_yesterday) + getHourAndMin(j2);
            }
            return StringUtil.getString(R.string.utils_yesterday) + getHourAndMin(j2);
        }
        return StringUtil.getString(R.string.utils_today) + getHourAndMin(j2);
    }

    public static String getCouponTime(long j) {
        return longToString(j, BotDateUtil.FORMAT_DATE_2);
    }

    public static String getCurrentTime(String str) {
        if (str == null || l.R(l.l(str), com.pushsdk.a.d)) {
            str = BotDateUtil.FORMAT_DATE_TIME;
        }
        return longToString(System.currentTimeMillis(), str);
    }

    public static String getDescriptionTimeFromTimestamp(long j, long j2, com.xunmeng.pinduoduo.basekit.date.a aVar) {
        if (aVar == null) {
            return getDescriptionTimeFromTimestamp(j, j2);
        }
        return aVar.a(j, j2);
    }

    public static String getHourAndMin(long j) {
        return longToString(j, BotDateUtil.FORMAT_TIME);
    }

    public static String getOrderTime(long j) {
        return longToString(j, "yyyy-MM-dd HH:mm:ss");
    }

    public static int getSecond(long j) {
        return (int) (j / 1000);
    }

    public static String getTime(long j) {
        return longToString(j, "yy-MM-dd HH:mm");
    }

    public static boolean isSameDay(long j, long j2) {
        return isSameDay(new Date(j), new Date(j2));
    }

    @Deprecated
    public static boolean isToday(Date date) {
        return isSameDay(new Date(), date);
    }

    private static Date longToDate(long j) {
        return new Date(getMills(j));
    }

    public static String longToString(long j) {
        return longToString(j, BotDateUtil.FORMAT_DATE_SHORT);
    }

    @Deprecated
    public static boolean MallOnlineCustomInService() {
        int i = getCalendar(System.currentTimeMillis()).get(11);
        if (9 <= i && i <= 19) {
            return true;
        }
        return false;
    }

    public static long dateToLong(Date date) {
        return date.getTime();
    }

    public static String dateToString(Date date, String str) {
        try {
            return a.a(str).format(date);
        } catch (Exception e) {
            Logger.e("DateUtil", e);
            return com.pushsdk.a.d;
        }
    }

    public static String footprintLongToString(long j, String str) {
        if (isToday(getMills(j))) {
            return StringUtil.getString(R.string.utils_today);
        }
        return longToString(j, str);
    }

    public static String get12HourTime(long j) {
        long mills = getMills(j);
        if (getCalendar(mills).get(9) == 1) {
            return StringUtil.getString(R.string.utils_afternoon) + longToString(mills, "hh:mm");
        }
        return StringUtil.getString(R.string.utils_morning) + longToString(mills, BotDateUtil.FORMAT_TIME);
    }

    private static Calendar getCalendar(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return calendar;
    }

    private static Calendar getCalendar(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar;
    }

    public static int getDay(long j) {
        return (int) ((j + TimeZone.getDefault().getRawOffset()) / 86400000);
    }

    public static String getDescriptionTimeFromTimestamp(long j) {
        return getDescriptionTimeFromTimestamp(j, System.currentTimeMillis());
    }

    public static String getDescriptionTimeFromTimestamp(long j, long j2) {
        long mills = (getMills(j2) - getMills(j)) / 1000;
        if (mills > 31536000) {
            return (mills / 31536000) + StringUtil.getString(R.string.utils_years_ago);
        } else if (mills > 2592000) {
            return (mills / 2592000) + StringUtil.getString(R.string.utils_monthes_ago);
        } else if (mills > 86400) {
            return (mills / 86400) + StringUtil.getString(R.string.utils_days_ago);
        } else if (mills > 3600) {
            return (mills / 3600) + StringUtil.getString(R.string.utils_hour_ago);
        } else if (mills > 60) {
            return (mills / 60) + StringUtil.getString(R.string.utils_minutes_ago);
        } else {
            return StringUtil.getString(R.string.utils_just_now);
        }
    }

    public static String[] getDifference(long j, long j2) {
        int[] differenceInt = getDifferenceInt(j, j2);
        int b = l.b(differenceInt, 0);
        int b2 = l.b(differenceInt, 1);
        int b3 = l.b(differenceInt, 2);
        String[] strArr = new String[3];
        strArr[0] = String.valueOf(b);
        if (b2 < 10) {
            strArr[1] = "0" + b2;
        } else {
            strArr[1] = String.valueOf(b2);
        }
        if (b3 < 10) {
            strArr[2] = "0" + b3;
        } else {
            strArr[2] = String.valueOf(b3);
        }
        return strArr;
    }

    public static int[] getDifferenceInt(long j, long j2) {
        long abs = Math.abs(getMills(j2) - getMills(j));
        int hour = getHour(abs);
        long j3 = abs - (hour * 3600000);
        int minute = getMinute(j3);
        return new int[]{hour, minute, getSecond(j3 - (minute * 60000))};
    }

    public static int getHour(long j) {
        return (int) (j / 3600000);
    }

    public static long getMills(long j) {
        if (!isMills(j)) {
            return j * 1000;
        }
        return j;
    }

    public static int getMinute(long j) {
        return (int) (j / 60000);
    }

    public static int getMonth(long j) {
        return (int) ((j + TimeZone.getDefault().getRawOffset()) / 2592000000L);
    }

    public static String getOrderCardTimeFromTimestamp(Context context, long j) {
        if (is24HourFormat(context)) {
            return longToString(j * 1000, BotDateUtil.FORMAT_MONTH_DAY_TIME_24);
        }
        return longToString(1000 * j, BotDateUtil.FORMAT_MONTH_DAY_NORMAL) + " " + get12HourTime(j);
    }

    public static String getOrderCardTimeFromTimestamp(boolean z, long j) {
        long mills = getMills(j);
        if (z) {
            return longToString(mills, BotDateUtil.FORMAT_MONTH_DAY_TIME_24);
        }
        return longToString(mills, BotDateUtil.FORMAT_MONTH_DAY_NORMAL) + " " + get12HourTime(mills);
    }

    public static long getSeconds(long j) {
        if (isMills(j)) {
            return j / 1000;
        }
        return j;
    }

    public static String getTimeFromTimestampShort(Context context, long j) {
        long mills = getMills(j);
        boolean is24HourFormat = is24HourFormat(context);
        String str = BotDateUtil.FORMAT_DATE_SHORT;
        if (is24HourFormat) {
            if (isToday(mills)) {
                str = BotDateUtil.FORMAT_TIME;
            }
            return longToString(mills, str);
        } else if (isToday(mills)) {
            return get12HourTime(mills);
        } else {
            return longToString(mills, BotDateUtil.FORMAT_DATE_SHORT);
        }
    }

    public static int getYear(long j) {
        return (int) ((j + TimeZone.getDefault().getRawOffset()) / 31536000000L);
    }

    public static long getZeroClockTime(long j) {
        return j - ((TimeZone.getDefault().getRawOffset() + j) % 86400000);
    }

    public static boolean is24HourFormat() {
        return is24HourFormat(PddActivityThread.getApplication());
    }

    public static boolean is24HourFormat(Context context) {
        return DateFormat.is24HourFormat(context);
    }

    public static boolean isSameDay2(long j, long j2) {
        if (getDay(j) == getDay(j2)) {
            return true;
        }
        return false;
    }

    public static boolean isToday(long j) {
        try {
            return DateUtils.isToday(j);
        } catch (Exception e) {
            Logger.e("DateUtil", e);
            return false;
        }
    }

    public static String longToString(long j, String str) {
        return dateToString(longToDate(j), str);
    }

    public static Date stringToDate(String str, String str2) {
        try {
            return a.a(str2).parse(str);
        } catch (ParseException e) {
            Logger.logE("DateUtil", "stringToDate" + e.getMessage(), "0");
            return null;
        }
    }

    public static long stringToLong(String str, String str2) {
        Date stringToDate = stringToDate(str, str2);
        if (stringToDate == null) {
            return 0L;
        }
        return dateToLong(stringToDate);
    }

    public static boolean isMills(long j) {
        if (j >= 31536000000L) {
            return true;
        }
        return false;
    }
}
