package com.xunmeng.pinduoduo.notificationbox.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.chat.base.widget.b;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.notificationbox.NotificationBoxFragment;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import com.xunmeng.pinduoduo.notificationbox.parent.AbsBoxMsgAdapter;
import com.xunmeng.pinduoduo.push.PushEntity;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.notificationbox.h.a f18560a;
    public com.xunmeng.pinduoduo.notificationbox.g.a b;
    public AbsBoxMsgAdapter c;
    public String d;
    private RecyclerView g;
    private Drawable h = null;

    public c(com.xunmeng.pinduoduo.notificationbox.h.a aVar, com.xunmeng.pinduoduo.notificationbox.g.a aVar2, RecyclerView recyclerView, AbsBoxMsgAdapter absBoxMsgAdapter, String str) {
        this.f18560a = aVar;
        this.b = aVar2;
        this.c = absBoxMsgAdapter;
        this.d = str;
        this.g = recyclerView;
    }

    public boolean e(View view) {
        View view2;
        boolean z;
        String str;
        Object tag = view.getTag(R.id.pdd_res_0x7f09161e);
        if (!(tag instanceof NotificationItem)) {
            return false;
        }
        final NotificationItem notificationItem = (NotificationItem) tag;
        if (notificationItem.pushEntity == null) {
            return false;
        }
        PLog.logI("LongClickProcessor", JSONFormatUtils.toJson(notificationItem), "0");
        View findViewWithTag = this.g.findViewWithTag(notificationItem.pushEntity.getCid());
        if (findViewWithTag != null) {
            view2 = findViewWithTag;
        } else {
            view2 = view;
        }
        ArrayList arrayList = new ArrayList();
        if (l.R("1", this.d)) {
            final com.xunmeng.pinduoduo.notificationbox.entity.b msgTag = notificationItem.getMsgTag();
            if (msgTag != null && msgTag.f18467a != 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                final boolean z2 = !notificationItem.pushEntity.isRemindClosed();
                if (z2) {
                    str = ImString.get(R.string.app_notification_turn_off_remind);
                } else {
                    str = ImString.get(R.string.app_notification_turn_on_remind);
                }
                arrayList.add(new b.a(str, new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.notificationbox.utils.c.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        if (z2) {
                            String msgId = notificationItem.pushEntity.getMsgId();
                            c.this.f18560a.a(msgId, notificationItem);
                            com.xunmeng.pinduoduo.router.e.j(view3.getContext(), h.c(msgId, notificationItem.pushEntity.getMsg_type(), Build.MODEL, msgTag.f18467a));
                            return;
                        }
                        g.a(notificationItem.getMsgTag().f18467a, false, new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.notificationbox.utils.c.1.1
                            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                            /* renamed from: b */
                            public void onResponseSuccess(int i, JSONObject jSONObject) {
                                if (jSONObject != null) {
                                    if (jSONObject.optBoolean("success")) {
                                        c.this.f18560a.c(notificationItem.getMsgTag().f18467a, notificationItem, false);
                                        ToastUtil.showCustomToast(ImString.getString((int) R.string.app_notification_turn_on_remind_success));
                                    } else if (jSONObject.optInt(Consts.ERRPR_CODE) == 101026) {
                                        c.this.f18560a.c(notificationItem.getMsgTag().f18467a, notificationItem, false);
                                        ToastUtil.showCustomToast(ImString.getString((int) R.string.app_notification_turn_on_remind_success));
                                    } else {
                                        String optString = jSONObject.optString(Consts.ERROR_MSG);
                                        if (!TextUtils.isEmpty(optString)) {
                                            ToastUtil.showCustomToast(optString);
                                        }
                                    }
                                }
                            }
                        });
                    }
                }));
            }
        }
        arrayList.add(new b.a("删除", new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.notificationbox.utils.c.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                c.this.f(view3.getContext(), notificationItem.pushEntity, true);
                c.this.c.removeData(notificationItem);
                ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "LongClickProcessor#onLongClick", new Runnable() { // from class: com.xunmeng.pinduoduo.notificationbox.utils.c.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (!TextUtils.isEmpty(notificationItem.getFoldBean().c()) && NotificationBoxFragment.d(c.this.d)) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00074e1\u0005\u0007%s", "0", c.this.d);
                            c.this.b.b(notificationItem);
                        } else {
                            com.xunmeng.pinduoduo.chat.messagebox.service.g.a(com.aimi.android.common.auth.b.g()).b().n(com.xunmeng.pinduoduo.chat.messagebox.service.g.a(com.aimi.android.common.auth.b.g()).b().a(notificationItem.notificationId), null);
                            g.c(notificationItem.pushEntity.getCid());
                        }
                        com.xunmeng.pinduoduo.push.h.d().c();
                        c.this.b.c(notificationItem);
                    }
                });
            }
        }));
        if (com.aimi.android.common.e.d.a().W()) {
            arrayList.add(new b.a("复制推送路径", new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.notificationbox.utils.c.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    com.xunmeng.pinduoduo.clipboard.f.g(new com.xunmeng.pinduoduo.chat.api.service.messagebox.b(notificationItem.pushEntity, 2).b(), "com.xunmeng.pinduoduo.notificationbox.utils.LongClickProcessor");
                }
            }));
        }
        f(view.getContext(), notificationItem.pushEntity, false);
        if (l.u(arrayList) > 0) {
            new com.xunmeng.pinduoduo.chat.base.widget.b().a(view.getContext(), arrayList, view2, this.g, null);
        }
        return true;
    }

    public void f(Context context, PushEntity pushEntity, boolean z) {
        EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(context).pageElSn(600980);
        if (z) {
            pageElSn.click();
        } else {
            pageElSn.impr();
        }
        pageElSn.append("msg_id", pushEntity.getMsgId()).append("msg_type", pushEntity.getMsg_type()).append("msg_group", pushEntity.getMsg_group()).track();
    }
}
