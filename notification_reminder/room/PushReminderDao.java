package com.xunmeng.pinduoduo.notification_reminder.room;

import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface PushReminderDao {
    void delete(PushReminderRecord pushReminderRecord);

    void deleteByAlertTime(long j);

    List<PushReminderRecord> getTop(int i);

    void insert(PushReminderRecord... pushReminderRecordArr);

    PushReminderRecord queryById(String str);

    List<PushReminderRecord> queryByTime(long j);

    void update(PushReminderRecord pushReminderRecord);
}
