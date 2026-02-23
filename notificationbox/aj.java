package com.xunmeng.pinduoduo.notificationbox;

import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxMessage;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import com.xunmeng.pinduoduo.push.PushEntity;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aj {
    private com.xunmeng.pinduoduo.av.b e = new com.xunmeng.pinduoduo.av.b(ThreadBiz.Chat);

    public void a(int i, int i2, String str, final am amVar) {
        this.e.a(new com.xunmeng.pinduoduo.av.a<Object, List<NotificationItem>>("NotificationBoxModel.ManagedTask") { // from class: com.xunmeng.pinduoduo.notificationbox.aj.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Removed duplicated region for block: B:53:0x018a  */
            @Override // com.xunmeng.pinduoduo.av.a
            /* renamed from: d */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.util.List<com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem> b(java.lang.Object... r19) {
                /*
                    Method dump skipped, instructions count: 470
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.notificationbox.aj.AnonymousClass1.b(java.lang.Object[]):java.util.List");
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.av.a
            /* renamed from: e */
            public void g(List<NotificationItem> list) {
                super.g(list);
                if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) >= 1) {
                    amVar.c(list, 0);
                } else {
                    amVar.d();
                }
            }
        }, Integer.valueOf(i), Integer.valueOf(i2), str);
    }

    public void c(final long j, final boolean z, String str, int i) {
        this.e.a(new com.xunmeng.pinduoduo.av.a<Object, Object>("NotificationBoxModel.setRecentMsgRemind") { // from class: com.xunmeng.pinduoduo.notificationbox.aj.2
            /* JADX WARN: Removed duplicated region for block: B:27:0x006a A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:31:0x002b A[SYNTHETIC] */
            @Override // com.xunmeng.pinduoduo.av.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            protected java.lang.Object b(java.lang.Object... r12) {
                /*
                    r11 = this;
                    java.lang.String r0 = "is_remind_closed"
                    java.lang.String r1 = "extension"
                    r2 = 0
                    r3 = r12[r2]
                    java.lang.Integer r3 = (java.lang.Integer) r3
                    int r3 = com.xunmeng.pinduoduo.aop_defensor.p.b(r3)
                    r4 = 1
                    r5 = r12[r4]
                    java.lang.Integer r5 = (java.lang.Integer) r5
                    int r5 = com.xunmeng.pinduoduo.aop_defensor.p.b(r5)
                    r6 = 2
                    r12 = r12[r6]
                    java.lang.String r12 = (java.lang.String) r12
                    java.lang.String r6 = com.aimi.android.common.auth.b.g()
                    com.xunmeng.pinduoduo.chat.messagebox.service.a r7 = com.xunmeng.pinduoduo.chat.messagebox.service.a.b()
                    java.util.List r12 = r7.x(r6, r3, r5, r12)
                    java.util.Iterator r12 = com.xunmeng.pinduoduo.aop_defensor.l.V(r12)
                L2b:
                    boolean r3 = r12.hasNext()
                    if (r3 == 0) goto L9b
                    java.lang.Object r3 = r12.next()
                    com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxMessage r3 = (com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxMessage) r3
                    if (r3 == 0) goto L2b
                    java.lang.String r5 = r3.getExtra()     // Catch: org.json.JSONException -> L92
                    org.json.JSONObject r5 = com.xunmeng.pinduoduo.aop_defensor.k.a(r5)     // Catch: org.json.JSONException -> L92
                    boolean r6 = r5.has(r1)     // Catch: org.json.JSONException -> L92
                    if (r6 == 0) goto L67
                    org.json.JSONObject r6 = r5.optJSONObject(r1)     // Catch: org.json.JSONException -> L92
                    if (r6 == 0) goto L67
                    java.lang.String r7 = "tag_id"
                    int r6 = r6.optInt(r7)     // Catch: org.json.JSONException -> L92
                    long r6 = (long) r6     // Catch: org.json.JSONException -> L92
                    long r8 = r3     // Catch: org.json.JSONException -> L92
                    int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    if (r10 != 0) goto L67
                    boolean r6 = r5.optBoolean(r0, r2)     // Catch: org.json.JSONException -> L92
                    boolean r7 = r5     // Catch: org.json.JSONException -> L92
                    if (r6 == r7) goto L67
                    r5.put(r0, r7)     // Catch: org.json.JSONException -> L92
                    r6 = 1
                    goto L68
                L67:
                    r6 = 0
                L68:
                    if (r6 == 0) goto L2b
                    java.lang.String r6 = ""
                    java.lang.String r7 = "\u0005\u00074dc\u0005\u0007%s"
                    java.lang.Object[] r8 = new java.lang.Object[r4]     // Catch: org.json.JSONException -> L92
                    java.lang.String r9 = r5.toString()     // Catch: org.json.JSONException -> L92
                    r8[r2] = r9     // Catch: org.json.JSONException -> L92
                    java.lang.String r9 = "0"
                    com.tencent.mars.xlog.PLog.logD(r6, r7, r9, r8)     // Catch: org.json.JSONException -> L92
                    java.lang.String r5 = r5.toString()     // Catch: org.json.JSONException -> L92
                    r3.setExtra(r5)     // Catch: org.json.JSONException -> L92
                    java.lang.String r5 = com.aimi.android.common.auth.b.g()     // Catch: org.json.JSONException -> L92
                    com.xunmeng.pinduoduo.chat.messagebox.service.g r5 = com.xunmeng.pinduoduo.chat.messagebox.service.g.a(r5)     // Catch: org.json.JSONException -> L92
                    com.xunmeng.pinduoduo.chat.messagebox.service.a.b r5 = r5.b()     // Catch: org.json.JSONException -> L92
                    r5.l(r3)     // Catch: org.json.JSONException -> L92
                    goto L2b
                L92:
                    r3 = move-exception
                    java.lang.String r5 = "NotificationBoxModel"
                    java.lang.String r6 = "setRecentMsgRemind"
                    com.tencent.mars.xlog.PLog.e(r5, r6, r3)
                    goto L2b
                L9b:
                    r12 = 0
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.notificationbox.aj.AnonymousClass2.b(java.lang.Object[]):java.lang.Object");
            }
        }, 0, Integer.valueOf(i), str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(long j, boolean z, String str, int i, String str2) {
        if (j > 0) {
            c(j, z, str, i);
            if (!TextUtils.isEmpty(str2)) {
                try {
                    MsgboxMessage a2 = com.xunmeng.pinduoduo.chat.messagebox.service.g.a(com.aimi.android.common.auth.b.g()).b().a(str2);
                    if (a2 != null) {
                        PushEntity pushEntity = (PushEntity) JSONFormatUtils.fromJson(a2.getExtra(), PushEntity.class);
                        pushEntity.setRemindClosed(z);
                        a2.setExtra(new Gson().toJson(pushEntity));
                        com.xunmeng.pinduoduo.chat.messagebox.service.g.a(com.aimi.android.common.auth.b.g()).b().l(a2);
                        PLog.logD(com.pushsdk.a.d, "\u0005\u00074cJ\u0005\u0007%s", "0", str2);
                    }
                } catch (Exception e) {
                    PLog.logE(com.pushsdk.a.d, "\u0005\u00074cK\u0005\u0007%s", "0", Log.getStackTraceString(e));
                }
            }
        }
    }

    public void b(final long j, final String str, final boolean z, final String str2, final int i) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "NotificationBoxModel#setMsgRemind", new Runnable(this, j, z, str2, i, str) { // from class: com.xunmeng.pinduoduo.notificationbox.ak

            /* renamed from: a  reason: collision with root package name */
            private final aj f18388a;
            private final long b;
            private final boolean c;
            private final String d;
            private final int e;
            private final String f;

            @Override // java.lang.Runnable
            public void run() {
                this.f18388a.d(this.b, this.c, this.d, this.e, this.f);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18388a = this;
                this.b = j;
                this.c = z;
                this.d = str2;
                this.e = i;
                this.f = str;
            }
        });
    }
}
