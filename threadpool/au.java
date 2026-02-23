package com.xunmeng.pinduoduo.threadpool;

import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class au {
    private final av g = new av(TrackScenerio.Scenerio_Startup, VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS);
    private final av h = new av(TrackScenerio.Scenerio_Power, VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS);
    private final av i = new av(TrackScenerio.Scenerio_Global, VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS);
    private final av j = new av(TrackScenerio.Scenerio_Concurrency, VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS);

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static final au f22813a = new au();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.threadpool.au$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f22812a;

        static {
            int[] iArr = new int[TrackScenerio.values().length];
            f22812a = iArr;
            try {
                iArr[TrackScenerio.Scenerio_Startup.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22812a[TrackScenerio.Scenerio_Power.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22812a[TrackScenerio.Scenerio_Global.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22812a[TrackScenerio.Scenerio_Concurrency.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static boolean a(ThreadType threadType) {
        if (av.f22814a[threadType.ordinal()] > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(TrackScenerio trackScenerio) {
        int i = AnonymousClass1.f22812a[trackScenerio.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.j.b();
                        return;
                    }
                    return;
                }
                this.i.b();
                return;
            }
            this.h.b();
            return;
        }
        this.g.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bc d(TrackScenerio trackScenerio) {
        int i = AnonymousClass1.f22812a[trackScenerio.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return new bc(new HashMap(), false);
                    }
                    return this.j.c();
                }
                return this.i.c();
            }
            return this.h.c();
        }
        return this.g.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Queue<at> e(TrackScenerio trackScenerio) {
        int i = AnonymousClass1.f22812a[trackScenerio.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return new LinkedList();
                    }
                    return this.j.d();
                }
                return this.i.d();
            }
            return this.h.d();
        }
        return this.g.d();
    }

    public void f(at atVar) {
        this.g.e(atVar);
        this.h.e(atVar);
        this.i.e(atVar);
        this.j.e(atVar);
    }

    public static au b() {
        return a.f22813a;
    }
}
