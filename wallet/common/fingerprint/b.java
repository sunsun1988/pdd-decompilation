package com.xunmeng.pinduoduo.wallet.common.fingerprint;

import android.util.Log;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import java.util.HashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    public static void b(FingerprintException fingerprintException, String str, boolean z) {
        if (z) {
            ToastUtil.showCustomToast(str);
        }
        HashMap hashMap = new HashMap();
        l.K(hashMap, Consts.ERRPR_CODE, String.valueOf(fingerprintException.getError()));
        l.K(hashMap, "error_toast", str);
        l.K(hashMap, "error_stack", Log.getStackTraceString(fingerprintException));
        WalletMarmot.d(WalletMarmot.MarmotError.FINGERPRINT_EXCEPTION).g(hashMap).l();
    }

    public static void a(FingerprintException fingerprintException, boolean z) {
        String stringForAop;
        int error = fingerprintException.getError();
        if (error != 1) {
            if (error != 2) {
                if (error != 3) {
                    if (error != 4) {
                        stringForAop = ImString.getStringForAop(NewBaseApplication.getContext(), R.string.wallet_common_finger_exception_toast_def);
                    } else {
                        stringForAop = ImString.getStringForAop(NewBaseApplication.getContext(), R.string.wallet_common_finger_exception_toast_key_invalid);
                    }
                } else {
                    stringForAop = ImString.getStringForAop(NewBaseApplication.getContext(), R.string.wallet_common_finger_exception_toast_not_enroll);
                }
            } else {
                stringForAop = ImString.getStringForAop(NewBaseApplication.getContext(), R.string.wallet_common_finger_exception_toast_system_unsupported);
            }
        } else {
            stringForAop = ImString.getStringForAop(NewBaseApplication.getContext(), R.string.wallet_common_finger_exception_toast_hardware_unsupported);
        }
        b(fingerprintException, stringForAop, z);
    }
}
