package com.xunmeng.pinduoduo.threadpool;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.b.a;

/* loaded from: classes.dex */
public class PddHandlerImpl extends PddHandler {
    private final ThreadBiz e;

    /* loaded from: classes.dex */
    public static class MsgInfo extends a.AbstractC0898a implements Parcelable {

        /* renamed from: a  reason: collision with root package name */
        ThreadBiz f22795a;
        String b;
        String c;
        boolean d;
        int e;
        long f;
        byte g;
        private static a n = new a(10);
        public static final Parcelable.Creator<MsgInfo> CREATOR = new Parcelable.Creator<MsgInfo>() { // from class: com.xunmeng.pinduoduo.threadpool.PddHandlerImpl.MsgInfo.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public MsgInfo createFromParcel(Parcel parcel) {
                return new MsgInfo(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public MsgInfo[] newArray(int i) {
                return new MsgInfo[i];
            }
        };

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static class a extends com.xunmeng.pinduoduo.threadpool.b.a<MsgInfo> {
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.threadpool.b.a
            /* renamed from: a */
            public MsgInfo b() {
                return new MsgInfo();
            }

            a(int i) {
                super(i);
            }
        }

        @Override // com.xunmeng.pinduoduo.threadpool.b.a.AbstractC0898a
        protected void j() {
            this.f22795a = null;
            this.b = null;
            this.c = null;
            this.d = false;
            this.e = 0;
            this.f = 0L;
            this.g = (byte) 0;
        }

        static MsgInfo h(ThreadBiz threadBiz, String str, long j, byte b) {
            return n.c().o(threadBiz, str, j, b);
        }

        private MsgInfo o(ThreadBiz threadBiz, String str, long j, byte b) {
            this.f22795a = threadBiz;
            this.b = str;
            this.e = bb.h(threadBiz);
            this.f = j;
            this.g = b;
            return this;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f22795a.ordinal());
            parcel.writeString(this.b);
            parcel.writeString(this.c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeInt(this.e);
            parcel.writeLong(this.f);
            parcel.writeByte(this.g);
        }

        private MsgInfo() {
            this.d = false;
            this.e = 0;
            this.f = 0L;
            this.g = (byte) 0;
        }

        protected MsgInfo(Parcel parcel) {
            this.d = false;
            this.e = 0;
            this.f = 0L;
            this.g = (byte) 0;
            this.f22795a = ThreadBiz.values()[parcel.readInt()];
            this.b = parcel.readString();
            this.c = parcel.readString();
            this.d = parcel.readInt() != 0;
            this.e = parcel.readInt();
            this.f = parcel.readLong();
            this.g = parcel.readByte();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.xunmeng.pinduoduo.threadpool.b.a.AbstractC0898a
        protected com.xunmeng.pinduoduo.threadpool.b.a i() {
            return n;
        }

        MsgInfo k(String str) {
            this.c = str;
            return this;
        }

        MsgInfo l(boolean z) {
            this.d = z;
            return this;
        }
    }

    /* loaded from: classes.dex */
    static class a extends Handler implements PddHandler.HandlerOverride.IHandler {

        /* renamed from: a  reason: collision with root package name */
        private final ThreadBiz f22796a;
        private final String b;
        private final ThreadType c;
        private final Long d;
        private PddHandler.HandlerOverride e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(ThreadBiz threadBiz, Looper looper) {
            this(threadBiz, looper, false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(ThreadBiz threadBiz, Looper looper, String str) {
            this(threadBiz, looper, str, null, false, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(ThreadBiz threadBiz, Looper looper, String str, Handler.Callback callback) {
            this(threadBiz, looper, str, callback, false, null);
        }

        a(ThreadBiz threadBiz, Looper looper, boolean z) {
            this(threadBiz, looper, "PddHandlerImpl#ReservedHandler", null, z, null);
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            at atVar = null;
            bb.n(com.xunmeng.pinduoduo.aop_defensor.p.c(this.d), this.b, null);
            if (au.a(this.c)) {
                atVar = new at(this.f22796a, this.b, this.c);
                atVar.r = true;
                atVar.s();
            }
            PddHandler.HandlerOverride handlerOverride = this.e;
            if (handlerOverride != null) {
                handlerOverride.dispatchMessageOverride(this, message);
            } else {
                super.dispatchMessage(message);
            }
            if (atVar != null) {
                atVar.t();
                au.b().f(atVar);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            PddHandler.HandlerOverride handlerOverride = this.e;
            if (handlerOverride != null) {
                handlerOverride.handleMessageOverride(this, message);
            } else {
                super.handleMessage(message);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(ThreadBiz threadBiz, Looper looper, String str, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride) {
            super(looper, callback);
            this.f22796a = threadBiz;
            this.b = str;
            ThreadType threadType = ThreadType.BizHandlerThread;
            try {
                if (Looper.getMainLooper() == looper) {
                    threadType = ThreadType.MainThread;
                } else {
                    String name = looper.getThread().getName();
                    if (name.equals(ThreadBiz.Reserved.getShortName() + "#HT")) {
                        threadType = ThreadType.WorkerHandlerThread;
                    }
                }
            } catch (Throwable unused) {
            }
            this.c = threadType;
            this.e = handlerOverride;
            this.d = Long.valueOf(looper.getThread().getId());
        }

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.HandlerOverride.IHandler
        public void dispatchMessageSuperCall(Message message) {
            super.dispatchMessage(message);
        }

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.HandlerOverride.IHandler
        public void handleMessageSuperCall(Message message) {
            super.handleMessage(message);
        }
    }

    /* loaded from: classes.dex */
    static class b extends Handler implements PddHandler.HandlerOverride.IHandler {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f22797a;
        private final ThreadType b;
        private PddHandler.HandlerOverride c;
        private Long d;

        public b(Looper looper) {
            this(looper, (Handler.Callback) null);
        }

        public b(Looper looper, Handler.Callback callback) {
            this(looper, callback, false, null);
        }

        public b(Looper looper, boolean z) {
            this(looper, null, z, null);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            PddHandler.HandlerOverride handlerOverride = this.c;
            if (handlerOverride != null) {
                handlerOverride.handleMessageOverride(this, message);
            } else {
                super.handleMessage(message);
            }
        }

        public b(Looper looper, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride) {
            super(looper, callback);
            ThreadType threadType = ThreadType.BizHandlerThread;
            try {
                if (Looper.getMainLooper() == looper) {
                    threadType = ThreadType.MainThread;
                } else {
                    String name = looper.getThread().getName();
                    if (name.equals(ThreadBiz.Reserved.getShortName() + "#HT")) {
                        threadType = ThreadType.WorkerHandlerThread;
                    }
                }
            } catch (Throwable unused) {
            }
            this.b = threadType;
            this.f22797a = z;
            this.c = handlerOverride;
            this.d = Long.valueOf(looper.getThread().getId());
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            SystemClock.uptimeMillis();
            MsgInfo msgInfo = (MsgInfo) message.getData().getParcelable("com.xunmeng.pinduoduo.threadpool.PddHandlerImpl");
            if (msgInfo == null) {
                super.dispatchMessage(message);
                return;
            }
            bb.n(com.xunmeng.pinduoduo.aop_defensor.p.c(this.d), msgInfo.b, msgInfo.c);
            ThreadBiz threadBiz = msgInfo.f22795a;
            String str = msgInfo.b;
            at atVar = null;
            if (au.a(this.b)) {
                atVar = new at(threadBiz, str, this.b);
                atVar.r = true;
                atVar.c = msgInfo.c;
                atVar.f = msgInfo.f;
                atVar.o = msgInfo.g;
                atVar.s();
            }
            PddHandler.HandlerOverride handlerOverride = this.c;
            if (handlerOverride != null) {
                handlerOverride.dispatchMessageOverride(this, message);
            } else {
                super.dispatchMessage(message);
            }
            if (atVar != null) {
                atVar.t();
                au.b().f(atVar);
            }
            msgInfo.m();
        }

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.HandlerOverride.IHandler
        public void dispatchMessageSuperCall(Message message) {
            super.dispatchMessage(message);
        }

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.HandlerOverride.IHandler
        public void handleMessageSuperCall(Message message) {
            super.handleMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PddHandlerImpl(ThreadBiz threadBiz, Looper looper) {
        this(threadBiz, looper, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PddHandlerImpl(ThreadBiz threadBiz, Looper looper, PddHandler.b bVar) {
        this(threadBiz, looper, bVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PddHandlerImpl(ThreadBiz threadBiz, Looper looper, PddHandler.e eVar) {
        this(threadBiz, looper, eVar, false);
    }

    private Message f(String str, Runnable runnable, long j) {
        Message obtain = Message.obtain(this.f22791a, runnable);
        obtain.getData().putParcelable("com.xunmeng.pinduoduo.threadpool.PddHandlerImpl", MsgInfo.h(this.e, str, j, aw.f).l(bb.k(runnable)).k(bb.l(runnable)));
        return obtain;
    }

    private Message g(String str, String str2, Runnable runnable, long j) {
        Message obtain = Message.obtain(this.f22791a, runnable);
        obtain.getData().putParcelable("com.xunmeng.pinduoduo.threadpool.PddHandlerImpl", MsgInfo.h(this.e, str, j, aw.f).l(bb.k(runnable)).k(str2));
        return obtain;
    }

    private Message h(String str, int i, long j) {
        Message obtain = Message.obtain(this.f22791a, i);
        obtain.getData().putParcelable("com.xunmeng.pinduoduo.threadpool.PddHandlerImpl", MsgInfo.h(this.e, str, j, aw.f));
        return obtain;
    }

    private Message i(String str, String str2, int i, long j) {
        Message obtain = Message.obtain(this.f22791a, i);
        obtain.getData().putParcelable("com.xunmeng.pinduoduo.threadpool.PddHandlerImpl", MsgInfo.h(this.e, str, j, aw.f).k(str2));
        return obtain;
    }

    private Message j(String str, Runnable runnable, Object obj, long j) {
        Message obtain = Message.obtain(this.f22791a, runnable);
        obtain.obj = obj;
        obtain.getData().putParcelable("com.xunmeng.pinduoduo.threadpool.PddHandlerImpl", MsgInfo.h(this.e, str, j, aw.f).l(bb.k(runnable)).k(bb.l(runnable)));
        return obtain;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    Handler b(Looper looper, boolean z) {
        return new b(looper, z);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    Handler c(Looper looper, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride) {
        return new b(looper, callback, z, handlerOverride);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean postAtFrontOfQueue(String str, Runnable runnable) {
        return this.f22791a.sendMessageAtFrontOfQueue(f(str, runnable, SystemClock.uptimeMillis()));
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean postAtTime(String str, Runnable runnable, long j) {
        return this.f22791a.sendMessageAtTime(f(str, runnable, j), j);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean postAtTime(String str, Runnable runnable, Object obj, long j) {
        return this.f22791a.sendMessageAtTime(j(str, runnable, obj, j), j);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public void removeCallbacks(Runnable runnable) {
        this.f22791a.removeCallbacks(runnable);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public void removeCallbacks(Runnable runnable, Object obj) {
        this.f22791a.removeCallbacks(runnable, obj);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public void removeCallbacksAndMessages(Object obj) {
        this.f22791a.removeCallbacksAndMessages(obj);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public void removeMessages(int i) {
        this.f22791a.removeMessages(i);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public void removeMessages(int i, Object obj) {
        this.f22791a.removeMessages(i, obj);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean sendEmptyMessageAtTime(String str, int i, long j) {
        return this.f22791a.sendMessageAtTime(h(str, i, j), j);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean sendEmptyMessageAtTime(String str, String str2, int i, long j) {
        return this.f22791a.sendMessageAtTime(i(str, str2, i, j), j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PddHandlerImpl(ThreadBiz threadBiz, Looper looper, Handler.Callback callback, boolean z, PddHandler.HandlerOverride handlerOverride) {
        super(threadBiz, looper, callback, z, handlerOverride);
        this.e = threadBiz;
    }

    public PddHandlerImpl(ThreadBiz threadBiz, Looper looper, PddHandler.b bVar, boolean z) {
        super(threadBiz, looper, bVar, z);
        this.e = threadBiz;
    }

    public PddHandlerImpl(ThreadBiz threadBiz, Looper looper, PddHandler.e eVar, boolean z) {
        super(threadBiz, looper, eVar, z);
        this.e = threadBiz;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PddHandlerImpl(ThreadBiz threadBiz, Looper looper, boolean z) {
        super(threadBiz, looper, z);
        this.e = threadBiz;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Message d(Handler handler, ThreadBiz threadBiz, String str, Runnable runnable, long j) {
        Message obtain = Message.obtain(handler, runnable);
        obtain.getData().putParcelable("com.xunmeng.pinduoduo.threadpool.PddHandlerImpl", MsgInfo.h(threadBiz, str, j, aw.f).l(bb.k(runnable)).k(bb.l(runnable)));
        return obtain;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean post(String str, Runnable runnable) {
        long uptimeMillis = SystemClock.uptimeMillis();
        return this.f22791a.sendMessageAtTime(f(str, runnable, uptimeMillis), uptimeMillis);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean post(String str, String str2, Runnable runnable) {
        long uptimeMillis = SystemClock.uptimeMillis();
        return this.f22791a.sendMessageAtTime(g(str, str2, runnable, uptimeMillis), uptimeMillis);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean postDelayed(String str, Runnable runnable, long j) {
        long uptimeMillis = SystemClock.uptimeMillis() + j;
        return this.f22791a.sendMessageAtTime(f(str, runnable, uptimeMillis), uptimeMillis);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean postDelayed(String str, Runnable runnable, Object obj, long j) {
        long uptimeMillis = SystemClock.uptimeMillis() + j;
        return this.f22791a.sendMessageAtTime(j(str, runnable, obj, uptimeMillis), uptimeMillis);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean postDelayed(String str, String str2, Runnable runnable, long j) {
        long uptimeMillis = SystemClock.uptimeMillis() + j;
        return this.f22791a.sendMessageAtTime(g(str, str2, runnable, uptimeMillis), uptimeMillis);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean sendEmptyMessage(String str, int i) {
        long uptimeMillis = SystemClock.uptimeMillis();
        return this.f22791a.sendMessageAtTime(h(str, i, uptimeMillis), uptimeMillis);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean sendEmptyMessage(String str, String str2, int i) {
        long uptimeMillis = SystemClock.uptimeMillis();
        return this.f22791a.sendMessageAtTime(i(str, str2, i, uptimeMillis), uptimeMillis);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean sendEmptyMessageDelayed(String str, int i, long j) {
        long uptimeMillis = SystemClock.uptimeMillis() + j;
        return this.f22791a.sendMessageAtTime(h(str, i, uptimeMillis), uptimeMillis);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean sendEmptyMessageDelayed(String str, String str2, int i, long j) {
        long uptimeMillis = SystemClock.uptimeMillis() + j;
        return this.f22791a.sendMessageAtTime(i(str, str2, i, uptimeMillis), uptimeMillis);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean sendMessage(String str, Message message) {
        Bundle data = message.getData();
        long uptimeMillis = SystemClock.uptimeMillis();
        data.putParcelable("com.xunmeng.pinduoduo.threadpool.PddHandlerImpl", MsgInfo.h(this.e, str, uptimeMillis, aw.f));
        return this.f22791a.sendMessageAtTime(message, uptimeMillis);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean sendMessage(String str, String str2, Message message) {
        Bundle data = message.getData();
        long uptimeMillis = SystemClock.uptimeMillis();
        data.putParcelable("com.xunmeng.pinduoduo.threadpool.PddHandlerImpl", MsgInfo.h(this.e, str, uptimeMillis, aw.f).k(str2));
        return this.f22791a.sendMessageAtTime(message, uptimeMillis);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean sendMessageAtFrontOfQueue(String str, Message message) {
        message.getData().putParcelable("com.xunmeng.pinduoduo.threadpool.PddHandlerImpl", MsgInfo.h(this.e, str, SystemClock.uptimeMillis(), aw.f));
        return this.f22791a.sendMessageAtFrontOfQueue(message);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean sendMessageAtFrontOfQueue(String str, String str2, Message message) {
        message.getData().putParcelable("com.xunmeng.pinduoduo.threadpool.PddHandlerImpl", MsgInfo.h(this.e, str, SystemClock.uptimeMillis(), aw.f).k(str2));
        return this.f22791a.sendMessageAtFrontOfQueue(message);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean sendMessageAtTime(String str, Message message, long j) {
        message.getData().putParcelable("com.xunmeng.pinduoduo.threadpool.PddHandlerImpl", MsgInfo.h(this.e, str, j, aw.f));
        return this.f22791a.sendMessageAtTime(message, j);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean sendMessageAtTime(String str, String str2, Message message, long j) {
        message.getData().putParcelable("com.xunmeng.pinduoduo.threadpool.PddHandlerImpl", MsgInfo.h(this.e, str, j, aw.f).k(str2));
        return this.f22791a.sendMessageAtTime(message, j);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean sendMessageDelayed(String str, Message message, long j) {
        message.getData().putParcelable("com.xunmeng.pinduoduo.threadpool.PddHandlerImpl", MsgInfo.h(this.e, str, SystemClock.uptimeMillis() + j, aw.f));
        return this.f22791a.sendMessageDelayed(message, j);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler
    public boolean sendMessageDelayed(String str, String str2, Message message, long j) {
        message.getData().putParcelable("com.xunmeng.pinduoduo.threadpool.PddHandlerImpl", MsgInfo.h(this.e, str, SystemClock.uptimeMillis() + j, aw.f).k(str2));
        return this.f22791a.sendMessageDelayed(message, j);
    }
}
