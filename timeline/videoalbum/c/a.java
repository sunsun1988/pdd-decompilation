package com.xunmeng.pinduoduo.timeline.videoalbum.c;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.algorithm.detect_source.IPhotoTagEngine;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.effect.aipin_wrapper.core.AipinAiMode;
import com.xunmeng.effect.aipin_wrapper.core.AipinDefinition;
import com.xunmeng.effect.aipin_wrapper.core.EngineInitParam;
import com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback;
import com.xunmeng.effect.aipin_wrapper.photo_tag.PhotoTagEngineOutput;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;
import com.xunmeng.pinduoduo.social.common.util.MarmotErrorEvent;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.constant.timelinealbum.ClassifyBizType;
import com.xunmeng.pinduoduo.timeline.extension.constant.timelinealbum.ClassifyMode;
import com.xunmeng.pinduoduo.timeline.extension.constant.timelinealbum.vo.PhotoClassifyResult;
import com.xunmeng.pinduoduo.timeline.extension.entity.AlbumMediaInfo;
import com.xunmeng.pinduoduo.timeline.videoalbum.c.a;
import com.xunmeng.pinduoduo.timeline.videoalbum.vo.Process;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static volatile a x;
    private Integer E;
    private final AtomicBoolean z = new AtomicBoolean(false);

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f24937a = new AtomicBoolean(false);
    private final AtomicBoolean A = new AtomicBoolean(false);
    public final com.xunmeng.pinduoduo.timeline.videoalbum.c.a.a c = new com.xunmeng.pinduoduo.timeline.videoalbum.c.a.a("INSTANT_TASK");
    private final Object C = new Object();
    private volatile IPhotoTagEngine D = null;
    private final boolean B = com.xunmeng.pinduoduo.timeline.videoalbum.b.b.a();
    public final boolean b = com.xunmeng.pinduoduo.timeline.videoalbum.b.b.d();
    private final List<String> y = com.xunmeng.pinduoduo.timeline.videoalbum.b.c.b();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.videoalbum.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface InterfaceC0918a {
        void a(List<PhotoClassifyResult> list);
    }

    private void F(final ClassifyMode classifyMode, final ClassifyBizType classifyBizType, final List<AlbumMediaInfo> list, final InterfaceC0918a interfaceC0918a) {
        final ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
        if (list.isEmpty()) {
            PLog.logI("PhotoClassifyDetectorManager", "classifyPhoto: albumMediaInfoList size = " + com.xunmeng.pinduoduo.aop_defensor.l.u(list), "0");
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
                arrayList.add(PhotoClassifyResult.newInstance().setEmptyTagReason("stop_classify"));
            }
            i(-1, false, interfaceC0918a, arrayList);
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.y);
        while (V.hasNext()) {
            if (TextUtils.equals((String) V.next(), classifyBizType.getName())) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075py", "0");
                for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i2++) {
                    arrayList.add(PhotoClassifyResult.newInstance().setEmptyTagReason("black_biz_type"));
                }
                i(-1, false, interfaceC0918a, arrayList);
                return;
            }
        }
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(J()).h(j.f24945a).j(false));
        if (classifyMode == ClassifyMode.FAST_FAIL_MODE && !g) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075pW", "0");
            for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i3++) {
                arrayList.add(PhotoClassifyResult.newInstance().setEmptyTagReason("fast_fail_mode"));
            }
            i(-1, false, interfaceC0918a, arrayList);
            j(classifyBizType);
            return;
        }
        this.z.set(true);
        this.f24937a.set(false);
        final int identityHashCode = System.identityHashCode(new Object());
        PLog.logI("PhotoClassifyDetectorManager", "classifyPhoto: callbackKey = " + identityHashCode, "0");
        final IAipinInitAndWaitCallback iAipinInitAndWaitCallback = new IAipinInitAndWaitCallback() { // from class: com.xunmeng.pinduoduo.timeline.videoalbum.c.a.1
            @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
            public void initFailed(int i4) {
                PLog.logI("PhotoClassifyDetectorManager", "initFailed iAipinInitAndWaitCallback: code =  " + i4 + ", threadId = " + Thread.currentThread(), "0");
                a.this.c.d(Process.END, "fail");
                a.this.c.e(i4);
                if (com.xunmeng.pinduoduo.timeline.videoalbum.b.b.f()) {
                    ThreadPool threadPool = ThreadPool.getInstance();
                    ThreadBiz threadBiz = ThreadBiz.PXQ;
                    com.xunmeng.pinduoduo.timeline.videoalbum.c.a.a aVar = a.this.c;
                    aVar.getClass();
                    threadPool.ioTask(threadBiz, "PhotoClassifyDetectorManager#initFailed", q.a(aVar));
                } else {
                    a.this.c.g();
                }
                for (int i5 = 0; i5 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i5++) {
                    arrayList.add(PhotoClassifyResult.newInstance().setEmptyTagReason("sdk_init_fail"));
                }
                a.this.i(identityHashCode, true, interfaceC0918a, arrayList);
            }

            @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
            public void initSuccess() {
                PLog.logI("PhotoClassifyDetectorManager", "classifyPhoto iAipinInitAndWaitCallback: initSuccess, callbackKey = " + identityHashCode + ", threadId = " + Thread.currentThread(), "0");
                a.this.c.d(Process.END, "success");
                a.this.h(identityHashCode, classifyBizType, list, arrayList, interfaceC0918a);
            }

            @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
            public void onDownload() {
                PLog.logI("PhotoClassifyDetectorManager", "classifyPhoto iAipinInitAndWaitCallback: onDownload, threadId = " + Thread.currentThread(), "0");
                if (a.this.b && classifyMode == ClassifyMode.FAST_FAIL_MODE) {
                    PLog.logI("PhotoClassifyDetectorManager", "classifyPhoto onDownload: classifyMode is FastFail, so quick callback, callbackKey = " + identityHashCode, "0");
                    for (int i4 = 0; i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i4++) {
                        arrayList.add(PhotoClassifyResult.newInstance().setEmptyTagReason("fast_fail_mode_and_download"));
                    }
                    a.this.i(identityHashCode, true, interfaceC0918a, arrayList);
                    a.this.f24937a.set(true);
                }
            }
        };
        PLog.logI("PhotoClassifyDetectorManager", "classifyPhoto: start detect photo, iAipinInitAndWaitCallback hashCode = @" + com.xunmeng.pinduoduo.aop_defensor.l.q(iAipinInitAndWaitCallback) + ", threadId = " + Thread.currentThread(), "0");
        this.c.a();
        this.c.d(Process.START, "init");
        final EngineInitParam build = EngineInitParam.Builder.builder().setAlgoType(4).setModelId(AipinDefinition.PhotoTagModelLibrary.DEFAULT_ID).setRunningMode(AipinAiMode.REALTIME).setBiztype(I(classifyBizType)).build();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(J()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(identityHashCode, build, iAipinInitAndWaitCallback) { // from class: com.xunmeng.pinduoduo.timeline.videoalbum.c.k
            private final int b;
            private final EngineInitParam c;
            private final IAipinInitAndWaitCallback d;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((IPhotoTagEngine) obj).initAndWait(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = identityHashCode;
                this.c = build;
                this.d = iAipinInitAndWaitCallback;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.videoalbum.c.a$3  reason: invalid class name */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f24940a;

        static {
            int[] iArr = new int[ClassifyBizType.values().length];
            f24940a = iArr;
            try {
                iArr[ClassifyBizType.COMMENT_BIZ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24940a[ClassifyBizType.LIVE_BIZ.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private List<String> G(PhotoTagEngineOutput photoTagEngineOutput) {
        PLog.logI("PhotoClassifyDetectorManager", "getPhotoClassifyTags: photoTagEngineOutput = " + photoTagEngineOutput, "0");
        ArrayList arrayList = new ArrayList();
        if (photoTagEngineOutput != null && photoTagEngineOutput.photoTagInfo != null && photoTagEngineOutput.photoTagInfo.tags != null && !photoTagEngineOutput.photoTagInfo.tags.isEmpty()) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.v(photoTagEngineOutput.photoTagInfo.tags); i++) {
                PhotoTagEngineOutput.PhotoTagInfo.TagClass tagClass = (PhotoTagEngineOutput.PhotoTagInfo.TagClass) com.xunmeng.pinduoduo.aop_defensor.l.z(photoTagEngineOutput.photoTagInfo.tags, i);
                if (photoTagEngineOutput.getDetectStatus() == 0 && tagClass != null && tagClass.scoreCls > 0.0f && !TextUtils.isEmpty(tagClass.tagId)) {
                    arrayList.add(tagClass.tagId);
                }
            }
        }
        if (arrayList.isEmpty()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075q8", "0");
        }
        return arrayList;
    }

    private List<PhotoClassifyResult> H(List<PhotoClassifyResult> list) {
        List<String> photoTagList;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075q9", "0");
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        boolean z = false;
        while (V.hasNext()) {
            PhotoClassifyResult photoClassifyResult = (PhotoClassifyResult) V.next();
            if (photoClassifyResult != null && (photoTagList = photoClassifyResult.getPhotoTagList()) != null && !photoTagList.isEmpty()) {
                HashSet hashSet = new HashSet(photoTagList);
                if (hashSet.size() < com.xunmeng.pinduoduo.aop_defensor.l.u(photoTagList)) {
                    PLog.logI("PhotoClassifyDetectorManager", "handleClassifyResult: tag error, photoTagSet = " + hashSet + ", photoTagList = " + photoTagList, "0");
                    photoClassifyResult.setPhotoTagList(new ArrayList(hashSet));
                    if (!z) {
                        z = true;
                        com.xunmeng.pinduoduo.social.common.q.b.a.a(MarmotErrorEvent.MOMENTS_ALBUM_PHOTO_TAG_DUPLICATE).n("duplicate_tag", hashSet.toString()).o();
                    }
                }
            }
        }
        return list;
    }

    private String I(ClassifyBizType classifyBizType) {
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass3.f24940a, classifyBizType.ordinal());
        if (b != 1) {
            if (b != 2) {
                return "pxq";
            }
            return "zhibo";
        }
        return CommentInfo.CARD_COMMENT;
    }

    private IPhotoTagEngine J() {
        if (this.D == null) {
            synchronized (this.C) {
                if (this.D == null) {
                    this.D = com.xunmeng.effect.a.b.d().createPhotoTagEngine();
                }
            }
        }
        return this.D;
    }

    private int K() {
        if (this.E == null) {
            this.E = Integer.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.photo_tag_fallback_model_version", "30"), 30));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(this.E);
    }

    public static a d() {
        a aVar = x;
        if (aVar == null) {
            synchronized (a.class) {
                aVar = x;
                if (aVar == null) {
                    aVar = new a();
                    x = aVar;
                }
            }
        }
        return aVar;
    }

    public void g(ClassifyBizType classifyBizType) {
        PLog.logI("PhotoClassifyDetectorManager", "stopClassifyPhoto: bizType = " + classifyBizType, "0");
        this.A.set(true);
    }

    public void h(final int i, final ClassifyBizType classifyBizType, final List<AlbumMediaInfo> list, final List<PhotoClassifyResult> list2, final InterfaceC0918a interfaceC0918a) {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, classifyBizType, list, i, list2, interfaceC0918a) { // from class: com.xunmeng.pinduoduo.timeline.videoalbum.c.l
            private final a b;
            private final ClassifyBizType c;
            private final List d;
            private final int e;
            private final List f;
            private final a.InterfaceC0918a g;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.q(this.c, this.d, this.e, this.f, this.g);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = classifyBizType;
                this.d = list;
                this.e = i;
                this.f = list2;
                this.g = interfaceC0918a;
            }
        }).b(new com.xunmeng.pinduoduo.amui.a.c(this, i, interfaceC0918a, list2) { // from class: com.xunmeng.pinduoduo.timeline.videoalbum.c.m
            private final a b;
            private final int c;
            private final a.InterfaceC0918a d;
            private final List e;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.p(this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = i;
                this.d = interfaceC0918a;
                this.e = list2;
            }
        }).c("PhotoClassifyDetectorManager");
    }

    public void i(final int i, final boolean z, final InterfaceC0918a interfaceC0918a, final List<PhotoClassifyResult> list) {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, list, z, i, interfaceC0918a) { // from class: com.xunmeng.pinduoduo.timeline.videoalbum.c.n
            private final a b;
            private final List c;
            private final boolean d;
            private final int e;
            private final a.InterfaceC0918a f;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.l(this.c, this.d, this.e, this.f);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = list;
                this.d = z;
                this.e = i;
                this.f = interfaceC0918a;
            }
        }).c("PhotoClassifyDetectorManager");
    }

    public void j(final ClassifyBizType classifyBizType) {
        if (this.B) {
            PLog.logI("PhotoClassifyDetectorManager", "preloadModel start, bizType = " + classifyBizType, "0");
            final IAipinInitAndWaitCallback iAipinInitAndWaitCallback = new IAipinInitAndWaitCallback() { // from class: com.xunmeng.pinduoduo.timeline.videoalbum.c.a.2
                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void initFailed(int i) {
                    PLog.logI("PhotoClassifyDetectorManager", "preloadModel: preload failed, errorCode = " + i, "0");
                }

                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void initSuccess() {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075pt", "0");
                }

                @Override // com.xunmeng.effect.aipin_wrapper.core.IAipinInitAndWaitCallback
                public void onDownload() {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075pY", "0");
                }
            };
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(J()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, classifyBizType, iAipinInitAndWaitCallback) { // from class: com.xunmeng.pinduoduo.timeline.videoalbum.c.o
                private final a b;
                private final ClassifyBizType c;
                private final IAipinInitAndWaitCallback d;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.k(this.c, this.d, (IPhotoTagEngine) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = classifyBizType;
                    this.d = iAipinInitAndWaitCallback;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(final List list, boolean z, final int i, final InterfaceC0918a interfaceC0918a) {
        PLog.logI("PhotoClassifyDetectorManager", "callbackClassifyResult, result = " + list + ", doDeInit = " + z + ", callbackKey = " + i, "0");
        if (this.b && this.f24937a.get()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075qD", "0");
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "PhotoClassifyDetectorManager#callbackClassifyResult", new Runnable(this, interfaceC0918a, list) { // from class: com.xunmeng.pinduoduo.timeline.videoalbum.c.p

            /* renamed from: a  reason: collision with root package name */
            private final a f24946a;
            private final a.InterfaceC0918a b;
            private final List c;

            @Override // java.lang.Runnable
            public void run() {
                this.f24946a.n(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24946a = this;
                this.b = interfaceC0918a;
                this.c = list;
            }
        });
        if (z) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(J()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(i) { // from class: com.xunmeng.pinduoduo.timeline.videoalbum.c.d
                private final int b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((IPhotoTagEngine) obj).deInitAndWait(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = i;
                }
            });
        }
        this.z.set(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(final InterfaceC0918a interfaceC0918a, final List list) {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, interfaceC0918a, list) { // from class: com.xunmeng.pinduoduo.timeline.videoalbum.c.e
            private final a b;
            private final a.InterfaceC0918a c;
            private final List d;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.o(this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = interfaceC0918a;
                this.d = list;
            }
        }).c("PhotoClassifyDetectorManager");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(int i, InterfaceC0918a interfaceC0918a, List list) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075qR", "0");
        i(i, true, interfaceC0918a, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(List list, ClassifyMode classifyMode, ClassifyBizType classifyBizType, InterfaceC0918a interfaceC0918a) {
        PLog.logI("PhotoClassifyDetectorManager", "classifyPhoto: albumMediaInfoList = " + list + ", classifyMode = " + classifyMode + ", bizType = " + classifyBizType, "0");
        this.A.set(false);
        F(classifyMode, classifyBizType, list, interfaceC0918a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(String str, ClassifyMode classifyMode, ClassifyBizType classifyBizType, InterfaceC0918a interfaceC0918a) {
        PLog.logI("PhotoClassifyDetectorManager", "classifyPhoto: imageInfo = " + str + ", classifyMode = " + classifyMode + ", bizType = " + classifyBizType, "0");
        this.A.set(false);
        F(classifyMode, classifyBizType, JSONFormatUtils.fromJson2List(str, AlbumMediaInfo.class), interfaceC0918a);
    }

    private a() {
    }

    public void e(final ClassifyMode classifyMode, final ClassifyBizType classifyBizType, final String str, final InterfaceC0918a interfaceC0918a) {
        ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "PhotoClassifyDetectorManager#classifyPhoto", new Runnable(this, str, classifyMode, classifyBizType, interfaceC0918a) { // from class: com.xunmeng.pinduoduo.timeline.videoalbum.c.b

            /* renamed from: a  reason: collision with root package name */
            private final a f24941a;
            private final String b;
            private final ClassifyMode c;
            private final ClassifyBizType d;
            private final a.InterfaceC0918a e;

            @Override // java.lang.Runnable
            public void run() {
                this.f24941a.w(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24941a = this;
                this.b = str;
                this.c = classifyMode;
                this.d = classifyBizType;
                this.e = interfaceC0918a;
            }
        });
    }

    public void f(final ClassifyMode classifyMode, final ClassifyBizType classifyBizType, final List<AlbumMediaInfo> list, final InterfaceC0918a interfaceC0918a) {
        ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "PhotoClassifyDetectorManager#classifyPhoto2", new Runnable(this, list, classifyMode, classifyBizType, interfaceC0918a) { // from class: com.xunmeng.pinduoduo.timeline.videoalbum.c.c

            /* renamed from: a  reason: collision with root package name */
            private final a f24942a;
            private final List b;
            private final ClassifyMode c;
            private final ClassifyBizType d;
            private final a.InterfaceC0918a e;

            @Override // java.lang.Runnable
            public void run() {
                this.f24942a.v(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24942a = this;
                this.b = list;
                this.c = classifyMode;
                this.d = classifyBizType;
                this.e = interfaceC0918a;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(ClassifyBizType classifyBizType, IAipinInitAndWaitCallback iAipinInitAndWaitCallback, IPhotoTagEngine iPhotoTagEngine) {
        iPhotoTagEngine.preload(I(classifyBizType), iAipinInitAndWaitCallback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(InterfaceC0918a interfaceC0918a, List list) {
        interfaceC0918a.a(H(list));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(ClassifyBizType classifyBizType, List list, final int i, List list2, InterfaceC0918a interfaceC0918a) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(J()).f(f.b);
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(J()).h(g.f24943a).j(Integer.valueOf(K())));
        this.c.b(classifyBizType);
        this.c.c(b);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            final AlbumMediaInfo albumMediaInfo = (AlbumMediaInfo) V.next();
            if (this.A.get() && com.xunmeng.pinduoduo.timeline.videoalbum.b.b.e()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075rl", "0");
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(J()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(i) { // from class: com.xunmeng.pinduoduo.timeline.videoalbum.c.h
                    private final int b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        ((IPhotoTagEngine) obj).deInitAndWait(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = i;
                    }
                });
                return;
            } else if (albumMediaInfo != null && albumMediaInfo.getPath() != null && !TextUtils.isEmpty(albumMediaInfo.getPath())) {
                this.c.f(Process.START);
                this.c.f(Process.END);
                List<String> G = G((PhotoTagEngineOutput) com.xunmeng.pinduoduo.arch.foundation.b.f.c(J()).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(albumMediaInfo) { // from class: com.xunmeng.pinduoduo.timeline.videoalbum.c.i

                    /* renamed from: a  reason: collision with root package name */
                    private final AlbumMediaInfo f24944a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                    public Object apply(Object obj) {
                        PhotoTagEngineOutput detectPhotoTag;
                        detectPhotoTag = ((IPhotoTagEngine) obj).detectPhotoTag(this.f24944a.getPath());
                        return detectPhotoTag;
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24944a = albumMediaInfo;
                    }
                }).j(null));
                PLog.logI("PhotoClassifyDetectorManager", "doDetectPhoto:  photoClassifyTags = " + G + ", imagePath = " + albumMediaInfo.getPath(), "0");
                PhotoClassifyResult photoTagList = PhotoClassifyResult.newInstance().setModelVersion(b).setPhotoTagList(G);
                if (com.xunmeng.pinduoduo.social.common.util.a.c(G)) {
                    photoTagList.setEmptyTagReason("classify_result_empty");
                }
                list2.add(photoTagList);
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075rz", "0");
                list2.add(PhotoClassifyResult.newInstance().setEmptyTagReason("image_path_is_null"));
            }
        }
        this.c.g();
        i(i, true, interfaceC0918a, list2);
    }
}
