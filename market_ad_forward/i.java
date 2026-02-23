package com.xunmeng.pinduoduo.market_ad_forward;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i implements a {
    private void b(Intent intent, Context context, UnifiedJumpTrackData unifiedJumpTrackData) {
        intent.putExtra("unifiedJumpData", unifiedJumpTrackData);
        intent.setAction("com.xunmeng.pinduoduo.ACTION_MSG_JUMP_ACTIVITY");
        intent.setComponent(new ComponentName(com.xunmeng.pinduoduo.aop_defensor.l.F(context), "com.xunmeng.pinduoduo.msg_floating.ui.MsgJumpActivity"));
        g.e(context, intent);
    }

    @Override // com.xunmeng.pinduoduo.market_ad_forward.a
    public void a(Intent intent, Context context, UnifiedJumpTrackData unifiedJumpTrackData) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Yl", "0");
        b(intent, context, unifiedJumpTrackData);
    }
}
