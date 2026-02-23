package com.xunmeng.pinduoduo.timeline.friends_selection.business;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class q extends a {
    @Override // com.xunmeng.pinduoduo.timeline.friends_selection.business.a
    public void d(Activity activity, List<FriendInfo> list) {
        if (!x.a(activity)) {
            return;
        }
        Selection.a H = this.f.H();
        if (H != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("selected_friends", new ArrayList(list));
            H.e(bundle);
            activity.finish();
        } else if (this.f.c == Selection.ConfirmMode.MESSAGE) {
            Message0 message0 = new Message0(this.f.d);
            message0.put("selected_friends", JSONFormatUtils.toJson(list));
            MessageCenter.getInstance().send(message0);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075c9", "0");
            activity.finish();
        } else if (this.f.c == Selection.ConfirmMode.SET_RESULT) {
            Intent intent = new Intent();
            com.xunmeng.pinduoduo.aop_defensor.j.o(intent, "selected_friends", new ArrayList(list));
            activity.setResult(-1, intent);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cl", "0");
            activity.finish();
        }
    }

    public q(com.xunmeng.pinduoduo.timeline.extension.selection.d dVar) {
        super(dVar);
    }

    @Override // com.xunmeng.pinduoduo.timeline.friends_selection.business.a
    public void b(Activity activity) {
    }

    @Override // com.xunmeng.pinduoduo.timeline.friends_selection.business.a
    public void c(Activity activity) {
    }
}
