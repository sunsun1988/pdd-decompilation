package com.xunmeng.pinduoduo.notification_reminder;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.m;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.util.t;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.db_base.IDAOService;
import com.xunmeng.pinduoduo.helper.NotificationHelper;
import com.xunmeng.pinduoduo.notification_reminder.room.PushReminderDao;
import com.xunmeng.pinduoduo.notification_reminder.room.PushReminderRecord;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private static volatile c d;
    private final int e;
    private final int f;
    private PushReminderDao g;
    private f h = new f();

    public static c a() {
        if (d == null) {
            synchronized (c.class) {
                if (d == null) {
                    d = new c();
                }
            }
        }
        return d;
    }

    public void b(final Context context, String str) {
        String a2 = i.a(str, l.m("com.aimi.android.NEW_PUSH_REMINDER_"));
        Logger.logI("PushReminder", "executeReminder alert time:" + a2, "0");
        long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(a2);
        PushReminderDao pushReminderDao = this.g;
        if (pushReminderDao != null && b > 0) {
            try {
                final List<PushReminderRecord> queryByTime = pushReminderDao.queryByTime(b);
                if (queryByTime != null && queryByTime.size() > 0) {
                    this.g.deleteByAlertTime(b);
                    e.a(this.g, b);
                    ThreadPool.getInstance().uiTask(ThreadBiz.HX, "push_reminder", new Runnable(this, queryByTime, context) { // from class: com.xunmeng.pinduoduo.notification_reminder.d

                        /* renamed from: a  reason: collision with root package name */
                        private final c f18355a;
                        private final List b;
                        private final Context c;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f18355a.c(this.b, this.c);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f18355a = this;
                            this.b = queryByTime;
                            this.c = context;
                        }
                    });
                }
            } catch (Exception e) {
                Logger.e("PushReminder", e);
            }
        }
    }

    private c() {
        IDAOService iDAOService = (IDAOService) Router.build("pdd_room_db_service").getModuleService(IDAOService.class);
        iDAOService.init(NewBaseApplication.b);
        this.g = (PushReminderDao) iDAOService.getDAO(PushReminderDao.class);
        this.e = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("notify.reminder_alarm_max", GalerieService.APPID_OTHERS));
        this.f = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("notify.reminder_new_alarm_max", "5"));
    }

    private void i(Context context, PushReminderRecord pushReminderRecord) {
        String str;
        String title = pushReminderRecord.getTitle();
        String message = pushReminderRecord.getMessage();
        String content = pushReminderRecord.getContent();
        if (!TextUtils.isEmpty(pushReminderRecord.getRemindId())) {
            str = pushReminderRecord.getRemindId();
        } else {
            str = com.pushsdk.a.d;
        }
        int i = l.i(str);
        Intent intent = new Intent("android.intent.action.VIEW", r.a("pinduoduo://com.xunmeng.pinduoduo/" + content));
        intent.setPackage(l.F(context));
        intent.setFlags(268435456);
        HashMap hashMap = new HashMap();
        l.K(hashMap, "page_sn", "10441");
        l.K(hashMap, "page_el_sn", "402860");
        l.K(hashMap, "msg_type", pushReminderRecord.getMsgType());
        l.K(hashMap, "remind_id", pushReminderRecord.getRemindId());
        l.K(hashMap, "biz_code", pushReminderRecord.getServiceId());
        intent.putExtra("resident_notification", "true");
        j.o(intent, "resident_notification_track_map", hashMap);
        PendingIntent b = com.xunmeng.pinduoduo.push.i.b(context, i, intent);
        if (b == null) {
            return;
        }
        Notification build = new NotificationHelper.Builder(context).setChannel("spike", "其他").setAutoCancel(true).setContentTitle(title).setContentText(message).setSmallIcon(t.a(context)).setContentIntent(b).setWhen(System.currentTimeMillis()).build();
        build.defaults = -1;
        Intent intent2 = new Intent("com.aimi.android.NOTIFICATION_CANCEL");
        intent2.putExtra("notification_id", i);
        int i2 = 1073741824;
        if (Build.VERSION.SDK_INT > 30) {
            i2 = 1140850688;
        }
        build.deleteIntent = m.b(context, i, intent2, i2);
        NotificationHelper.e(context, i, build);
        this.h.a(pushReminderRecord);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public /* synthetic */ void c(List list, Context context) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            i(context, (PushReminderRecord) V.next());
        }
    }
}
