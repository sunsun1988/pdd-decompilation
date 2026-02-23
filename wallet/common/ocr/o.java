package com.xunmeng.pinduoduo.wallet.common.ocr;

import android.app.Activity;
import android.arch.lifecycle.Observer;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import com.xunmeng.almighty.bean.AlmightyCallback;
import com.xunmeng.almighty.bean.AlmightyCallbackNullable;
import com.xunmeng.almighty.ocr.bean.ImageType;
import com.xunmeng.almighty.ocr.bean.MediaType;
import com.xunmeng.almighty.ocr.bean.OcrStatus;
import com.xunmeng.almighty.ocr.bean.OcrType;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.ocr.c.b;
import com.xunmeng.pinduoduo.wallet.common.util.DynamicImageRegistry;
import com.xunmeng.router.IRouter;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class o implements com.xunmeng.pdd_av_foundation.androidcamera.c.e, PddHandler.b, b.a {
    private HandlerThread O;
    private PddHandler Q;
    private w W;
    private WeakReference<com.xunmeng.pinduoduo.wallet.common.ocr.b.b> X;
    private long aa;
    private final WeakHashMap<Context, Integer> N = new WeakHashMap<>(2);
    private final SparseArray<w> P = new SparseArray<>(2);
    private final ae R = new ae(null);
    private final Map<String, Bitmap> S = new Hashtable(2);
    private volatile boolean T = false;
    private boolean U = false;
    private final AtomicInteger V = new AtomicInteger();
    private final Map<String, String> Y = new HashMap(2);
    private final boolean Z = com.xunmeng.pinduoduo.wallet.common.util.o.k();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final o f25614a = new o();
    }

    private com.xunmeng.almighty.ocr.bean.f ag(byte[] bArr, int i, int i2, int i3, int i4) {
        com.xunmeng.pinduoduo.wallet.common.ocr.b.b bVar;
        Rect rect;
        ImageType imageType;
        Logger.logI("DDPay.WalletOcrManager", "[initOcrInput] with type = " + i, "0");
        WeakReference<com.xunmeng.pinduoduo.wallet.common.ocr.b.b> weakReference = this.X;
        if (weakReference != null && (bVar = weakReference.get()) != null) {
            Rect detectArea = bVar.getDetectArea();
            Rect rect2 = new Rect(detectArea);
            if (i4 == 90) {
                Rect rect3 = new Rect();
                bVar.a(rect3);
                Rect rect4 = new Rect();
                rect4.right = i3;
                rect4.bottom = i2;
                rect = af.a(rect3, detectArea, rect4);
            } else {
                Logger.logI("DDPay.WalletOcrManager", "orientation is " + i4 + ", may inaccurate", "0");
                rect = rect2;
            }
            if (i == 2) {
                imageType = ImageType.YUV_I420;
            } else if (i == 1) {
                imageType = ImageType.YUV_NV21;
            } else {
                Logger.logE("DDPay.WalletOcrManager", "unknown ImageType: " + i, "0");
                return null;
            }
            return new com.xunmeng.almighty.ocr.bean.f(bArr, imageType, i2, i3, rect, i4);
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075Kh", "0");
        return null;
    }

    public static OcrType u(int i) {
        if (i == 2) {
            return OcrType.BANK_CARD;
        }
        if (i == 1) {
            return OcrType.IDENTITY;
        }
        return OcrType.GENERAL;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(byte[] bArr, int i, int i2, int i3, int i4, String str) {
        PddHandler pddHandler;
        this.T = false;
        com.xunmeng.almighty.ocr.bean.f ag = ag(bArr, i, i2, i3, i4);
        if (ag != null && (pddHandler = this.Q) != null) {
            Message obtainMessage = pddHandler.obtainMessage(str, this.W.f25622a, ag);
            obtainMessage.arg1 = this.V.incrementAndGet();
            this.Q.sendMessage(str, obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J(com.xunmeng.almighty.ocr.bean.f fVar, com.xunmeng.almighty.ocr.bean.g gVar, Bitmap bitmap, long j, w wVar, String str, String str2) {
        int height = (int) ((fVar.f.height() / 204.0f) * 60.0f);
        Bitmap bitmap2 = gVar.c;
        if (bitmap2 == null) {
            Rect rect = new Rect();
            Rect rect2 = gVar.b;
            if (rect2 != null) {
                rect.top = rect2.top;
                rect.left = rect2.left;
                rect.right = rect2.right;
                rect.bottom = rect2.bottom;
            }
            int height2 = (int) ((fVar.f.height() / 204.0f) * 10.0f);
            int i = rect.left - height2;
            int i2 = height2 * 2;
            int min = Math.min(rect.width() + i2, bitmap.getWidth() - i);
            int i3 = rect.top - height2;
            bitmap2 = Bitmap.createBitmap(bitmap, i, i3, min, Math.min(rect.height() + i2, bitmap.getHeight() - i3), (Matrix) null, false);
        }
        String ah = ah(bitmap2);
        int i4 = fVar.f.left;
        int min2 = Math.min(fVar.f.width(), bitmap.getWidth() - i4);
        int i5 = fVar.f.top + height;
        String ai = ai(Bitmap.createBitmap(bitmap, i4, i5, min2, Math.min(fVar.f.height() - height, bitmap.getHeight() - i5), (Matrix) null, false));
        if (!bitmap.isRecycled()) {
            bitmap.recycle();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lr\u0005\u0007%s", "0", Long.valueOf(SystemClock.elapsedRealtime() - j));
        wVar.A(true, str, str2, ah, ai);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void K(final w wVar, com.xunmeng.almighty.ocr.bean.f fVar, final long j, com.xunmeng.almighty.ocr.bean.b bVar) {
        List<com.xunmeng.almighty.ocr.bean.a> b = bVar.b();
        if (bVar.f1973a == OcrStatus.OK && !b.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b);
            while (V.hasNext()) {
                com.xunmeng.almighty.ocr.bean.a aVar = (com.xunmeng.almighty.ocr.bean.a) V.next();
                if (aVar != null) {
                    sb.append(aVar.f1972a);
                }
            }
            final String sb2 = sb.toString();
            Logger.logI("DDPay.WalletOcrManager", "getResult: " + fVar.f.toString(), "0");
            final com.xunmeng.almighty.ocr.bean.a aVar2 = (com.xunmeng.almighty.ocr.bean.a) com.xunmeng.pinduoduo.aop_defensor.l.y(b, 0);
            PddHandler pddHandler = this.Q;
            if (pddHandler == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075IF", "0");
                return;
            } else {
                pddHandler.post("DDPay.WalletOcrManager#detectBankCard", new Runnable(this, aVar2, j, wVar, sb2) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.v

                    /* renamed from: a  reason: collision with root package name */
                    private final o f25621a;
                    private final com.xunmeng.almighty.ocr.bean.a b;
                    private final long c;
                    private final w d;
                    private final String e;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f25621a.L(this.b, this.c, this.d, this.e);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25621a = this;
                        this.b = aVar2;
                        this.c = j;
                        this.d = wVar;
                        this.e = sb2;
                    }
                });
                return;
            }
        }
        this.T = true;
        Logger.logI("DDPay.WalletOcrManager", "[detectBankCard] ocrResults is invalid. status: " + bVar.f1973a, "0");
        if (wVar.f()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lv", "0");
            wVar.y(true);
            return;
        }
        wVar.y(false);
    }

    @Override // com.xunmeng.pdd_av_foundation.androidcamera.c.e
    public void c(final byte[] bArr, final int i, final int i2, final int i3, final int i4) {
        w wVar;
        int w = w();
        boolean z = true;
        if (w != 2 && (w != 1 || this.aa == 0 || System.currentTimeMillis() - this.aa <= z())) {
            z = false;
        }
        if (this.T) {
            if ((this.U || z) && bArr != null && (wVar = this.W) != null && wVar.t() && this.W.c) {
                PddHandler pddHandler = this.Q;
                if (pddHandler == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075IF", "0");
                } else {
                    pddHandler.post("DDPay.WalletOcrManager#onPicCallback", new Runnable(this, bArr, i4, i, i2, i3, "DDPay.WalletOcrManager#onPicCallback") { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.s

                        /* renamed from: a  reason: collision with root package name */
                        private final o f25618a;
                        private final byte[] b;
                        private final int c;
                        private final int d;
                        private final int e;
                        private final int f;
                        private final String g;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f25618a.G(this.b, this.c, this.d, this.e, this.f, this.g);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f25618a = this;
                            this.b = bArr;
                            this.c = i4;
                            this.d = i;
                            this.e = i2;
                            this.f = i3;
                            this.g = r7;
                        }
                    });
                }
            }
        }
    }

    public static void C(Fragment fragment, String str, int i) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("show_camera", false);
        bundle.putInt("max_select_count", 1);
        bundle.putInt("select_count_mode", 1);
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("back_with_msg", str);
        }
        IRouter with = Router.build("MultiImageSelectorActivity").with(bundle);
        if (i != 0) {
            with.requestCode(i);
        }
        with.go(fragment);
    }

    public static void E() {
        MessageCenter.getInstance().send(new Message0("album_page_finish"));
    }

    private void ab() {
        if (this.O == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ht", "0");
            this.O = ThreadPool.getInstance().obtainBizHandlerThread(ThreadBiz.Wallet);
            this.Q = ThreadPool.getInstance().newHandler(ThreadBiz.Wallet, this.O.getLooper(), this);
        }
    }

    private w ac(Context context) {
        String canonicalName;
        Integer num = this.N.get(context);
        if (num == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("[getOcrDetector] with unregistered context: ");
            if (context == null) {
                canonicalName = null;
            } else {
                canonicalName = context.getClass().getCanonicalName();
            }
            sb.append(canonicalName);
            Logger.logE("DDPay.WalletOcrManager", sb.toString(), "0");
            return null;
        }
        return h(com.xunmeng.pinduoduo.aop_defensor.p.b(num));
    }

    private void ad(final long j, final com.xunmeng.almighty.ocr.bean.f fVar, MediaType mediaType) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075IA", "0");
        final w h = h(2);
        h.q(mediaType, fVar, new AlmightyCallback(this, h, fVar, j) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.q

            /* renamed from: a  reason: collision with root package name */
            private final o f25616a;
            private final w b;
            private final com.xunmeng.almighty.ocr.bean.f c;
            private final long d;

            @Override // com.xunmeng.almighty.bean.AlmightyCallback
            public void callback(Object obj) {
                this.f25616a.K(this.b, this.c, this.d, (com.xunmeng.almighty.ocr.bean.b) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25616a = this;
                this.b = h;
                this.c = fVar;
                this.d = j;
            }
        });
    }

    private void ae(final long j, final com.xunmeng.almighty.ocr.bean.f fVar, MediaType mediaType) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075IB", "0");
        final w h = h(1);
        h.r(mediaType, fVar, new AlmightyCallbackNullable(this, h, fVar, j) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.r

            /* renamed from: a  reason: collision with root package name */
            private final o f25617a;
            private final w b;
            private final com.xunmeng.almighty.ocr.bean.f c;
            private final long d;

            @Override // com.xunmeng.almighty.bean.AlmightyCallbackNullable
            public void callback(Object obj) {
                this.f25617a.H(this.b, this.c, this.d, (com.xunmeng.almighty.ocr.bean.d) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25617a = this;
                this.b = h;
                this.c = fVar;
                this.d = j;
            }
        });
    }

    private com.xunmeng.almighty.ocr.bean.f af(String str) {
        Logger.logI("DDPay.WalletOcrManager", "[decodeAlbumPhotoForOcr] with filePath: " + str, "0");
        Bitmap b = af.b(str, 2560);
        if (b == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075JN", "0");
            return null;
        }
        int width = b.getWidth();
        int height = b.getHeight();
        Rect rect = new Rect(0, 0, width, height);
        ByteBuffer allocate = ByteBuffer.allocate(b.getByteCount());
        b.copyPixelsToBuffer(allocate);
        return new com.xunmeng.almighty.ocr.bean.f(allocate.array(), ImageType.RGBA, width, height, rect, 0);
    }

    private String ah(Bitmap bitmap) {
        return aj("card_no_result_image", bitmap);
    }

    private String aj(String str, Bitmap bitmap) {
        Bitmap remove = this.S.remove(str);
        if (remove != null && !remove.isRecycled()) {
            remove.recycle();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.S, str, bitmap);
        return str;
    }

    public boolean A() {
        for (Map.Entry<Context, Integer> entry : this.N.entrySet()) {
            if ((entry.getKey() instanceof BaseFragmentActivity) && (((BaseFragmentActivity) entry.getKey()).currentFragment() instanceof CardCameraFragmentV3)) {
                return true;
            }
        }
        return false;
    }

    public Bitmap B(String str) {
        return (Bitmap) com.xunmeng.pinduoduo.aop_defensor.l.h(this.S, str);
    }

    public void D() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Km", "0");
        HashSet<Map.Entry> hashSet = new HashSet(this.N.entrySet());
        for (Map.Entry entry : hashSet) {
            Context context = (Context) entry.getKey();
            if (context instanceof Activity) {
                ((Activity) context).finish();
            }
        }
        hashSet.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H(final w wVar, final com.xunmeng.almighty.ocr.bean.f fVar, final long j, com.xunmeng.almighty.ocr.bean.d dVar) {
        final String str;
        if (dVar == null) {
            this.T = true;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075KR", "0");
            wVar.A(false, null, null, null, null);
            return;
        }
        Logger.logI("DDPay.WalletOcrManager", "getResult " + dVar.toString(), "0");
        final com.xunmeng.almighty.ocr.bean.g gVar = dVar.b;
        if (gVar == null) {
            this.T = true;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075KT", "0");
            wVar.A(false, null, null, null, null);
            return;
        }
        final String str2 = gVar.f1977a;
        if (dVar.f1975a != null) {
            str = dVar.f1975a.f1977a;
        } else {
            str = com.pushsdk.a.d;
        }
        wVar.s(fVar, new AlmightyCallbackNullable(this, fVar, gVar, j, wVar, str2, str) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.t

            /* renamed from: a  reason: collision with root package name */
            private final o f25619a;
            private final com.xunmeng.almighty.ocr.bean.f b;
            private final com.xunmeng.almighty.ocr.bean.g c;
            private final long d;
            private final w e;
            private final String f;
            private final String g;

            @Override // com.xunmeng.almighty.bean.AlmightyCallbackNullable
            public void callback(Object obj) {
                this.f25619a.I(this.b, this.c, this.d, this.e, this.f, this.g, (Bitmap) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25619a = this;
                this.b = fVar;
                this.c = gVar;
                this.d = j;
                this.e = wVar;
                this.f = str2;
                this.g = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I(final com.xunmeng.almighty.ocr.bean.f fVar, final com.xunmeng.almighty.ocr.bean.g gVar, final long j, final w wVar, final String str, final String str2, final Bitmap bitmap) {
        if (bitmap == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075KU", "0");
            return;
        }
        PddHandler pddHandler = this.Q;
        if (pddHandler == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075IF", "0");
        } else {
            pddHandler.post("DDPay.WalletOcrManager#detectIdentityCard", new Runnable(this, fVar, gVar, bitmap, j, wVar, str, str2) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.u

                /* renamed from: a  reason: collision with root package name */
                private final o f25620a;
                private final com.xunmeng.almighty.ocr.bean.f b;
                private final com.xunmeng.almighty.ocr.bean.g c;
                private final Bitmap d;
                private final long e;
                private final w f;
                private final String g;
                private final String h;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25620a.J(this.b, this.c, this.d, this.e, this.f, this.g, this.h);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25620a = this;
                    this.b = fVar;
                    this.c = gVar;
                    this.d = bitmap;
                    this.e = j;
                    this.f = wVar;
                    this.g = str;
                    this.h = str2;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void L(com.xunmeng.almighty.ocr.bean.a aVar, long j, w wVar, String str) {
        Bitmap bitmap = aVar.c;
        Bitmap bitmap2 = aVar.d;
        String ah = ah(bitmap);
        String ai = ai(bitmap2);
        if (bitmap2 != null && bitmap2 != B(ai) && !bitmap2.isRecycled()) {
            bitmap2.recycle();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Me\u0005\u0007%s", "0", Long.valueOf(SystemClock.elapsedRealtime() - j));
        wVar.z(true, str, ah, ai);
    }

    public void b(Context context, int i, Observer<Integer> observer) {
        this.N.put(context, Integer.valueOf(i));
        ab();
        h(i).m(context, observer);
        if (y() == 1) {
            this.U = true;
        }
    }

    public void d(com.xunmeng.pinduoduo.wallet.common.ocr.b.b bVar) {
        this.X = new WeakReference<>(bVar);
    }

    public void e(Context context, Observer<Integer> observer) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Hy", "0");
        Integer num = this.N.get(context);
        if (num != null) {
            h(com.xunmeng.pinduoduo.aop_defensor.p.b(num)).m(context, observer);
        }
    }

    public void f(int i) {
        Logger.logI("DDPay.WalletOcrManager", "[preloadModel] with card type = " + i, "0");
        DynamicImageRegistry.getInstance().preloadImage(DynamicImageRegistry.DynamicImage.OCR_SCAN_ID_ICON);
        h(i).o(NewBaseApplication.getContext());
    }

    public void g(Context context, Observer<com.xunmeng.pinduoduo.wallet.common.ocr.a.a> observer) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Hz", "0");
        w ac = ac(context);
        if (ac != null) {
            ac.v(observer);
        }
    }

    public w h(int i) {
        w wVar = this.P.get(i);
        if (wVar == null) {
            Logger.logI("DDPay.WalletOcrManager", "[getOcrDetector] init OcrDetector with type: " + i, "0");
            w wVar2 = new w(i);
            wVar2.l(this.Y);
            this.P.put(i, wVar2);
            return wVar2;
        }
        return wVar;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
    public void handleMessage(Message message) {
        if (message.arg1 != this.V.get()) {
            Logger.logE("DDPay.WalletOcrManager", "[handleMessage] taskId is not matched: msg.arg1 = " + message.arg1 + ", taskId = " + this.V.get(), "0");
            return;
        }
        com.xunmeng.almighty.ocr.bean.f fVar = null;
        MediaType mediaType = MediaType.Unkown;
        if (message.obj instanceof String) {
            fVar = af((String) message.obj);
            mediaType = MediaType.Photo;
        } else if (message.obj instanceof com.xunmeng.almighty.ocr.bean.f) {
            fVar = (com.xunmeng.almighty.ocr.bean.f) message.obj;
            mediaType = MediaType.Video;
        }
        if (fVar == null) {
            Logger.logE("DDPay.WalletOcrManager", "[handleMessage] OCR input is null, with message = " + message, "0");
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = message.what;
        if (i != 1) {
            if (i == 2) {
                ad(elapsedRealtime, fVar, mediaType);
                return;
            }
            return;
        }
        ae(elapsedRealtime, fVar, mediaType);
    }

    public void i(Context context) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075I3", "0");
        this.T = true;
        Integer num = this.N.get(context);
        if (num != null) {
            w h = h(com.xunmeng.pinduoduo.aop_defensor.p.b(num));
            this.W = h;
            h.e().b();
        }
    }

    public void j() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075I6", "0");
        this.T = false;
    }

    public void k(Context context) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075I7", "0");
        o();
        this.N.remove(context);
        if (this.N.isEmpty()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075I8", "0");
            ThreadPool.getInstance().destroyBizHandlerThread(ThreadBiz.Wallet);
            this.O = null;
            this.Q = null;
            this.Y.clear();
            int size = this.P.size();
            for (int i = 0; i < size; i++) {
                if (this.P.valueAt(i) != null) {
                    this.P.valueAt(i).x();
                }
            }
            this.P.clear();
            if (!this.S.isEmpty()) {
                final HashMap hashMap = new HashMap(this.S);
                this.S.clear();
                Logger.logI("DDPay.WalletOcrManager", "[onDestroy] recycle result image cache with size: " + com.xunmeng.pinduoduo.aop_defensor.l.M(hashMap), "0");
                ThreadPool.getInstance().ioTask(ThreadBiz.Wallet, "DDPay.WalletOcrManager#recycleOcrBitmaps", new Runnable(hashMap) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.p

                    /* renamed from: a  reason: collision with root package name */
                    private final Map f25615a;

                    @Override // java.lang.Runnable
                    public void run() {
                        o.M(this.f25615a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25615a = hashMap;
                    }
                });
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.ocr.c.b.a
    public void l(boolean z) {
        Logger.logI("DDPay.WalletOcrManager", "[onFocusStatusChanged]: " + z, "0");
        this.U = z;
        if (!z) {
            this.aa = System.currentTimeMillis();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.ocr.c.b.a
    public void m(Map<String, String> map) {
        Logger.logI("DDPay.WalletOcrManager", "syncFocusExperimentStatus with payload: " + map, "0");
        this.Y.putAll(map);
        w wVar = this.P.get(2);
        if (wVar != null) {
            wVar.l(this.Y);
        }
    }

    public boolean n(int i, String str) {
        Logger.logI("DDPay.WalletOcrManager", "[onAlbumPhotoSelected] filePath = " + str, "0");
        if (!TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.sensitive_api.c.l(str)) {
            if (!h(i).t()) {
                Logger.logE("DDPay.WalletOcrManager", "[onAlbumPhotoSelected]: ai component is not loaded with type : " + i, "0");
                return false;
            }
            PddHandler pddHandler = this.Q;
            if (pddHandler == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075IF", "0");
                return false;
            }
            Message obtainMessage = pddHandler.obtainMessage("DDPay.WalletOcrManager#onAlbumPhotoSelected", i, str);
            obtainMessage.arg1 = this.V.incrementAndGet();
            this.Q.sendMessage("DDPay.WalletOcrManager#onAlbumPhotoSelected", obtainMessage);
            return true;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075Ja", "0");
        return false;
    }

    public void o() {
        this.V.incrementAndGet();
        this.Q.removeCallbacksAndMessages(null);
    }

    public boolean r() {
        w wVar = this.W;
        if (wVar != null && wVar.t()) {
            return true;
        }
        return false;
    }

    public void s(Context context, boolean z) {
        Logger.logI("DDPay.WalletOcrManager", "[setOcrScanEnabled] : " + z, "0");
        w ac = ac(context);
        if (ac != null) {
            ac.u(z);
        }
    }

    public int v() {
        w wVar = this.W;
        if (wVar != null && this.Z) {
            return wVar.g();
        }
        return 0;
    }

    public int w() {
        w wVar = this.W;
        if (wVar != null && this.Z) {
            return wVar.h();
        }
        return 0;
    }

    public int x() {
        w wVar = this.W;
        if (wVar != null && this.Z) {
            return wVar.i();
        }
        return com.pushsdk.a.e;
    }

    public int y() {
        w wVar = this.W;
        if (wVar != null && this.Z) {
            return wVar.j();
        }
        return 0;
    }

    public int z() {
        w wVar = this.W;
        if (wVar != null && this.Z) {
            return wVar.k();
        }
        return 5000;
    }

    public static void F(Context context, int i, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, DialogInterface.OnShowListener onShowListener) {
        int i2;
        AlertDialogHelper.Builder confirm = com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).title(ImString.get(R.string.wallet_common_ocr_preparation_failure)).confirm(ImString.get(R.string.wallet_common_retry));
        if (i == 2) {
            i2 = R.string.wallet_common_ocr_manually_input_bank_card_number;
        } else {
            i2 = R.string.wallet_common_ocr_manually_input_identity_card_number;
        }
        confirm.cancel(ImString.get(i2)).onConfirm(onClickListener).onCancel(onClickListener2).setOnCloseBtnClickListener(onClickListener2).onShow(onShowListener).create().show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void M(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            Bitmap bitmap = (Bitmap) entry.getValue();
            if (bitmap != null && !bitmap.isRecycled()) {
                Logger.logI("DDPay.WalletOcrManager", "[onDestroy] recycle image with byteCount: " + bitmap.getByteCount(), "0");
                bitmap.recycle();
            }
        }
    }

    private String ai(Bitmap bitmap) {
        return aj("card_all_blur_result_image", com.xunmeng.pinduoduo.wallet.common.util.b.a(NewBaseApplication.getContext(), bitmap, 0.25f, 25));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void t(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            com.xunmeng.pinduoduo.wallet.common.util.q.a("DDPay.WalletOcrManager#callbackOnMain", runnable);
        }
    }

    public ae p(Context context) {
        w ac = ac(context);
        if (ac == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075JK", "0");
            return this.R;
        }
        return ac.e();
    }

    public ae q(int i) {
        return h(i).e();
    }

    public static o a() {
        return a.f25614a;
    }
}
