package com.xunmeng.pinduoduo.notificationbox.i;

import android.content.Context;
import android.view.View;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import com.xunmeng.pinduoduo.notificationbox.utils.e;
import com.xunmeng.pinduoduo.notificationbox.utils.j;
import com.xunmeng.pinduoduo.notificationbox.utils.k;
import com.xunmeng.pinduoduo.push.PushEntity;
import com.xunmeng.pinduoduo.util.aa;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements View.OnClickListener {
    private NotificationItem b;

    public b(NotificationItem notificationItem) {
        this.b = notificationItem;
    }

    public void a(Context context, PushEntity pushEntity, Map<String, String> map) {
        if (e.a()) {
            e.b(context, pushEntity, "msg_box", map);
        } else {
            com.xunmeng.pinduoduo.router.e.w(context, pushEntity, "msg_box", map);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        PushEntity pushEntity = null;
        NotificationItem notificationItem = this.b;
        if (notificationItem != null) {
            pushEntity = notificationItem.pushEntity;
        }
        if (pushEntity != null) {
            Message0 message0 = new Message0("notibox_valid_touch_status_changed");
            message0.put("valid_touch_existed", true);
            MessageCenter.getInstance().send(message0);
            EventTrackSafetyUtils.Builder append = NewEventTrackerUtils.with(view.getContext()).pageElSn(57225).append("msg_id", pushEntity.getMsgId()).append("msg_type", pushEntity.getMsg_type()).append("page_number", 0).append("msg_group", pushEntity.getMsg_group()).append("_ex_msg_ordinal", k.d(pushEntity.getContent()));
            j.b(append, new com.xunmeng.pinduoduo.chat.api.service.messagebox.b(pushEntity, 2).b());
            Map<String, String> track = append.click().track();
            pushEntity.setContent(new com.xunmeng.pinduoduo.chat.api.service.messagebox.b(pushEntity, 2).b());
            a(view.getContext(), pushEntity, track);
        }
    }
}
