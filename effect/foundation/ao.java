package com.xunmeng.pinduoduo.effect.foundation;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.xunmeng.effect_core_api.foundation.thread.IThreadV2;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ao implements IThreadV2 {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.effect.foundation.ao$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements Handler.Callback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IThreadV2.a f14485a;

        AnonymousClass1(IThreadV2.a aVar) {
            this.f14485a = aVar;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(final Message message) {
            final IThreadV2.a aVar = this.f14485a;
            com.xunmeng.pinduoduo.effect.e_component.c.a.i(new Runnable(aVar, message) { // from class: com.xunmeng.pinduoduo.effect.foundation.ap

                /* renamed from: a  reason: collision with root package name */
                private final IThreadV2.a f14487a;
                private final Message b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14487a.handleMessage(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14487a = aVar;
                    this.b = message;
                }
            }, ao.p("newHandler", "IHandler", com.pushsdk.a.d));
            return true;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements com.xunmeng.effect_core_api.foundation.thread.a {
        private PddHandler j;

        @Override // com.xunmeng.effect_core_api.foundation.thread.a
        public void a(int i) {
            this.j.removeMessages(i);
        }

        @Override // com.xunmeng.effect_core_api.foundation.thread.a
        public void b(Object obj) {
            this.j.removeCallbacksAndMessages(obj);
        }

        @Override // com.xunmeng.effect_core_api.foundation.thread.a
        public Message c(String str, int i, int i2, int i3, Object obj) {
            return this.j.obtainMessage(str, i, i2, i3, obj);
        }

        @Override // com.xunmeng.effect_core_api.foundation.thread.a
        public boolean d(String str, Runnable runnable) {
            return this.j.post(str, runnable);
        }

        @Override // com.xunmeng.effect_core_api.foundation.thread.a
        public boolean e(String str, Runnable runnable, long j) {
            return this.j.postDelayed(str, runnable, j);
        }

        @Override // com.xunmeng.effect_core_api.foundation.thread.a
        public boolean f(String str, int i) {
            return this.j.sendEmptyMessage(str, i);
        }

        @Override // com.xunmeng.effect_core_api.foundation.thread.a
        public boolean g(String str, int i, long j) {
            return this.j.sendEmptyMessageDelayed(str, i, j);
        }

        @Override // com.xunmeng.effect_core_api.foundation.thread.a
        public void h(String str, Message message) {
            if (message != null) {
                this.j.sendMessage(str, message);
            }
        }

        @Override // com.xunmeng.effect_core_api.foundation.thread.a
        public Looper i() {
            return this.j.getLooper();
        }

        public a(PddHandler pddHandler) {
            this.j = pddHandler;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.effect.foundation.ao$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f14486a;

        static {
            int[] iArr = new int[IThreadV2.EffectThreadType.values().length];
            f14486a = iArr;
            try {
                iArr[IThreadV2.EffectThreadType.Effect.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public static String p(String str, String str2, String str3) {
        if (str3 == null) {
            str3 = com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h("ThreadV2_%s_%s_%s", str, str2, str3).replace("#", "_");
    }

    private ThreadBiz q(IThreadV2.EffectThreadType effectThreadType) {
        com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass2.f14486a, effectThreadType.ordinal());
        return ThreadBiz.Effect;
    }

    @Override // com.xunmeng.effect_core_api.foundation.thread.IThreadV2
    public com.xunmeng.effect_core_api.foundation.thread.a a() {
        return new a(HandlerBuilder.getMainHandler(ThreadBiz.Effect));
    }

    @Override // com.xunmeng.effect_core_api.foundation.thread.IThreadV2
    public com.xunmeng.effect_core_api.foundation.thread.a b(Looper looper) {
        return new a(HandlerBuilder.generate(ThreadBiz.Effect, looper).build());
    }

    @Override // com.xunmeng.effect_core_api.foundation.thread.IThreadV2
    public com.xunmeng.effect_core_api.foundation.thread.a c(Looper looper, IThreadV2.a aVar) {
        return new a(HandlerBuilder.generate(ThreadBiz.Effect, looper).callback(new AnonymousClass1(aVar)).build());
    }

    @Override // com.xunmeng.effect_core_api.foundation.thread.IThreadV2
    public void d(String str, Runnable runnable) {
        ThreadPool.getInstance().uiTask(ThreadBiz.Effect, str, com.xunmeng.pinduoduo.effect.e_component.c.a.c.a(runnable, p("uiTask", com.pushsdk.a.d, str)));
    }

    @Override // com.xunmeng.effect_core_api.foundation.thread.IThreadV2
    public void e(String str, Runnable runnable) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Effect, "ThreadV2#ioTask", com.xunmeng.pinduoduo.effect.e_component.c.a.c.a(runnable, p("ioTask", com.pushsdk.a.d, str)));
    }

    @Override // com.xunmeng.effect_core_api.foundation.thread.IThreadV2
    public void f(String str, Runnable runnable) {
        SubThreadBiz[] valuesCustom;
        SubThreadBiz subThreadBiz = null;
        for (SubThreadBiz subThreadBiz2 : SubThreadBiz.valuesCustom()) {
            if (TextUtils.equals(subThreadBiz2.getName(), str)) {
                subThreadBiz = subThreadBiz2;
            }
        }
        if (subThreadBiz == null) {
            if (com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().f()) {
                throw new RuntimeException(str + " subThreadBiz is Error");
            }
            return;
        }
        ThreadPool.getInstance().runNonBlockTask(subThreadBiz, "ThreadV2#runNonBlockTask", com.xunmeng.pinduoduo.effect.e_component.c.a.c.a(runnable, p("runNonBlockTask", com.pushsdk.a.d, com.pushsdk.a.d)));
    }

    @Override // com.xunmeng.effect_core_api.foundation.thread.IThreadV2
    public void g(Runnable runnable) {
        ThreadPool.getInstance().runNonBlockTask(SubThreadBiz.Base, "ThreadV2#execute", com.xunmeng.pinduoduo.effect.e_component.c.a.c.a(runnable, p("excute", com.pushsdk.a.d, com.pushsdk.a.d)));
    }

    @Override // com.xunmeng.effect_core_api.foundation.thread.IThreadV2
    public void h(Runnable runnable, long j) {
        ThreadPool.getInstance().delayTask(ThreadBiz.Effect, "ThreadV2#postDelayed", com.xunmeng.pinduoduo.effect.e_component.c.a.c.a(runnable, p("postDelayed", com.pushsdk.a.d, com.pushsdk.a.d)), j);
    }

    @Override // com.xunmeng.effect_core_api.foundation.thread.IThreadV2
    public void i(Runnable runnable) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Effect, "ThreadV2#addIoTask", com.xunmeng.pinduoduo.effect.e_component.c.a.c.a(runnable, p("addIoTask", com.pushsdk.a.d, com.pushsdk.a.d)));
    }

    @Override // com.xunmeng.effect_core_api.foundation.thread.IThreadV2
    public void j(IThreadV2.EffectThreadType effectThreadType, Runnable runnable) {
        ThreadPool.getInstance().obtainExecutor(q(effectThreadType)).execute(q(effectThreadType), com.pushsdk.a.d, com.xunmeng.pinduoduo.effect.e_component.c.a.c.a(runnable, p("executeTaskWithDefaultExecutor", com.pushsdk.a.d, com.pushsdk.a.d)));
    }

    @Override // com.xunmeng.effect_core_api.foundation.thread.IThreadV2
    public void k(IThreadV2.EffectThreadType effectThreadType, String str, Runnable runnable) {
        ThreadPool.getInstance().obtainExecutor(q(effectThreadType)).execute(q(effectThreadType), str, com.xunmeng.pinduoduo.effect.e_component.c.a.c.a(runnable, p("executeTaskWithDefaultExecutor", com.pushsdk.a.d, str)));
    }

    @Override // com.xunmeng.effect_core_api.foundation.thread.IThreadV2
    public Future<?> l(IThreadV2.EffectThreadType effectThreadType, String str, Runnable runnable) {
        return ThreadPool.getInstance().obtainExecutor(q(effectThreadType)).submit(q(effectThreadType), str, com.xunmeng.pinduoduo.effect.e_component.c.a.c.a(runnable, p("submitTaskToDefaultExecutor", "Future", str)));
    }

    @Override // com.xunmeng.effect_core_api.foundation.thread.IThreadV2
    public <T> Future<T> m(IThreadV2.EffectThreadType effectThreadType, String str, Callable<T> callable) {
        return ThreadPool.getInstance().obtainExecutor(q(effectThreadType)).submit(q(effectThreadType), str, com.xunmeng.pinduoduo.effect.e_component.c.a.b.a(callable, p("submitTaskToDefaultExecutor", "Future", str)));
    }

    @Override // com.xunmeng.effect_core_api.foundation.thread.IThreadV2
    public <T> Future<T> n(IThreadV2.EffectThreadType effectThreadType, Callable<T> callable) {
        return ThreadPool.getInstance().obtainExecutor(q(effectThreadType)).submit(q(effectThreadType), com.pushsdk.a.d, com.xunmeng.pinduoduo.effect.e_component.c.a.b.a(callable, p("submitTaskToDefaultExecutor", "Future", effectThreadType.name())));
    }

    @Override // com.xunmeng.effect_core_api.foundation.thread.IThreadV2
    public ScheduledFuture<?> o(IThreadV2.EffectThreadType effectThreadType, String str, Runnable runnable, long j) {
        return ThreadPool.getInstance().delayTask(q(effectThreadType), str, com.xunmeng.pinduoduo.effect.e_component.c.a.c.a(runnable, p("postDelay", "ScheduledFuture", str)), j);
    }
}
