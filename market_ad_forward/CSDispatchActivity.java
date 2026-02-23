package com.xunmeng.pinduoduo.market_ad_forward;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CSDispatchActivity extends Activity {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        a iVar;
        String f;
        super.onCreate(bundle);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Xa", "0");
        Intent intent = getIntent();
        if (intent == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Xb", "0");
            finish();
            com.xunmeng.pdd_av_foundation.a.a.c();
        } else if (com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "destory_task", false)) {
            if (Build.VERSION.SDK_INT >= 21) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Xc", "0");
                finishAndRemoveTask();
                com.xunmeng.pdd_av_foundation.a.a.c();
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Xd", "0");
            finish();
            com.xunmeng.pdd_av_foundation.a.a.c();
        } else {
            String f2 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "market_forward_biz_type");
            if (TextUtils.isEmpty(f2)) {
                f2 = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "mrf_jump_tag");
            }
            if (f2 == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073XN", "0");
                com.xunmeng.pdd_av_foundation.a.a.c();
                return;
            }
            Logger.logI("MRF.CSDispatcherActivity", "dispatch bizType: " + f2, "0");
            char c = 65535;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.i(f2)) {
                case -2136642185:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(f2, "forward_push_banner")) {
                        c = 3;
                        break;
                    }
                    break;
                case -648719190:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(f2, "forward_biz_widget")) {
                        c = 6;
                        break;
                    }
                    break;
                case -559721738:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(f2, "forward_push_notification")) {
                        c = 4;
                        break;
                    }
                    break;
                case -541079424:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(f2, "forward_shortcut")) {
                        c = 7;
                        break;
                    }
                    break;
                case -66281925:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(f2, "forward_biz_a")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1080566033:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(f2, "forward_biz_lock")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1080779924:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(f2, "forward_biz_stub")) {
                        c = 5;
                        break;
                    }
                    break;
                case 1311358394:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(f2, "forward_local_banner")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                    iVar = new i();
                    f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, BaseFragment.EXTRA_KEY_PUSH_URL);
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    iVar = new l();
                    f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "landing_url");
                    break;
                case 7:
                    iVar = new k();
                    f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, BaseFragment.EXTRA_KEY_PUSH_URL);
                    break;
                default:
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073XP", "0");
                    com.xunmeng.pdd_av_foundation.a.a.c();
                    return;
            }
            UnifiedJumpTrackData unifiedJumpTrackData = new UnifiedJumpTrackData(com.xunmeng.pinduoduo.aop_defensor.j.c(intent, "click_time", 0L), f2, f);
            e.b("start_activity_v2", unifiedJumpTrackData);
            if (com.xunmeng.pinduoduo.market_ad_common.tracker.a.a()) {
                com.xunmeng.pinduoduo.market_ad_common.tracker.a.i(f, g.f(f), "dis");
            }
            iVar.a(intent, this, unifiedJumpTrackData);
            finish();
            overridePendingTransition(0, 0);
            com.xunmeng.pdd_av_foundation.a.a.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        com.xunmeng.pdd_av_foundation.a.a.f();
    }
}
