package com.xunmeng.pinduoduo.longlink;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d implements com.xunmeng.basiccomponent.titan.d {
    @Override // com.xunmeng.basiccomponent.titan.d
    public void b(String str) {
        PLog.logI("IScheduleInfoChangeListener", "OnScheduleInfoChange:" + str, "0");
        if (!TextUtils.isEmpty(str)) {
            Message0 message0 = new Message0("messsage_center_key_for_schedule_ip_config_from_titan");
            message0.put("schedule_ip_config_json_from_titan", str);
            MessageCenter.getInstance().send(message0, true);
        }
    }
}
