package com.xunmeng.pinduoduo.threadpool;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.View;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.VideoShootType;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.entity.Coupon;
import com.xunmeng.pinduoduo.social.common.SocialConsts;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.l;
import com.xunmeng.pinduoduo.timeline.extension.utils.urlcompare.LangUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class p implements u {

    /* renamed from: a  reason: collision with root package name */
    private final j f22836a = new j(ThreadBiz.Reserved);
    private final j b = new j(ThreadBiz.Reserved);
    private final o c = new o(ThreadBiz.Reserved, 1, "Single");
    private final o d = new o(ThreadBiz.Reserved);
    private final Map<ThreadBiz, PddExecutor> e = new HashMap();
    private final Map<SubThreadBiz, PddExecutor> f = new HashMap();
    private final ConcurrentHashMap<SubThreadBiz, SmartExecutor> g = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<ThreadBiz, PddScheduledExecutor> h = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<SubThreadBiz, PddScheduledExecutor> i = new ConcurrentHashMap<>();
    private final Map<ThreadBiz, HandlerThread> j = new HashMap();
    private final Map<SubThreadBiz, HandlerThread> k = new HashMap();
    private final Map<ThreadBiz, Set<String>> l = new HashMap();
    private final Map<SubThreadBiz, Set<String>> m = new HashMap();
    private final Map<ThreadBiz, PddScheduledExecutor> n = new HashMap();
    private final Map<SubThreadBiz, PddScheduledExecutor> o = new HashMap();
    private final PddHandler p = new PddHandler(ThreadBiz.Reserved, Looper.getMainLooper());

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public void destroyBizHandlerThread(ThreadBiz threadBiz) {
        destroyBizHandlerThread(threadBiz, true);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public void destroySubBizHandlerThread(SubThreadBiz subThreadBiz) {
        destroySubBizHandlerThread(subThreadBiz, true);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public HandlerThread obtainBizHandlerThread(ThreadBiz threadBiz) {
        return obtainBizHandlerThread(threadBiz, true);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public synchronized PddExecutor obtainExecutor(ThreadBiz threadBiz) {
        j jVar;
        PddExecutor pddExecutor;
        if (this.e.containsKey(threadBiz) && com.xunmeng.pinduoduo.aop_defensor.l.h(this.e, threadBiz) != null && (pddExecutor = (PddExecutor) com.xunmeng.pinduoduo.aop_defensor.l.h(this.e, threadBiz)) != null) {
            return pddExecutor;
        }
        if (threadBiz == ThreadBiz.BS) {
            jVar = new j(threadBiz, null, 1, 1);
        } else if (threadBiz == ThreadBiz.Papm) {
            jVar = new j(threadBiz, null, 0, 16, new SynchronousQueue());
        } else {
            jVar = new j(threadBiz);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.e, threadBiz, jVar);
        return jVar;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public synchronized PddScheduledExecutor obtainScheduledExecutor(ThreadBiz threadBiz) {
        o oVar;
        PddScheduledExecutor pddScheduledExecutor;
        if (this.h.containsKey(threadBiz) && com.xunmeng.pinduoduo.aop_defensor.l.g(this.h, threadBiz) != null && (pddScheduledExecutor = (PddScheduledExecutor) com.xunmeng.pinduoduo.aop_defensor.l.g(this.h, threadBiz)) != null) {
            return pddScheduledExecutor;
        }
        if (threadBiz == ThreadBiz.Meco) {
            oVar = new o(threadBiz, Math.min(Runtime.getRuntime().availableProcessors() >> 1, 4), "ThreadFactory");
        } else {
            oVar = new o(threadBiz);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.J(this.h, threadBiz, oVar);
        return oVar;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public synchronized PddScheduledExecutor obtainSingleExecutor(ThreadBiz threadBiz) {
        PddScheduledExecutor pddScheduledExecutor;
        if (this.n.containsKey(threadBiz) && com.xunmeng.pinduoduo.aop_defensor.l.h(this.n, threadBiz) != null && (pddScheduledExecutor = (PddScheduledExecutor) com.xunmeng.pinduoduo.aop_defensor.l.h(this.n, threadBiz)) != null) {
            return pddScheduledExecutor;
        }
        o oVar = new o(threadBiz, 1);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, threadBiz, oVar);
        return oVar;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public HandlerThread obtainSubBizHandlerThread(SubThreadBiz subThreadBiz) {
        return obtainSubBizHandlerThread(subThreadBiz, true);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public synchronized PddExecutor obtainSubExecutor(SubThreadBiz subThreadBiz) {
        j jVar;
        j jVar2;
        PddExecutor pddExecutor;
        if (this.f.containsKey(subThreadBiz) && com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, subThreadBiz) != null && (pddExecutor = (PddExecutor) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, subThreadBiz)) != null) {
            return pddExecutor;
        }
        if (subThreadBiz != SubThreadBiz.Base && subThreadBiz != SubThreadBiz.Face && subThreadBiz != SubThreadBiz.Segment && subThreadBiz != SubThreadBiz.Gesture && subThreadBiz != SubThreadBiz.PhotoTag && subThreadBiz != SubThreadBiz.FaceSwap && subThreadBiz != SubThreadBiz.SegmentHead && subThreadBiz != SubThreadBiz.StartUpSingle && subThreadBiz != SubThreadBiz.InitMeco && subThreadBiz != SubThreadBiz.ChatSyncTask && subThreadBiz != SubThreadBiz.ChatMSQueue && subThreadBiz != SubThreadBiz.Au && subThreadBiz != SubThreadBiz.LiveAPM && subThreadBiz != SubThreadBiz.MarketPush && subThreadBiz != SubThreadBiz.PxqCommon && subThreadBiz != SubThreadBiz.MooreCommon && subThreadBiz != SubThreadBiz.EffectDownload && subThreadBiz != SubThreadBiz.IPCInvokerBindService && subThreadBiz != SubThreadBiz.JsApiWorker && subThreadBiz != SubThreadBiz.EffectNativeMonitor && subThreadBiz != SubThreadBiz.SegmentBody) {
            if (subThreadBiz != SubThreadBiz.IrisCall && subThreadBiz != SubThreadBiz.IrisChain && subThreadBiz != SubThreadBiz.IrisDispatcher && subThreadBiz != SubThreadBiz.IrisMultiPointOutputStream) {
                if (subThreadBiz == SubThreadBiz.HybridCallNative) {
                    jVar = new j(subThreadBiz.getParent(), subThreadBiz, 1, 1);
                } else if (subThreadBiz == SubThreadBiz.MecoDexOptimizer) {
                    jVar = new j(subThreadBiz.getParent(), subThreadBiz, 1, 1, new LinkedBlockingQueue());
                } else if (subThreadBiz == SubThreadBiz.FloatWindow) {
                    jVar = new j(subThreadBiz.getParent(), subThreadBiz, 1, 1, new LinkedBlockingQueue());
                } else {
                    if (subThreadBiz != SubThreadBiz.VitaManager && subThreadBiz != SubThreadBiz.VitaFetcher && subThreadBiz != SubThreadBiz.MangoFetcher) {
                        if (subThreadBiz == SubThreadBiz.GalerieUpload) {
                            jVar = new j(subThreadBiz.getParent(), subThreadBiz, 10, 10, 30L, new LinkedBlockingQueue());
                        } else if (subThreadBiz == SubThreadBiz.PlayerSdk) {
                            jVar = new j(subThreadBiz.getParent(), subThreadBiz, 3, 3, 30L, new LinkedBlockingQueue());
                        } else if (subThreadBiz == SubThreadBiz.GaleriePartTask) {
                            jVar = new j(subThreadBiz.getParent(), subThreadBiz, 6, 6, 30L, new LinkedBlockingQueue());
                        } else {
                            if (subThreadBiz != SubThreadBiz.PlayerRelease && subThreadBiz != SubThreadBiz.Test) {
                                if (subThreadBiz == SubThreadBiz.PapmWorker) {
                                    jVar = new j(subThreadBiz.getParent(), subThreadBiz, 16, 16, 30L, new LinkedBlockingQueue());
                                } else {
                                    if (subThreadBiz != SubThreadBiz.IPCInvokerC && subThreadBiz != SubThreadBiz.IPCInvokerS) {
                                        jVar = new j(subThreadBiz.getParent(), subThreadBiz, 1, 1);
                                    }
                                    jVar2 = new j(subThreadBiz.getParent(), subThreadBiz, 1, 1, new LinkedBlockingQueue());
                                    jVar = jVar2;
                                }
                            }
                            jVar = new j(subThreadBiz.getParent(), subThreadBiz, 8, 8, 30L, new LinkedBlockingQueue());
                        }
                    }
                    jVar2 = new j(subThreadBiz.getParent(), subThreadBiz, 1, 1, new LinkedBlockingQueue());
                    jVar = jVar2;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, subThreadBiz, jVar);
                return jVar;
            }
            jVar2 = new j(subThreadBiz.getParent(), subThreadBiz, 0, Integer.MAX_VALUE, new SynchronousQueue());
            jVar = jVar2;
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, subThreadBiz, jVar);
            return jVar;
        }
        jVar = new j(subThreadBiz.getParent(), subThreadBiz, 1, 1);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, subThreadBiz, jVar);
        return jVar;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public synchronized PddScheduledExecutor obtainSubScheduledExecutor(SubThreadBiz subThreadBiz) {
        PddScheduledExecutor pddScheduledExecutor;
        if (this.i.containsKey(subThreadBiz) && com.xunmeng.pinduoduo.aop_defensor.l.g(this.i, subThreadBiz) != null && (pddScheduledExecutor = (PddScheduledExecutor) com.xunmeng.pinduoduo.aop_defensor.l.g(this.i, subThreadBiz)) != null) {
            return pddScheduledExecutor;
        }
        o oVar = new o(subThreadBiz.getParent(), subThreadBiz, 1, subThreadBiz.getName());
        com.xunmeng.pinduoduo.aop_defensor.l.J(this.i, subThreadBiz, oVar);
        return oVar;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public synchronized PddScheduledExecutor obtainSubSingleExecutor(SubThreadBiz subThreadBiz) {
        PddScheduledExecutor pddScheduledExecutor;
        if (this.o.containsKey(subThreadBiz) && com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, subThreadBiz) != null && (pddScheduledExecutor = (PddScheduledExecutor) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, subThreadBiz)) != null) {
            return pddScheduledExecutor;
        }
        o oVar = new o(subThreadBiz.getParent(), subThreadBiz, 1);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.o, subThreadBiz, oVar);
        return oVar;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public ScheduledFuture<?> periodTask(ThreadBiz threadBiz, String str, Runnable runnable, long j, long j2) {
        return this.d.scheduleWithFixedDelay(threadBiz, str, runnable, j, j2, TimeUnit.MILLISECONDS);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public ScheduledFuture<?> scheduleWithFixedDelay(ThreadBiz threadBiz, String str, Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.d.scheduleWithFixedDelay(threadBiz, str, runnable, j, j2, timeUnit);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.threadpool.p$6  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass6 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f22842a;

        static {
            int[] iArr = new int[SubThreadBiz.valuesCustom().length];
            f22842a = iArr;
            try {
                iArr[SubThreadBiz.InitMeco.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22842a[SubThreadBiz.ChatSyncTask.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22842a[SubThreadBiz.ChatMSQueue.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22842a[SubThreadBiz.Au.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f22842a[SubThreadBiz.LiveAPM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f22842a[SubThreadBiz.MarketPush.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f22842a[SubThreadBiz.PxqCommon.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f22842a[SubThreadBiz.StartUpSingle.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f22842a[SubThreadBiz.JsApiWorker.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f22842a[SubThreadBiz.EffectDownload.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f22842a[SubThreadBiz.IPCInvokerBindService.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f22842a[SubThreadBiz.EffectNativeMonitor.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f22842a[SubThreadBiz.FloatWindow.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f22842a[SubThreadBiz.MooreCommon.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f22842a[SubThreadBiz.LivePref.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f22842a[SubThreadBiz.Base.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f22842a[SubThreadBiz.Face.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f22842a[SubThreadBiz.Segment.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f22842a[SubThreadBiz.Gesture.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f22842a[SubThreadBiz.PhotoTag.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f22842a[SubThreadBiz.FaceSwap.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f22842a[SubThreadBiz.SegmentHead.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f22842a[SubThreadBiz.CsPush.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f22842a[SubThreadBiz.SegmentBody.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f22842a[SubThreadBiz.VitaManager.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f22842a[SubThreadBiz.VitaFetcher.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f22842a[SubThreadBiz.MangoFetcher.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f22842a[SubThreadBiz.MecoDexOptimizer.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f22842a[SubThreadBiz.AudioPlay.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f22842a[SubThreadBiz.LivePushHeartbeat.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f22842a[SubThreadBiz.LivePushHWEncoder.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f22842a[SubThreadBiz.LivePushSoftEncoder.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f22842a[SubThreadBiz.AutoCleaner.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f22842a[SubThreadBiz.ChatMSQPrepare.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f22842a[SubThreadBiz.SKIN.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f22842a[SubThreadBiz.PlayerPreloader.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f22842a[SubThreadBiz.MecoCompUpdate.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f22842a[SubThreadBiz.VitaFsOperation.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f22842a[SubThreadBiz.AlmightySingleEvent.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f22842a[SubThreadBiz.DynamicWP.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f22842a[SubThreadBiz.LegoLoad.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f22842a[SubThreadBiz.ImageDiskCache.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f22842a[SubThreadBiz.PlayerSdk.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f22842a[SubThreadBiz.IPCInvokerC.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f22842a[SubThreadBiz.IPCInvokerS.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f22842a[SubThreadBiz.BaseMediaEncoder.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f22842a[SubThreadBiz.RecoderGLRender.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f22842a[SubThreadBiz.MediaCodecAudioEncoder.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f22842a[SubThreadBiz.MediaAudioEncoder.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f22842a[SubThreadBiz.GLTextureView.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f22842a[SubThreadBiz.SystemAudioCapture.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f22842a[SubThreadBiz.ImageQualityDetector.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f22842a[SubThreadBiz.LivePushEncoderGLRender.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f22842a[SubThreadBiz.GaleriePartTask.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f22842a[SubThreadBiz.Test.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f22842a[SubThreadBiz.ImageLocalDns.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f22842a[SubThreadBiz.PlayerRelease.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f22842a[SubThreadBiz.IrisCall.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f22842a[SubThreadBiz.IrisChain.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f22842a[SubThreadBiz.IrisDispatcher.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f22842a[SubThreadBiz.IrisMultiPointOutputStream.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f22842a[SubThreadBiz.GalerieUpload.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f22842a[SubThreadBiz.ImageSource.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f22842a[SubThreadBiz.PapmWorker.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f22842a[SubThreadBiz.NetBase.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public void computeTask(ThreadBiz threadBiz, String str, Runnable runnable) {
        this.b.execute(threadBiz, str, runnable);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public HandlerThread createSubBizHandlerThread(SubThreadBiz subThreadBiz) {
        HandlerThread handlerThread = new HandlerThread(subThreadBiz.getParent().name() + "#" + subThreadBiz.name());
        handlerThread.start();
        return handlerThread;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public Thread createSubBizThread(SubThreadBiz subThreadBiz, Runnable runnable) {
        Thread thread = new Thread(runnable, subThreadBiz.getParent().name() + "#" + subThreadBiz.name());
        thread.start();
        return thread;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public Thread createSubBizThread(SubThreadBiz subThreadBiz, Runnable runnable, boolean z) {
        Thread thread = new Thread(runnable, subThreadBiz.getParent().name() + "#" + subThreadBiz.name());
        if (z) {
            thread.start();
        }
        return thread;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public <V> Future<V> delayTask(ThreadBiz threadBiz, String str, Callable<V> callable, long j) {
        return this.d.scheduleTask(threadBiz, str, callable, j, TimeUnit.MILLISECONDS);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public ScheduledFuture<?> delayTask(ThreadBiz threadBiz, String str, Runnable runnable, long j) {
        return this.d.scheduleTask(threadBiz, str, runnable, j, TimeUnit.MILLISECONDS);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public void destroyBizHandlerThread(ThreadBiz threadBiz, String str) {
        synchronized (this.j) {
            Set set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(this.l, threadBiz);
            if (set != null) {
                set.remove(str);
            }
            if (set == null || set.size() == 0) {
                destroyBizHandlerThread(threadBiz);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public void destroyBizHandlerThread(ThreadBiz threadBiz, boolean z) {
        synchronized (this.j) {
            HandlerThread remove = this.j.remove(threadBiz);
            if (remove != null && z) {
                remove.quit();
            }
            this.l.remove(threadBiz);
        }
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public void destroySubBizHandlerThread(SubThreadBiz subThreadBiz, String str) {
        synchronized (this.k) {
            Set set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(this.m, subThreadBiz);
            if (set != null) {
                set.remove(str);
            }
            if (set == null || set.size() == 0) {
                HandlerThread remove = this.k.remove(subThreadBiz);
                if (remove != null) {
                    remove.quit();
                }
                this.m.remove(subThreadBiz);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public void destroySubBizHandlerThread(SubThreadBiz subThreadBiz, boolean z) {
        synchronized (this.k) {
            HandlerThread remove = this.k.remove(subThreadBiz);
            if (remove != null && z) {
                remove.quit();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public bc endTrackTasks(TrackScenerio trackScenerio) {
        return new bc(new HashMap(), false);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler getMainHandler(ThreadBiz threadBiz) {
        PddHandler pddHandler = (PddHandler) com.xunmeng.pinduoduo.aop_defensor.l.g(l.b, threadBiz);
        if (pddHandler == null) {
            l.b.putIfAbsent(threadBiz, new PddHandler(threadBiz, Looper.getMainLooper()));
            return (PddHandler) com.xunmeng.pinduoduo.aop_defensor.l.g(l.b, threadBiz);
        }
        return pddHandler;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public Handler getMainHandler2(ThreadBiz threadBiz) {
        Handler handler = (Handler) com.xunmeng.pinduoduo.aop_defensor.l.g(l.d, threadBiz);
        if (handler == null) {
            l.d.putIfAbsent(threadBiz, new Handler(Looper.getMainLooper()));
            return (Handler) com.xunmeng.pinduoduo.aop_defensor.l.g(l.d, threadBiz);
        }
        return handler;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public SmartExecutor getSmartExecutor(SubThreadBiz subThreadBiz) {
        j jVar;
        SmartExecutor smartExecutor = (SmartExecutor) com.xunmeng.pinduoduo.aop_defensor.l.g(this.g, subThreadBiz);
        if (smartExecutor == null) {
            switch (com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass6.f22842a, subThreadBiz.ordinal())) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                case VideoShootType.VideoRecordMealByLego /* 23 */:
                case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                case 25:
                case 26:
                case ImageAction.TYPE_SERVICE_PROGRESS /* 27 */:
                case 28:
                case 29:
                case SocialConsts.IUgcType.MOOD /* 30 */:
                case 31:
                case TDnsSourceType.kDSourceWhite /* 32 */:
                case 33:
                case 34:
                case 35:
                case Coupon.MALL_LIKE_COUPON /* 36 */:
                case LangUtils.HASH_OFFSET /* 37 */:
                case 38:
                case 39:
                case 40:
                case 41:
                    jVar = new j(subThreadBiz.getParent(), subThreadBiz, 1, 1);
                    break;
                case 42:
                    jVar = new j(subThreadBiz.getParent(), subThreadBiz, 2, 2);
                    break;
                case 43:
                case 44:
                case 45:
                    jVar = new j(subThreadBiz.getParent(), subThreadBiz, 3, 3);
                    break;
                case 46:
                case 47:
                case 48:
                case 49:
                case 50:
                case 51:
                case 52:
                case 53:
                    jVar = new j(subThreadBiz.getParent(), subThreadBiz, 5, 5);
                    break;
                case 54:
                    jVar = new j(subThreadBiz.getParent(), subThreadBiz, 6, 6);
                    break;
                case SocialConsts.IUgcType.TOPIC /* 55 */:
                case 56:
                case 57:
                    jVar = new j(subThreadBiz.getParent(), subThreadBiz, 8, 8);
                    break;
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                    jVar = new j(subThreadBiz.getParent(), subThreadBiz, 10, 10);
                    break;
                case 63:
                    jVar = new j(subThreadBiz.getParent(), subThreadBiz, 12, 12);
                    break;
                case TDnsSourceType.kDSourceGwOffline /* 64 */:
                    jVar = new j(subThreadBiz.getParent(), subThreadBiz, 16, 16);
                    break;
                case 65:
                    jVar = new j(subThreadBiz.getParent(), subThreadBiz, 0, Integer.MAX_VALUE);
                    break;
                default:
                    if (aw.f22816a) {
                        jVar = new j(subThreadBiz.getParent(), subThreadBiz, 1, 1);
                        break;
                    } else {
                        throw new IllegalArgumentException(subThreadBiz.name() + " is not registered for obtainSubExecutor.");
                    }
            }
            this.g.putIfAbsent(subThreadBiz, jVar);
            return (SmartExecutor) com.xunmeng.pinduoduo.aop_defensor.l.g(this.g, subThreadBiz);
        }
        return smartExecutor;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public HandlerThread getSubBizHandlerThread(SubThreadBiz subThreadBiz, String str) {
        HandlerThread handlerThread;
        synchronized (this.k) {
            handlerThread = (HandlerThread) com.xunmeng.pinduoduo.aop_defensor.l.h(this.k, subThreadBiz);
            if (handlerThread == null) {
                handlerThread = new HandlerThread(subThreadBiz.getParent().name() + "#" + subThreadBiz.name());
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.k, subThreadBiz, handlerThread);
                handlerThread.start();
            }
            Set set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(this.m, subThreadBiz);
            if (set == null) {
                set = new HashSet();
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.m, subThreadBiz, set);
            }
            set.add(str);
        }
        return handlerThread;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public List<ay> getThreadPoolStats() {
        return new ArrayList();
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler getWorkerHandler(ThreadBiz threadBiz) {
        PddHandler pddHandler = (PddHandler) com.xunmeng.pinduoduo.aop_defensor.l.g(l.f22830a, threadBiz);
        if (pddHandler == null) {
            l.f22830a.putIfAbsent(threadBiz, new PddHandler(threadBiz, l.a.f22831a));
            return (PddHandler) com.xunmeng.pinduoduo.aop_defensor.l.g(l.f22830a, threadBiz);
        }
        return pddHandler;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public Handler getWorkerHandler2(ThreadBiz threadBiz) {
        Handler handler = (Handler) com.xunmeng.pinduoduo.aop_defensor.l.g(l.c, threadBiz);
        if (handler == null) {
            l.c.putIfAbsent(threadBiz, new Handler(l.a.f22831a));
            return (Handler) com.xunmeng.pinduoduo.aop_defensor.l.g(l.c, threadBiz);
        }
        return handler;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public void ioTask(ThreadBiz threadBiz, String str, Runnable runnable) {
        this.f22836a.execute(threadBiz, str, runnable);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public void ioTaskDelay(final ThreadBiz threadBiz, final String str, final Runnable runnable, long j) {
        o oVar = this.c;
        ThreadBiz threadBiz2 = ThreadBiz.Reserved;
        oVar.scheduleTask(threadBiz2, "ioDelay_" + str, new Runnable() { // from class: com.xunmeng.pinduoduo.threadpool.p.1
            @Override // java.lang.Runnable
            public void run() {
                p.this.ioTask(threadBiz, str, runnable);
            }
        }, j, TimeUnit.MILLISECONDS);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public PddHandler newHandler(ThreadBiz threadBiz, Looper looper) {
        return new PddHandler(threadBiz, looper);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newHandler(ThreadBiz threadBiz, Looper looper, PddHandler.b bVar) {
        return new PddHandler(threadBiz, looper, bVar);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newHandler(ThreadBiz threadBiz, Looper looper, PddHandler.b bVar, boolean z) {
        return new PddHandler(threadBiz, looper, bVar, z);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newHandler(ThreadBiz threadBiz, Looper looper, PddHandler.e eVar) {
        return new PddHandler(threadBiz, looper, eVar);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newHandler(ThreadBiz threadBiz, Looper looper, PddHandler.e eVar, boolean z) {
        return new PddHandler(threadBiz, looper, eVar, z);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newHandler(ThreadBiz threadBiz, Looper looper, boolean z) {
        return new PddHandler(threadBiz, looper, z);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public Handler newHandler2(ThreadBiz threadBiz, Looper looper, String str) {
        return new Handler(looper);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public Handler newHandler2(ThreadBiz threadBiz, Looper looper, String str, Handler.Callback callback) {
        return new Handler(looper, callback);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newMainHandler(ThreadBiz threadBiz) {
        return new PddHandler(threadBiz, Looper.getMainLooper());
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newMainHandler(ThreadBiz threadBiz, PddHandler.b bVar) {
        return new PddHandler(threadBiz, Looper.getMainLooper(), bVar);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newMainHandler(ThreadBiz threadBiz, PddHandler.b bVar, boolean z) {
        return new PddHandler(threadBiz, Looper.getMainLooper(), bVar, z);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newMainHandler(ThreadBiz threadBiz, PddHandler.e eVar) {
        return new PddHandler(threadBiz, Looper.getMainLooper(), eVar);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newMainHandler(ThreadBiz threadBiz, PddHandler.e eVar, boolean z) {
        return new PddHandler(threadBiz, Looper.getMainLooper(), eVar, z);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newMainHandler(ThreadBiz threadBiz, boolean z) {
        return new PddHandler(threadBiz, Looper.getMainLooper(), z);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public Handler newMainHandler2(ThreadBiz threadBiz, String str) {
        return new Handler(Looper.getMainLooper());
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newWorkerHandler(ThreadBiz threadBiz) {
        return new PddHandler(threadBiz, l.a.f22831a);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newWorkerHandler(ThreadBiz threadBiz, PddHandler.b bVar) {
        return new PddHandler(threadBiz, l.a.f22831a, bVar);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newWorkerHandler(ThreadBiz threadBiz, PddHandler.b bVar, boolean z) {
        return new PddHandler(threadBiz, l.a.f22831a, bVar, z);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newWorkerHandler(ThreadBiz threadBiz, PddHandler.e eVar) {
        return new PddHandler(threadBiz, l.a.f22831a, eVar);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newWorkerHandler(ThreadBiz threadBiz, PddHandler.e eVar, boolean z) {
        return new PddHandler(threadBiz, l.a.f22831a, eVar, z);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddHandler newWorkerHandler(ThreadBiz threadBiz, boolean z) {
        return new PddHandler(threadBiz, l.a.f22831a, z);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public Handler newWorkerHandler2(ThreadBiz threadBiz, String str) {
        return new Handler(l.a.f22831a);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public HandlerThread obtainBizHandlerThread(ThreadBiz threadBiz, String str) {
        HandlerThread handlerThread;
        synchronized (this.j) {
            handlerThread = (HandlerThread) com.xunmeng.pinduoduo.aop_defensor.l.h(this.j, threadBiz);
            if (handlerThread == null) {
                handlerThread = new HandlerThread(threadBiz.name());
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.j, threadBiz, handlerThread);
                handlerThread.start();
            }
            Set set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(this.l, threadBiz);
            if (set == null) {
                set = new HashSet();
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.l, threadBiz, set);
            }
            set.add(str);
        }
        return handlerThread;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public HandlerThread obtainBizHandlerThread(ThreadBiz threadBiz, boolean z) {
        HandlerThread handlerThread;
        synchronized (this.j) {
            handlerThread = (HandlerThread) com.xunmeng.pinduoduo.aop_defensor.l.h(this.j, threadBiz);
            if (handlerThread == null) {
                handlerThread = new HandlerThread(threadBiz.name());
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.j, threadBiz, handlerThread);
                if (z) {
                    handlerThread.start();
                }
            }
        }
        return handlerThread;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public HandlerThread obtainSubBizHandlerThread(SubThreadBiz subThreadBiz, boolean z) {
        HandlerThread handlerThread;
        synchronized (this.k) {
            handlerThread = (HandlerThread) com.xunmeng.pinduoduo.aop_defensor.l.h(this.k, subThreadBiz);
            if (handlerThread == null) {
                handlerThread = new HandlerThread(subThreadBiz.getParent().name() + "#" + subThreadBiz.name());
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.k, subThreadBiz, handlerThread);
                if (z) {
                    handlerThread.start();
                }
            }
        }
        return handlerThread;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public an postDelayTaskWithView(View view, ThreadBiz threadBiz, String str, final Runnable runnable, long j) {
        an anVar = new an() { // from class: com.xunmeng.pinduoduo.threadpool.p.3
            @Override // java.lang.Runnable
            public void run() {
                runnable.run();
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public String getSubName() {
                return ao.a(this);
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public boolean isNoLog() {
                return ao.b(this);
            }
        };
        view.postDelayed(anVar, j);
        return anVar;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public an postOnAnimationDelayedWithView(View view, ThreadBiz threadBiz, String str, final Runnable runnable, long j) {
        an anVar = new an() { // from class: com.xunmeng.pinduoduo.threadpool.p.5
            @Override // java.lang.Runnable
            public void run() {
                runnable.run();
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public String getSubName() {
                return ao.a(this);
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public boolean isNoLog() {
                return ao.b(this);
            }
        };
        view.postOnAnimationDelayed(anVar, j);
        return anVar;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public an postOnAnimationWithView(View view, ThreadBiz threadBiz, String str, final Runnable runnable) {
        an anVar = new an() { // from class: com.xunmeng.pinduoduo.threadpool.p.4
            @Override // java.lang.Runnable
            public void run() {
                runnable.run();
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public String getSubName() {
                return ao.a(this);
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public boolean isNoLog() {
                return ao.b(this);
            }
        };
        view.postOnAnimation(anVar);
        return anVar;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public an postTaskWithView(View view, ThreadBiz threadBiz, String str, final Runnable runnable) {
        an anVar = new an() { // from class: com.xunmeng.pinduoduo.threadpool.p.2
            @Override // java.lang.Runnable
            public void run() {
                runnable.run();
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public String getSubName() {
                return ao.a(this);
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public boolean isNoLog() {
                return ao.b(this);
            }
        };
        view.post(anVar);
        return anVar;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public void removeUiTask(Runnable runnable) {
        this.p.removeCallbacks(runnable);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public <V> Future<V> scheduleTask(ThreadBiz threadBiz, String str, Callable<V> callable, long j, TimeUnit timeUnit) {
        return this.d.scheduleTask(threadBiz, str, callable, j, timeUnit);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public ScheduledFuture<?> scheduleTask(ThreadBiz threadBiz, String str, Runnable runnable, long j, TimeUnit timeUnit) {
        return this.d.scheduleTask(threadBiz, str, runnable, j, timeUnit);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public void singleTask(ThreadBiz threadBiz, String str, Runnable runnable) {
        this.c.execute(threadBiz, str, runnable);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public Queue<at> stopTracks(TrackScenerio trackScenerio) {
        return new LinkedList();
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public void uiTask(ThreadBiz threadBiz, String str, Runnable runnable) {
        this.p.post(str, runnable);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public void uiTaskDelay(ThreadBiz threadBiz, String str, Runnable runnable, long j) {
        this.p.postDelayed(str, runnable, j);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public void addMainIdleHandler(MainIdleTask mainIdleTask) {
        Looper.myQueue().addIdleHandler(mainIdleTask);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public void addMainIdleHandler(MainIdleTask mainIdleTask, long j) {
        Looper.myQueue().addIdleHandler(mainIdleTask);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public c consumeBadCaseRecord() {
        return v.b(this);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public ba getCurrentThreadTask(long j) {
        return v.a(this, j);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public ThreadFactory obtainThreadFactory(ThreadBiz threadBiz, String str) {
        return Executors.defaultThreadFactory();
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public boolean removeCallbacksWithView(View view, an anVar) {
        return view.removeCallbacks(anVar);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public void removeMainIdleHandler(MainIdleTask mainIdleTask) {
        Looper.myQueue().removeIdleHandler(mainIdleTask);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public void runNonBlockTask(SubThreadBiz subThreadBiz, String str, Runnable runnable, boolean z) {
        getSmartExecutor(subThreadBiz).execute(str, runnable);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public void uiTaskWithView(View view, ThreadBiz threadBiz, String str, Runnable runnable) {
        view.post(runnable);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public PddExecutor getComputeExecutor() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public PddExecutor getIoExecutor() {
        return this.f22836a;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public PddScheduledExecutor getScheduledExecutor() {
        return this.d;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddExecutor obtainComputeExecutor() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddExecutor obtainIoExecutor() {
        return this.f22836a;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddScheduledExecutor obtainScheduledExecutor() {
        return this.d;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    @Deprecated
    public PddScheduledExecutor obtainSingleExecutor() {
        return this.c;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public void uiTaskDelayWithView(View view, ThreadBiz threadBiz, String str, Runnable runnable, long j) {
        view.postDelayed(runnable, j);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.u
    public void beginTrackTasks(TrackScenerio trackScenerio) {
    }
}
