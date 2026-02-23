package com.xunmeng.pinduoduo.apm.e;

import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Printer;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.apm.common.UnwindUtils;
import com.xunmeng.pinduoduo.apm.common.utils.i;
import com.xunmeng.pinduoduo.apm.message.MessageTrace;
import com.xunmeng.pinduoduo.apm.message.MessageTraceType;
import com.xunmeng.pinduoduo.apm.message.MsgStackTrace;
import com.xunmeng.pinduoduo.apm.message.MsgStackTraceCollect;
import com.xunmeng.pinduoduo.apm.message.MsgTraceSnapshot;
import com.xunmeng.pinduoduo.apm.message.StartAndEndTime;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.lang.Thread;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d implements Printer, com.xunmeng.pinduoduo.apm.e.b {
    private static volatile d I;
    public static com.android.efix.a c;
    private c H;
    private PddHandler J;
    private final AtomicBoolean K;
    private long L;
    private long M;
    private final Deque<MessageTrace> N;
    private MessageTrace O;
    private int P;
    private int Q;
    private boolean R;
    private int S;
    private int T;
    private boolean U;
    private com.xunmeng.pinduoduo.apm.e.a V;
    private final PddHandler.b W;
    public long d;
    public long e;
    public String f;
    public int g;
    public int h;
    public int i;
    public long j;
    public Deque<MsgStackTraceCollect> k;
    public boolean l;
    public final Thread m;
    public Deque<StartAndEndTime> n;
    public long o;
    public Deque<com.xunmeng.pinduoduo.apm.message.a> p;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        static final d f6605a = new d();
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public class b implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f6606a;

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{obj, method, objArr}, this, f6606a, false, 3215);
            if (c.f1422a) {
                return c.b;
            }
            if (Thread.currentThread() == d.this.m) {
                if (objArr == null) {
                    d.this.e = SystemClock.uptimeMillis();
                    d.this.y("messageDispatchStarting");
                    return null;
                } else if (d.this.d > 0) {
                    Message message = (Message) objArr[1];
                    if (message.getTarget() != null) {
                        d.this.f = message.getTarget().getClass().getName();
                    }
                    d.this.z(MessageTraceType.COLLECT, d.this.d, System.currentTimeMillis(), message);
                    return null;
                } else {
                    return null;
                }
            }
            return null;
        }

        public b() {
        }
    }

    private MessageTrace X(MessageTraceType messageTraceType, long j) {
        MessageTrace messageTrace;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{messageTraceType, new Long(j)}, this, c, false, 3268);
        if (c2.f1422a) {
            return (MessageTrace) c2.b;
        }
        if (this.N.size() > this.i) {
            messageTrace = this.N.pollFirst();
            messageTrace.update(messageTraceType, j);
        } else {
            messageTrace = new MessageTrace(messageTraceType, j);
        }
        this.N.addLast(messageTrace);
        return messageTrace;
    }

    private void Y(Message message, Field field, List<MessageTrace> list, int i) {
        if (!com.android.efix.d.c(new Object[]{message, field, list, new Integer(i)}, this, c, false, 3277).f1422a && message != null && i != 50) {
            try {
                MessageTrace messageTrace = new MessageTrace(MessageTraceType.PENDING, 0L);
                if (message.getCallback() != null) {
                    messageTrace.setCallback(message.getCallback().getClass().getName());
                }
                if (message.getTarget() != null) {
                    messageTrace.setTarget(message.getTarget().getClass().getName());
                }
                messageTrace.setWhen(message.getWhen() - SystemClock.uptimeMillis());
                messageTrace.setWhat(message.what);
                messageTrace.setMsgContent(message.toString());
                list.add(messageTrace);
                Y((Message) field.get(message), field, list, i + 1);
            } catch (Throwable th) {
                f.d("Papm.LooperMonitor", "traversalMsgInMsgQueue throw:%s", th);
            }
        }
    }

    private boolean Z(List<MsgStackTrace> list) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{list}, this, c, false, 3294);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (list != null) {
            try {
                for (MsgStackTrace msgStackTrace : list) {
                    if (!msgStackTrace.isNativePollOnce()) {
                        return true;
                    }
                }
            } catch (Exception e) {
                f.c("Papm.LooperMonitor", "isFakeIdle throw:" + e);
            }
        }
        return false;
    }

    public boolean D() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 3300);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return this.K.get();
    }

    public void E(MsgTraceSnapshot msgTraceSnapshot, long j) {
        Deque<MessageTrace> deque;
        MessageTraceType messageTraceType;
        if (!com.android.efix.d.c(new Object[]{msgTraceSnapshot, new Long(j)}, this, c, false, 3301).f1422a && msgTraceSnapshot != null && (deque = msgTraceSnapshot.msgTraces) != null && !deque.isEmpty()) {
            long traceEndTime = deque.getLast().getTraceEndTime();
            String str = msgTraceSnapshot.msgContent;
            if (j > traceEndTime) {
                f.d("Papm.LooperMonitor", "can not find running msg, create one, anrTime:%d, lastMsgEndTime:%d", Long.valueOf(j), Long.valueOf(traceEndTime));
                long j2 = j - traceEndTime;
                if (str == null) {
                    messageTraceType = MessageTraceType.IDLE;
                } else if (j2 >= this.Q) {
                    messageTraceType = MessageTraceType.HUGE;
                } else if (str.contains("ActivityThread$H")) {
                    messageTraceType = MessageTraceType.SYSTEM;
                } else {
                    messageTraceType = MessageTraceType.COLLECT;
                }
                MessageTrace messageTrace = new MessageTrace(messageTraceType, msgTraceSnapshot.msgId);
                messageTrace.setTraceStartTime(traceEndTime);
                messageTrace.setMsgCount(1);
                messageTrace.setMsgContent(msgTraceSnapshot.msgContent);
                messageTrace.setTraceEndTime(j);
                messageTrace.setWallDuration(j2);
                messageTrace.setForeground(msgTraceSnapshot.isForeground);
                deque.add(messageTrace);
            }
        }
    }

    public void F(MsgTraceSnapshot msgTraceSnapshot) {
        if (com.android.efix.d.c(new Object[]{msgTraceSnapshot}, this, c, false, 3302).f1422a) {
            return;
        }
        Deque<MessageTrace> deque = msgTraceSnapshot.msgTraces;
        Deque<MsgStackTraceCollect> deque2 = msgTraceSnapshot.msgStackTraceCollects;
        if (deque != null && !deque.isEmpty() && deque2 != null && !deque2.isEmpty()) {
            for (MessageTrace messageTrace : deque) {
                for (MsgStackTraceCollect msgStackTraceCollect : deque2) {
                    if (msgStackTraceCollect.msgId == messageTrace.getMsgId()) {
                        messageTrace.setMsgStackTraces(msgStackTraceCollect.msgStackTraceList);
                        if (l.R(messageTrace.getMsgTraceType(), MessageTraceType.IDLE.value()) && Z(msgStackTraceCollect.msgStackTraceList)) {
                            messageTrace.setMsgTraceType(MessageTraceType.FAKE_IDLE.value());
                        }
                    }
                }
            }
        }
    }

    public void G(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, c, false, 3304).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "reason", str);
        l.I(hashMap, "detailInfo", str2);
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(111212).o(101).B(hashMap).F());
    }

    @Override // com.xunmeng.pinduoduo.apm.e.b
    public void a() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 3284).f1422a) {
            return;
        }
        this.U = false;
        f.c("Papm.LooperMonitor", "onAppBackground, isForeground:" + com.xunmeng.pinduoduo.apm.common.c.h().H());
        this.J.removeMessages(1002);
    }

    @Override // com.xunmeng.pinduoduo.apm.e.b
    public void b() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 3286).f1422a) {
            return;
        }
        this.U = true;
        f.c("Papm.LooperMonitor", "onAppFront, isForeground:" + com.xunmeng.pinduoduo.apm.common.c.h().H());
        t();
    }

    @Override // android.util.Printer
    public void println(String str) {
        boolean z;
        if (com.android.efix.d.c(new Object[]{str}, this, c, false, 3287).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        if (str.charAt(0) == '>') {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = str.charAt(0) == '<';
        if (z) {
            y(str);
        } else if (z2 && this.d > 0) {
            z(MessageTraceType.COLLECT, this.d, System.currentTimeMillis(), null);
        }
    }

    public void q(MsgStackTrace msgStackTrace, boolean z) {
        int i;
        if (com.android.efix.d.c(new Object[]{msgStackTrace, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 3255).f1422a) {
            return;
        }
        LinkedList<StartAndEndTime> timestamps = msgStackTrace.getTimestamps();
        if (l.w(timestamps) > 1 && !msgStackTrace.isNativePollOnce() && !msgStackTrace.isOnCatonHappened() && this.H != null) {
            long j = timestamps.getLast().endTime - timestamps.getFirst().endTime;
            if (z) {
                i = this.S;
            } else {
                i = this.T;
            }
            if (j > i) {
                com.xunmeng.pinduoduo.apm.e.a aVar = this.V;
                if (aVar != null) {
                    aVar.w(msgStackTrace.getStackTrace(), msgStackTrace.getNativeStack(), j);
                }
                msgStackTrace.setOnCatonHappened(true);
            }
        }
    }

    public boolean s(StackTraceElement[] stackTraceElementArr) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{stackTraceElementArr}, this, c, false, 3259);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (stackTraceElementArr == null) {
            return false;
        }
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String stackTraceElement2 = stackTraceElement.toString();
            if (stackTraceElement2.charAt(0) != '#') {
                return stackTraceElement2.contains("android.os.MessageQueue.nativePollOnce");
            }
        }
        return false;
    }

    public void t() {
        if (!com.android.efix.d.c(new Object[0], this, c, false, 3263).f1422a && this.R && this.U) {
            this.J.removeMessages(1002);
            f.d("Papm.LooperMonitor", "sendDumpMessage, msgId:%d, nextDumpStackTimeout:%d", Long.valueOf(this.j), Integer.valueOf(this.g));
            this.J.sendMessageDelayed("LooperMonitor#dump", this.J.obtainMessage("LooperMonitor#dump", 1002, Long.valueOf(this.j)), this.g);
        }
    }

    public void u() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 3265).f1422a) {
            return;
        }
        this.J.sendMessageDelayed("LooperMonitor#freezeCheck", this.J.obtainMessage("LooperMonitor#freezeCheck", 1001, Long.valueOf(System.currentTimeMillis())), 5000L);
    }

    public String v(boolean z) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 3271);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        ArrayList arrayList = null;
        if (z) {
            try {
                arrayList = new ArrayList();
                i a2 = i.a();
                Y(a2.c(), a2.d(), arrayList, 0);
            } catch (Throwable th) {
                G("get_snapshot_failed", th.toString());
                return com.pushsdk.a.d;
            }
        }
        LinkedList linkedList = new LinkedList(this.N);
        return com.xunmeng.pinduoduo.apm.common.utils.g.f(new MsgTraceSnapshot(this.j, linkedList, new LinkedList(this.k), this.f, new LinkedList(this.n), arrayList, this.U, new LinkedList(this.p)));
    }

    public void y(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, c, false, 3288).f1422a) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        this.d = currentTimeMillis;
        long j = this.L;
        if (j > 0 && currentTimeMillis - j >= this.Q) {
            z(MessageTraceType.IDLE, this.L, this.d, null);
        }
        this.f = str;
    }

    public static d x() {
        if (I == null) {
            I = a.f6605a;
        }
        return I;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(com.xunmeng.pinduoduo.apm.e.c r8) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.apm.e.d.A(com.xunmeng.pinduoduo.apm.e.c):void");
    }

    public String w(String str, long j) {
        Deque<MessageTrace> deque;
        long j2 = j;
        boolean z = true;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, new Long(j2)}, this, c, false, 3281);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        try {
            MsgTraceSnapshot msgTraceSnapshot = (MsgTraceSnapshot) com.xunmeng.pinduoduo.apm.common.utils.g.d(str, MsgTraceSnapshot.class);
            if (msgTraceSnapshot == null) {
                f.c("Papm.LooperMonitor", "parseMsgTraceSnapshot failed");
                return com.pushsdk.a.d;
            }
            Deque<MessageTrace> deque2 = msgTraceSnapshot.msgTraces;
            if (deque2 != null && !deque2.isEmpty()) {
                E(msgTraceSnapshot, j2);
                F(msgTraceSnapshot);
                Deque<StartAndEndTime> deque3 = msgTraceSnapshot.freezeTimestamps;
                for (MessageTrace messageTrace : deque2) {
                    long traceStartTime = messageTrace.getTraceStartTime();
                    Deque<MessageTrace> deque4 = deque2;
                    long traceEndTime = messageTrace.getTraceEndTime();
                    if (j2 >= traceStartTime && j2 <= traceEndTime) {
                        messageTrace.setRunning(z);
                    }
                    if (deque3 != null) {
                        for (StartAndEndTime startAndEndTime : deque3) {
                            Deque<StartAndEndTime> deque5 = deque3;
                            long j3 = startAndEndTime.startTime;
                            MsgTraceSnapshot msgTraceSnapshot2 = msgTraceSnapshot;
                            long j4 = startAndEndTime.endTime;
                            if (traceStartTime <= j4 && traceEndTime >= j3) {
                                List<StartAndEndTime> freezeTimestamps = messageTrace.getFreezeTimestamps();
                                if (freezeTimestamps == null) {
                                    freezeTimestamps = new ArrayList<>();
                                    messageTrace.setFreezeTimestamps(freezeTimestamps);
                                }
                                freezeTimestamps.add(new StartAndEndTime(Math.max(traceStartTime, j3), Math.min(traceEndTime, j4)));
                            }
                            deque3 = deque5;
                            msgTraceSnapshot = msgTraceSnapshot2;
                        }
                    }
                    Deque<StartAndEndTime> deque6 = deque3;
                    MsgTraceSnapshot msgTraceSnapshot3 = msgTraceSnapshot;
                    if (msgTraceSnapshot3.processCpuUsages != null) {
                        for (com.xunmeng.pinduoduo.apm.message.a aVar : msgTraceSnapshot3.processCpuUsages) {
                            if (traceStartTime <= aVar.c && traceEndTime >= aVar.b) {
                                List<com.xunmeng.pinduoduo.apm.message.a> processCpuUsages = messageTrace.getProcessCpuUsages();
                                if (processCpuUsages == null) {
                                    processCpuUsages = new ArrayList<>();
                                    messageTrace.setProcessCpuUsages(processCpuUsages);
                                }
                                processCpuUsages.add(aVar);
                            }
                        }
                    }
                    String msgContent = messageTrace.getMsgContent();
                    if (msgContent != null && msgContent.startsWith(">>>")) {
                        String[] split = msgContent.split(" ");
                        int length = split.length;
                        messageTrace.setWhat(Integer.parseInt(split[length - 1]));
                        messageTrace.setCallback(split[length - 2]);
                        messageTrace.setTarget(split[length - 4]);
                    }
                    z = true;
                    deque2 = deque4;
                    msgTraceSnapshot = msgTraceSnapshot3;
                    deque3 = deque6;
                    j2 = j;
                }
                MsgTraceSnapshot msgTraceSnapshot4 = msgTraceSnapshot;
                Deque<MessageTrace> deque7 = deque2;
                if (msgTraceSnapshot4.pendingMessages != null) {
                    List<MessageTrace> list = msgTraceSnapshot4.pendingMessages;
                    deque = deque7;
                    deque.addAll(list);
                } else {
                    deque = deque7;
                }
                return com.xunmeng.pinduoduo.apm.common.utils.g.f(deque);
            }
            return com.pushsdk.a.d;
        } catch (Throwable th) {
            f.c("Papm.LooperMonitor", "parseMsgTraceSnapshot throw:" + th);
            G("parse_snapshot_failed", th.toString());
            return com.pushsdk.a.d;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(com.xunmeng.pinduoduo.apm.message.MessageTraceType r23, long r24, long r26, android.os.Message r28) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.apm.e.d.z(com.xunmeng.pinduoduo.apm.message.MessageTraceType, long, long, android.os.Message):void");
    }

    private d() {
        this.o = -1L;
        this.W = new PddHandler.b() { // from class: com.xunmeng.pinduoduo.apm.e.d.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f6604a;

            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                boolean z;
                if (com.android.efix.d.c(new Object[]{message}, this, f6604a, false, 3223).f1422a) {
                    return;
                }
                if (message.what == 1002) {
                    long c2 = p.c((Long) message.obj);
                    f.d("Papm.LooperMonitor", "handleDumpMsg, msgId:%d, tempMsgId:%d", Long.valueOf(d.this.j), Long.valueOf(c2));
                    if (d.this.j != 0 && d.this.j == c2) {
                        if (!d.this.k.isEmpty() && d.this.k.getLast().msgId == c2) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            com.xunmeng.pinduoduo.apm.d.c.a().f();
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        StackTraceElement[] stackTrace = d.this.m.getStackTrace();
                        Thread.State state = d.this.m.getState();
                        long currentTimeMillis2 = System.currentTimeMillis();
                        String b2 = com.xunmeng.pinduoduo.apm.common.utils.l.b(stackTrace);
                        boolean s = d.this.s(stackTrace);
                        f.d("Papm.LooperMonitor", "msg timeout, dump stack, msgId:%d,  stackTrace:%s", Long.valueOf(d.this.j), b2);
                        if (z) {
                            LinkedList linkedList = new LinkedList();
                            linkedList.add(new MsgStackTrace(b2, state, currentTimeMillis, currentTimeMillis2, s));
                            if (d.this.k.size() > d.this.i / 2) {
                                d.this.k.removeFirst();
                            }
                            d.this.k.add(new MsgStackTraceCollect(c2, linkedList));
                        } else {
                            LinkedList<MsgStackTrace> linkedList2 = d.this.k.getLast().msgStackTraceList;
                            MsgStackTrace last = linkedList2.getLast();
                            if (TextUtils.equals(b2, last.getStackTrace())) {
                                last.addStackTraceTimestamp(currentTimeMillis, currentTimeMillis2);
                                d.this.q(last, false);
                                if (d.this.l && last.getNativeStack() == null) {
                                    try {
                                        if (UnwindUtils.isReady()) {
                                            long currentTimeMillis3 = System.currentTimeMillis();
                                            String localThread = UnwindUtils.getLocalThread(Process.myPid(), com.pushsdk.a.d);
                                            f.d("Papm.LooperMonitor", "getNativeStack cost:%d, nativeStack:%s", Long.valueOf(System.currentTimeMillis() - currentTimeMillis3), localThread);
                                            last.setNativeStack(localThread);
                                        }
                                    } catch (Exception e) {
                                        f.c("Papm.LooperMonitor", "getNativeStack throw:" + e);
                                    }
                                }
                            } else {
                                d.this.q(last, true);
                                linkedList2.add(new MsgStackTrace(b2, state, currentTimeMillis, currentTimeMillis2, s));
                            }
                        }
                        if (s) {
                            d.this.g *= 2;
                        } else {
                            d.this.g += d.this.h;
                        }
                    } else if (!d.this.k.isEmpty()) {
                        d.this.q(d.this.k.getLast().msgStackTraceList.getLast(), true);
                    }
                    d.this.t();
                } else if (message.what == 1001) {
                    long c3 = p.c((Long) message.obj);
                    long currentTimeMillis4 = System.currentTimeMillis();
                    long elapsedCpuTime = Process.getElapsedCpuTime();
                    com.xunmeng.pinduoduo.apm.message.a aVar = new com.xunmeng.pinduoduo.apm.message.a(c3, currentTimeMillis4, elapsedCpuTime - d.this.o);
                    if (d.this.p.size() > 20) {
                        d.this.p.removeFirst();
                    }
                    d.this.p.addLast(aVar);
                    d.this.o = elapsedCpuTime;
                    if (currentTimeMillis4 - c3 > VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT) {
                        long j = c3 + 5000 + 50;
                        long j2 = currentTimeMillis4 - 50;
                        d.this.n.add(new StartAndEndTime(j, j2));
                        f.d("Papm.LooperMonitor", "cpu not schedule or process frozen, freezeStartTime:%d, freezeEndTime:%d", Long.valueOf(j), Long.valueOf(j2));
                    }
                    d.this.u();
                }
            }
        };
        if (Build.VERSION.SDK_INT >= 21) {
            this.N = new ConcurrentLinkedDeque();
            this.k = new ConcurrentLinkedDeque();
            this.n = new ConcurrentLinkedDeque();
            this.p = new ConcurrentLinkedDeque();
        } else {
            this.N = new LinkedList();
            this.k = new LinkedList();
            this.n = new LinkedList();
            this.p = new LinkedList();
        }
        this.m = Looper.getMainLooper().getThread();
        this.K = new AtomicBoolean(false);
    }

    public boolean B() {
        return this.R;
    }

    public boolean C() {
        return this.l;
    }

    public void r(com.xunmeng.pinduoduo.apm.e.a aVar) {
        this.V = aVar;
    }
}
