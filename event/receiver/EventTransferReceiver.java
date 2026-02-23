package com.xunmeng.pinduoduo.event.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.event.entity.Event;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.event.h.a;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class EventTransferReceiver extends BroadcastReceiver {
    public static void a(Context context, String str, int i, Event event) {
        a.a("Event.EventTransferReceiver", "transfer " + event);
        Intent intent = new Intent(context, EventTransferReceiver.class);
        intent.putExtra(BaseFragment.EXTRA_KEY_PUSH_URL, str);
        intent.putExtra("priority", i);
        intent.putExtra("event", event);
        com.xunmeng.pinduoduo.sa.aop.a.a(context, intent, "com.xunmeng.pinduoduo.event.receiver.EventTransferReceiver#transfer");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String f = j.f(intent, BaseFragment.EXTRA_KEY_PUSH_URL);
        int b = j.b(intent, "priority", 0);
        Event event = (Event) j.g(intent, "event");
        a.a("Event.EventTransferReceiver", "onReceive " + event);
        if (!TextUtils.isEmpty(f) && event != null) {
            com.xunmeng.pinduoduo.event.c.a.a().d(f, b, event);
            return;
        }
        a.d("Event.EventTransferReceiver", "invalid data url=%s, event=%s", f, event);
        HashMap hashMap = new HashMap();
        l.I(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, f);
        l.I(hashMap, "priority", b + com.pushsdk.a.d);
        l.I(hashMap, "event", event + com.pushsdk.a.d);
        com.xunmeng.pinduoduo.event.error.a.a(ErrorCode.EVENT_TRANSFER_ERROR, hashMap);
    }
}
