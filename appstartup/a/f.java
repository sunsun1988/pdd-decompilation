package com.xunmeng.pinduoduo.appstartup.a;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.n;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f implements com.xunmeng.pinduoduo.basekit.b.b {
    private static void b(Context context, Map<String, String> map) {
        Intent a2 = n.a(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (a2 == null) {
            l.I(map, "is_charging", "false");
            return;
        }
        int b = j.b(a2, "status", -1);
        l.I(map, "charging_status", String.valueOf(b));
        if (b != 2 && b != 5) {
            l.I(map, "is_charging", "false");
            return;
        }
        l.I(map, "charge_plug", String.valueOf(j.b(a2, "plugged", -1)));
        l.I(map, "is_charging", "true");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:68:0x0339
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:81)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:47)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:39)
        */
    @Override // com.xunmeng.pinduoduo.basekit.b.b
    public void a(java.util.Map<java.lang.String, java.lang.String> r26) {
        /*
            Method dump skipped, instructions count: 1374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.appstartup.a.f.a(java.util.Map):void");
    }
}
