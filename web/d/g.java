package com.xunmeng.pinduoduo.web.d;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.aa;
import com.xunmeng.pinduoduo.web_util.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import okhttp3.HttpUrl;
import okhttp3.m;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g implements MessageReceiver {
    private final Map<String, Boolean> l;
    private ReentrantReadWriteLock m;
    private AtomicBoolean n;
    private Map<HttpUrl, List<m>> o;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static g f25958a = new g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public synchronized void i(List<String> list) {
        if (!FastJS.isFinishInit()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075UY", "0");
        } else if (com.xunmeng.pinduoduo.fastjs.utils.b.a(list)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075UZ", "0");
        } else if (!e.a().b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075V0", "0");
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075V1", "0");
            this.l.clear();
            r(E(), list, null, e.a().d());
        }
    }

    private void C(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Vd\u0005\u0007%s\u0005\u0007%d", "0", str, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.M(this.o)));
        for (Map.Entry<HttpUrl, List<m>> entry : this.o.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(entry.getValue());
                while (V.hasNext()) {
                    m mVar = (m) V.next();
                    if (mVar != null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ve\u0005\u0007%s\u0005\u0007%s", "0", entry.getKey(), mVar.toString());
                        String j = entry.getKey().j();
                        String mVar2 = mVar.toString();
                        if (com.xunmeng.pinduoduo.web.quickcall.a.c(entry.getKey(), mVar)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00075VH", "0");
                            f.e(entry.getKey().toString(), com.xunmeng.pinduoduo.web.quickcall.a.d(mVar), "WebCookieController#processCookieCache");
                        }
                        f.e(j, mVar2, "WebCookieController#processCookieCache");
                    }
                }
            }
        }
        this.o.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str, String str2, String str3) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075S0\u0005\u0007%s\u0005\u0007%s", "0", str2, str);
        String d = e.a().d();
        Map<String, Boolean> map = this.l;
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, d + "/" + str, false);
        d(null, str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075S1\u0005\u0007%s", "0", str);
        q(null, null, true);
    }

    private List<String> E() {
        HashSet hashSet = new HashSet();
        if (com.xunmeng.pinduoduo.web_url_handler.a.a().c()) {
            List<String> h = com.xunmeng.pinduoduo.web_url_handler.a.a().h();
            if (h != null && !h.isEmpty()) {
                ArrayList arrayList = new ArrayList(h);
                hashSet.addAll(arrayList);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Wi\u0005\u0007%s", "0", arrayList);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075VR", "0");
                return new ArrayList(hashSet);
            }
        } else {
            String y = com.xunmeng.pinduoduo.apollo.a.l().y("web.cookie_url", "mobile.yangkeduo.com");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Wj\u0005\u0007%s", "0", y);
            hashSet.add(y);
        }
        if (NewAppConfig.c()) {
            hashSet.add("m.hutaojie.com");
        } else if (p.g(com.xunmeng.pinduoduo.bridge.a.s())) {
            hashSet.add("panduoduo.yangkeduo.com");
        } else if (NewAppConfig.d()) {
            hashSet.add("m-staging.yangkeduo.com");
        }
        return new ArrayList(hashSet);
    }

    private void H() {
        try {
            this.m.writeLock().lock();
            this.l.clear();
            long currentTimeMillis = System.currentTimeMillis();
            if (!e.a().b()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075X0", "0");
            } else if (!com.xunmeng.pinduoduo.web.d.a.d()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075X1", "0");
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Xf", "0");
                I();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Xg\u0005\u0007%d", "0", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            }
        } finally {
            this.m.writeLock().unlock();
        }
    }

    private void I() {
        if (f.f25957a) {
            String d = e.a().d();
            if (!TextUtils.isEmpty(d)) {
                try {
                    e.a().h("WebCookieController#realRemoveAllCookie");
                    e.a().i("WebCookieController#realRemoveAllCookie");
                    v();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075XL\u0005\u0007%s", "0", d);
                    return;
                } catch (Throwable th) {
                    Throwable th2 = new Throwable(com.xunmeng.pinduoduo.aop_defensor.h.h("%s : %s", d, Log.getStackTraceString(th)), th);
                    Logger.e("UnoCookie.WebCookieController", "removeAllCookie: ", th2);
                    w(th2, null);
                    return;
                }
            }
            return;
        }
        com.xunmeng.pinduoduo.web.d.a.b c = e.a().c();
        String d2 = e.a().d();
        if (c != null && !TextUtils.isEmpty(d2)) {
            try {
                c.i();
                c.g();
                u(c);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075XL\u0005\u0007%s", "0", d2);
            } catch (Throwable th3) {
                Throwable th4 = new Throwable(com.xunmeng.pinduoduo.aop_defensor.h.h("%s : %s", d2, Log.getStackTraceString(th3)), th3);
                Logger.e("UnoCookie.WebCookieController", "removeAllCookie: ", th4);
                w(th4, null);
            }
        }
    }

    private void J() {
        if (this.n.get()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075XW", "0");
            return;
        }
        this.n.set(true);
        if (!com.aimi.android.common.auth.b.K()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ym", "0");
            G();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Yn", "0");
    }

    private void s(String str, List<String> list, Page page, String str2) {
        try {
            this.m.readLock().lock();
            if (x(str, str2)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075SF\u0005\u0007%s", "0", str);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075SM\u0005\u0007%s", "0", str);
            if (t(str, list, page)) {
                Map<String, Boolean> map = this.l;
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, str2 + "/" + str, true);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075SN\u0005\u0007%s\u0005\u0007%d", "0", str, Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
        } finally {
            this.m.readLock().unlock();
        }
    }

    private boolean t(String str, List<String> list, Page page) {
        String str2;
        Iterator<String> it;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Iterator<String> it2;
        String str8;
        if (page != null) {
            str2 = page.o();
        } else {
            str2 = com.pushsdk.a.d;
        }
        String str9 = "\u0005\u00075Tl\u0005\u0007%s";
        String str10 = ";secure";
        String str11 = "https://";
        if (!f.f25957a) {
            String str12 = "\u0005\u00075Tl\u0005\u0007%s";
            com.xunmeng.pinduoduo.web.d.a.b c = e.a().c();
            String d = e.a().d();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075SO\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", d, str, list);
            if (c == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075U0", "0");
                return false;
            }
            try {
                Iterator<String> it3 = list.iterator();
                while (it3.hasNext()) {
                    String next = it3.next();
                    if (!TextUtils.isEmpty(next)) {
                        String g = d.g(next);
                        if (!TextUtils.isEmpty(g)) {
                            if (g.startsWith("PDDAccessToken")) {
                                if (!str.startsWith("https://") && !str.startsWith("http://")) {
                                    str5 = "https://" + str;
                                    it = it3;
                                    g = g + str10;
                                    str3 = str10;
                                    str4 = str12;
                                    Logger.logI(com.pushsdk.a.d, str4, "0", str5);
                                }
                                StringBuilder sb = new StringBuilder();
                                sb.append("https://");
                                it = it3;
                                sb.append(Uri.parse(str).getHost());
                                str5 = sb.toString();
                                g = g + str10;
                                str3 = str10;
                                str4 = str12;
                                Logger.logI(com.pushsdk.a.d, str4, "0", str5);
                            } else {
                                it = it3;
                                str3 = str10;
                                str4 = str12;
                                str5 = str;
                            }
                            str12 = str4;
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ts\u0005\u0007%b\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(com.aimi.android.common.auth.b.K()), str5, com.aimi.android.hybrid.k.a.b(g));
                            c.h(str5, g);
                        }
                    } else {
                        it = it3;
                        str3 = str10;
                    }
                    it3 = it;
                    str10 = str3;
                }
                u(c);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075TT\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", d, str, c.d(str));
                if (TextUtils.isEmpty(c.d(str))) {
                    c.a(d, str2);
                    return true;
                }
                return true;
            } catch (Throwable th) {
                Logger.e("UnoCookie.WebCookieController", "setCookie: ", th);
                Throwable th2 = new Throwable(com.xunmeng.pinduoduo.aop_defensor.h.h("%s : %s", d, Log.getStackTraceString(th)), th);
                Logger.e("UnoCookie.WebCookieController", "setCookie: ", th2);
                w(th2, page);
                return false;
            }
        }
        String d2 = e.a().d();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075SO\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", d2, str, list);
        try {
            Iterator<String> it4 = list.iterator();
            while (it4.hasNext()) {
                String next2 = it4.next();
                if (!TextUtils.isEmpty(next2)) {
                    String g2 = d.g(next2);
                    if (!TextUtils.isEmpty(g2)) {
                        if (g2.startsWith("PDDAccessToken")) {
                            if (!str.startsWith(str11) && !str.startsWith("http://")) {
                                it2 = it4;
                                str8 = str11 + str;
                                str6 = str11;
                                Logger.logI(com.pushsdk.a.d, str9, "0", str8);
                                g2 = g2 + ";secure";
                            }
                            it2 = it4;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(str11);
                            str6 = str11;
                            sb2.append(Uri.parse(str).getHost());
                            str8 = sb2.toString();
                            Logger.logI(com.pushsdk.a.d, str9, "0", str8);
                            g2 = g2 + ";secure";
                        } else {
                            str6 = str11;
                            it2 = it4;
                            str8 = str;
                        }
                        str7 = str9;
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ts\u0005\u0007%b\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(com.aimi.android.common.auth.b.K()), str8, com.aimi.android.hybrid.k.a.b(g2));
                        e.a().f(str8, g2, "WebCookieController#setCookie");
                    }
                } else {
                    str6 = str11;
                    str7 = str9;
                    it2 = it4;
                }
                it4 = it2;
                str9 = str7;
                str11 = str6;
            }
            v();
            String e = e.a().e(str, "WebCookieController#setCookie");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075TT\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", d2, str, com.aimi.android.hybrid.k.a.b(e));
            if (TextUtils.isEmpty(e)) {
                c.a(d2, str2);
                return true;
            }
            return true;
        } catch (Throwable th3) {
            Logger.e("UnoCookie.WebCookieController", "setCookie: ", th3);
            Throwable th4 = new Throwable(com.xunmeng.pinduoduo.aop_defensor.h.h("%s : %s", d2, Log.getStackTraceString(th3)), th3);
            Logger.e("UnoCookie.WebCookieController", "setCookie: ", th4);
            w(th4, page);
            return false;
        }
    }

    private void y(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        z(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(HttpUrl httpUrl, List<m> list) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.o, httpUrl, list);
        if (f.l()) {
            C("putCoookieCache");
        }
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        if (message0 != null && !TextUtils.isEmpty(message0.name)) {
            String str = message0.name;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075QM\u0005\u0007%s", "0", str);
            d dVar = new d();
            char c = 65535;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
                case -936474063:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "PDD_ID_CONFIRM_4540")) {
                        c = 0;
                        break;
                    }
                    break;
                case 617674740:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "msg_install_token_changed_5820")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1411489843:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "FastJs.message_center_finish_init")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1518565626:
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.USER_TOKEN_CHANGED)) {
                        c = 2;
                        break;
                    }
                    break;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c != 2) {
                        if (c == 3) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rv\u0005\u0007%s", "0", str);
                            B(dVar.f());
                            return;
                        }
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ru", "0");
                    F(message0);
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rt", "0");
                y(dVar.e());
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rl", "0");
            y(dVar.c());
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075QL", "0");
    }

    private g() {
        this.l = new ConcurrentHashMap();
        this.m = new ReentrantReadWriteLock();
        this.n = new AtomicBoolean(false);
        this.o = new ConcurrentHashMap();
        p();
        if (FastJS.isFinishInit()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075QE", "0");
            z(new d().f());
        }
    }

    private void B(final List<String> list) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "WebCookieController#refreshCurCookieAsync", new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.web.d.k

            /* renamed from: a  reason: collision with root package name */
            private final g f25962a;
            private final List b;

            @Override // java.lang.Runnable
            public void run() {
                this.f25962a.h(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25962a = this;
                this.b = list;
            }
        });
    }

    private boolean D(String str) {
        if (com.xunmeng.pinduoduo.web_url_handler.a.b.a()) {
            if (!com.xunmeng.pinduoduo.web_url_handler.c.d(str) && !com.xunmeng.pinduoduo.web_url_handler.a.a.a().b(str)) {
                return false;
            }
            return true;
        }
        return com.xunmeng.pinduoduo.web_url_handler.c.d(str);
    }

    private void F(final Message0 message0) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "WebCookieController#removeAllCookieAndResetAsync", new Runnable(this, message0) { // from class: com.xunmeng.pinduoduo.web.d.l

            /* renamed from: a  reason: collision with root package name */
            private final g f25963a;
            private final Message0 b;

            @Override // java.lang.Runnable
            public void run() {
                this.f25963a.g(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25963a = this;
                this.b = message0;
            }
        });
    }

    private void G() {
        H();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Wv", "0");
        c("removeCookieAndReset");
    }

    private void p() {
        MessageCenter.getInstance().register(this, Arrays.asList(BotMessageConstants.USER_TOKEN_CHANGED, "msg_install_token_changed_5820", "PDD_ID_CONFIRM_4540", "FastJs.message_center_finish_init"));
    }

    private void q(Page page, String str, boolean z) {
        if (!FastJS.isFinishInit()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075S9", "0");
        } else if (!e.a().b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Sa", "0");
        } else {
            String d = e.a().d();
            if (page != null) {
                d = s.b(page);
            }
            List<String> E = E();
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str) || !z) {
                if (!z && (E.contains(str) || D(str))) {
                    arrayList.add(str);
                }
                E = arrayList;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Sb\u0005\u0007%s", "0", E);
            r(E, new d().f(), page, d);
        }
    }

    private void r(List<String> list, List<String> list2, Page page, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Sc", "0");
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            s((String) V.next(), list2, page, str);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075SE\u0005\u0007%d", "0", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
    }

    private void u(final com.xunmeng.pinduoduo.web.d.a.b bVar) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "WebCookieController#asyncSaveCookie", new Runnable(bVar) { // from class: com.xunmeng.pinduoduo.web.d.h

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.web.d.a.b f25959a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25959a.e();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25959a = bVar;
            }
        });
    }

    private void v() {
        ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "WebCookieController#asyncSaveCookie", i.f25960a);
    }

    private void w(Throwable th, Page page) {
        if (aa.a()) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exception", com.xunmeng.pinduoduo.aop_defensor.l.r(th));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "cookie_module", "refactor");
            com.xunmeng.pinduoduo.common.track.a.a().e(30100).d(7).c(NewBaseApplication.getContext()).g(hashMap).l();
        }
        if (page != null && FastJS.useSystemKernel() && !com.xunmeng.pinduoduo.fastjs.utils.d.a(th)) {
            page.q();
        }
    }

    private boolean x(String str, String str2) {
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Map<String, Boolean> map = this.l;
        Boolean bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str2 + "/" + str);
        if (bool != null && p.g(bool)) {
            z = true;
        } else {
            z = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075UX\u0005\u0007%s\u0005\u0007%b", "0", str, Boolean.valueOf(z));
        return z;
    }

    private void z(final List<String> list) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Uno, "WebCookieController#refreshCurCookieAsync", new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.web.d.j

            /* renamed from: a  reason: collision with root package name */
            private final g f25961a;
            private final List b;

            @Override // java.lang.Runnable
            public void run() {
                this.f25961a.i(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25961a = this;
                this.b = list;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Page page, String str, String str2, String str3) {
        com.xunmeng.pinduoduo.web.d.a.b(str3);
        J();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075S8\u0005\u0007%s", "0", str2);
        q(page, str, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(String str, String str2, String str3) {
        H();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ww\u0005\u0007%s", "0", str);
        d(null, str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(Message0 message0) {
        G();
        if (!com.xunmeng.pinduoduo.router.utils.a.V()) {
            return;
        }
        Message0 message02 = new Message0("token_refreshed_after_login");
        message02.put("type", Integer.valueOf(message0.payload.optInt("status")));
        MessageCenter.getInstance().send(message02);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(List list) {
        i(list);
        if (f.f25957a) {
            C("processFastJSFinish");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static g a() {
        return a.f25958a;
    }
}
