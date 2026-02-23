package com.xunmeng.pinduoduo.command_center;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.command_center.internal.BSUtils;
import com.xunmeng.pinduoduo.command_center.internal.command.BaseCommand;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f13365a;

    public static void b(BaseCommand baseCommand, boolean z) {
        if (com.android.efix.d.c(new Object[]{baseCommand, new Byte(z ? (byte) 1 : (byte) 0)}, null, f13365a, true, 21680).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "event", "receive_command");
        l.I(hashMap, "command_name", baseCommand.templateId);
        l.I(hashMap, "is_system", String.valueOf(z));
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "command_id", Long.valueOf(baseCommand.id));
        HashMap hashMap3 = new HashMap();
        l.I(hashMap3, "payload", baseCommand.payload);
        ITracker.PMMReport().customReport(new c.a().q(BSUtils.GROUP_ID).l(hashMap).n(hashMap3).o(hashMap2).v());
    }
}
