package com.xunmeng.pinduoduo.wallet.patternlock;

import android.app.Activity;
import android.content.Intent;
import android.os.SystemClock;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.wallet.common.patternlock.CheckResultCallback;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PatternLockHelper {
    public static int FREEZE_TIME_MINUTE = 10;
    private static int FREEZE_TIME_SEC = 600;
    private static long PATTERN_LOCK_FREE_TIME_LENGTH = 300000;
    private static final String TAG = "DDPay.PatternLockHelper";
    private static boolean isPatternLockOpen = false;
    private static long patternLockCheckPoint = 0;
    private static long patternLockFreezeTimePoint = 0;
    public static int patternLockMaxInputTimes = 5;
    public static WeakReference<FragmentActivity> refActivity;
    private static int remainingFreezeSecondBackend;
    private static long remainingFreezeTimePoint;
    public static boolean unSafe;
    public static String walletPatternLock;
    private static final Set<Integer> pageSet = new HashSet(4);
    private static String userId = null;

    private static void initLocalValue() {
        walletPatternLock = null;
        patternLockCheckPoint = 0L;
        patternLockFreezeTimePoint = 0L;
        patternLockMaxInputTimes = 5;
        PATTERN_LOCK_FREE_TIME_LENGTH = 300000L;
        unSafe = false;
        FREEZE_TIME_MINUTE = 10;
        FREEZE_TIME_SEC = 600;
        pageSet.clear();
        isPatternLockOpen = false;
    }

    public static void clearFreezePoint() {
        patternLockFreezeTimePoint = 0L;
    }

    public static int getFreezeMinute() {
        int i = remainingFreezeSecondBackend;
        int i2 = 0;
        if (i == 0) {
            i2 = getLocalFreezeMinute();
        } else {
            int elapsedRealtime = (int) (((i * 1000) - (SystemClock.elapsedRealtime() - remainingFreezeTimePoint)) / 1000);
            if (elapsedRealtime > 0) {
                int i3 = elapsedRealtime / 60;
                if (elapsedRealtime % 60 > 0) {
                    i2 = 1;
                }
                i2 += i3;
            }
        }
        return Math.min(i2, FREEZE_TIME_MINUTE);
    }

    private static int getLocalFreezeMinute() {
        long j;
        long j2 = patternLockFreezeTimePoint;
        if (j2 > 0) {
            j = SystemClock.elapsedRealtime() - j2;
        } else {
            j = Long.MAX_VALUE;
        }
        long j3 = FREEZE_TIME_SEC * 1000;
        int i = 0;
        if (j >= j3) {
            return 0;
        }
        long j4 = j3 - j;
        long j5 = j4 / 60000;
        if (j4 % 60000 > 0) {
            i = 1;
        }
        return (int) (j5 + i);
    }

    public static void goCheckPatternLock(Activity activity, Fragment fragment, int i, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("state", 4);
            jSONObject.put("freeze_minute", getFreezeMinute());
            jSONObject.put("without_activity_anim", true);
            jSONObject.put("disable_slide", true);
            jSONObject.put("source_page", i2);
        } catch (JSONException e) {
            Logger.e(TAG, e);
        }
        RouterService.getInstance().builder(activity, "transac_wallet_pattern_lock.html").s(jSONObject).x(i, fragment).C(0, 0).r();
    }

    public static void handleOnActivityResult(int i, Intent intent, int i2, CheckResultCallback checkResultCallback) {
        int i3 = 1000;
        if (i == -1 && intent != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "pattern_status", 1000);
        }
        if (i3 != 1001 && i3 != 1002) {
            if (checkResultCallback != null) {
                checkResultCallback.onFailure();
                return;
            }
            return;
        }
        notifyEnterWallet(i2);
        if (checkResultCallback != null) {
            checkResultCallback.onSuccess();
        }
    }

    public static boolean needUnlock() {
        boolean z;
        boolean z2;
        if (!pageSet.isEmpty()) {
            return false;
        }
        long j = patternLockCheckPoint;
        if (j == 0) {
            z = true;
        } else {
            z = false;
        }
        if (SystemClock.elapsedRealtime() - j > PATTERN_LOCK_FREE_TIME_LENGTH) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z3 = unSafe;
        if (!z && !z2 && !z3) {
            return false;
        }
        return true;
    }

    public static void notifyEnterWallet(int i) {
        pageSet.add(Integer.valueOf(i));
    }

    public static void notifyExitWallet(int i) {
        Set<Integer> set = pageSet;
        boolean z = !set.isEmpty();
        set.remove(Integer.valueOf(i));
        if (isPatternLockOpen && z && set.isEmpty()) {
            setCheckPoint();
        }
    }

    public static boolean initPatternLockValue(PatternLockParamsData patternLockParamsData) {
        boolean z;
        int i;
        String g = com.aimi.android.common.auth.b.g();
        if (TextUtils.isEmpty(userId) || !l.R(userId, g)) {
            initLocalValue();
        }
        userId = g;
        if (patternLockParamsData == null) {
            return false;
        }
        if (patternLockParamsData.gesturePwdStatus == 1) {
            z = true;
        } else {
            z = false;
        }
        isPatternLockOpen = z;
        int i2 = patternLockParamsData.gesturePwdAllowFailTime;
        if (i2 > 0) {
            patternLockMaxInputTimes = i2;
        }
        int i3 = patternLockParamsData.defaultLockTime;
        if (i3 > 0) {
            FREEZE_TIME_SEC = i3;
            int i4 = i3 / 60;
            if (i3 % 60 > 0) {
                i = 1;
            } else {
                i = 0;
            }
            FREEZE_TIME_MINUTE = i4 + i;
        }
        int i5 = patternLockParamsData.defaultUncheckGestureTime;
        if (i5 >= 0) {
            PATTERN_LOCK_FREE_TIME_LENGTH = i5 * 1000;
        }
        String str = patternLockParamsData.gesturePwd;
        if (!TextUtils.isEmpty(str)) {
            walletPatternLock = str;
        }
        remainingFreezeSecondBackend = patternLockParamsData.remainCoolingTime;
        remainingFreezeTimePoint = SystemClock.elapsedRealtime();
        if (!isPatternLockOpen || !needUnlock()) {
            return false;
        }
        return true;
    }

    private static void setCheckPoint() {
        patternLockCheckPoint = SystemClock.elapsedRealtime();
    }

    public static void setFreezePoint() {
        patternLockFreezeTimePoint = SystemClock.elapsedRealtime();
    }
}
