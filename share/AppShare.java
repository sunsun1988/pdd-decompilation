package com.xunmeng.pinduoduo.share;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.VideoShootType;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.share.c.b.c;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import xmg.mobilebase.kenit.loader.R;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AppShare implements android.arch.lifecycle.f {
    private static Map<Context, AppShare> instanceMap = new WeakHashMap();
    private aa<aj> callback;
    private String cipher;
    private Context context;
    private String link;
    private u listener;
    private Map<String, String> pageContext;
    private a runnable;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        Map<String, String> f20700a;
        int b;
        String c;

        private a(Map<String, String> map, int i, String str) {
            this.f20700a = map;
            this.b = i;
            this.c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            e(this.f20700a);
        }

        private void e(Map<String, String> map) {
            EventTrackSafetyUtils.trackError(NewBaseApplication.getContext(), 10098, map);
        }
    }

    private boolean sendSms(String str) {
        try {
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setData(Uri.parse("smsto:"));
            intent.putExtra("sms_body", str);
            com.xunmeng.pinduoduo.sa.aop.b.a(this.context, intent, "com.xunmeng.pinduoduo.share.AppShare#sendSms");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Uo\u0005\u0007%s", "0", str);
            return true;
        } catch (Exception e) {
            Logger.e("AppShare.NoPopup", "send sms failed", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryReplaceShareData(int i, final com.xunmeng.pinduoduo.share.b.a aVar, ShareChannel shareChannel, String str, final com.xunmeng.pinduoduo.share.a.b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074UV\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), str);
        if (aVar.A != null && !aVar.A.isEmpty()) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(aVar.A, "refer_share_uin", com.aimi.android.common.auth.b.N());
            com.xunmeng.pinduoduo.aop_defensor.l.I(aVar.A, "refer_share_id", aVar.E);
            com.xunmeng.pinduoduo.aop_defensor.l.I(aVar.A, "refer_share_channel", ShareChannel.getChannelName(shareChannel));
        }
        com.xunmeng.pinduoduo.share.c.a.b(((c.b) ((c.b) ((c.b) new c.b().b(aVar.f20724a)).c(aVar.c)).d(aVar.h)).e(i).f(str).k(aVar).h().i(), af.e(), new aa(aVar, bVar) { // from class: com.xunmeng.pinduoduo.share.c
            private final com.xunmeng.pinduoduo.share.b.a b;
            private final com.xunmeng.pinduoduo.share.a.b c;

            @Override // com.xunmeng.pinduoduo.share.aa
            public void a(Object obj) {
                AppShare.lambda$tryReplaceShareData$4$AppShare(this.b, this.c, (com.xunmeng.pinduoduo.share.c.c.b) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = aVar;
                this.c = bVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized AppShare getInstance(Context context) {
        AppShare appShare;
        synchronized (AppShare.class) {
            appShare = (AppShare) com.xunmeng.pinduoduo.aop_defensor.l.h(instanceMap, context);
            if (appShare == null) {
                appShare = new AppShare(context);
                com.xunmeng.pinduoduo.aop_defensor.l.I(instanceMap, context, appShare);
            }
        }
        return appShare;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getShareForm(ShareChannel shareChannel, com.xunmeng.pinduoduo.share.b.a aVar) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("CIPHER_TEXT", shareChannel.method)) {
            return "kouling";
        }
        int i = shareChannel.shareType;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5 && i != 10000) {
                        switch (i) {
                            case 7:
                                return "app";
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                                return "image";
                            default:
                                switch (i) {
                                    case 15:
                                        return "image";
                                    case 16:
                                    case 17:
                                        return PayChannel.IconContentVO.TYPE_TEXT;
                                    default:
                                        switch (i) {
                                            case 19:
                                            case 20:
                                            case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                                                return "image";
                                            case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                                            case VideoShootType.VideoRecordMealByLego /* 23 */:
                                                return PayChannel.IconContentVO.TYPE_TEXT;
                                            case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                                            case 25:
                                                return "card";
                                            default:
                                                return com.pushsdk.a.d;
                                        }
                                }
                        }
                    }
                    return "card";
                }
                return PayChannel.IconContentVO.TYPE_TEXT;
            }
            return "card";
        } else if (!TextUtils.isEmpty(aVar.w)) {
            return "custom_card";
        } else {
            return "card";
        }
    }

    private String getShareMethod(ShareChannel shareChannel, com.xunmeng.pinduoduo.share.b.a aVar) {
        if (shareChannel != ShareChannel.SMS && shareChannel != ShareChannel.CONTACTS) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("CIPHER_TEXT", aVar.Q)) {
                return "manual";
            }
            int i = shareChannel.shareType;
            if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5) {
                if (i == 10000) {
                    return "internal";
                }
                switch (i) {
                    case 7:
                    case 8:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        return "sdk";
                    case 9:
                        return "system";
                    default:
                        switch (i) {
                            case 15:
                            case 17:
                                return "sdk";
                            case 16:
                                return "system";
                            default:
                                switch (i) {
                                    case 19:
                                    case 20:
                                        return "system";
                                    case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                                    case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                                    case 25:
                                        return "sdk";
                                    case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                                    case VideoShootType.VideoRecordMealByLego /* 23 */:
                                        return "manual";
                                    default:
                                        return com.pushsdk.a.d;
                                }
                        }
                }
            }
            return "sdk";
        }
        return "sms";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleCallback(aj ajVar) {
        aa<aj> aaVar = this.callback;
        if (aaVar != null) {
            aaVar.a(ajVar);
            this.callback = null;
        }
    }

    private boolean isCipherShare(com.xunmeng.pinduoduo.share.b.a aVar) {
        return com.xunmeng.pinduoduo.aop_defensor.l.R("CIPHER_TEXT", aVar.Q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$tryReplaceShareData$4$AppShare(com.xunmeng.pinduoduo.share.b.a aVar, com.xunmeng.pinduoduo.share.a.b bVar, com.xunmeng.pinduoduo.share.c.c.b bVar2) {
        if (bVar2 != null && !TextUtils.isEmpty(bVar2.f20737a)) {
            aVar.l = bVar2.b;
            aVar.m = bVar2.c;
            aVar.n = bVar2.d;
            aVar.o = bVar2.e;
            bVar.f();
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074XG", "0");
        bVar.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onShareResult */
    public void lambda$startShare$1$AppShare(ShareChannel shareChannel, com.xunmeng.pinduoduo.share.b.a aVar, aj ajVar) {
        String str = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074WC", "0");
        if (this.runnable != null) {
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.ACT).removeCallbacks(this.runnable);
        }
        if (!ajVar.f20712a) {
            int i = ajVar.c;
            if (i != 60100) {
                if (i != 60110) {
                    if (i == 60120) {
                        str = ImString.getStringForAop(NewBaseApplication.getContext(), R.string.share_qq_not_installed);
                    }
                } else {
                    str = ImString.getStringForAop(NewBaseApplication.getContext(), R.string.share_sina_not_installed);
                }
            } else {
                str = ImString.getStringForAop(NewBaseApplication.getContext(), R.string.share_wechat_not_installed);
            }
            ToastUtil.showCustomToast(str);
        }
        handleCallback(ajVar);
        trackShareResult(shareChannel, aVar, ajVar);
    }

    private void replaceSmsText(String str, final com.xunmeng.pinduoduo.share.b.a aVar, ShareChannel shareChannel, com.xunmeng.pinduoduo.share.a.c<String> cVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074T2\u0005\u0007%s", "0", str);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        com.xunmeng.pinduoduo.share.utils.r.a(this.context);
        final CountDownLatch countDownLatch = new CountDownLatch(2);
        if (str.contains("{link}")) {
            tryReplaceShareData(0, aVar, shareChannel, "LINK", new com.xunmeng.pinduoduo.share.a.b() { // from class: com.xunmeng.pinduoduo.share.AppShare.2
                @Override // com.xunmeng.pinduoduo.share.a.b
                public void f() {
                    AppShare.this.link = aVar.o;
                    Logger.logI("AppShare.NoPopup", "link=" + AppShare.this.link, "0");
                    if (TextUtils.isEmpty(AppShare.this.link)) {
                        atomicBoolean.set(false);
                    }
                    countDownLatch.countDown();
                }

                @Override // com.xunmeng.pinduoduo.share.a.b
                public void g() {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074Qx", "0");
                    atomicBoolean.set(false);
                    countDownLatch.countDown();
                }
            });
        } else {
            countDownLatch.countDown();
        }
        if (str.contains("{cipher}")) {
            tryReplaceShareData(0, aVar, shareChannel, "CIPHER_TEXT", new com.xunmeng.pinduoduo.share.a.b() { // from class: com.xunmeng.pinduoduo.share.AppShare.3
                @Override // com.xunmeng.pinduoduo.share.a.b
                public void f() {
                    AppShare.this.cipher = aVar.m;
                    Logger.logI("AppShare.NoPopup", "cipher=" + AppShare.this.cipher, "0");
                    if (TextUtils.isEmpty(AppShare.this.cipher)) {
                        atomicBoolean.set(false);
                    }
                    countDownLatch.countDown();
                }

                @Override // com.xunmeng.pinduoduo.share.a.b
                public void g() {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074R0", "0");
                    atomicBoolean.set(false);
                    countDownLatch.countDown();
                }
            });
        } else {
            countDownLatch.countDown();
        }
        try {
            countDownLatch.await();
        } catch (Exception e) {
            atomicBoolean.set(false);
            Logger.e("AppShare.NoPopup", e);
        }
        com.xunmeng.pinduoduo.share.utils.r.b();
        if (!atomicBoolean.get()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074TI", "0");
            ToastUtil.showCustomToast(ImString.getStringForAop(this.context, R.string.share_share_failed));
            cVar.a(null);
            return;
        }
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074TJ", "0");
            String replaceAll = str.replaceAll("[{]link[}]", this.link).replaceAll("[{]cipher[}]", this.cipher);
            Logger.logI("AppShare.NoPopup", "done, sms text=" + replaceAll, "0");
            cVar.a(replaceAll);
        } catch (Exception e2) {
            Logger.e("AppShare.NoPopup", e2);
            cVar.a(null);
        }
    }

    private void showCipherDialog(int i, com.xunmeng.pinduoduo.share.b.a aVar) {
        com.xunmeng.pinduoduo.share.e.a aVar2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074VA", "0");
        if (af.c()) {
            com.xunmeng.pinduoduo.popup.i.a().d(new ArrayList<String>(aVar) { // from class: com.xunmeng.pinduoduo.share.AppShare.4
                final /* synthetic */ com.xunmeng.pinduoduo.share.b.a val$shareData;

                {
                    this.val$shareData = aVar;
                    add(aVar.l);
                    add(com.pushsdk.a.d);
                }
            });
        } else {
            com.xunmeng.pinduoduo.popup.i.a().c(aVar.l);
        }
        if (aVar.U != null && aVar.U.contains("MANUAL")) {
            ToastUtil.showCustomToast(ImString.getStringForAop(this.context, R.string.share_downgrade_to_cipher));
            handleCallback(aj.h(1));
            return;
        }
        if (s.a(i)) {
            aVar2 = new com.xunmeng.pinduoduo.share.e.a(this.context, 1, this.callback);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.share.ui.ShareCipherDialog");
        } else if (s.b(i)) {
            aVar2 = new com.xunmeng.pinduoduo.share.e.a(this.context, 2, this.callback);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.share.ui.ShareCipherDialog");
        } else {
            handleCallback(aj.h(2));
            return;
        }
        aVar2.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startShare(final ShareChannel shareChannel, final int i, final com.xunmeng.pinduoduo.share.b.a aVar) {
        Logger.logI("AppShare.NoPopup", "startShare called, type=" + i, "0");
        ThreadPool.getInstance().getMainHandler(ThreadBiz.ACT).post("AppShare#startShare1", new Runnable(this, aVar, i, shareChannel) { // from class: com.xunmeng.pinduoduo.share.b

            /* renamed from: a  reason: collision with root package name */
            private final AppShare f20723a;
            private final com.xunmeng.pinduoduo.share.b.a b;
            private final int c;
            private final ShareChannel d;

            @Override // java.lang.Runnable
            public void run() {
                this.f20723a.lambda$startShare$3$AppShare(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20723a = this;
                this.b = aVar;
                this.c = i;
                this.d = shareChannel;
            }
        });
    }

    private void trackBeforeShare(ShareChannel shareChannel, com.xunmeng.pinduoduo.share.b.a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074W4", "0");
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sub_op", "share");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "share_channel", ShareChannel.getChannelName(shareChannel));
        if (shareChannel == ShareChannel.COPY_URL_FOR_FRESH && !TextUtils.isEmpty(aVar.l)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "share_text_encode", com.xunmeng.pinduoduo.basekit.commonutil.a.a(aVar.l.getBytes()));
        }
        if (!TextUtils.isEmpty(aVar.F)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "share_form", aVar.F);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "share_method", getShareMethod(shareChannel, aVar));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "share_id", aVar.E);
        String e = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        if (!TextUtils.isEmpty(e)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pdd_id", e.toLowerCase());
        }
        if (!TextUtils.isEmpty(aVar.o)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "share_url", aVar.o);
        }
        Map<String, String> map = this.pageContext;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!hashMap.containsKey(entry.getKey())) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, entry.getKey(), entry.getValue());
                }
            }
        }
        if (!TextUtils.isEmpty(aVar.c)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_sn", aVar.c);
        }
        if (!TextUtils.isEmpty(aVar.d)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", aVar.d);
        }
        Logger.logI("AppShare.NoPopup", "map=" + hashMap, "0");
        EventTrackSafetyUtils.trackEvent(this.context, EventStat.Event.SHARE_BEFORE_EVENT, hashMap);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
        if (r1 != 4) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void trackShareResult(com.xunmeng.pinduoduo.share.ShareChannel r7, com.xunmeng.pinduoduo.share.b.a r8, com.xunmeng.pinduoduo.share.aj r9) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.share.AppShare.trackShareResult(com.xunmeng.pinduoduo.share.ShareChannel, com.xunmeng.pinduoduo.share.b.a, com.xunmeng.pinduoduo.share.aj):void");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        instanceMap.remove(this.context);
        ((BaseActivity) this.context).getLifecycle().b(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void share(final ShareChannel shareChannel, final int i, final com.xunmeng.pinduoduo.share.b.a aVar, u uVar, aa<aj> aaVar) {
        this.listener = uVar;
        this.callback = aaVar;
        final String str = aVar.Q;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074QL\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), str);
        com.xunmeng.pinduoduo.share.utils.u.e(i, aVar.w, aVar.f20724a, aVar.c, aVar.aa().toString(), 21);
        if (ShareChannel.CONTACTS == shareChannel) {
            String str2 = aVar.r;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Rm\u0005\u0007%s", "0", str2);
            if (TextUtils.isEmpty(str2)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074RW", "0");
                handleCallback(aj.i(2, 60003));
                return;
            }
            replaceSmsText(str2, aVar, shareChannel, new com.xunmeng.pinduoduo.share.a.c(this) { // from class: com.xunmeng.pinduoduo.share.a
                private final AppShare b;

                @Override // com.xunmeng.pinduoduo.share.a.c
                public void a(Object obj) {
                    this.b.lambda$share$0$AppShare((String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        } else if ((!replaceShareDataEnabled(aVar) || (!com.xunmeng.pinduoduo.aop_defensor.l.R("DOMAIN", str) && !com.xunmeng.pinduoduo.aop_defensor.l.R("LINK", str) && !com.xunmeng.pinduoduo.aop_defensor.l.R("IMAGE_OUT_LINK", str) && !com.xunmeng.pinduoduo.aop_defensor.l.R("IMAGE_CIPHER", str) && !com.xunmeng.pinduoduo.aop_defensor.l.R("CIPHER_TEXT", str))) && !com.xunmeng.pinduoduo.aop_defensor.l.R("IMAGE_PH_CIPHER", str) && !com.xunmeng.pinduoduo.aop_defensor.l.R("CUSTOM_LINK", str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074T1", "0");
            startShare(shareChannel, i, aVar);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Sp", "0");
            com.xunmeng.pinduoduo.share.utils.r.a(this.context);
            tryReplaceShareData(i, aVar, shareChannel, str, new com.xunmeng.pinduoduo.share.a.b() { // from class: com.xunmeng.pinduoduo.share.AppShare.1
                @Override // com.xunmeng.pinduoduo.share.a.b
                public void f() {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074Qz", "0");
                    com.xunmeng.pinduoduo.share.utils.r.b();
                    AppShare.this.startShare(shareChannel, i, aVar);
                }

                @Override // com.xunmeng.pinduoduo.share.a.b
                public void g() {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("IMAGE_OUT_LINK", str)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074QH", "0");
                        aVar.Q = "IMAGE_CIPHER";
                        AppShare.this.tryReplaceShareData(i, aVar, shareChannel, str, new com.xunmeng.pinduoduo.share.a.b() { // from class: com.xunmeng.pinduoduo.share.AppShare.1.1
                            @Override // com.xunmeng.pinduoduo.share.a.b
                            public void f() {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Qz", "0");
                                com.xunmeng.pinduoduo.share.utils.r.b();
                                AppShare.this.startShare(shareChannel, i, aVar);
                            }

                            @Override // com.xunmeng.pinduoduo.share.a.b
                            public void g() {
                                com.xunmeng.pinduoduo.share.utils.r.b();
                                ToastUtil.showCustomToast("分享失败");
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00074QX", "0");
                                AppShare.this.handleCallback(aj.i(2, 60009));
                            }
                        });
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074QP", "0");
                    aVar.Q = "NORMAL";
                    com.xunmeng.pinduoduo.share.utils.r.b();
                    AppShare.this.startShare(shareChannel, i, aVar);
                }
            });
        }
    }

    private AppShare(Context context) {
        this.context = context;
        ((BaseActivity) context).getLifecycle().a(this);
    }

    private boolean replaceShareDataEnabled(com.xunmeng.pinduoduo.share.b.a aVar) {
        if (!af.a() && TextUtils.isEmpty(aVar.t)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$share$0$AppShare(String str) {
        if (TextUtils.isEmpty(str)) {
            ToastUtil.showCustomToast(ImString.getStringForAop(this.context, R.string.share_share_failed));
            handleCallback(aj.i(2, 60009));
        } else if (!sendSms(str)) {
            ToastUtil.showCustomToast(ImString.getStringForAop(this.context, R.string.share_share_failed));
            handleCallback(aj.i(2, 5));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$startShare$2$AppShare(final ShareChannel shareChannel, final com.xunmeng.pinduoduo.share.b.a aVar, final aj ajVar) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.ACT).post("AppShare#startShare3", new Runnable(this, shareChannel, aVar, ajVar) { // from class: com.xunmeng.pinduoduo.share.e

            /* renamed from: a  reason: collision with root package name */
            private final AppShare f20743a;
            private final ShareChannel b;
            private final com.xunmeng.pinduoduo.share.b.a c;
            private final aj d;

            @Override // java.lang.Runnable
            public void run() {
                this.f20743a.lambda$startShare$1$AppShare(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20743a = this;
                this.b = shareChannel;
                this.c = aVar;
                this.d = ajVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$startShare$3$AppShare(final com.xunmeng.pinduoduo.share.b.a aVar, int i, final ShareChannel shareChannel) {
        if (isCipherShare(aVar)) {
            showCipherDialog(i, aVar);
            return;
        }
        com.xunmeng.pinduoduo.share.utils.u.a(4);
        if (TextUtils.isEmpty(aVar.c)) {
            com.xunmeng.pinduoduo.share.utils.u.a(5);
            if (aVar.h != null) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_name", aVar.h.f20726a);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_class_name", aVar.h.c);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_url", aVar.h.b);
                ITracker.cmtKV().K(10028L, hashMap);
            }
        }
        this.pageContext = ((BaseActivity) this.context).getPageContext();
        aVar.o = com.xunmeng.pinduoduo.share.utils.ad.b(aVar.o);
        if (TextUtils.isEmpty(aVar.E)) {
            aVar.E = StringUtil.get32UUID();
        }
        aVar.F = getShareForm(shareChannel, aVar);
        if (!TextUtils.isEmpty(aVar.o) && !com.xunmeng.pinduoduo.aop_defensor.l.R("CUSTOM_LINK", aVar.Q)) {
            aVar.o = com.xunmeng.pinduoduo.share.utils.ad.c(aVar.o, aVar.E, ShareChannel.getChannelName(shareChannel), aVar.F);
        }
        trackBeforeShare(shareChannel, aVar);
        if (s.a(i)) {
            HashMap hashMap2 = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "share_id", aVar.E);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "share_uin", com.aimi.android.common.auth.b.N());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "share_type", String.valueOf(i));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "share_data", aVar.toString());
            this.runnable = new a(hashMap2, i, aVar.E);
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.ACT).postDelayed("AppShare#startShare2", this.runnable, 45000L);
        }
        ShareSDK.getInstance(this.context).share(i, shareChannel, aVar, this.listener, new aa(this, shareChannel, aVar) { // from class: com.xunmeng.pinduoduo.share.d
            private final AppShare b;
            private final ShareChannel c;
            private final com.xunmeng.pinduoduo.share.b.a d;

            @Override // com.xunmeng.pinduoduo.share.aa
            public void a(Object obj) {
                this.b.lambda$startShare$2$AppShare(this.c, this.d, (aj) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = shareChannel;
                this.d = aVar;
            }
        });
    }
}
