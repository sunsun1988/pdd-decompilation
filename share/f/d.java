package com.xunmeng.pinduoduo.share.f;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject;
import com.tencent.mm.opensdk.modelmsg.WXMusicObject;
import com.tencent.mm.opensdk.modelmsg.WXTextObject;
import com.tencent.mm.opensdk.modelmsg.WXVideoObject;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.share.aa;
import com.xunmeng.pinduoduo.share.ai;
import com.xunmeng.pinduoduo.share.aj;
import com.xunmeng.pinduoduo.share.aw;
import com.xunmeng.pinduoduo.share.az;
import com.xunmeng.pinduoduo.share.f.d;
import com.xunmeng.pinduoduo.share.utils.ab;
import com.xunmeng.pinduoduo.share.utils.ac;
import com.xunmeng.pinduoduo.share.utils.ad;
import com.xunmeng.pinduoduo.share.v;
import com.xunmeng.pinduoduo.share.x;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.io.File;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public aa<aj> f20753a;
    private Context o;
    private int p;
    private int q;
    private com.xunmeng.pinduoduo.share.b.a r;
    private c s;
    private com.xunmeng.pinduoduo.share.u t;
    private WXMediaMessage.IMediaObject u;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.share.f.d$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements v {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ IWXAPI f20754a;
        final /* synthetic */ SendMessageToWX.Req b;
        final /* synthetic */ WXMediaMessage c;

        @Override // com.xunmeng.pinduoduo.share.v
        public void h() {
            d.this.f20753a.a(aj.h(3));
        }

        AnonymousClass1(IWXAPI iwxapi, SendMessageToWX.Req req, WXMediaMessage wXMediaMessage) {
            this.f20754a = iwxapi;
            this.b = req;
            this.c = wXMediaMessage;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(IWXAPI iwxapi, SendMessageToWX.Req req, WXMediaMessage wXMediaMessage) {
            d.this.h(iwxapi, req, wXMediaMessage);
        }

        @Override // com.xunmeng.pinduoduo.share.v
        public void f() {
            PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.ACT);
            final IWXAPI iwxapi = this.f20754a;
            final SendMessageToWX.Req req = this.b;
            final WXMediaMessage wXMediaMessage = this.c;
            mainHandler.post("WXShare#run", new Runnable(this, iwxapi, req, wXMediaMessage) { // from class: com.xunmeng.pinduoduo.share.f.m

                /* renamed from: a  reason: collision with root package name */
                private final d.AnonymousClass1 f20760a;
                private final IWXAPI b;
                private final SendMessageToWX.Req c;
                private final WXMediaMessage d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20760a.e(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20760a = this;
                    this.b = iwxapi;
                    this.c = req;
                    this.d = wXMediaMessage;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.share.v
        public void g(AppShareChannel appShareChannel, ai aiVar) {
        }
    }

    private String A() {
        String str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074U7", "0");
        if (!TextUtils.isEmpty(this.s.d())) {
            return this.s.d();
        }
        String str2 = this.r.x;
        if (TextUtils.isEmpty(str2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074UB", "0");
            return "gh_0e7477744313";
        }
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("share.mini_program_user_name", com.pushsdk.a.d);
        if (TextUtils.isEmpty(y)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074UC", "0");
            return com.pushsdk.a.d;
        }
        try {
            str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(JSONFormatUtils.json2Map(new JSONObject(y)), str2);
        } catch (Exception e) {
            Logger.e("AppShare.WXShare", e);
            str = com.pushsdk.a.d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074UI\u0005\u0007%s", "0", str);
        return str;
    }

    public static d b(Context context) {
        return new d(context);
    }

    private boolean v() {
        int i = this.q;
        if ((i == 100 || i == 200) && !TextUtils.isEmpty(this.s.e())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void n(final byte[] bArr) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Tp", "0");
        int i = this.q;
        if (i == 102) {
            WXAppExtendObject wXAppExtendObject = new WXAppExtendObject();
            wXAppExtendObject.extInfo = this.r.o;
            this.u = wXAppExtendObject;
            z(this.o, this.r.c, this.q, this.r.l, this.r.m, bArr);
        } else if (i != 108 && i != 203) {
            if (i == 109) {
                n.a(this.p, this.r).b(this.o, this.r.l, this.f20753a);
            } else if (i != 100 && i != 200) {
                if (i != 201 && i != 103 && i != 202 && i != 104) {
                    if (i == 106) {
                        WXMusicObject wXMusicObject = new WXMusicObject();
                        wXMusicObject.musicUrl = this.r.o;
                        wXMusicObject.musicDataUrl = this.r.s;
                        this.u = wXMusicObject;
                        z(this.o, this.r.c, ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, this.r.l, this.r.m, bArr);
                        return;
                    } else if (i == 107) {
                        WXVideoObject wXVideoObject = new WXVideoObject();
                        wXVideoObject.videoUrl = this.r.o;
                        this.u = wXVideoObject;
                        z(this.o, this.r.c, 107, this.r.l, this.r.m, bArr);
                        return;
                    } else {
                        return;
                    }
                }
                com.xunmeng.pinduoduo.share.utils.e.c(this.o, this.r, new aw.b(this, bArr) { // from class: com.xunmeng.pinduoduo.share.f.f
                    private final d b;
                    private final byte[] c;

                    @Override // com.xunmeng.pinduoduo.share.aw.b
                    public void a(Bitmap bitmap, String str) {
                        this.b.j(this.c, bitmap, str);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = bArr;
                    }
                });
            } else {
                if (!TextUtils.isEmpty(this.s.e())) {
                    WXMiniProgramObject wXMiniProgramObject = new WXMiniProgramObject();
                    wXMiniProgramObject.webpageUrl = this.r.o;
                    wXMiniProgramObject.userName = A();
                    if (TextUtils.isEmpty(wXMiniProgramObject.userName)) {
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R("native", this.r.f20724a)) {
                            ToastUtil.showCustomToast("分享失败");
                        }
                        this.f20753a.a(aj.i(2, 60003));
                        return;
                    }
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("native", this.r.f20724a)) {
                        com.xunmeng.pinduoduo.share.b.a aVar = this.r;
                        aVar.w = ad.d(aVar.o, this.s.e());
                        wXMiniProgramObject.path = this.r.w;
                    } else {
                        wXMiniProgramObject.path = this.s.e();
                    }
                    wXMiniProgramObject.withShareTicket = this.r.y;
                    this.u = wXMiniProgramObject;
                } else {
                    WXWebpageObject wXWebpageObject = new WXWebpageObject();
                    wXWebpageObject.webpageUrl = this.r.o;
                    this.u = wXWebpageObject;
                }
                z(this.o, this.r.c, this.q, this.r.l, this.r.m, bArr);
            }
        } else {
            WXTextObject wXTextObject = new WXTextObject();
            wXTextObject.text = this.r.l;
            this.u = wXTextObject;
            z(this.o, this.r.c, this.q, this.r.l, this.r.m, bArr);
        }
    }

    private void x(Context context, String str, int i, String str2, String str3, byte[] bArr, String str4) {
        if (i == 202) {
            n.a(this.p, this.r).e(context, str3, str4, this.f20753a);
        } else if (i == 104) {
            n.a(this.p, this.r).c(this.o, str4, this.f20753a);
        } else {
            final WXMediaMessage wXMediaMessage = new WXMediaMessage(this.u);
            if (i != 201) {
                if (!TextUtils.isEmpty(str2) && com.xunmeng.pinduoduo.aop_defensor.l.m(str2) > 512) {
                    str2 = com.xunmeng.pinduoduo.aop_defensor.i.b(str2, 0, 512);
                }
                wXMediaMessage.title = str2;
                if (!TextUtils.isEmpty(str3) && com.xunmeng.pinduoduo.aop_defensor.l.m(str3) > 1024) {
                    str3 = com.xunmeng.pinduoduo.aop_defensor.i.b(str3, 0, 1024);
                }
                wXMediaMessage.description = str3;
                wXMediaMessage.thumbData = bArr;
            }
            final SendMessageToWX.Req req = new SendMessageToWX.Req();
            req.transaction = String.valueOf(System.currentTimeMillis());
            req.message = wXMediaMessage;
            if (i != 100 && i != 102 && i != 103 && i != 101 && i != 106 && i != 107) {
                if (i == 200 || i == 201 || i == 203) {
                    req.scene = 1;
                }
            } else {
                req.scene = 0;
            }
            String c = this.s.c(com.xunmeng.pinduoduo.j.a.a().b());
            final IWXAPI createWXAPI = WXAPIFactory.createWXAPI(this.s.b(), c, true);
            if (y()) {
                createWXAPI.registerApp(c);
            }
            createWXAPI.setLogImpl(new az("AppShare.WXShare"));
            ThreadPool.getInstance().ioTask(ThreadBiz.ACT, "WXShare#send2wx1", new Runnable(this, createWXAPI, req, wXMediaMessage) { // from class: com.xunmeng.pinduoduo.share.f.g

                /* renamed from: a  reason: collision with root package name */
                private final d f20756a;
                private final IWXAPI b;
                private final SendMessageToWX.Req c;
                private final WXMediaMessage d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20756a.g(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20756a = this;
                    this.b = createWXAPI;
                    this.c = req;
                    this.d = wXMediaMessage;
                }
            });
        }
    }

    private boolean y() {
        return AbTest.isTrue("ab_qt_enable_wx_sdk_register", false);
    }

    private void z(Context context, String str, int i, String str2, String str3, byte[] bArr) {
        x(context, str, i, str2, str3, bArr, com.pushsdk.a.d);
    }

    /* renamed from: d */
    public void h(IWXAPI iwxapi, SendMessageToWX.Req req, WXMediaMessage wXMediaMessage) {
        boolean z;
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("native", this.r.f20724a) && this.p == 10 && this.r.U != null) {
            if (this.r.U.contains("LAUNCH_ONLY")) {
                this.f20753a.a(aj.h(1));
                ab.a(1);
                return;
            } else if (this.r.U.contains("MANUAL")) {
                ToastUtil.showCustomToast(ImString.getStringForAop(this.o, R.string.share_downgrade_to_image));
                this.f20753a.a(aj.h(1));
                return;
            }
        }
        if ((this.u instanceof WXImageObject) && f() && e(iwxapi)) {
            String str = ((WXImageObject) this.u).imagePath;
            if (!TextUtils.isEmpty(str)) {
                Uri a2 = com.xunmeng.pinduoduo.permission.fileprovider.a.a(this.o, new File(str));
                this.o.grantUriPermission("com.tencent.mm", a2, 1);
                ((WXImageObject) this.u).imagePath = a2.toString();
            }
        }
        try {
            z = iwxapi.sendReq(req);
        } catch (Exception e) {
            Logger.e("AppShare.WXShare", e);
            z = false;
        }
        if (!z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074TY", "0");
            this.f20753a.a(aj.h(2));
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074TZ", "0");
            ac.b(this.p, this.r, false);
        }
        if (y()) {
            String b = com.xunmeng.pinduoduo.j.a.a().b();
            WXAPIFactory.createWXAPI(new b(this.o, this.r), b, true).registerApp(b);
        }
    }

    public boolean f() {
        if (Build.VERSION.SDK_INT >= 30) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(final IWXAPI iwxapi, final SendMessageToWX.Req req, final WXMediaMessage wXMediaMessage) {
        if (this.t != null) {
            if (this.r.M || this.r.N) {
                WXMediaMessage.IMediaObject iMediaObject = this.u;
                if (iMediaObject instanceof WXImageObject) {
                    com.xunmeng.pinduoduo.share.utils.v.f(((WXImageObject) iMediaObject).imagePath, h.b);
                }
            }
            this.t.p(com.xunmeng.pinduoduo.share.b.a.Z(this.r), new AnonymousClass1(iwxapi, req, wXMediaMessage));
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.ACT).post("WXShare#send2wx2", new Runnable(this, iwxapi, req, wXMediaMessage) { // from class: com.xunmeng.pinduoduo.share.f.i

            /* renamed from: a  reason: collision with root package name */
            private final d f20757a;
            private final IWXAPI b;
            private final SendMessageToWX.Req c;
            private final WXMediaMessage d;

            @Override // java.lang.Runnable
            public void run() {
                this.f20757a.h(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20757a = this;
                this.b = iwxapi;
                this.c = req;
                this.d = wXMediaMessage;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(int i, int i2, com.xunmeng.pinduoduo.share.b.a aVar, com.xunmeng.pinduoduo.share.u uVar, aa aaVar) {
        this.p = i;
        this.q = i2;
        this.r = aVar;
        this.s = new c(this.o, aVar);
        this.t = uVar;
        this.f20753a = aaVar;
        int i3 = 0;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Vf\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(this.p), Integer.valueOf(this.q));
        if (this.r.T != null && !this.s.a()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Vg", "0");
            this.f20753a.a(aj.i(2, 60003));
        } else if (this.q != 105) {
            Context context = this.o;
            String str = this.r.n;
            if (v()) {
                i3 = 131072;
            }
            final byte[] b = com.xunmeng.pinduoduo.share.utils.e.b(context, str, i3);
            ThreadPool.getInstance().getMainHandler(ThreadBiz.ACT).post("WXShare#share2wx2", new Runnable(this, b) { // from class: com.xunmeng.pinduoduo.share.f.k

                /* renamed from: a  reason: collision with root package name */
                private final d f20759a;
                private final byte[] b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20759a.n(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20759a = this;
                    this.b = b;
                }
            });
        } else {
            com.xunmeng.pinduoduo.share.utils.e.d(this.o, this.r, new x.a(this) { // from class: com.xunmeng.pinduoduo.share.f.l
                private final d b;

                @Override // com.xunmeng.pinduoduo.share.x.a
                public void a(List list) {
                    this.b.m(list);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(List list) {
        if (list != null && !list.isEmpty()) {
            n.a(this.p, this.r).d(this.o, list, this.f20753a);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074Vm", "0");
        aj i = aj.i(2, 3);
        i.d = "images generated failed";
        this.f20753a.a(i);
    }

    private d(Context context) {
        this.o = context;
    }

    public void c(final int i, final int i2, final com.xunmeng.pinduoduo.share.b.a aVar, final com.xunmeng.pinduoduo.share.u uVar, final aa<aj> aaVar) {
        ThreadPool.getInstance().ioTask(ThreadBiz.ACT, "WXShare#share2wx1", new Runnable(this, i, i2, aVar, uVar, aaVar) { // from class: com.xunmeng.pinduoduo.share.f.e

            /* renamed from: a  reason: collision with root package name */
            private final d f20755a;
            private final int b;
            private final int c;
            private final com.xunmeng.pinduoduo.share.b.a d;
            private final com.xunmeng.pinduoduo.share.u e;
            private final aa f;

            @Override // java.lang.Runnable
            public void run() {
                this.f20755a.l(this.b, this.c, this.d, this.e, this.f);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20755a = this;
                this.b = i;
                this.c = i2;
                this.d = aVar;
                this.e = uVar;
                this.f = aaVar;
            }
        });
    }

    public boolean e(IWXAPI iwxapi) {
        if (iwxapi.getWXAppSupportAPI() >= 654314752) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(final byte[] bArr, final Bitmap bitmap, final String str) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.ACT).post("WXShare#shareWithSingleImage", new Runnable(this, str, bitmap, bArr) { // from class: com.xunmeng.pinduoduo.share.f.j

            /* renamed from: a  reason: collision with root package name */
            private final d f20758a;
            private final String b;
            private final Bitmap c;
            private final byte[] d;

            @Override // java.lang.Runnable
            public void run() {
                this.f20758a.k(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20758a = this;
                this.b = str;
                this.c = bitmap;
                this.d = bArr;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(String str, Bitmap bitmap, byte[] bArr) {
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074UJ", "0");
            aj i = aj.i(2, 1);
            i.d = "image generated error";
            this.f20753a.a(i);
            return;
        }
        WXImageObject wXImageObject = new WXImageObject();
        this.u = wXImageObject;
        wXImageObject.imagePath = str;
        if (this.q == 103) {
            x(this.o, this.r.c, this.q, this.r.l, this.r.m, com.xunmeng.pinduoduo.basekit.util.d.h(Bitmap.createScaledBitmap(bitmap, bitmap.getWidth() / 4, bitmap.getHeight() / 4, false), 32768L), com.pushsdk.a.d);
            return;
        }
        x(this.o, this.r.c, this.q, this.r.l, this.r.m, bArr, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void i(com.xunmeng.pinduoduo.sensitive_api.storage.j jVar) {
    }
}
