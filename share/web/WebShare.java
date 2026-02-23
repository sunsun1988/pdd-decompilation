package com.xunmeng.pinduoduo.share.web;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.share.aa;
import com.xunmeng.pinduoduo.share.ah;
import com.xunmeng.pinduoduo.share.ai;
import com.xunmeng.pinduoduo.share.aj;
import com.xunmeng.pinduoduo.share.t;
import com.xunmeng.pinduoduo.share.utils.u;
import com.xunmeng.pinduoduo.share.v;
import com.xunmeng.pinduoduo.share.w;
import com.xunmeng.pinduoduo.share.web.WebShare;
import com.xunmeng.pinduoduo.share.y;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.TimelineService;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class WebShare implements OnDestroyEvent {
    private static final Set<String> sEnabledCipherPages = new HashSet();
    public final ConcurrentLinkedQueue<w> mPopupHandlers = new ConcurrentLinkedQueue<>();
    private final MessageReceiver mPopupDismissReceiver = new MessageReceiver(this) { // from class: com.xunmeng.pinduoduo.share.web.h

        /* renamed from: a  reason: collision with root package name */
        private final WebShare f20793a;

        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            this.f20793a.lambda$new$1$WebShare(message0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f20793a = this;
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.share.web.WebShare$5  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass5 extends com.xunmeng.pinduoduo.share.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ List f20790a;
        final /* synthetic */ r g;
        final /* synthetic */ JSONObject h;
        final /* synthetic */ r i;
        final /* synthetic */ JSONObject j;

        AnonymousClass5(List list, r rVar, JSONObject jSONObject, r rVar2, JSONObject jSONObject2) {
            this.f20790a = list;
            this.g = rVar;
            this.h = jSONObject;
            this.i = rVar2;
            this.j = jSONObject2;
        }

        @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
        public void b(w wVar) {
            if (!this.f20790a.isEmpty()) {
                WebShare.this.mPopupHandlers.add(wVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void l(r rVar, ai aiVar, AppShareChannel appShareChannel, JSONObject jSONObject, r rVar2, JSONObject jSONObject2, v vVar) {
            if (rVar != null) {
                String str = "amshare_" + UUID.randomUUID();
                final b bVar = new b();
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                MessageReceiver registerAsyncReceiver = WebShare.this.registerAsyncReceiver(str, new r(bVar, countDownLatch) { // from class: com.xunmeng.pinduoduo.share.web.q
                    private final b b;
                    private final CountDownLatch c;

                    @Override // com.xunmeng.pinduoduo.share.web.r
                    public void a(int i, Object obj) {
                        WebShare.AnonymousClass5.m(this.b, this.c, i, (JSONObject) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = bVar;
                        this.c = countDownLatch;
                    }
                });
                try {
                    rVar.a(0, new JSONObject().putOpt("share_id", aiVar.I).putOpt("channel", Integer.valueOf(WebShare.this.channel2Id(appShareChannel))).putOpt("notification_name", str));
                    countDownLatch.await(s.a(), TimeUnit.SECONDS);
                    JSONObject jSONObject3 = (JSONObject) bVar.b();
                    String optString = jSONObject3.optString("title");
                    String optString2 = jSONObject3.optString("message");
                    String optString3 = jSONObject3.optString("share_url");
                    String optString4 = jSONObject3.optString("image_url");
                    if (!TextUtils.isEmpty(optString)) {
                        aiVar.n = optString;
                    }
                    if (!TextUtils.isEmpty(optString2)) {
                        aiVar.o = optString2;
                    }
                    if (!TextUtils.isEmpty(optString3)) {
                        aiVar.q = optString3;
                    }
                    if (!TextUtils.isEmpty(optString4)) {
                        aiVar.r = optString4;
                    }
                    aiVar.v = new JSONObject().put("template", "plain").put("image_params", new JSONObject().put("image_url", optString4)).toString();
                } catch (Exception unused) {
                }
                MessageCenter.getInstance().unregister(registerAsyncReceiver);
            }
            if (appShareChannel == AppShareChannel.T_IMAGE_WITH_PREVIEW && !TextUtils.isEmpty(aiVar.r) && com.xunmeng.pinduoduo.share.utils.v.b()) {
                new com.xunmeng.pinduoduo.av.b(ThreadBiz.ACT).a(new com.xunmeng.pinduoduo.common.d.a("IMAGE_TYPE", aiVar.r), new Object[0]);
                ToastUtil.showCustomToast("图片已保存至本相册里");
            }
            try {
                int channel2Id = WebShare.this.channel2Id(appShareChannel);
                int channelShareType = WebShare.getChannelShareType(appShareChannel);
                jSONObject.putOpt("channel", Integer.valueOf(channel2Id));
                jSONObject.putOpt("share_type", Integer.valueOf(channelShareType));
                if (rVar2 != null) {
                    rVar2.a(0, jSONObject);
                }
                jSONObject2.putOpt("channel", Integer.valueOf(channel2Id));
                jSONObject2.putOpt("share_type", Integer.valueOf(channelShareType));
                if (appShareChannel != AppShareChannel.T_FEEDBACK && appShareChannel != AppShareChannel.T_MORE) {
                    vVar.f();
                    return;
                }
                vVar.h();
            } catch (JSONException e) {
                Logger.e("AppShare.WebShare", e);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void m(b bVar, CountDownLatch countDownLatch, int i, JSONObject jSONObject) {
            bVar.a(jSONObject);
            countDownLatch.countDown();
        }

        @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
        public void d(final AppShareChannel appShareChannel, final ai aiVar, final v vVar) {
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.ACT;
            final r rVar = this.g;
            final JSONObject jSONObject = this.h;
            final r rVar2 = this.i;
            final JSONObject jSONObject2 = this.j;
            threadPool.ioTask(threadBiz, "WebShare#showSharePage", new Runnable(this, rVar, aiVar, appShareChannel, jSONObject, rVar2, jSONObject2, vVar) { // from class: com.xunmeng.pinduoduo.share.web.p

                /* renamed from: a  reason: collision with root package name */
                private final WebShare.AnonymousClass5 f20798a;
                private final r b;
                private final ai c;
                private final AppShareChannel d;
                private final JSONObject e;
                private final r f;
                private final JSONObject g;
                private final v h;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20798a.l(this.b, this.c, this.d, this.e, this.f, this.g, this.h);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20798a = this;
                    this.b = rVar;
                    this.c = aiVar;
                    this.d = appShareChannel;
                    this.e = jSONObject;
                    this.f = rVar2;
                    this.g = jSONObject2;
                    this.h = vVar;
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        Context a();

        String b();

        r<JSONObject> c(String str);

        r<JSONObject> d(JSONObject jSONObject, String str);
    }

    public void handleTypeResponse(Context context, final String str, final JSONObject jSONObject, final r<JSONObject> rVar) {
        if (jSONObject == null) {
            rVar.a(0, null);
        } else if (!Router.hasRoute("app_route_timeline_service")) {
            handleTypeResponseHelper(str, jSONObject, rVar);
        } else {
            ((TimelineService) Router.build("app_route_timeline_service").getModuleService(TimelineService.class)).enableShowTimelineShareEntrance(context, null, new ModuleServiceCallback(this, jSONObject, str, rVar) { // from class: com.xunmeng.pinduoduo.share.web.n

                /* renamed from: a  reason: collision with root package name */
                private final WebShare f20796a;
                private final JSONObject b;
                private final String c;
                private final r d;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f20796a.lambda$handleTypeResponse$7$WebShare(this.b, this.c, this.d, (Boolean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20796a = this;
                    this.b = jSONObject;
                    this.c = str;
                    this.d = rVar;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str2, String str3) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str2, str3);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str2);
                }
            });
        }
    }

    public static int getChannelShareType(AppShareChannel appShareChannel) {
        if (appShareChannel == null) {
            return -1;
        }
        return appShareChannel.tid;
    }

    private SpannableString getSpannable(JSONArray jSONArray) {
        SpannableString spannableString = null;
        if (jSONArray == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                sb.append(jSONArray.getJSONObject(i2).optString(PayChannel.IconContentVO.TYPE_TEXT));
            }
            SpannableString spannableString2 = new SpannableString(sb);
            int i3 = 0;
            while (i < jSONArray.length()) {
                try {
                    int length = jSONArray.getJSONObject(i).optString(PayChannel.IconContentVO.TYPE_TEXT).length();
                    String optString = jSONArray.getJSONObject(i).optString("color", "#FFFFFF");
                    if (TextUtils.isEmpty(optString)) {
                        optString = "#FFFFFF";
                    }
                    int i4 = length + i3;
                    spannableString2.setSpan(new ForegroundColorSpan(Color.parseColor(optString)), i3, i4, 17);
                    i++;
                    i3 = i4;
                } catch (Exception e) {
                    e = e;
                    spannableString = spannableString2;
                    Logger.e("AppShare.WebShare", e);
                    return spannableString;
                }
            }
            return spannableString2;
        } catch (Exception e2) {
            e = e2;
        }
    }

    private void handleTextCipher(Context context, String str, com.xunmeng.pinduoduo.share.web.a.a aVar, r<JSONObject> rVar) {
        com.xunmeng.pinduoduo.share.web.a.a(aVar.e, aVar.f20791a);
        launch(context, str, aVar, rVar);
    }

    private AppShareChannel id2Channel(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 7) {
                                    if (i != 16) {
                                        if (i != 19) {
                                            if (i != 100) {
                                                return null;
                                            }
                                            return AppShareChannel.T_MORE;
                                        }
                                        return AppShareChannel.T_COPY_URL_FOR_FRESH;
                                    }
                                    return AppShareChannel.T_FEEDBACK;
                                }
                                return AppShareChannel.T_PDD_CIRCLE;
                            }
                            return AppShareChannel.T_IMAGE_WITH_PREVIEW;
                        }
                        return AppShareChannel.T_COPY_URL;
                    }
                    return AppShareChannel.T_QQ_ZONE;
                }
                return AppShareChannel.T_QQ;
            }
            return AppShareChannel.T_WX_CIRCLE_IMAGE;
        }
        return AppShareChannel.T_WX;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$registerAsyncReceiver$3$WebShare(String str, r rVar, Message0 message0) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, message0.name)) {
            rVar.a(0, message0.payload);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$showSharePage$5$WebShare(r rVar, JSONObject jSONObject, aj ajVar) {
        if (rVar == null) {
            return;
        }
        if (ajVar.f) {
            try {
                jSONObject.put("channel", 30);
            } catch (JSONException unused) {
            }
        }
        if (!ajVar.f20712a) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Vt\u0005\u0007%d", "0", Integer.valueOf(ajVar.c));
            rVar.a(ajVar.c, jSONObject);
        } else if (ajVar.b == 1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Vu", "0");
            rVar.a(0, jSONObject);
        } else if (ajVar.b == 3) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074V4", "0");
            rVar.a(60006, jSONObject);
        } else if (ajVar.b == 4) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074VG", "0");
            rVar.a(60005, jSONObject);
        } else {
            u.a(16);
            u.b(ajVar.c);
            Logger.logE("AppShare.WebShare", "normal error, errorCode=" + ajVar.c + ", errorMsg=" + ajVar.d, "0");
            rVar.a(60000, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$startShare$6$WebShare(r rVar, aj ajVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("wx_app_id", ajVar.e);
        } catch (JSONException e) {
            Logger.e("AppShare.WebShare", e);
        }
        if (!ajVar.f20712a) {
            Logger.logE("AppShare.WebShare", "not installed, errorCode=" + ajVar.c, "0");
            rVar.a(ajVar.c, null);
        } else if (ajVar.b == 1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074V3", "0");
            rVar.a(0, jSONObject);
        } else if (ajVar.b == 3) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074V4", "0");
            rVar.a(60006, null);
        } else if (ajVar.b == 4) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074V5", "0");
            rVar.a(60005, null);
        } else {
            Logger.logE("AppShare.WebShare", "normal error, errorCode=" + ajVar.c + ", errorMsg=" + ajVar.d, "0");
            u.a(16);
            u.b(ajVar.c);
            rVar.a(60000, jSONObject);
        }
    }

    private void launch(Context context, String str, com.xunmeng.pinduoduo.share.web.a.a aVar, r<JSONObject> rVar) {
        y yVar = new y();
        yVar.b = "h5";
        yVar.c = str;
        yVar.d = 9995;
        yVar.e = "CIPHER_TEXT";
        yVar.f = "kouling";
        yVar.g = aVar.c;
        int i = aVar.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074TS", "0");
                        rVar.a(60003, null);
                        return;
                    } else if (!launchApp(context, "com.sina.weibo")) {
                        rVar.a(60110, null);
                        return;
                    }
                } else if (!launchApp(context, "com.tencent.mobileqq")) {
                    rVar.a(60120, null);
                    return;
                }
            } else if (!launchApp(context, "com.tencent.mm")) {
                rVar.a(60100, null);
                return;
            }
        }
        ShareService.getInstance().perform(yVar, false);
        rVar.a(0, null);
        ShareService.getInstance().perform(yVar, true);
    }

    private void startShare(Context context, int i, ai aiVar, ah ahVar, final r<JSONObject> rVar) {
        Logger.logI("AppShare.WebShare", "startShare start, type=" + i, "0");
        ShareService.getInstance().webShare(context, i, aiVar, ahVar, new aa(rVar) { // from class: com.xunmeng.pinduoduo.share.web.m
            private final r b;

            @Override // com.xunmeng.pinduoduo.share.aa
            public void a(Object obj) {
                WebShare.lambda$startShare$6$WebShare(this.b, (aj) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = rVar;
            }
        });
    }

    public int channel2Id(AppShareChannel appShareChannel) {
        if (appShareChannel == AppShareChannel.T_WX) {
            return 0;
        }
        if (appShareChannel == AppShareChannel.T_WX_CIRCLE_IMAGE) {
            return 1;
        }
        if (appShareChannel == AppShareChannel.T_QQ) {
            return 2;
        }
        if (appShareChannel == AppShareChannel.T_QQ_ZONE) {
            return 3;
        }
        if (appShareChannel == AppShareChannel.T_COPY_URL) {
            return 4;
        }
        if (appShareChannel == AppShareChannel.T_IMAGE_WITH_PREVIEW) {
            return 5;
        }
        if (appShareChannel == AppShareChannel.T_PDD_CIRCLE) {
            return 7;
        }
        if (appShareChannel == AppShareChannel.T_FEEDBACK) {
            return 16;
        }
        if (appShareChannel == AppShareChannel.T_COPY_URL_FOR_FRESH) {
            return 19;
        }
        if (appShareChannel == AppShareChannel.T_MORE) {
            return 100;
        }
        return -1;
    }

    public void handleTextAndImageCiphers(final Context context, final String str, final com.xunmeng.pinduoduo.share.web.a.a aVar, final r<JSONObject> rVar) {
        e.b(aVar.b, new r(this, aVar, context, str, rVar) { // from class: com.xunmeng.pinduoduo.share.web.i
            private final WebShare b;
            private final com.xunmeng.pinduoduo.share.web.a.a c;
            private final Context d;
            private final String e;
            private final r f;

            @Override // com.xunmeng.pinduoduo.share.web.r
            public void a(int i, Object obj) {
                this.b.lambda$handleTextAndImageCiphers$2$WebShare(this.c, this.d, this.e, this.f, i, (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = aVar;
                this.d = context;
                this.e = str;
                this.f = rVar;
            }
        });
    }

    public void isSystemShareSupported(t tVar, a aVar, r<JSONObject> rVar) {
        try {
            rVar.a(0, new JSONObject().put("supported", false));
        } catch (Exception unused) {
            rVar.a(60000, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$handleTypeResponse$7$WebShare(JSONObject jSONObject, String str, r rVar, Boolean bool) {
        if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            try {
                jSONObject.put("inner_share_types", com.xunmeng.pinduoduo.aop_defensor.k.c("[{\"share_type\":10000}]"));
            } catch (JSONException e) {
                Logger.e("AppShare.WebShare", e);
            }
        }
        handleTypeResponseHelper(str, jSONObject, rVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$0$WebShare() {
        Iterator<w> it = this.mPopupHandlers.iterator();
        while (it.hasNext()) {
            w next = it.next();
            next.b();
            this.mPopupHandlers.remove(next);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$1$WebShare(Message0 message0) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074VY", "0");
        HandlerBuilder.getMainHandler(ThreadBiz.ACT).post("webshare_registerSharePopupDismissReceiver", new Runnable(this) { // from class: com.xunmeng.pinduoduo.share.web.o

            /* renamed from: a  reason: collision with root package name */
            private final WebShare f20797a;

            @Override // java.lang.Runnable
            public void run() {
                this.f20797a.lambda$new$0$WebShare();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20797a = this;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x01b0 A[LOOP:0: B:37:0x01aa->B:39:0x01b0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void performShare(com.xunmeng.pinduoduo.share.web.t r34, com.xunmeng.pinduoduo.share.web.WebShare.a r35, final com.xunmeng.pinduoduo.share.web.r<org.json.JSONObject> r36) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.share.web.WebShare.performShare(com.xunmeng.pinduoduo.share.web.t, com.xunmeng.pinduoduo.share.web.WebShare$a, com.xunmeng.pinduoduo.share.web.r):void");
    }

    public void queryShareTypes(final t tVar, final a aVar, final r<JSONObject> rVar) {
        if (tVar.f20800a != null && !TextUtils.isEmpty(tVar.f20800a.toString())) {
            HttpCall.Builder builder = new HttpCall.Builder();
            builder.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.b) + "/api/flow/audience/share/types").header(com.xunmeng.pinduoduo.aj.c.b()).method("POST").params(tVar.f20800a.toString()).callbackOnMain(true).callback(new CommonCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.share.web.WebShare.3
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: e */
                public void onResponseSuccess(int i, JSONObject jSONObject) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074SL\u0005\u0007%s", "0", jSONObject);
                    WebShare.this.handleTypeResponse(aVar.a(), tVar.e("page_sn"), jSONObject, rVar);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074Tg\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), httpError);
                    u.a(8);
                    rVar.a(60009, null);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    Logger.e("AppShare.WebShare", "types onFailure", exc);
                    u.a(8);
                    rVar.a(60009, null);
                }
            }).build().execute();
            com.xunmeng.pinduoduo.share.c.b.a(tVar.e("page_sn"), tVar.e("scene_id"));
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074Uh", "0");
        u.a(16);
        rVar.a(60003, null);
    }

    public MessageReceiver registerAsyncReceiver(final String str, final r<JSONObject> rVar) {
        MessageReceiver messageReceiver = new MessageReceiver(str, rVar) { // from class: com.xunmeng.pinduoduo.share.web.j

            /* renamed from: a  reason: collision with root package name */
            private final String f20794a;
            private final r b;

            @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
            public void onReceive(Message0 message0) {
                WebShare.lambda$registerAsyncReceiver$3$WebShare(this.f20794a, this.b, message0);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20794a = str;
                this.b = rVar;
            }
        };
        MessageCenter.getInstance().register(messageReceiver, str);
        return messageReceiver;
    }

    public void shareCipher(t tVar, a aVar, final r<JSONObject> rVar) {
        u.a(17);
        final String b = aVar.b();
        if (!TextUtils.isEmpty(b) && sEnabledCipherPages.contains(b)) {
            final com.xunmeng.pinduoduo.share.web.a.a f = com.xunmeng.pinduoduo.share.web.a.a.f(tVar.f20800a);
            if (f == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074SU", "0");
                rVar.a(60003, null);
                return;
            }
            Logger.logI("AppShare.WebShare", f.toString(), "0");
            if (TextUtils.isEmpty(f.f20791a)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074Ta", "0");
                rVar.a(60003, null);
                return;
            }
            final Context a2 = aVar.a();
            if (TextUtils.isEmpty(f.b)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Tw", "0");
                handleTextCipher(a2, b, f, rVar);
                return;
            } else if (com.xunmeng.pinduoduo.share.utils.v.b()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Tx", "0");
                handleTextAndImageCiphers(a2, b, f, rVar);
                return;
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ty", "0");
                com.xunmeng.pinduoduo.share.utils.v.c(new com.xunmeng.pinduoduo.share.a.b() { // from class: com.xunmeng.pinduoduo.share.web.WebShare.1
                    @Override // com.xunmeng.pinduoduo.share.a.b
                    public void f() {
                        WebShare.this.handleTextAndImageCiphers(a2, b, f, rVar);
                    }

                    @Override // com.xunmeng.pinduoduo.share.a.b
                    public void g() {
                        rVar.a(60150, null);
                    }
                });
                return;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074ST\u0005\u0007%s", "0", b);
        u.a(18);
        rVar.a(60150, null);
    }

    public void showSharePage(t tVar, a aVar, r<JSONObject> rVar) throws JSONException {
        int i;
        String e = tVar.e("page_sn");
        if (TextUtils.isEmpty(e)) {
            e = aVar.b();
        }
        String e2 = tVar.e("page_el_sn");
        JSONObject b = tVar.b("risk_param");
        String e3 = tVar.e("title");
        String e4 = tVar.e("message");
        String e5 = tVar.e("thumb_url");
        String e6 = tVar.e("image_url");
        String str = null;
        if (!TextUtils.isEmpty(e6)) {
            str = new JSONObject().put("template", "plain").put("image_params", new JSONObject().put("image_url", e6)).toString();
        }
        String e7 = tVar.e("share_url");
        String e8 = tVar.e("mini_object_path");
        String e9 = tVar.e("mini_object_id");
        String str2 = "title";
        boolean h = tVar.h("with_share_ticket", true);
        HashMap<String, String> json2Map = JSONFormatUtils.json2Map(tVar.b("cipher_content"));
        HashMap<String, String> json2Map2 = JSONFormatUtils.json2Map(tVar.b("cipher_window"));
        String e10 = tVar.e("pdd_timeline_info");
        JSONArray c = tVar.c("hint");
        JSONArray c2 = tVar.c("hint_detail");
        JSONArray c3 = tVar.c("disabled_channels");
        JSONArray c4 = tVar.c("enabled_channels");
        JSONArray c5 = tVar.c("custom_channels");
        int f = tVar.f("icon_alignment", 0);
        r<JSONObject> c6 = aVar.c("channel_selection_callback");
        r<JSONObject> c7 = aVar.c("async_channel_selection_callback");
        final r<JSONObject> c8 = aVar.c("share_callback");
        ai.b v = new ai.b().a(e).b(e2).e(b).f(e3).g(e4).h(e5).m(e6).i(e7).p(str).j(e8).k(e9).l(h).s(json2Map).t(json2Map2).r(e10).u(getSpannable(c)).v(getSpannable(c2));
        if (f == 1) {
            i = 8;
        } else {
            i = 4;
        }
        ai A = v.w(i).A();
        List<AppShareChannel> defaultChannels = AppShareChannel.defaultChannels();
        if (c3 != null) {
            int i2 = 0;
            while (i2 < c3.length()) {
                JSONArray jSONArray = c3;
                AppShareChannel id2Channel = id2Channel(jSONArray.getInt(i2));
                if (id2Channel != null) {
                    defaultChannels.remove(id2Channel);
                }
                i2++;
                c3 = jSONArray;
            }
        } else if (c4 != null) {
            defaultChannels.clear();
            int i3 = 0;
            while (i3 < c4.length()) {
                JSONArray jSONArray2 = c4;
                AppShareChannel id2Channel2 = id2Channel(jSONArray2.getInt(i3));
                if (id2Channel2 != null) {
                    defaultChannels.add(id2Channel2);
                }
                i3++;
                c4 = jSONArray2;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (c5 != null) {
            int i4 = 0;
            while (i4 < c5.length()) {
                JSONArray jSONArray3 = c5;
                JSONObject jSONObject = jSONArray3.getJSONObject(i4);
                String str3 = str2;
                com.xunmeng.pinduoduo.share.t tVar2 = new com.xunmeng.pinduoduo.share.t(jSONObject.optString(str3), jSONObject.optString(PayChannel.IconContentVO.TYPE_ICON));
                final r<JSONObject> d = aVar.d(jSONObject, "on_click");
                if (d != null) {
                    tVar2.d = new t.a(d) { // from class: com.xunmeng.pinduoduo.share.web.k
                        private final r b;

                        @Override // com.xunmeng.pinduoduo.share.t.a
                        public void a() {
                            this.b.a(0, null);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = d;
                        }
                    };
                }
                arrayList.add(tVar2);
                i4++;
                c5 = jSONArray3;
                str2 = str3;
            }
            if (!arrayList.isEmpty()) {
                A.O |= 2;
                MessageCenter.getInstance().register(this.mPopupDismissReceiver, "amshare_dismiss_share_page");
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        final JSONObject jSONObject3 = new JSONObject();
        ShareService.getInstance().showSharePopup(aVar.a(), A, defaultChannels, arrayList, new AnonymousClass5(arrayList, c7, jSONObject2, c6, jSONObject3), new aa(c8, jSONObject3) { // from class: com.xunmeng.pinduoduo.share.web.l
            private final r b;
            private final JSONObject c;

            @Override // com.xunmeng.pinduoduo.share.aa
            public void a(Object obj) {
                WebShare.lambda$showSharePage$5$WebShare(this.b, this.c, (aj) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = c8;
                this.c = jSONObject3;
            }
        });
    }

    public void venderAppIds(t tVar, a aVar, r<JSONObject> rVar) throws JSONException {
        String b;
        JSONArray c = tVar.c("channels");
        if (c == null) {
            rVar.a(60003, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < c.length(); i++) {
            int i2 = c.getInt(i);
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        b = null;
                    } else {
                        b = com.xunmeng.pinduoduo.j.a.a().f();
                    }
                } else {
                    b = com.xunmeng.pinduoduo.j.a.a().c();
                }
            } else {
                b = com.xunmeng.pinduoduo.j.a.a().b();
            }
            if (!TextUtils.isEmpty(b)) {
                jSONObject.put(String.valueOf(i2), b);
            }
        }
        rVar.a(0, jSONObject);
    }

    private void handleTypeResponseHelper(String str, JSONObject jSONObject, r<JSONObject> rVar) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                sEnabledCipherPages.remove(str);
                JSONArray optJSONArray = jSONObject.optJSONArray("share_types");
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONArray optJSONArray2 = optJSONArray.optJSONObject(i).optJSONArray("share_methods");
                    for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                        if ("CIPHER_TEXT".equals(optJSONArray2.optString(i2))) {
                            sEnabledCipherPages.add(str);
                        }
                    }
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074UP\u0005\u0007%s", "0", jSONObject);
            } catch (Exception e) {
                Logger.e("AppShare.WebShare", e);
            }
        } finally {
            rVar.a(0, jSONObject);
        }
    }

    public static boolean launchApp(Context context, String str) {
        try {
            Intent d = com.xunmeng.pinduoduo.sensitive_api.d.d(context.getPackageManager(), str, "com.xunmeng.pinduoduo.share.web.WebShare");
            d.setFlags(268435456);
            com.xunmeng.pinduoduo.sa.aop.b.a(context, d, "com.xunmeng.pinduoduo.share.web.WebShare#launchApp");
            return true;
        } catch (Exception e) {
            Logger.e("AppShare.WebShare", "launch failed", e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$handleTextAndImageCiphers$2$WebShare(com.xunmeng.pinduoduo.share.web.a.a aVar, Context context, String str, r rVar, int i, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.popup.i.a().d(new ArrayList<String>(aVar, str2) { // from class: com.xunmeng.pinduoduo.share.web.WebShare.2
                final /* synthetic */ com.xunmeng.pinduoduo.share.web.a.a val$bean;
                final /* synthetic */ String val$uri;

                {
                    this.val$bean = aVar;
                    this.val$uri = str2;
                    add(aVar.f20791a);
                    add(str2);
                }
            });
            launch(context, str, aVar, rVar);
            return;
        }
        rVar.a(60000, null);
    }

    public void marketShare(t tVar, a aVar, r<JSONObject> rVar) {
        String b = aVar.b();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Uf\u0005\u0007%s", "0", b);
        if (TextUtils.isEmpty(b)) {
            rVar.a(60150, null);
            return;
        }
        int g = tVar.g("type");
        if (g != 1) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Ug\u0005\u0007%d", "0", Integer.valueOf(g));
            rVar.a(60003, null);
            return;
        }
        c.a(aVar.a(), tVar.c("image_urls"), rVar);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent
    public void onDestroy() {
        MessageCenter.getInstance().unregister(this.mPopupDismissReceiver);
    }
}
