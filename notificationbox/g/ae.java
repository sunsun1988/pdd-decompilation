package com.xunmeng.pinduoduo.notificationbox.g;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationTemplate;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ae implements a {
    private static boolean m = com.xunmeng.pinduoduo.apollo.a.l().s("ab_msg_use_io_to_load_5980", true);
    private boolean j;
    private ah k;
    private String l;
    private List<NotificationItem> i = new ArrayList(16);
    private ConcurrentHashMap<String, List<NotificationTemplate>> h = new ConcurrentHashMap<>(16);

    @Override // com.xunmeng.pinduoduo.notificationbox.g.a
    public List<NotificationTemplate> e(com.xunmeng.pinduoduo.notificationbox.entity.a aVar) {
        if (aVar == null) {
            return null;
        }
        String c = aVar.c();
        if (TextUtils.isEmpty(c)) {
            return null;
        }
        return (List) com.xunmeng.pinduoduo.aop_defensor.l.g(this.h, c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public void g(boolean z, com.xunmeng.pinduoduo.notificationbox.am amVar) {
        List<NotificationItem> g;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074dI", "0");
        if (this.j && !z) {
            return;
        }
        HashSet hashSet = new HashSet();
        if (this.h.keySet().size() > 0 && !z) {
            g = this.k.f(this.h.keySet());
        } else {
            g = this.k.g(z);
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(g) <= 0) {
            this.j = true;
            if (amVar != null) {
                amVar.d();
                return;
            }
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(g);
        while (V.hasNext()) {
            NotificationItem notificationItem = (NotificationItem) V.next();
            String c = notificationItem.getFoldBean().c();
            if (!o(c)) {
                if (!TextUtils.isEmpty(c)) {
                    hashSet.add(c);
                }
                r(notificationItem);
            } else if (z) {
                s(notificationItem);
            }
            if (notificationItem.useTemplate) {
                n(c, notificationItem.getTemplate());
            }
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.k.e(hashSet));
        while (V2.hasNext()) {
            NotificationItem notificationItem2 = (NotificationItem) V2.next();
            if (notificationItem2.useTemplate) {
                n(notificationItem2.getFoldBean().c(), notificationItem2.getTemplate());
            }
        }
        if (amVar != null) {
            int i = 0;
            if (TextUtils.equals("7", this.l)) {
                int i2 = 0;
                boolean z2 = true;
                for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) - 1; u >= 0; u--) {
                    NotificationItem notificationItem3 = (NotificationItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, u);
                    if (notificationItem3.template != null) {
                        notificationItem3.template.firstUnread = false;
                        if (!notificationItem3.template.hasRead) {
                            if (z2) {
                                notificationItem3.template.firstUnread = true;
                                z2 = false;
                            }
                            i2++;
                        }
                    }
                }
                i = i2;
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_msg_fix_concurrent_6020", true)) {
                ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(this.i));
                arrayList.addAll(this.i);
                amVar.c(arrayList, i);
                return;
            }
            amVar.c(this.i, i);
        }
    }

    private void r(NotificationItem notificationItem) {
        boolean z;
        if (notificationItem.pushEntity == null) {
            return;
        }
        synchronized (this.i) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) <= 0) {
                z = this.i.add(notificationItem);
            } else {
                List<NotificationItem> list = this.i;
                ListIterator<NotificationItem> listIterator = list.listIterator(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
                while (true) {
                    if (listIterator.hasPrevious()) {
                        NotificationItem previous = listIterator.previous();
                        if (previous != null && previous.pushEntity != null) {
                            if (TextUtils.equals(previous.pushEntity.getCid(), notificationItem.pushEntity.getCid())) {
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00074ed\u0005\u0007%s", "0", notificationItem.pushEntity.getCid());
                                return;
                            } else if (notificationItem.timeStamp <= previous.timeStamp) {
                                listIterator.next();
                                listIterator.add(notificationItem);
                                z = true;
                                break;
                            }
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (!z) {
                    com.xunmeng.pinduoduo.aop_defensor.l.C(this.i, 0, notificationItem);
                }
            }
            if (z) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074ee\u0005\u0007%s", "0", JSONFormatUtils.toJson(notificationItem));
            }
        }
    }

    private void s(NotificationItem notificationItem) {
        int i = 0;
        if (m) {
            synchronized (this.i) {
                while (true) {
                    if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.i)) {
                        break;
                    }
                    NotificationItem notificationItem2 = (NotificationItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i);
                    if (TextUtils.equals(notificationItem2.getFoldBean().c(), notificationItem.getFoldBean().c())) {
                        if (notificationItem.timeStamp > notificationItem2.timeStamp) {
                            this.i.set(i, notificationItem);
                        }
                    } else {
                        i++;
                    }
                }
                Collections.sort(this.i);
            }
            return;
        }
        while (true) {
            if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.i)) {
                break;
            }
            NotificationItem notificationItem3 = (NotificationItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i);
            if (TextUtils.equals(notificationItem3.getFoldBean().c(), notificationItem.getFoldBean().c())) {
                if (notificationItem.timeStamp > notificationItem3.timeStamp) {
                    this.i.set(i, notificationItem);
                }
            } else {
                i++;
            }
        }
        Collections.sort(this.i);
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.g.a
    public void a(final boolean z, final com.xunmeng.pinduoduo.notificationbox.am amVar) {
        if (amVar != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074dl", "0");
            if (m) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074dH", "0");
                ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "OrderMsgManagerV2#getOrderExpressMsg", new Runnable(this, z, amVar) { // from class: com.xunmeng.pinduoduo.notificationbox.g.af

                    /* renamed from: a  reason: collision with root package name */
                    private final ae f18474a;
                    private final boolean b;
                    private final com.xunmeng.pinduoduo.notificationbox.am c;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f18474a.g(this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f18474a = this;
                        this.b = z;
                        this.c = amVar;
                    }
                });
                return;
            }
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Chat).post("OrderMsgManagerV2#getOrderExpressMsg2", new Runnable(this, z, amVar) { // from class: com.xunmeng.pinduoduo.notificationbox.g.ag

                /* renamed from: a  reason: collision with root package name */
                private final ae f18475a;
                private final boolean b;
                private final com.xunmeng.pinduoduo.notificationbox.am c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f18475a.f(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18475a = this;
                    this.b = z;
                    this.c = amVar;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.g.a
    public void b(NotificationItem notificationItem) {
        this.k.h(notificationItem.getFoldBean());
        this.k.i(e(notificationItem.getFoldBean()), com.pushsdk.a.d, notificationItem.getFoldBean().c());
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.g.a
    public void c(NotificationItem notificationItem) {
        if (notificationItem != null) {
            synchronized (this.i) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074dS\u0005\u0007%s\u0005\u0007%s\u0005\u0007%b", "0", notificationItem.getFoldBean().c(), notificationItem.pushEntity.getCid(), Boolean.valueOf(this.i.remove(notificationItem)));
            }
            if (!TextUtils.isEmpty(notificationItem.getFoldBean().c())) {
                this.h.remove(notificationItem.getFoldBean().c());
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.g.a
    public void d(NotificationItem notificationItem) {
        if (notificationItem == null) {
            return;
        }
        List list = null;
        if (!TextUtils.isEmpty(notificationItem.getFoldBean().c())) {
            list = (List) com.xunmeng.pinduoduo.aop_defensor.l.g(this.h, notificationItem.getFoldBean().c());
        }
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                NotificationTemplate notificationTemplate = (NotificationTemplate) V.next();
                if (notificationTemplate != null) {
                    notificationTemplate.hasRead = true;
                    notificationTemplate.firstUnread = false;
                }
            }
        }
    }

    public ae(String str) {
        this.l = str;
        this.k = new ah(com.aimi.android.common.auth.b.g(), str);
    }

    private boolean n(String str, NotificationTemplate notificationTemplate) {
        if (!TextUtils.isEmpty(str) && notificationTemplate != null) {
            List<NotificationTemplate> list = (List) com.xunmeng.pinduoduo.aop_defensor.l.g(this.h, str);
            if (list == null) {
                list = new ArrayList<>();
                com.xunmeng.pinduoduo.aop_defensor.l.J(this.h, str, list);
            }
            if (!list.contains(notificationTemplate)) {
                return q(list, notificationTemplate);
            }
            return true;
        }
        return false;
    }

    private boolean o(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.h.containsKey(str);
    }

    private boolean q(List<NotificationTemplate> list, NotificationTemplate notificationTemplate) {
        boolean z;
        boolean z2;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
            return list.add(notificationTemplate);
        }
        boolean z3 = true;
        if (m) {
            synchronized (list) {
                ListIterator<NotificationTemplate> listIterator = list.listIterator(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
                while (listIterator.hasPrevious()) {
                    NotificationTemplate previous = listIterator.previous();
                    if (previous != null && (notificationTemplate.timeStamp < previous.timeStamp || (notificationTemplate.timeStamp == previous.timeStamp && notificationTemplate.pushEntity.getSend_time_ms() <= previous.pushEntity.getSend_time_ms()))) {
                        listIterator.next();
                        listIterator.add(notificationTemplate);
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
                if (!z2) {
                    com.xunmeng.pinduoduo.aop_defensor.l.C(list, 0, notificationTemplate);
                } else {
                    z3 = z2;
                }
            }
            return z3;
        }
        ListIterator<NotificationTemplate> listIterator2 = list.listIterator(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
        while (listIterator2.hasPrevious()) {
            NotificationTemplate previous2 = listIterator2.previous();
            if (previous2 != null && (notificationTemplate.timeStamp < previous2.timeStamp || (notificationTemplate.timeStamp == previous2.timeStamp && notificationTemplate.pushEntity.getSend_time_ms() <= previous2.pushEntity.getSend_time_ms()))) {
                listIterator2.next();
                listIterator2.add(notificationTemplate);
                z = true;
                break;
            }
        }
        z = false;
        if (!z) {
            com.xunmeng.pinduoduo.aop_defensor.l.C(list, 0, notificationTemplate);
            return true;
        }
        return z;
    }
}
