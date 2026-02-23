package com.xunmeng.pinduoduo.command_center_stub;

import com.android.efix.d;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.command_center.c;
import com.xunmeng.pinduoduo.command_center.internal.command.BaseCommand;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements c {
    public static com.android.efix.a c;

    @Override // com.xunmeng.pinduoduo.command_center.c
    public void a(long j, Map<String, String> map, Map<String, Float> map2, Map<String, Long> map3) {
        if (d.c(new Object[]{new Long(j), map, map2, map3}, this, c, false, 21685).f1422a) {
            return;
        }
        com.aimi.android.common.cmt.a.a().L(j, map, map2, map3);
    }

    @Override // com.xunmeng.pinduoduo.command_center.c
    public void b(BaseCommand baseCommand) {
        if (d.c(new Object[]{baseCommand}, this, c, false, 21692).f1422a) {
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u0007363", "0");
    }
}
