package com.xunmeng.pinduoduo.chat.timeline.refactor;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static void a(com.xunmeng.pinduoduo.chat.foundation.baseComponent.f fVar, String str) {
        if (!TextUtils.isEmpty(str) && fVar != null) {
            fVar.dispatchSingleEvent(Event.obtain("msg_only_head_update_title", str));
        }
    }
}
