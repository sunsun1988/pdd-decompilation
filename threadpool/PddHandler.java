package com.xunmeng.pinduoduo.threadpool;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class PddHandler {

    /* renamed from: a  reason: collision with root package name */
    final Handler f22791a;

    /* loaded from: classes.dex */
    static class a implements Handler.Callback {

        /* renamed from: a  reason: collision with root package name */
        private final b f22792a;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            this.f22792a.handleMessage(message);
            return true;
        }

        a(b bVar) {
            this.f22792a = bVar;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void handleMessage(Message message);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c extends Handler implements HandlerOverride.IHandler {

        /* renamed from: a  reason: collision with root package name */
        private HandlerOverride f22793a;

        @Override // android.os.Handler
        public void dispatchMessage(Message message) {
            HandlerOverride handlerOverride = this.f22793a;
            if (handlerOverride != null) {
                handlerOverride.dispatchMessageOverride(this, message);
            } else {
                super.dispatchMessage(message);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            HandlerOverride handlerOverride = this.f22793a;
            if (handlerOverride != null) {
                handlerOverride.handleMessageOverride(this, message);
            } else {
                super.handleMessage(message);
            }
        }

        public c(Looper looper, Handler.Callback callback, boolean z, HandlerOverride handlerOverride) {
            super(looper, callback);
            this.f22793a = handlerOverride;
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
    static class d implements Handler.Callback {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<e> f22794a;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            e eVar = this.f22794a.get();
            if (eVar != null) {
                eVar.handleMessage(message);
                return true;
            }
            return true;
        }

        d(e eVar) {
            this.f22794a = new WeakReference<>(eVar);
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void handleMessage(Message message);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PddHandler(ThreadBiz threadBiz, Looper looper) {
        this(threadBiz, looper, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public PddHandler(ThreadBiz threadBiz, Looper looper, b bVar) {
        this(threadBiz, looper, bVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public PddHandler(ThreadBiz threadBiz, Looper looper, e eVar) {
        this(threadBiz, looper, eVar, false);
    }

    Handler b(Looper looper, boolean z) {
        return new Handler(looper);
    }

    Handler c(Looper looper, Handler.Callback callback, boolean z, HandlerOverride handlerOverride) {
        return new c(looper, callback, z, handlerOverride);
    }

    public Looper getLooper() {
        return this.f22791a.getLooper();
    }

    public boolean hasMessages(int i) {
        return this.f22791a.hasMessages(i);
    }

    public boolean hasMessages(int i, Object obj) {
        return this.f22791a.hasMessages(i, obj);
    }

    public Message obtainMessage(String str) {
        return Message.obtain(this.f22791a);
    }

    public Message obtainMessage(String str, int i) {
        return Message.obtain(this.f22791a, i);
    }

    public Message obtainMessage(String str, int i, int i2, int i3) {
        return Message.obtain(this.f22791a, i, i2, i3);
    }

    public Message obtainMessage(String str, int i, int i2, int i3, Object obj) {
        return Message.obtain(this.f22791a, i, i2, i3, obj);
    }

    public Message obtainMessage(String str, int i, Object obj) {
        return Message.obtain(this.f22791a, i, obj);
    }

    public Message obtainMessage(String str, Runnable runnable) {
        return Message.obtain(this.f22791a, runnable);
    }

    public boolean post(String str, Runnable runnable) {
        return this.f22791a.post(runnable);
    }

    public boolean post(String str, String str2, Runnable runnable) {
        return this.f22791a.post(runnable);
    }

    public boolean postAtFrontOfQueue(String str, Runnable runnable) {
        return this.f22791a.postAtFrontOfQueue(runnable);
    }

    public boolean postAtTime(String str, Runnable runnable, long j) {
        return this.f22791a.postAtTime(runnable, j);
    }

    public boolean postAtTime(String str, Runnable runnable, Object obj, long j) {
        return this.f22791a.postAtTime(runnable, obj, j);
    }

    public boolean postDelayed(String str, Runnable runnable, long j) {
        return this.f22791a.postDelayed(runnable, j);
    }

    public boolean postDelayed(String str, Runnable runnable, Object obj, long j) {
        return this.f22791a.postDelayed(runnable, obj, j);
    }

    public boolean postDelayed(String str, String str2, Runnable runnable, long j) {
        return this.f22791a.postDelayed(runnable, j);
    }

    public void removeCallbacks(Runnable runnable) {
        this.f22791a.removeCallbacks(runnable);
    }

    public void removeCallbacks(Runnable runnable, Object obj) {
        this.f22791a.removeCallbacks(runnable, obj);
    }

    public void removeCallbacksAndMessages(Object obj) {
        this.f22791a.removeCallbacksAndMessages(obj);
    }

    public void removeMessages(int i) {
        this.f22791a.removeMessages(i);
    }

    public void removeMessages(int i, Object obj) {
        this.f22791a.removeMessages(i, obj);
    }

    public boolean sendEmptyMessage(String str, int i) {
        return this.f22791a.sendEmptyMessage(i);
    }

    public boolean sendEmptyMessage(String str, String str2, int i) {
        return this.f22791a.sendEmptyMessage(i);
    }

    public boolean sendEmptyMessageAtTime(String str, int i, long j) {
        return this.f22791a.sendEmptyMessageAtTime(i, j);
    }

    public boolean sendEmptyMessageAtTime(String str, String str2, int i, long j) {
        return this.f22791a.sendEmptyMessageAtTime(i, j);
    }

    public boolean sendEmptyMessageDelayed(String str, int i, long j) {
        return this.f22791a.sendEmptyMessageDelayed(i, j);
    }

    public boolean sendEmptyMessageDelayed(String str, String str2, int i, long j) {
        return this.f22791a.sendEmptyMessageDelayed(i, j);
    }

    public boolean sendMessage(String str, Message message) {
        return this.f22791a.sendMessage(message);
    }

    public boolean sendMessage(String str, String str2, Message message) {
        return this.f22791a.sendMessage(message);
    }

    public boolean sendMessageAtFrontOfQueue(String str, Message message) {
        return this.f22791a.sendMessageAtFrontOfQueue(message);
    }

    public boolean sendMessageAtFrontOfQueue(String str, String str2, Message message) {
        return this.f22791a.sendMessageAtFrontOfQueue(message);
    }

    public boolean sendMessageAtTime(String str, Message message, long j) {
        return this.f22791a.sendMessageAtTime(message, j);
    }

    public boolean sendMessageAtTime(String str, String str2, Message message, long j) {
        return this.f22791a.sendMessageAtTime(message, j);
    }

    public boolean sendMessageDelayed(String str, Message message, long j) {
        return this.f22791a.sendMessageDelayed(message, j);
    }

    public boolean sendMessageDelayed(String str, String str2, Message message, long j) {
        return this.f22791a.sendMessageDelayed(message, j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PddHandler(ThreadBiz threadBiz, Looper looper, Handler.Callback callback, boolean z, HandlerOverride handlerOverride) {
        this.f22791a = c(looper, callback, z, handlerOverride);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public PddHandler(ThreadBiz threadBiz, Looper looper, b bVar, boolean z) {
        this.f22791a = c(looper, new a(bVar), z, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public PddHandler(ThreadBiz threadBiz, Looper looper, e eVar, boolean z) {
        this.f22791a = c(looper, new d(eVar), z, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PddHandler(ThreadBiz threadBiz, Looper looper, boolean z) {
        this.f22791a = b(looper, z);
    }

    /* loaded from: classes.dex */
    public static class HandlerOverride {

        /* loaded from: classes.dex */
        public interface IHandler {
            void dispatchMessageSuperCall(Message message);

            void handleMessageSuperCall(Message message);
        }

        public void dispatchMessageOverride(IHandler iHandler, Message message) {
            iHandler.dispatchMessageSuperCall(message);
        }

        public void handleMessageOverride(IHandler iHandler, Message message) {
            iHandler.handleMessageSuperCall(message);
        }
    }

    public Handler getOriginHandler() {
        return this.f22791a;
    }
}
