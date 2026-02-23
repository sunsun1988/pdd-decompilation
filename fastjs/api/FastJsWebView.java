package com.xunmeng.pinduoduo.fastjs.api;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.MutableContextWrapper;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import com.aimi.android.hybrid.b.m;
import com.aimi.android.hybrid.b.n;
import com.android.efix.e;
import com.android.meco.base.WebViewType;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import com.xunmeng.pinduoduo.fastjs.utils.f;
import com.xunmeng.pinduoduo.fastjs.utils.j;
import com.xunmeng.pinduoduo.fastjs.utils.o;
import com.xunmeng.pinduoduo.fastjs.utils.r;
import com.xunmeng.pinduoduo.fastjs.utils.t;
import com.xunmeng.pinduoduo.fastjs.utils.w;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import meco.webkit.WebMessage;
import meco.webkit.WebMessagePort;
import mecox.webkit.TouchEventDelegate;
import mecox.webkit.WebSettings;
import mecox.webkit.WebView;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class FastJsWebView extends FrameLayout implements n {
    private static boolean am = true;
    private static int an;
    private static String aq;
    private static final Map<String, WeakReference<t>> au;
    public static com.android.efix.a d;
    public static final boolean f;
    private final String W;
    private boolean aa;
    private m ab;
    private mecox.provider.b ac;
    private ViewGroup ad;
    private c ae;
    private long af;
    private long ag;
    private long ah;
    private long ai;
    private int aj;
    private int ak;
    private boolean al;
    private int ao;
    private boolean ap;
    private final HashMap<String, Object> ar;
    private FastJS.WebViewKernelSpecificType at;
    private final com.xunmeng.pinduoduo.fastjs.api.a.a av;
    private b aw;
    private c ax;
    public static volatile AtomicInteger e = new AtomicInteger();
    private static final boolean as = com.xunmeng.pinduoduo.apollo.a.l().s("ab_enable_pre_update_runningdata_5590", true);

    private static void aA(mecox.provider.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, null, d, true, 6182).f1422a) {
            return;
        }
        bVar.destroy();
        com.xunmeng.pinduoduo.fastjs.api.a.a.c--;
    }

    private void aB(long j, mecox.provider.b bVar) {
        StringBuilder sb;
        StringBuilder sb2;
        if (com.android.efix.d.c(new Object[]{new Long(j), bVar}, this, d, false, 6188).f1422a) {
            return;
        }
        String aK = aK(getWebViewType());
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073nS\u0005\u0007%s", "0", aK);
        com.xunmeng.pinduoduo.fastjs.f.a.b("FastJsWebView", "[pdd_verify---]:traceCreateWebView: web view name: %s", aK);
        Object[] objArr = new Object[2];
        if (am) {
            sb = new StringBuilder();
            sb.append("cold_create_time_");
        } else {
            sb = new StringBuilder();
            sb.append("hot_create_time_");
        }
        sb.append(aK);
        objArr[0] = sb.toString();
        objArr[1] = Long.valueOf(j);
        Logger.logI("FastJsWebView", "[pdd_verify---]:traceCreateWebView: %s: %d", "0", objArr);
        Object[] objArr2 = new Object[2];
        if (am) {
            sb2 = new StringBuilder();
            sb2.append("cold_create_time_");
        } else {
            sb2 = new StringBuilder();
            sb2.append("hot_create_time_");
        }
        sb2.append(aK);
        objArr2[0] = sb2.toString();
        objArr2[1] = Long.valueOf(j);
        com.xunmeng.pinduoduo.fastjs.f.a.b("FastJsWebView", "[pdd_verify---]:traceCreateWebView: %s: %d", objArr2);
        WebSettings settings = bVar.getSettings();
        if (settings != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ok\u0005\u0007%s", "0", settings.getUserAgentString());
            com.xunmeng.pinduoduo.fastjs.f.a.b("FastJsWebView", "[pdd_verify---]:traceCreateWebView: userAgent: %s", settings.getUserAgentString());
        }
        am = false;
    }

    private void aD(Throwable th, String str) {
        Throwable cause;
        if (!com.android.efix.d.c(new Object[]{th, str}, this, d, false, 6197).f1422a && (cause = th.getCause()) != null) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "exp_type", str);
            HashMap hashMap2 = new HashMap();
            l.I(hashMap2, "exp_cause", cause.toString());
            l.I(hashMap2, "exp_stack", Log.getStackTraceString(th));
            ITracker.PMMReport().customReport(new c.a().q(90331L).l(hashMap).n(hashMap2).o(null).p(null).v());
        }
    }

    private mecox.provider.b aE() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6201);
        if (c.f1422a) {
            return (mecox.provider.b) c.b;
        }
        com.xunmeng.pinduoduo.fastjs.e.b.f14908a.h(false);
        mecox.provider.b webViewInstance = getWebViewInstance();
        if (webViewInstance != null) {
            com.xunmeng.pinduoduo.fastjs.i.a.a(webViewInstance.getSettings());
            com.xunmeng.pinduoduo.fastjs.api.a.a.c++;
            com.xunmeng.pinduoduo.fastjs.api.a.a aVar = this.av;
            int i = com.xunmeng.pinduoduo.fastjs.api.a.a.f14897a + 1;
            com.xunmeng.pinduoduo.fastjs.api.a.a.f14897a = i;
            aVar.d = i;
        }
        return webViewInstance;
    }

    private mecox.provider.b aG() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6208);
        if (c.f1422a) {
            return (mecox.provider.b) c.b;
        }
        try {
            return new WebView(getContext());
        } catch (Throwable th) {
            Logger.w("FastJsWebView", "createWebViewSafe, create system webview failed", th);
            if (com.xunmeng.pinduoduo.fastjs.utils.d.a(th)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073qj", "0");
                SysWebViewMissingView sysWebViewMissingView = new SysWebViewMissingView(getContext());
                aH(th, 1);
                return sysWebViewMissingView;
            }
            return aF(th);
        }
    }

    private void aH(final Throwable th, final int i) {
        if (com.android.efix.d.c(new Object[]{th, new Integer(i)}, this, d, false, 6209).f1422a) {
            return;
        }
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).post("FastJsWebView#reportSysWebViewError", new Runnable() { // from class: com.xunmeng.pinduoduo.fastjs.api.FastJsWebView.1
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.common.track.a.a().c(FastJsWebView.this.getContext()).e(30517).d(i).f(Log.getStackTraceString(th)).l();
            }
        });
    }

    private int aI(mecox.provider.b bVar) {
        e c = com.android.efix.d.c(new Object[]{bVar}, this, d, false, 6211);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int b = l.b(AnonymousClass3.f14893a, bVar.getWebViewType().ordinal());
        if (b != 1) {
            if (b != 2) {
                return 8;
            }
            this.at = FastJS.WebViewKernelSpecificType.SYSTEM;
            return 1;
        }
        this.at = FastJS.WebViewKernelSpecificType.MECO;
        return 7;
    }

    private void aJ() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 6214).f1422a) {
            return;
        }
        String aK = aK(this.aj);
        if (!TextUtils.equals(aq, aK)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qu\u0005\u0007%s\u0005\u0007%s", "0", aq, aK);
            HashMap hashMap = new HashMap();
            l.I(hashMap, "firstType", aq);
            l.I(hashMap, "currentType", aK);
            HashMap hashMap2 = new HashMap();
            l.I(hashMap2, "stack", Log.getStackTraceString(new Throwable()));
            com.aimi.android.common.cmt.a.a().E(10983L, hashMap, hashMap2, null);
        }
    }

    private static String aK(int i) {
        if (i != 1) {
            if (i != 7) {
                if (i != 8) {
                    return EBizType.UNKNOWN_BIZCODE;
                }
                return "WEBVIEW_NOT_AVAILABLE";
            }
            return "MECO";
        }
        return "SYSTEM";
    }

    private String aL(int i) {
        if (i != 1) {
            if (i != 7) {
                if (i != 8) {
                    return EBizType.UNKNOWN_BIZCODE;
                }
                return "WEBVIEW_NOT_AVAILABLE";
            }
            return "MECO";
        }
        return "SYSTEM";
    }

    private void aM(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, d, false, 6227).f1422a && as) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073rb", "0");
            q(str);
        }
    }

    private boolean aN() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6237);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_disable_add_js_interface_5580", false) && Build.VERSION.SDK_INT <= 17;
    }

    private void aP(String str, ValueCallback valueCallback) {
        if (com.android.efix.d.c(new Object[]{str, valueCallback}, this, d, false, 6430).f1422a) {
            return;
        }
        String str2 = this.W;
        Logger.logD(str2, "callJsWithLoadUrl: " + str, "0");
        try {
            this.ac.loadUrl(String.format("javascript:%s", str));
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073th\u0005\u0007%s", "0", Log.getStackTraceString(th));
        }
    }

    private void ay() {
        ViewGroup viewGroup;
        if (com.android.efix.d.c(new Object[0], this, d, false, 6166).f1422a) {
            return;
        }
        this.af = SystemClock.elapsedRealtime();
        FastJS.ensureInit(NewBaseApplication.getContext());
        int incrementAndGet = e.incrementAndGet();
        int i = an + 1;
        an = i;
        this.ao = i;
        Logger.logD(com.pushsdk.a.d, "\u0005\u00073n0\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i), Integer.valueOf(this.ao), Integer.valueOf(incrementAndGet));
        this.ae = new c();
        this.ag = SystemClock.elapsedRealtime();
        this.ac = aE();
        this.ah = SystemClock.elapsedRealtime();
        mecox.provider.b bVar = this.ac;
        this.ad = (ViewGroup) bVar;
        setWebViewType(bVar);
        aJ();
        if (Build.VERSION.SDK_INT >= 16 && (viewGroup = this.ad) != null) {
            viewGroup.setBackground(getBackground());
        }
        super.addView(this.ad, new FrameLayout.LayoutParams(-1, -1));
        this.ae.f14899a = this;
        this.ac.setWebViewClient(this.ae);
        this.ac.setWebChromeClient(new b());
        aB(this.ah - this.ag, this.ac);
        com.xunmeng.pinduoduo.fastjs.utils.m.c(aL(getWebViewType()));
        com.xunmeng.pinduoduo.fastjs.utils.m.d(aK(this.aj));
        this.ai = SystemClock.elapsedRealtime();
    }

    private void az() {
        ViewGroup viewGroup;
        if (com.android.efix.d.c(new Object[0], this, d, false, 6170).f1422a) {
            return;
        }
        e.incrementAndGet();
        int i = an + 1;
        an = i;
        this.ao = i;
        if (this.ae == null) {
            this.ae = new c();
        }
        mecox.provider.b aE = aE();
        this.ac = aE;
        this.ad = (ViewGroup) aE;
        setWebViewType(aE);
        aJ();
        if (Build.VERSION.SDK_INT >= 16 && (viewGroup = this.ad) != null) {
            viewGroup.setBackground(getBackground());
        }
        super.addView(this.ad, new FrameLayout.LayoutParams(-1, -1));
        this.ae.f14899a = this;
        this.ac.setWebViewClient(this.ae);
        this.ac.setWebChromeClient(new b());
    }

    public static void g(WebView webView, t tVar) {
        if (com.android.efix.d.c(new Object[]{webView, tVar}, null, d, true, 6162).f1422a) {
            return;
        }
        l.I(au, Integer.toHexString(System.identityHashCode(webView)), new WeakReference(tVar));
    }

    private mecox.provider.b getWebViewInstance() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6192);
        if (c.f1422a) {
            return (mecox.provider.b) c.b;
        }
        Context context = getContext();
        com.xunmeng.pinduoduo.fastjs.precreate.d b = com.xunmeng.pinduoduo.fastjs.precreate.a.b();
        WebViewType webViewType = mecox.c.b.f26391a;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ol\u0005\u0007%s", "0", webViewType);
        if (b != null && b.f14934a != null) {
            WebView webView = null;
            try {
                WebViewType webViewType2 = b.f14934a.getWebViewType();
                if (webViewType2 == webViewType) {
                    webView = (WebView) b.f14934a;
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073ow\u0005\u0007%s", "0", webViewType2);
                }
                if (webView != null) {
                    setWebViewInitStatus(b.b);
                    setNeedClearHistory(true);
                    ((MutableContextWrapper) webView.getContext()).setBaseContext(context);
                    if (webViewType == WebViewType.MECO && f) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073pg", "0");
                        webView.onResume();
                    }
                    return webView;
                }
            } catch (Throwable th) {
                Logger.e("FastJsWebView", "getWebViewInstance", th);
                aD(th, "process_pre_instance");
            }
            setWebViewInitStatus(aC(webViewType));
            return aG();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ov", "0");
        setWebViewInitStatus(aC(webViewType));
        return aG();
    }

    public static void n(mecox.provider.b bVar) {
        WeakReference weakReference;
        t tVar = null;
        if (com.android.efix.d.c(new Object[]{bVar}, null, d, true, 6220).f1422a || bVar == null) {
            return;
        }
        if ((bVar instanceof WebView) && (weakReference = (WeakReference) l.h(au, Integer.toHexString(System.identityHashCode(bVar)))) != null) {
            tVar = (t) weakReference.get();
        }
        if (tVar != null) {
            tVar.a();
        }
        Logger.logI("FastJsWebView", "destroyWebView: destroyWebView " + bVar, "0");
        aA(bVar);
        f.c(l.q(bVar));
    }

    private void setWebViewType(mecox.provider.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, d, false, 6213).f1422a) {
            return;
        }
        int aI = aI(bVar);
        this.aj = aI;
        if (aq == null) {
            aq = aK(aI);
            String str = this.W;
            Logger.logI(str, "setWebViewType, firstCreatedWebViewType: " + aq, "0");
        }
        String str2 = this.W;
        Logger.logI(str2, "setWebViewType : " + aK(this.aj), "0");
    }

    public boolean A(MotionEvent motionEvent) {
        e c = com.android.efix.d.c(new Object[]{motionEvent}, this, d, false, 6296);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.ac.super_dispatchTouchEvent(motionEvent);
    }

    public boolean B(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        e c = com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4), new Integer(i5), new Integer(i6), new Integer(i7), new Integer(i8), new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 6300);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.ac.super_overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }

    public void C() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 6345).f1422a) {
            return;
        }
        aM(this.ac.getUrl());
        this.ac.reload();
    }

    public boolean D() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6346);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.ac.canGoBack();
    }

    public void E() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 6347).f1422a) {
            return;
        }
        this.ac.goBack();
    }

    public boolean F() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6348);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.ac.canGoForward();
    }

    public void G() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 6349).f1422a) {
            return;
        }
        this.ac.goForward();
    }

    public void H() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 6371).f1422a) {
            return;
        }
        this.ac.onPause();
    }

    public void I() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 6372).f1422a) {
            return;
        }
        this.ac.onResume();
    }

    public void J(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 6373).f1422a) {
            return;
        }
        this.ac.clearCache(z);
    }

    public void K() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 6375).f1422a) {
            return;
        }
        this.ac.clearHistory();
    }

    public WebMessagePort[] L() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6419);
        if (c.f1422a) {
            return (WebMessagePort[]) c.b;
        }
        return this.ac.createWebMessageChannel();
    }

    public void M(WebMessage webMessage, Uri uri) {
        if (com.android.efix.d.c(new Object[]{webMessage, uri}, this, d, false, 6420).f1422a) {
            return;
        }
        this.ac.postWebMessage(webMessage, uri);
    }

    public void N() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 6423).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073sD", "0");
        n(this.ac);
        this.aa = true;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073t8\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(an), Integer.valueOf(this.ao), Integer.valueOf(e.decrementAndGet()));
    }

    public boolean O() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6427);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return j.a() && this.ac.getWebViewType() == WebViewType.MECO && mecox.c.a.f();
    }

    public void P() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 6431).f1422a) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(this);
        while (!linkedList.isEmpty()) {
            View view = (View) linkedList.poll();
            if (view != null) {
                String simpleName = view.getClass().getSimpleName();
                if (TextUtils.isEmpty(simpleName)) {
                    continue;
                } else if (!simpleName.endsWith("InnerWebView") && !simpleName.endsWith("SysWebView")) {
                    if (view instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view;
                        int childCount = viewGroup.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            linkedList.offer(viewGroup.getChildAt(i));
                        }
                    }
                } else {
                    view.setLayerType(1, null);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public byte[] Q(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        e c = com.android.efix.d.c(new Object[]{str}, this, d, false, 6433);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        int i = this.aj;
        Closeable closeable = null;
        if (i != 1) {
            if (i != 7) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073tN\u0005\u0007%d", "0", Integer.valueOf(i));
                return null;
            }
            mecox.provider.b bVar = this.ac;
            Bitmap a2 = r.a(bVar, str);
            try {
                if (a2 != null) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                    } catch (Exception e2) {
                        e = e2;
                        byteArrayOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        a2.recycle();
                        com.android.meco.base.utils.c.a(closeable);
                        throw th;
                    }
                    try {
                        a2.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                        byteArrayOutputStream.close();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        a2.recycle();
                        com.android.meco.base.utils.c.a(byteArrayOutputStream);
                        return byteArray;
                    } catch (Exception e3) {
                        e = e3;
                        Logger.e("FastJsWebView", "getCachedImage: meco failed", e);
                        a2.recycle();
                        com.android.meco.base.utils.c.a(byteArrayOutputStream);
                        return null;
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                closeable = bVar;
            }
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073tM", "0");
            return null;
        }
    }

    public void R(Window window, d dVar) {
        if (com.android.efix.d.c(new Object[]{window, dVar}, this, d, false, 6437).f1422a) {
            return;
        }
        if (window != null && dVar != null) {
            int i = this.aj;
            if (i != 1) {
                if (i != 7) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00073tV\u0005\u0007%d", "0", Integer.valueOf(i));
                    dVar.a(null);
                    return;
                }
                r.b(this.ac, window, dVar);
                return;
            }
            dVar.a(S());
            return;
        }
        throw new IllegalArgumentException(h.h("Args can not be null, window %s, callback %s", com.android.meco.base.utils.h.a(window), com.android.meco.base.utils.h.a(dVar)));
    }

    public Bitmap S() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6440);
        if (c.f1422a) {
            return (Bitmap) c.b;
        }
        try {
            int computeVerticalScrollRange = computeVerticalScrollRange();
            int computeHorizontalScrollRange = computeHorizontalScrollRange();
            WebView webView = (WebView) this.ac;
            if (Build.VERSION.SDK_INT < 21) {
                Bitmap createBitmap = Bitmap.createBitmap(computeHorizontalScrollRange, computeVerticalScrollRange, Bitmap.Config.RGB_565);
                Canvas canvas = new Canvas(createBitmap);
                canvas.drawColor(-1);
                ((ViewGroup) this.ac).draw(canvas);
                return createBitmap;
            }
            return null;
        } catch (Throwable th) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00073tW\u0005\u0007%s", "0", Log.getStackTraceString(th));
            return null;
        }
    }

    public void T() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 6443).f1422a) {
            return;
        }
        mecox.provider.b bVar = this.ac;
        if (bVar instanceof WebView) {
            com.android.meco.base.d.c mecoSettings = bVar.getMecoSettings();
            if (mecoSettings != null) {
                mecoSettings.a(true);
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073tX", "0");
    }

    @Override // com.aimi.android.hybrid.b.n
    public void a(Object obj, String str) {
        if (com.android.efix.d.c(new Object[]{obj, str}, this, d, false, 6230).f1422a) {
            return;
        }
        if (aN()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073rN\u0005\u0007%d", "0", Integer.valueOf(Build.VERSION.SDK_INT));
            return;
        }
        this.ac.addJavascriptInterface(obj, str);
        l.K(this.ar, str, obj);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, d, false, 6254).f1422a) {
            return;
        }
        mecox.provider.b bVar = this.ac;
        if (bVar instanceof WebView) {
            ((WebView) bVar).addView(view);
        }
    }

    @Override // com.aimi.android.hybrid.b.n
    public void b(final String str, final ValueCallback valueCallback) {
        if (com.android.efix.d.c(new Object[]{str, valueCallback}, this, d, false, 6412).f1422a) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            aO(str, valueCallback);
        } else {
            com.aimi.android.hybrid.i.a.f1160a.post("FastJsWebView#evaluateJavascript", new Runnable() { // from class: com.xunmeng.pinduoduo.fastjs.api.FastJsWebView.2
                @Override // java.lang.Runnable
                public void run() {
                    FastJsWebView.this.aO(str, valueCallback);
                }
            });
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6388);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.ac.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6382);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.ac.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6381);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.ac.computeHorizontalScrollRange();
    }

    @Override // android.view.View
    public void computeScroll() {
        ViewGroup viewGroup;
        if (!com.android.efix.d.c(new Object[0], this, d, false, 6316).f1422a && (viewGroup = this.ad) != null) {
            viewGroup.computeScroll();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6386);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.ac.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6384);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.ac.computeVerticalScrollOffset();
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6383);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.ac.computeVerticalScrollRange();
    }

    public SslCertificate getCertificate() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6336);
        if (c.f1422a) {
            return (SslCertificate) c.b;
        }
        return this.ac.getCertificate();
    }

    public int getContentHeight() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6365);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.ac.getContentHeight();
    }

    public Bitmap getFavicon() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6363);
        if (c.f1422a) {
            return (Bitmap) c.b;
        }
        return this.ac.getFavicon();
    }

    public com.android.meco.base.d.a getMecoExtension() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6447);
        if (c.f1422a) {
            return (com.android.meco.base.d.a) c.b;
        }
        mecox.provider.b bVar = this.ac;
        if (bVar instanceof WebView) {
            return ((WebView) bVar).getMecoExtension();
        }
        return null;
    }

    public String getOriginalUrl() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6361);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.ac.getOriginalUrl();
    }

    public int getProgress() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6364);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.ac.getProgress();
    }

    public float getScale() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6366);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        return this.ac.getScale();
    }

    @Override // android.view.View
    public int getScrollBarDefaultDelayBeforeFade() {
        ViewGroup viewGroup;
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6328);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (Build.VERSION.SDK_INT < 16 || (viewGroup = this.ad) == null) {
            return 0;
        }
        return viewGroup.getScrollBarDefaultDelayBeforeFade();
    }

    @Override // android.view.View
    public int getScrollBarFadeDuration() {
        ViewGroup viewGroup;
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6329);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (Build.VERSION.SDK_INT < 16 || (viewGroup = this.ad) == null) {
            return 0;
        }
        return viewGroup.getScrollBarFadeDuration();
    }

    @Override // android.view.View
    public int getScrollBarSize() {
        ViewGroup viewGroup;
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6331);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (Build.VERSION.SDK_INT < 16 || (viewGroup = this.ad) == null) {
            return 0;
        }
        return viewGroup.getScrollBarSize();
    }

    @Override // android.view.View
    public int getScrollBarStyle() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6332);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        ViewGroup viewGroup = this.ad;
        if (viewGroup != null) {
            return viewGroup.getScrollBarStyle();
        }
        return 0;
    }

    public WebSettings getSettings() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6344);
        if (c.f1422a) {
            return (WebSettings) c.b;
        }
        return this.ac.getSettings();
    }

    public String getTitle() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6362);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.ac.getTitle();
    }

    public String getUrl() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6360);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.ac.getUrl();
    }

    public int getWebScrollX() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6407);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.ac.getWebScrollX();
    }

    public int getWebScrollY() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6410);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.ac.getWebScrollY();
    }

    public String getWebViewName() {
        e c = com.android.efix.d.c(new Object[0], this, d, false, 6149);
        if (c.f1422a) {
            return (String) c.b;
        }
        return aK(this.aj);
    }

    public void h() {
        if (!com.android.efix.d.c(new Object[0], this, d, false, 6173).f1422a && !this.ar.isEmpty() && this.ac != null) {
            for (Map.Entry<String, Object> entry : this.ar.entrySet()) {
                this.ac.addJavascriptInterface(entry.getValue(), entry.getKey());
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073nc\u0005\u0007%s", "0", entry.getKey());
            }
        }
    }

    public void i() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 6176).f1422a || this.ap) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073nd\u0005\u0007%s", "0", this.ad);
        super.removeView(this.ad);
    }

    public void j() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 6178).f1422a || this.ap) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073nF\u0005\u0007%s", "0", this.ad);
        super.addView(this.ad, new FrameLayout.LayoutParams(-1, -1));
    }

    public void k() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 6180).f1422a || this.ap) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073nG\u0005\u0007%s", "0", this.ad);
        super.removeView(this.ad);
        ViewGroup viewGroup = this.ad;
        if (viewGroup instanceof mecox.provider.b) {
            aA((mecox.provider.b) viewGroup);
            f.c(l.q(this.ad));
            e.decrementAndGet();
        }
        this.ad = null;
        this.ap = true;
    }

    public void l(Runnable runnable) {
        if (!com.android.efix.d.c(new Object[]{runnable}, this, d, false, 6185).f1422a && this.ap) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073nR\u0005\u0007%s", "0", this.ad);
            az();
            if (runnable != null) {
                runnable.run();
            }
            h();
            this.ap = false;
        }
    }

    public void o(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, d, false, 6225).f1422a) {
            return;
        }
        if (as) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qv", "0");
        } else if (getRunningData().b) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073r1\u0005\u0007%s\u0005\u0007%d", "0", str, Integer.valueOf(getRunningData().f1147a));
            getRunningData().b = false;
        } else {
            q(str);
        }
    }

    public void p(String str, boolean z) {
        if (!com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 6226).f1422a && !z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073r2", "0");
            aM(str);
        }
    }

    public void q(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, d, false, 6228).f1422a) {
            return;
        }
        m mVar = new m();
        mVar.f1147a = getRunningData().f1147a + 1;
        mVar.c(str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073rM\u0005\u0007%s\u0005\u0007%d\u0005\u0007%d", "0", str, Integer.valueOf(getRunningData().f1147a), Integer.valueOf(mVar.f1147a));
        setRunningData(mVar);
    }

    public void r(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, d, false, 6234).f1422a) {
            return;
        }
        if (aN()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073rU\u0005\u0007%d", "0", Integer.valueOf(Build.VERSION.SDK_INT));
            return;
        }
        this.ac.removeJavascriptInterface(str);
        this.ar.remove(str);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, d, false, 6260).f1422a) {
            return;
        }
        mecox.provider.b bVar = this.ac;
        if (bVar instanceof WebView) {
            ((WebView) bVar).removeView(view);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        e c = com.android.efix.d.c(new Object[]{view, rect, new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 6318);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        ViewGroup viewGroup = this.ad;
        if (viewGroup == null) {
            return false;
        }
        return viewGroup.requestChildRectangleOnScreen(view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i, Rect rect) {
        e c = com.android.efix.d.c(new Object[]{new Integer(i), rect}, this, d, false, 6334);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        ViewGroup viewGroup = this.ad;
        if (viewGroup == null) {
            return false;
        }
        return viewGroup.requestFocus(i, rect);
    }

    public void s(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, d, false, 6241).f1422a) {
            return;
        }
        t(str, null);
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        ViewGroup viewGroup;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, d, false, 6390).f1422a && (viewGroup = this.ad) != null) {
            viewGroup.scrollBy(i, i2);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        ViewGroup viewGroup;
        if (!com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, d, false, 6393).f1422a && (viewGroup = this.ad) != null) {
            viewGroup.scrollTo(i, i2);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (com.android.efix.d.c(new Object[]{drawable}, this, d, false, 6321).f1422a) {
            return;
        }
        super.setBackground(drawable);
        if (this.ad != null && Build.VERSION.SDK_INT >= 16) {
            this.ad.setBackground(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        ViewGroup viewGroup;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, d, false, 6323).f1422a && (viewGroup = this.ad) != null) {
            viewGroup.setBackgroundColor(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        ViewGroup viewGroup;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, d, false, 6324).f1422a && (viewGroup = this.ad) != null) {
            viewGroup.setBackgroundResource(i);
        }
    }

    public void setDownloadListener(DownloadListener downloadListener) {
        if (com.android.efix.d.c(new Object[]{downloadListener}, this, d, false, 6378).f1422a) {
            return;
        }
        this.ac.setDownloadListener(downloadListener);
    }

    public void setHorizontalScrollbarOverlay(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 6305).f1422a) {
            return;
        }
        this.ac.setHorizontalScrollbarOverlay(z);
    }

    public void setInitialScale(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, d, false, 6356).f1422a) {
            return;
        }
        this.ac.setInitialScale(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setNeedClearHistory(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 6218).f1422a) {
            return;
        }
        String str = this.W;
        Logger.logI(str, "setNeedClearHistory : " + z, "0");
        this.al = z;
    }

    public void setNetworkAvailable(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 6337).f1422a) {
            return;
        }
        this.ac.setNetworkAvailable(z);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        ViewGroup viewGroup;
        if (!com.android.efix.d.c(new Object[]{onTouchListener}, this, d, false, 6396).f1422a && (viewGroup = this.ad) != null) {
            viewGroup.setOnTouchListener(onTouchListener);
        }
    }

    @Override // android.view.View
    public void setScrollBarStyle(int i) {
        ViewGroup viewGroup;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, d, false, 6302).f1422a && (viewGroup = this.ad) != null) {
            viewGroup.setScrollBarStyle(i);
        }
    }

    public void setTouchEventDelegate(TouchEventDelegate touchEventDelegate) {
        if (com.android.efix.d.c(new Object[]{touchEventDelegate}, this, d, false, 6281).f1422a) {
            return;
        }
        this.ac.setTouchEventDelegate(touchEventDelegate);
    }

    public void setVerticalScrollbarOverlay(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 6308).f1422a) {
            return;
        }
        this.ac.setVerticalScrollbarOverlay(z);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, d, false, 6326).f1422a) {
            return;
        }
        super.setVisibility(i);
        ViewGroup viewGroup = this.ad;
        if (viewGroup != null) {
            viewGroup.setVisibility(i);
        }
    }

    public void setWebChromeClient(b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, d, false, 6223).f1422a) {
            return;
        }
        this.aw = bVar;
        bVar.f14898a = this;
        this.ac.setWebChromeClient(bVar);
    }

    public void setWebViewClient(c cVar) {
        if (com.android.efix.d.c(new Object[]{cVar}, this, d, false, 6222).f1422a) {
            return;
        }
        this.ax = cVar;
        cVar.f14899a = this;
        this.ac.setWebViewClient(this.ax);
    }

    public void t(String str, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{str, map}, this, d, false, 6246).f1422a) {
            return;
        }
        getRunningData().b = false;
        aM(str);
        if (map != null && !map.isEmpty()) {
            this.ac.loadUrl(str, map);
        } else {
            this.ac.loadUrl(str);
        }
        com.xunmeng.pinduoduo.fastjs.api.a.a aVar = this.av;
        int i = com.xunmeng.pinduoduo.fastjs.api.a.a.b + 1;
        com.xunmeng.pinduoduo.fastjs.api.a.a.b = i;
        aVar.e = i;
        f.b(l.q(this.ac), str);
    }

    public void u(String str, String str2, String str3, String str4, String str5) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, str4, str5}, this, d, false, 6248).f1422a) {
            return;
        }
        getRunningData().b = true;
        aM(str);
        this.ac.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    public void v(int i, int i2, int i3, int i4) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4)}, this, d, false, 6284).f1422a) {
            return;
        }
        try {
            this.ac.super_onScrollChanged(i, i2, i3, i4);
        } catch (Throwable th) {
            Logger.e("FastJsWebView", "super_onScrollChanged", th);
        }
    }

    public boolean w(MotionEvent motionEvent) {
        e c = com.android.efix.d.c(new Object[]{motionEvent}, this, d, false, 6287);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.ac.super_onTouchEvent(motionEvent);
    }

    public void x(int i, int i2, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, d, false, 6289).f1422a) {
            return;
        }
        this.ac.super_onOverScrolled(i, i2, z, z2);
    }

    public void y() {
        if (com.android.efix.d.c(new Object[0], this, d, false, 6294).f1422a) {
            return;
        }
        this.ac.super_computeScroll();
    }

    public boolean z(MotionEvent motionEvent) {
        e c = com.android.efix.d.c(new Object[]{motionEvent}, this, d, false, 6295);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.ac.super_onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.fastjs.api.FastJsWebView$3  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f14893a;

        static {
            int[] iArr = new int[WebViewType.values().length];
            f14893a = iArr;
            try {
                iArr[WebViewType.MECO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14893a[WebViewType.SYSTEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a extends ContextWrapper {

        /* renamed from: a  reason: collision with root package name */
        private ApplicationInfo f14894a;

        public a(Context context) {
            super(context);
            ApplicationInfo applicationInfo = new ApplicationInfo(context.getApplicationInfo());
            this.f14894a = applicationInfo;
            applicationInfo.targetSdkVersion = 27;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public ApplicationInfo getApplicationInfo() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073n1", "0");
                return this.f14894a;
            }
            return super.getApplicationInfo();
        }
    }

    static {
        boolean z = true;
        f = (h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_enable_webview_pause_and_resume_5580", "false")) && j.a()) ? false : false;
        au = new ConcurrentHashMap();
    }

    private int aC(WebViewType webViewType) {
        if (webViewType != null && webViewType == WebViewType.MECO) {
            return 12;
        }
        return 6;
    }

    private mecox.provider.b aF(Throwable th) {
        SysWebViewMissingView sysWebViewMissingView;
        e c = com.android.efix.d.c(new Object[]{th}, this, d, false, 6205);
        if (c.f1422a) {
            return (mecox.provider.b) c.b;
        }
        try {
            if (Boolean.parseBoolean(com.xunmeng.pinduoduo.arch.config.m.j().y("mc_fix_webview_access_error", "true"))) {
                Context context = (Context) com.android.meco.base.utils.j.n(ContextWrapper.class, "mBase", getContext().getApplicationContext());
                if (w.b()) {
                    aD(th, "fix_access_error_lock");
                } else {
                    com.android.meco.base.utils.j.m(getContext().getApplicationContext(), ContextWrapper.class, "mBase", new a(context));
                    String defaultUserAgent = android.webkit.WebSettings.getDefaultUserAgent(getContext());
                    Logger.logI("FastJsWebView", "get ua done:" + defaultUserAgent, "0");
                    aD(th, "fix_access_error");
                    com.android.meco.base.utils.j.m(getContext().getApplicationContext(), ContextWrapper.class, "mBase", context);
                }
                return new WebView(getContext());
            }
            throw th;
        } catch (Throwable th2) {
            Logger.w("FastJsWebView", "createWebViewSafe, create system webview failed", th2);
            if (o.a(th2)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073pu", "0");
                sysWebViewMissingView = new SysWebViewMissingView(getContext());
                aH(th2, 2);
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073pv", "0");
                sysWebViewMissingView = new SysWebViewMissingView(getContext());
                aD(th2, "process_create_instance");
            }
            return sysWebViewMissingView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aO(String str, ValueCallback valueCallback) {
        if (com.android.efix.d.c(new Object[]{str, valueCallback}, this, d, false, 6416).f1422a) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 19) {
                if (this.ap) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073st", "0");
                    return;
                } else {
                    this.ac.evaluateJavascript(str, valueCallback);
                    return;
                }
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073sC\u0005\u0007%s", "0", Log.getStackTraceString(th));
        }
        aP(str, valueCallback);
    }

    public String getWebViewKernelSpecificTypeName() {
        return this.at.name;
    }

    public FastJsWebView(Context context) {
        super(context);
        this.W = h.h("%s, H:%s", "FastJsWebView", Integer.toHexString(System.identityHashCode(this)));
        this.ab = new m();
        this.ar = new HashMap<>();
        this.at = FastJS.WebViewKernelSpecificType.NONE;
        this.av = new com.xunmeng.pinduoduo.fastjs.api.a.a();
        ay();
    }

    public FastJsWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.W = h.h("%s, H:%s", "FastJsWebView", Integer.toHexString(System.identityHashCode(this)));
        this.ab = new m();
        this.ar = new HashMap<>();
        this.at = FastJS.WebViewKernelSpecificType.NONE;
        this.av = new com.xunmeng.pinduoduo.fastjs.api.a.a();
        ay();
    }

    public FastJsWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.W = h.h("%s, H:%s", "FastJsWebView", Integer.toHexString(System.identityHashCode(this)));
        this.ab = new m();
        this.ar = new HashMap<>();
        this.at = FastJS.WebViewKernelSpecificType.NONE;
        this.av = new com.xunmeng.pinduoduo.fastjs.api.a.a();
        ay();
    }

    @Override // com.aimi.android.hybrid.b.n
    public boolean M_() {
        return this.aa;
    }

    @Override // com.aimi.android.hybrid.b.n
    public int getEngineCount() {
        return this.ao;
    }

    public mecox.provider.b getIWebView() {
        return this.ac;
    }

    public com.xunmeng.pinduoduo.fastjs.api.a.a getIWebViewState() {
        return this.av;
    }

    public long getInitEndTime() {
        return this.ai;
    }

    public long getInitStartTime() {
        return this.af;
    }

    @Override // com.aimi.android.hybrid.b.n
    public m getRunningData() {
        return this.ab;
    }

    public View getView() {
        return this.ad;
    }

    @Deprecated
    public b getWebChromeClient() {
        return this.aw;
    }

    @Deprecated
    public c getWebViewClient() {
        return this.ax;
    }

    public int getWebViewInitStatus() {
        return this.ak;
    }

    public FastJS.WebViewKernelSpecificType getWebViewKernelSpecificType() {
        return this.at;
    }

    public int getWebViewType() {
        return this.aj;
    }

    public long getWebviewCreateEndTime() {
        return this.ah;
    }

    public long getWebviewCreateStartTime() {
        return this.ag;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean m() {
        return this.al;
    }

    public void U(Context context) {
    }

    public void setRunningData(m mVar) {
        this.ab = mVar;
    }

    public void setWebViewInitStatus(int i) {
        this.ak = i;
    }
}
