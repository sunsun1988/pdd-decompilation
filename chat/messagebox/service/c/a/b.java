package com.xunmeng.pinduoduo.chat.messagebox.service.c.a;

import android.database.DefaultDatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.text.TextUtils;
import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.orm.query.Condition;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.base.db.table.NotificationRecord;
import com.xunmeng.pinduoduo.chat.messagebox.service.convDb.a;
import com.xunmeng.pinduoduo.chat.messagebox.service.h;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxMessage;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b implements com.xunmeng.pinduoduo.chat.messagebox.service.c.a {
    public static com.android.efix.a v;
    private com.xunmeng.pinduoduo.chat.messagebox.service.convDb.a B;

    private void C() {
        if (com.android.efix.d.c(new Object[0], this, v, false, 5506).f1422a) {
            return;
        }
        try {
            com.xunmeng.pinduoduo.chat.base.db.table.a.a(NewBaseApplication.getContext());
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
        }
    }

    private static boolean E(String str) {
        boolean z;
        List list = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, v, true, 5533);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                list = com.orm.e.find(NotificationRecord.class, "s_0 = ?", str);
            } catch (Exception e) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u000731p", "0", l.s(e));
                Z(e);
            }
            if (list != null && l.u(list) > 0) {
                z = true;
                PLog.logI(com.pushsdk.a.d, "\u0005\u000731y\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(z));
                return z;
            }
        }
        z = false;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000731y\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(z));
        return z;
    }

    private static NotificationRecord G(String str) {
        NotificationRecord notificationRecord;
        String str2;
        NotificationRecord notificationRecord2 = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, v, true, 5535);
        if (c.f1422a) {
            return (NotificationRecord) c.b;
        }
        try {
            notificationRecord = (NotificationRecord) com.orm.query.a.b(NotificationRecord.class).e(Condition.d("notification_id").e(str)).h();
        } catch (Exception e) {
            e = e;
        }
        try {
            Object[] objArr = new Object[2];
            objArr[0] = str;
            if (notificationRecord != null) {
                str2 = notificationRecord.toString();
            } else {
                str2 = com.pushsdk.a.d;
            }
            objArr[1] = str2;
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007325\u0005\u0007%s\u0005\u0007%s", "0", objArr);
            return notificationRecord;
        } catch (Exception e2) {
            e = e2;
            notificationRecord2 = notificationRecord;
            Z(e);
            PLog.e("MessageBoxService", e);
            return notificationRecord2;
        }
    }

    private static NotificationRecord H(String str) {
        NotificationRecord notificationRecord;
        String str2;
        NotificationRecord notificationRecord2 = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, v, true, 5536);
        if (c.f1422a) {
            return (NotificationRecord) c.b;
        }
        try {
            notificationRecord = (NotificationRecord) com.orm.query.a.b(NotificationRecord.class).e(Condition.d("s_0").e(str)).h();
        } catch (Exception e) {
            e = e;
        }
        try {
            Object[] objArr = new Object[2];
            objArr[0] = str;
            if (notificationRecord != null) {
                str2 = notificationRecord.toString();
            } else {
                str2 = com.pushsdk.a.d;
            }
            objArr[1] = str2;
            PLog.logI(com.pushsdk.a.d, "\u0005\u000732p\u0005\u0007%s\u0005\u0007%s", "0", objArr);
            return notificationRecord;
        } catch (Exception e2) {
            e = e2;
            notificationRecord2 = notificationRecord;
            Z(e);
            PLog.e("MessageBoxService", e);
            return notificationRecord2;
        }
    }

    private static int I(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, v, true, 5537);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        try {
            return com.orm.e.deleteAll(NotificationRecord.class, "notification_id = ?", str);
        } catch (Exception e) {
            Z(e);
            PLog.e("MessageBoxService", e);
            return -1;
        }
    }

    private static boolean K(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, null, v, true, 5539);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<NotificationRecord> J = J(str);
        if (J != null && l.u(J) > 0) {
            try {
                for (NotificationRecord notificationRecord : J) {
                    notificationRecord.setReadStatus(i);
                }
                com.orm.e.saveInTx(J);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000732W\u0005\u0007%s\u0005\u0007%d", "0", str, Integer.valueOf(J.size()));
                return true;
            } catch (Exception e) {
                Z(e);
                PLog.logE(com.pushsdk.a.d, "\u0005\u0007337\u0005\u0007%s", "0", str, Log.getStackTraceString(e));
                return false;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007338", "0");
        return false;
    }

    private static boolean M(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, null, v, true, 5541);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<NotificationRecord> L = L(str);
        if (L != null && l.u(L) > 0) {
            try {
                for (NotificationRecord notificationRecord : L) {
                    notificationRecord.setReadStatus(i);
                }
                com.orm.e.saveInTx(L);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000733G\u0005\u0007%s\u0005\u0007%d", "0", str, Integer.valueOf(L.size()));
                return true;
            } catch (Exception e) {
                Z(e);
                PLog.logE(com.pushsdk.a.d, "\u0005\u000733X\u0005\u0007%s", "0", str, Log.getStackTraceString(e));
                return false;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000733Y", "0");
        return false;
    }

    private static boolean N(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, null, v, true, 5542);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        NotificationRecord G = G(str);
        if (G == null) {
            return false;
        }
        String orderSn = G.getOrderSn();
        String msgFoldSign = G.getMsgFoldSign();
        if (!TextUtils.isEmpty(msgFoldSign)) {
            return M(msgFoldSign, i);
        }
        if (!TextUtils.isEmpty(orderSn)) {
            return K(orderSn, i);
        }
        G.setReadStatus(i);
        try {
            G.save();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000734e\u0005\u0007%s", "0", str);
            return true;
        } catch (Exception e) {
            Z(e);
            PLog.e("MessageBoxService", e);
            return false;
        }
    }

    private static boolean O(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, null, v, true, 5543);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        NotificationRecord H = H(str);
        if (H == null) {
            return false;
        }
        String orderSn = H.getOrderSn();
        String msgFoldSign = H.getMsgFoldSign();
        if (!TextUtils.isEmpty(msgFoldSign)) {
            return M(msgFoldSign, i);
        }
        if (!TextUtils.isEmpty(orderSn)) {
            return K(orderSn, i);
        }
        H.setReadStatus(i);
        try {
            H.save();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000734x\u0005\u0007%s", "0", str);
            return true;
        } catch (Exception e) {
            Z(e);
            PLog.e("MessageBoxService", e);
            return false;
        }
    }

    private static List<String> P(String str, String str2) {
        String[] strArr;
        String str3;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, null, v, true, 5544);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        try {
            if (TextUtils.isEmpty(str2)) {
                str3 = "msg_group = ? and (user_id is null or user_id = '')";
                strArr = new String[]{str};
            } else {
                strArr = new String[]{str, str2};
                str3 = "msg_group = ? and user_id = ?";
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_msg_fix_mark_read_oom_5280", true)) {
                str3 = str3 + " and read_status = 0";
            }
            List<NotificationRecord> g = com.orm.query.a.b(NotificationRecord.class).f(str3, strArr).g();
            if (g != null && !g.isEmpty()) {
                for (NotificationRecord notificationRecord : g) {
                    if (notificationRecord != null) {
                        arrayList.add(notificationRecord.getNotification_id());
                        notificationRecord.setReadStatus(1);
                    }
                }
                com.orm.e.saveInTx(g);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000734L\u0005\u0007%s", "0", str);
            }
        } catch (Exception e) {
            Z(e);
            PLog.e("MessageBoxService", e);
        }
        return arrayList;
    }

    private static long Q(String str) {
        String str2;
        String[] strArr;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, v, true, 5545);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        List<String> a2 = h.a();
        long j = 0;
        try {
            if (TextUtils.isEmpty(str)) {
                str2 = "read_status = ? and deleted = ? and (user_id is null or user_id = '') and " + aa(a2);
                strArr = new String[]{String.valueOf(0), String.valueOf(0)};
            } else {
                String[] strArr2 = {String.valueOf(0), String.valueOf(0), str};
                str2 = "read_status = ? and deleted = ? and user_id = ? and " + aa(a2);
                strArr = strArr2;
            }
            j = NotificationRecord.count(NotificationRecord.class, str2, strArr);
            PLog.logI(com.pushsdk.a.d, "\u0005\u000734Y\u0005\u0007%s", "0", Long.valueOf(j));
            return j;
        } catch (Exception e) {
            Z(e);
            PLog.e("MessageBoxService", e);
            return j;
        }
    }

    private static long T(String str) {
        String str2;
        String[] strArr;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, v, true, 5548);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        long j = 0;
        try {
            if (TextUtils.isEmpty(str)) {
                str2 = "s_0 is null or s_0 = ''";
                strArr = new String[0];
            } else {
                str2 = "s_0 = ?";
                strArr = new String[]{str};
            }
            j = NotificationRecord.count(NotificationRecord.class, str2, strArr);
            PLog.logI(com.pushsdk.a.d, "\u0005\u000735v\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), str);
            return j;
        } catch (Exception e) {
            Z(e);
            PLog.e("MessageBoxService", e);
            return j;
        }
    }

    private static List<NotificationRecord> U(String str, int i, int i2, String str2) {
        String str3;
        String[] strArr;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i), new Integer(i2), str2}, null, v, true, 5549);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            str3 = "((user_id is null or user_id = '') and msg_group = ?) and deleted = ? and id in (select max(id) from t_notification group by s_0 )";
            strArr = new String[]{str2, String.valueOf(0)};
        } else {
            str3 = "(user_id = ? and msg_group = ?) and deleted = ? and id in (select max(id) from t_notification group by s_0 )";
            strArr = new String[]{str, str2, String.valueOf(0)};
        }
        try {
            return com.orm.e.find(NotificationRecord.class, str3, strArr, null, "time_stamp DESC", i + "," + i2);
        } catch (Exception e) {
            Z(e);
            PLog.e("MessageBoxService", e);
            return new ArrayList();
        }
    }

    private static List<NotificationRecord> V(String str, List<String> list) {
        String str2;
        String[] strArr;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, list}, null, v, true, 5550);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            str2 = "(user_id is null or user_id = '') and deleted = ? and " + aa(list) + " and id in (select max(id) from t_notification group by s_0 )";
            strArr = new String[]{String.valueOf(0)};
        } else {
            str2 = "(user_id = ?) and deleted = ? and " + aa(list) + " and id in (select max(id) from t_notification group by s_0 )";
            strArr = new String[]{str, String.valueOf(0)};
        }
        try {
            return com.orm.e.getEntitiesFromCursor(com.orm.c.a().f(true).a().query(com.orm.a.c.c(NotificationRecord.class), new String[]{"*", "MAX(time_stamp)"}, str2, strArr, "msg_group", null, "time_stamp DESC", null), NotificationRecord.class);
        } catch (Exception e) {
            Z(e);
            Logger.e("MessageBoxService", e);
            ArrayList arrayList = new ArrayList();
            com.xunmeng.pinduoduo.chat.base.db.c.a();
            return arrayList;
        }
    }

    private static void W() {
        if (com.android.efix.d.c(new Object[0], null, v, true, 5551).f1422a) {
            return;
        }
        String g = com.aimi.android.common.auth.b.g();
        if (TextUtils.isEmpty(g)) {
            return;
        }
        try {
            List<NotificationRecord> find = com.orm.e.find(NotificationRecord.class, "user_id is null or user_id = ''", new String[0]);
            if (find != null && !find.isEmpty()) {
                for (NotificationRecord notificationRecord : find) {
                    if (notificationRecord != null) {
                        notificationRecord.setUserId(g);
                    }
                }
                com.orm.e.saveInTx(find);
            }
        } catch (Exception e) {
            Z(e);
            PLog.e("MessageBoxService", e);
        }
    }

    private static void Y(String str, int i) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, null, v, true, 5553).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            NotificationRecord notificationRecord = (NotificationRecord) com.orm.query.a.b(NotificationRecord.class).e(Condition.d("notification_id").e(str)).h();
            notificationRecord.setDeleted(i);
            notificationRecord.save();
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007365\u0005\u0007%s", "0", str);
        } catch (Exception e) {
            PLog.e("MessageBoxService", e);
            Z(e);
        }
    }

    private static void Z(Exception exc) {
        if (com.android.efix.d.c(new Object[]{exc}, null, v, true, 5554).f1422a) {
            return;
        }
        if (exc instanceof SQLiteDatabaseCorruptException) {
            com.xunmeng.pinduoduo.chat.base.db.a.a(new Exception("MsgboxMessageMethod#SQLiteDatabaseCorruptException"), 19);
        } else {
            com.xunmeng.pinduoduo.chat.base.db.a.a(exc, 19);
        }
        String stackTraceString = Log.getStackTraceString(exc);
        if (!TextUtils.isEmpty(stackTraceString) && stackTraceString.contains("no such table: t_notification") && AbTest.instance().isFlowControl("app_chat_notification_db_delete_switch", true)) {
            try {
                new DefaultDatabaseErrorHandler().onCorruption(com.orm.c.a().f(true).a());
            } catch (Exception unused) {
                PLog.logE("MessageBoxService", Log.getStackTraceString(exc), "0");
            }
            com.xunmeng.pinduoduo.chat.base.db.table.a.a(NewBaseApplication.getContext());
        }
    }

    private static String aa(List<String> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, v, true, 5555);
        if (c.f1422a) {
            return (String) c.b;
        }
        StringBuilder sb = new StringBuilder(" msg_group IN (");
        for (int i = 0; i < l.u(list); i++) {
            if (i < l.u(list) - 1) {
                sb.append(((String) l.y(list, i)) + ",");
            } else {
                sb.append((String) l.y(list, i));
            }
        }
        sb.append(')');
        return sb.toString();
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public long a(final MsgboxMessage msgboxMessage) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{msgboxMessage}, this, v, false, 5508);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        if (msgboxMessage == null) {
            return 0L;
        }
        return p.c((Long) this.B.a(new a.InterfaceC0544a(msgboxMessage) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.c.a.c
            private final MsgboxMessage b;

            @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.a.InterfaceC0544a
            public Object a() {
                Long valueOf;
                valueOf = Long.valueOf(b.F(r0.getNotificationId(), r0.getExtra(), r0.getMsgId(), r0.getStatus(), r0.getTimeStamp(), r0.getUid(), r0.getMsgGroup(), r0.getCid(), r0.getOrderSn(), this.b.getMsgFoldSign()));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = msgboxMessage;
            }
        }));
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public MsgboxMessage b(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, v, false, 5509);
        if (c.f1422a) {
            return (MsgboxMessage) c.b;
        }
        return com.xunmeng.pinduoduo.chat.messagebox.service.model.b.a(G(str));
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public MsgboxMessage c(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, v, false, 5510);
        if (c.f1422a) {
            return (MsgboxMessage) c.b;
        }
        return com.xunmeng.pinduoduo.chat.messagebox.service.model.b.a(H(str));
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public List<MsgboxMessage> d(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, v, false, 5511);
        if (c.f1422a) {
            return (List) c.b;
        }
        List<NotificationRecord> J = J(str);
        if (J != null && l.u(J) > 0) {
            return com.xunmeng.pinduoduo.chat.messagebox.service.model.b.b(J);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000730n", "0");
        return new ArrayList();
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public int f(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, v, false, 5514);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return I(str);
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public int g(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, v, false, 5515);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return X(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public boolean h(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, v, false, 5518);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return N(str, i);
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public boolean i(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, v, false, 5519);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return O(str, i);
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public List<String> k(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, v, false, 5521);
        if (c.f1422a) {
            return (List) c.b;
        }
        return P(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public long l(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, v, false, 5522);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return Q(str);
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public Map<String, Long> m(final String str, final List<String> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, list}, this, v, false, 5523);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return (Map) this.B.a(new a.InterfaceC0544a(str, list) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.c.a.d
            private final String b;
            private final List c;

            @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.a.InterfaceC0544a
            public Object a() {
                Map R;
                R = b.R(this.b, this.c);
                return R;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = str;
                this.c = list;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public long n(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, v, false, 5524);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return S(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public long o(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, v, false, 5525);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return T(str);
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public List<MsgboxMessage> p(final int i, final int i2, final int i3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3)}, this, v, false, 5526);
        if (c.f1422a) {
            return (List) c.b;
        }
        return (List) this.B.a(new a.InterfaceC0544a(this, i, i2, i3) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.c.a.e
            private final b b;
            private final int c;
            private final int d;
            private final int e;

            @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.a.InterfaceC0544a
            public Object a() {
                return this.b.y(this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = i;
                this.d = i2;
                this.e = i3;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public List<MsgboxMessage> q(final String str, final int i, final int i2, final String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i), new Integer(i2), str2}, this, v, false, 5528);
        if (c.f1422a) {
            return (List) c.b;
        }
        return (List) this.B.a(new a.InterfaceC0544a(str, i, i2, str2) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.c.a.f
            private final String b;
            private final int c;
            private final int d;
            private final String e;

            @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.a.InterfaceC0544a
            public Object a() {
                List b;
                b = com.xunmeng.pinduoduo.chat.messagebox.service.model.b.b(b.U(this.b, this.c, this.d, this.e));
                return b;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = str;
                this.c = i;
                this.d = i2;
                this.e = str2;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public List<MsgboxMessage> r(final String str, final List<String> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, list}, this, v, false, 5529);
        if (c.f1422a) {
            return (List) c.b;
        }
        return (List) this.B.a(new a.InterfaceC0544a(str, list) { // from class: com.xunmeng.pinduoduo.chat.messagebox.service.c.a.g
            private final String b;
            private final List c;

            @Override // com.xunmeng.pinduoduo.chat.messagebox.service.convDb.a.InterfaceC0544a
            public Object a() {
                List b;
                b = com.xunmeng.pinduoduo.chat.messagebox.service.model.b.b(b.V(this.b, this.c));
                return b;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = str;
                this.c = list;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public List<MsgboxMessage> s(String str, String[] strArr, String str2, String str3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, strArr, str2, str3}, this, v, false, 5530);
        if (c.f1422a) {
            return (List) c.b;
        }
        List list = null;
        try {
            list = com.orm.query.a.b(NotificationRecord.class).f(str, strArr).c(str2).d(str3).g();
        } catch (Exception e) {
            Z(e);
            PLog.logE("MessageBoxService", "queryMsgBoxMessageListByCondition Exception " + l.s(e), "0");
        }
        if (list != null && l.u(list) != 0) {
            return com.xunmeng.pinduoduo.chat.messagebox.service.model.b.b(list);
        }
        return new ArrayList();
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public void t() {
        if (com.android.efix.d.c(new Object[0], this, v, false, 5531).f1422a) {
            return;
        }
        W();
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public void u(String str, int i) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, v, false, 5532).f1422a) {
            return;
        }
        Y(str, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public List<MsgboxMessage> y(int i, int i2, int i3) {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3)}, this, v, false, 5527);
        if (c.f1422a) {
            return (List) c.b;
        }
        try {
            String g = com.aimi.android.common.auth.b.g();
            if (TextUtils.isEmpty(g)) {
                g = com.aimi.android.common.auth.b.o();
            }
            if (TextUtils.isEmpty(g)) {
                str = "read_status = ? and deleted = ? and (user_id is null or user_id = '')";
            } else {
                str = "read_status = ? and deleted = ? and (user_id is null or user_id = '' or user_id = '" + g + "')";
            }
            return com.xunmeng.pinduoduo.chat.messagebox.service.model.b.b(com.orm.e.find(NotificationRecord.class, str, new String[]{com.pushsdk.a.d + i, com.pushsdk.a.d + i2}, null, "time_stamp DESC", "0," + i3));
        } catch (Exception e) {
            Z(e);
            PLog.e("MessageBoxService", "failed to query unread messages", e);
            return null;
        }
    }

    private static long F(String str, String str2, String str3, int i, long j, String str4, int i2, String str5, String str6, String str7) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3, new Integer(i), new Long(j), str4, new Integer(i2), str5, str6, str7}, null, v, true, 5534);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        String g = TextUtils.isEmpty(str4) ? com.aimi.android.common.auth.b.g() : str4;
        if (TextUtils.isEmpty(g)) {
            g = com.aimi.android.common.auth.b.o();
        }
        String str8 = g;
        try {
            if (E(str5)) {
                return -1L;
            }
            NotificationRecord notificationRecord = new NotificationRecord(str, str2, str3, i, j, str8, i2);
            notificationRecord.setCid(str5);
            if (!TextUtils.isEmpty(str6)) {
                notificationRecord.setOrderSn(str6);
            }
            if (!TextUtils.isEmpty(str7)) {
                notificationRecord.setMsgFoldSign(str7);
            }
            long save = notificationRecord.save();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000731P\u0005\u0007%s", "0", str5);
            return save;
        } catch (Exception e) {
            Z(e);
            PLog.e("MessageBoxService", e);
            return -1L;
        }
    }

    private static List<NotificationRecord> J(String str) {
        List<NotificationRecord> list = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, v, true, 5538);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            list = com.orm.query.a.b(NotificationRecord.class).e(Condition.d("s_1").e(str)).g();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000732B\u0005\u0007%s", "0", str);
            return list;
        } catch (Exception e) {
            Z(e);
            PLog.logE(com.pushsdk.a.d, "\u0005\u000732C\u0005\u0007%s\u0005\u0007%s", "0", str, Log.getStackTraceString(e));
            return list;
        }
    }

    private static List<NotificationRecord> L(String str) {
        List<NotificationRecord> list = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, v, true, 5540);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            list = com.orm.query.a.b(NotificationRecord.class).e(Condition.d("s_2").e(str)).g();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000730o\u0005\u0007%s", "0", str);
            return list;
        } catch (Exception e) {
            Z(e);
            PLog.logE(com.pushsdk.a.d, "\u0005\u000730p\u0005\u0007%s\u0005\u0007%s", "0", str, Log.getStackTraceString(e));
            return list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a7, code lost:
        if (r6 != null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b5, code lost:
        if (r6 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b7, code lost:
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map<java.lang.String, java.lang.Long> R(java.lang.String r17, java.util.List<java.lang.String> r18) {
        /*
            r0 = r18
            r1 = 2
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 0
            r2[r3] = r17
            r4 = 1
            r2[r4] = r0
            com.android.efix.a r5 = com.xunmeng.pinduoduo.chat.messagebox.service.c.a.b.v
            r6 = 0
            r7 = 5546(0x15aa, float:7.772E-42)
            com.android.efix.e r2 = com.android.efix.d.c(r2, r6, r5, r4, r7)
            boolean r5 = r2.f1422a
            if (r5 == 0) goto L1d
            java.lang.Object r0 = r2.b
            java.util.Map r0 = (java.util.Map) r0
            return r0
        L1d:
            java.util.HashMap r2 = new java.util.HashMap
            r5 = 8
            r2.<init>(r5)
            boolean r5 = android.text.TextUtils.isEmpty(r17)
            if (r5 == 0) goto L3b
            java.lang.String[] r5 = new java.lang.String[r1]
            java.lang.String r7 = java.lang.String.valueOf(r3)
            r5[r3] = r7
            java.lang.String r7 = java.lang.String.valueOf(r3)
            r5[r4] = r7
            java.lang.String r7 = "read_status = ? and deleted = ? and (user_id is null or user_id = '')"
            goto L4e
        L3b:
            r5 = 3
            java.lang.String[] r5 = new java.lang.String[r5]
            java.lang.String r7 = java.lang.String.valueOf(r3)
            r5[r3] = r7
            java.lang.String r7 = java.lang.String.valueOf(r3)
            r5[r4] = r7
            r5[r1] = r17
            java.lang.String r7 = "read_status = ? and deleted = ? and user_id = ?"
        L4e:
            r12 = r5
            r11 = r7
            java.lang.String[] r10 = new java.lang.String[r1]
            java.lang.String r1 = "*"
            r10[r3] = r1
            java.lang.String r1 = "COUNT(s_0)"
            r10[r4] = r1
            java.lang.String r13 = "msg_group"
            com.orm.c r3 = com.orm.c.a()     // Catch: java.lang.Throwable -> Laa java.lang.Exception -> Lac
            com.orm.d r3 = r3.f(r4)     // Catch: java.lang.Throwable -> Laa java.lang.Exception -> Lac
            android.database.sqlite.SQLiteDatabase r8 = r3.a()     // Catch: java.lang.Throwable -> Laa java.lang.Exception -> Lac
            java.lang.Class<com.xunmeng.pinduoduo.chat.base.db.table.NotificationRecord> r3 = com.xunmeng.pinduoduo.chat.base.db.table.NotificationRecord.class
            java.lang.String r9 = com.orm.a.c.c(r3)     // Catch: java.lang.Throwable -> Laa java.lang.Exception -> Lac
            r14 = 0
            r15 = 0
            r16 = 0
            android.database.Cursor r6 = r8.query(r9, r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> Laa java.lang.Exception -> Lac
        L76:
            boolean r3 = r6.moveToNext()     // Catch: java.lang.Throwable -> Laa java.lang.Exception -> Lac
            if (r3 == 0) goto La7
            java.lang.String r3 = "msg_group"
            int r3 = r6.getColumnIndex(r3)     // Catch: java.lang.Throwable -> Laa java.lang.Exception -> Lac
            if (r3 < 0) goto L89
            java.lang.String r3 = r6.getString(r3)     // Catch: java.lang.Throwable -> Laa java.lang.Exception -> Lac
            goto L8b
        L89:
            java.lang.String r3 = ""
        L8b:
            boolean r4 = r0.contains(r3)     // Catch: java.lang.Throwable -> Laa java.lang.Exception -> Lac
            if (r4 != 0) goto L92
            goto L76
        L92:
            int r4 = r6.getColumnIndex(r1)     // Catch: java.lang.Throwable -> Laa java.lang.Exception -> Lac
            if (r4 < 0) goto L9d
            long r4 = r6.getLong(r4)     // Catch: java.lang.Throwable -> Laa java.lang.Exception -> Lac
            goto L9f
        L9d:
            r4 = 0
        L9f:
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> Laa java.lang.Exception -> Lac
            r2.put(r3, r4)     // Catch: java.lang.Throwable -> Laa java.lang.Exception -> Lac
            goto L76
        La7:
            if (r6 == 0) goto Lba
            goto Lb7
        Laa:
            r0 = move-exception
            goto Lbb
        Lac:
            r0 = move-exception
            Z(r0)     // Catch: java.lang.Throwable -> Laa
            java.lang.String r1 = "MessageBoxService"
            com.xunmeng.core.log.Logger.e(r1, r0)     // Catch: java.lang.Throwable -> Laa
            if (r6 == 0) goto Lba
        Lb7:
            r6.close()
        Lba:
            return r2
        Lbb:
            if (r6 == 0) goto Lc0
            r6.close()
        Lc0:
            goto Lc2
        Lc1:
            throw r0
        Lc2:
            goto Lc1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.messagebox.service.c.a.b.R(java.lang.String, java.util.List):java.util.Map");
    }

    private static long S(String str, String str2) {
        String str3;
        String[] strArr;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, null, v, true, 5547);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        long j = 0;
        try {
            if (TextUtils.isEmpty(str)) {
                str3 = "read_status = ? and deleted = ? and (user_id is null or user_id = '') and msg_group = ?";
                strArr = new String[]{String.valueOf(0), String.valueOf(0), str2};
            } else {
                String[] strArr2 = {String.valueOf(0), String.valueOf(0), str, str2};
                str3 = "read_status = ? and deleted = ? and user_id = ? and msg_group = ?";
                strArr = strArr2;
            }
            j = NotificationRecord.count(NotificationRecord.class, str3, strArr);
            PLog.logI(com.pushsdk.a.d, "\u0005\u000735g\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), str2);
            return j;
        } catch (Exception e) {
            Z(e);
            PLog.logI(com.pushsdk.a.d, "\u0005\u000734Y\u0005\u0007%s", "0", Long.valueOf(j));
            return j;
        }
    }

    private static int X(String str, String str2) {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, null, v, true, 5552);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        try {
            i = com.orm.e.deleteAll(NotificationRecord.class, "(user_id = ? and msg_group = ?)", str, str2);
            try {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000735L\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", str, str2, Integer.valueOf(i));
            } catch (Exception e) {
                e = e;
                Z(e);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000735M\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, Log.getStackTraceString(e));
                return i;
            }
        } catch (Exception e2) {
            e = e2;
            i = 0;
        }
        return i;
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public List<MsgboxMessage> e(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, v, false, 5512);
        if (c.f1422a) {
            return (List) c.b;
        }
        List list = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                list = com.orm.query.a.b(NotificationRecord.class).e(Condition.d("s_2").e(str)).g();
                PLog.logI(com.pushsdk.a.d, "\u0005\u000730o\u0005\u0007%s", "0", str);
            } catch (Exception e) {
                Z(e);
                PLog.logE(com.pushsdk.a.d, "\u0005\u000730p\u0005\u0007%s\u0005\u0007%s", "0", str, Log.getStackTraceString(e));
            }
        }
        return com.xunmeng.pinduoduo.chat.messagebox.service.model.b.b(list);
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.c.a
    public boolean j(List<MsgboxMessage> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, v, false, 5520);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (list == null || l.u(list) == 0) {
            return false;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            MsgboxMessage msgboxMessage = (MsgboxMessage) V.next();
            NotificationRecord H = H(msgboxMessage.getCid());
            if (H != null) {
                H.setReadStatus(msgboxMessage.getStatus());
                H.setExtra(msgboxMessage.getExtra());
                try {
                    com.orm.e.saveInTx(Collections.singletonList(H));
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000730S\u0005\u0007%s", "0", H.getCid());
                } catch (Exception e) {
                    Z(e);
                    PLog.logE(com.pushsdk.a.d, "\u0005\u0007313\u0005\u0007%s", "0", H.getCid(), Log.getStackTraceString(e));
                }
            }
        }
        return true;
    }

    public b() {
        C();
        this.B = new com.xunmeng.pinduoduo.chat.messagebox.service.convDb.a("msgbox_database_file_locker");
    }
}
