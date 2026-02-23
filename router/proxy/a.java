package com.xunmeng.pinduoduo.router.proxy;

import android.app.PddActivityThread;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import cc.suitalk.ipcinvoker.IPCTask;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.a.a;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.appstartup.components.startupcomplete.g;
import com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.router.f;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.AptHub;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a extends i implements com.xunmeng.pinduoduo.api_router.interfaces.a {
    public List<Pair<Integer, PageStack>> A;
    private int F;
    private LinkedList<WeakReference<PageStack>> C = new LinkedList<>();
    private LinkedList<PageStack> D = new LinkedList<>();
    private final List<Integer> E = new ArrayList();
    private List<a.InterfaceC0354a> G = new CopyOnWriteArrayList();
    private List<a.b> H = new CopyOnWriteArrayList();

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public void k(com.xunmeng.pinduoduo.api_router.interfaces.e eVar) {
        B(eVar, true);
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public PageStack q() {
        return N(0);
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public String w(ForwardProps forwardProps) {
        String str;
        String str2 = null;
        if (forwardProps != null) {
            str2 = forwardProps.getUrl();
            str = forwardProps.getType();
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && !l.R("web", str)) {
            String routerUrl = AptHub.getRouterUrl(str);
            if (!TextUtils.isEmpty(routerUrl)) {
                Uri.Builder builder = new Uri.Builder();
                builder.path(routerUrl);
                if (!TextUtils.isEmpty(forwardProps.getProps())) {
                    try {
                        JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                        Iterator<String> keys = jSONObject.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            if (!TextUtils.isEmpty(next)) {
                                Object opt = jSONObject.opt(next);
                                if (opt instanceof String) {
                                    String str3 = (String) opt;
                                    if (!TextUtils.isEmpty(str3)) {
                                        builder.appendQueryParameter(next, str3);
                                    }
                                }
                            }
                        }
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
                return builder.build().toString();
            }
            return str2;
        }
        return str2;
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public List<String> y() {
        return Arrays.asList("web", "third_party_web", "pdd_lego_v8_container");
    }

    private List<Integer> J() {
        ArrayList arrayList = new ArrayList();
        Iterator<PageStack> it = this.D.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(it.next().page_hash));
        }
        return arrayList;
    }

    private List<String> K() {
        ArrayList arrayList = new ArrayList();
        Iterator<PageStack> it = this.D.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().page_type);
        }
        return arrayList;
    }

    private PageStack M(int i) {
        if (l.w(this.D) <= i) {
            return null;
        }
        try {
            return this.D.get(i);
        } catch (Exception e) {
            Logger.i("Router.PageStack", e);
            return null;
        }
    }

    private PageStack N(int i) {
        if (l.w(this.C) <= i) {
            return null;
        }
        try {
            WeakReference<PageStack> weakReference = this.C.get(i);
            if (weakReference != null) {
                return weakReference.get();
            }
        } catch (Exception e) {
            Logger.logI("Router.PageStack", "getPageStackSafe: " + e.toString(), "0");
        }
        return null;
    }

    private void O(PageStack pageStack) {
        Logger.logI("Router.PageStack", "finishPage " + pageStack, "0");
        Message0 message0 = new Message0(BotMessageConstants.PAGE_REMOVE_MESSAGE);
        message0.put("page_hash", Integer.valueOf(pageStack.page_hash));
        message0.put("page_remove_direct", true);
        MessageCenter.getInstance().send(message0);
        if (com.xunmeng.pinduoduo.router.utils.a.T()) {
            pageStack.finished = true;
            com.xunmeng.pinduoduo.router.utils.c.b("Pdd.PageStackRecord", " 同type页面个数超过阈值2销毁 时 stack.finished = true 销毁的hash " + pageStack.getPageHash());
        }
    }

    private void P(PageStack pageStack) {
        Logger.logI("Router.PageStack", "notifyPageEnter " + pageStack + " listenerListSize " + l.u(this.G), "0");
        if (pageStack == null) {
            return;
        }
        S(pageStack, 1);
        Iterator V = l.V(this.G);
        while (V.hasNext()) {
            ((a.InterfaceC0354a) V.next()).b(pageStack);
        }
    }

    private void Q(PageStack pageStack) {
        Logger.logI("Router.PageStack", "notifyPageLeave " + pageStack + " listenerListSize " + l.u(this.G), "0");
        if (pageStack == null) {
            return;
        }
        S(pageStack, 2);
        Iterator V = l.V(this.G);
        while (V.hasNext()) {
            ((a.InterfaceC0354a) V.next()).c(pageStack);
        }
    }

    private void R(PageStack pageStack) {
        Logger.logI("Router.PageStack", "notifyPageUpdate " + pageStack + " listenerListSize " + l.u(this.G), "0");
        if (pageStack == null) {
            return;
        }
        S(pageStack, 3);
        Iterator V = l.V(this.G);
        while (V.hasNext()) {
            ((a.InterfaceC0354a) V.next()).d(pageStack);
        }
    }

    private void S(final PageStack pageStack, final int i) {
        if (!g.f8119a.isAfterIdle()) {
            if (this.A == null) {
                this.A = new ArrayList();
                g.c(this);
            }
            this.A.add(new Pair<>(Integer.valueOf(i), pageStack));
            return;
        }
        ThreadPool.getInstance().singleTask(ThreadBiz.Router, "PageStackImpl#notifyMessage", new Runnable() { // from class: com.xunmeng.pinduoduo.router.proxy.a.2
            @Override // java.lang.Runnable
            public void run() {
                String json = JSONFormatUtils.toJson(pageStack);
                Message0 message0 = new Message0("msc_page_change");
                message0.put("type", Integer.valueOf(i));
                message0.put("page_stack", json);
                MessageCenter.getInstance().send(message0, true);
            }
        });
    }

    private void T(PageStack pageStack) {
        Logger.logI("Router.PageStack", "notifyPageShow " + pageStack + " listenerListSize " + l.u(this.H), "0");
        if (pageStack == null) {
            return;
        }
        Iterator V = l.V(this.H);
        while (V.hasNext()) {
            ((a.b) V.next()).b(pageStack);
        }
    }

    private void U(PageStack pageStack) {
        Logger.logI("Router.PageStack", "notifyPageHide " + pageStack + " listenerListSize " + l.u(this.H), "0");
        if (pageStack == null) {
            return;
        }
        Iterator V = l.V(this.H);
        while (V.hasNext()) {
            ((a.b) V.next()).c(pageStack);
        }
    }

    public void B(com.xunmeng.pinduoduo.api_router.interfaces.e eVar, boolean z) {
        int w = l.w(this.C);
        if (z) {
            for (int i = w - 1; i >= 0; i--) {
                PageStack N = N(i);
                if (N != null && eVar.b(N)) {
                    O(N);
                }
            }
            return;
        }
        for (int i2 = 0; i2 < w; i2++) {
            PageStack N2 = N(i2);
            if (N2 != null && eVar.b(N2)) {
                O(N2);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public List<PageStack> a() {
        LinkedList linkedList = new LinkedList();
        Iterator<WeakReference<PageStack>> it = this.C.iterator();
        while (it.hasNext()) {
            WeakReference<PageStack> next = it.next();
            if (next.get() != null) {
                linkedList.add(next.get());
            } else {
                it.remove();
            }
        }
        return linkedList;
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public List<PageStack> c() {
        int w = l.w(this.D);
        ArrayList arrayList = new ArrayList(w);
        for (int i = 0; i < w; i++) {
            PageStack M = M(i);
            if (M != null) {
                arrayList.add(M);
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public void d(PageStack pageStack) {
        if (pageStack != null) {
            L(pageStack);
            this.C.add(new WeakReference<>(pageStack));
            this.D.add(pageStack);
            this.F = 0;
            if (l.R("MainFrameActivity", pageStack.getPageType())) {
                this.F = pageStack.getPageHash();
            }
            if (com.xunmeng.pinduoduo.router.utils.c.a()) {
                List<Integer> J = J();
                List<String> K = K();
                com.xunmeng.pinduoduo.router.utils.c.b("Pdd.PageStackRecord", "put to mRecordStack: pageHashList: " + J);
                com.xunmeng.pinduoduo.router.utils.c.b("Pdd.PageStackRecord", "put to mRecordStack: pageTypeList: " + K);
            }
            HashMap hashMap = new HashMap();
            l.I(hashMap, "type", "enter");
            x(hashMap);
            P(pageStack);
        }
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public void e(PageStack pageStack) {
        if (pageStack.finished) {
            Iterator<PageStack> it = this.D.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (pageStack.equals(it.next())) {
                    it.remove();
                    break;
                }
            }
        }
        if (pageStack != null) {
            Iterator<WeakReference<PageStack>> it2 = this.C.iterator();
            while (it2.hasNext()) {
                PageStack pageStack2 = it2.next().get();
                if (pageStack2 == null || pageStack2.equals(pageStack)) {
                    it2.remove();
                    if (pageStack2 != null) {
                        break;
                    }
                }
            }
            HashMap hashMap = new HashMap();
            l.I(hashMap, "type", "leave");
            x(hashMap);
            Q(pageStack);
        }
        if (com.xunmeng.pinduoduo.router.utils.c.a()) {
            List<Integer> J = J();
            com.xunmeng.pinduoduo.router.utils.c.b("Pdd.PageStackRecord", "从栈内remove 后 mRecordStack: pageHashList" + J + "--->removeAimHash" + pageStack.getPageHash());
        }
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public void i(Context context, PageStack pageStack) {
        BaseActivity baseActivity;
        Integer num;
        Pair<Integer, PageStack> I;
        Integer num2;
        boolean z;
        if (TextUtils.isEmpty(pageStack.page_type)) {
            return;
        }
        if (context instanceof BaseActivity) {
            baseActivity = (BaseActivity) context;
        } else {
            baseActivity = null;
        }
        if (baseActivity != null && (baseActivity.isMatexMulti() || com.xunmeng.pinduoduo.basekit.c.e.a(baseActivity) || com.xunmeng.pinduoduo.basekit.c.e.d(baseActivity))) {
            return;
        }
        Map<String, Integer> h = f.h();
        if (h == null) {
            if (l.R("web", pageStack.page_type)) {
                return;
            }
            num = 2;
            I = I(pageStack.page_type, null);
        } else if (pageStack.page_url != null && (num2 = (Integer) l.h(h, r.a(pageStack.page_url).getPath())) != null) {
            I = I(pageStack.page_type, pageStack.page_url);
            num = num2;
        } else {
            num = (Integer) l.h(h, pageStack.page_type);
            if (num != null) {
                I = I(pageStack.page_type, null);
            } else {
                num = 2;
                I = I(pageStack.page_type, null);
            }
        }
        int b = p.b((Integer) I.first);
        PageStack pageStack2 = (PageStack) I.second;
        if (b > p.b(num)) {
            z = true;
        } else {
            z = false;
        }
        if (z && pageStack2 != null) {
            Logger.logI("Router.PageStack", "pageSize: pageSize limitCount: " + num, "0");
            O(pageStack2);
        }
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public void j(Context context, PageStack pageStack) {
        int w = l.w(this.D);
        int i = 0;
        while (true) {
            if (i >= w) {
                break;
            }
            PageStack M = M(i);
            if (M != null && M.createTime == pageStack.createTime) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074HU", "0");
                this.D.set(i, pageStack);
                if (M.finished && (context instanceof BaseActivity)) {
                    ((BaseActivity) context).finish();
                    return;
                }
            } else {
                i++;
            }
        }
        this.C.add(new WeakReference<>(pageStack));
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", "enter");
        x(hashMap);
        P(pageStack);
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public String m() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Id", "0");
        return com.xunmeng.pinduoduo.router.utils.d.a();
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public PageStack p() {
        PageStack pageStack;
        int w;
        LinkedList<WeakReference<PageStack>> linkedList = this.C;
        WeakReference<PageStack> peekLast = linkedList.peekLast();
        if (peekLast != null && (pageStack = peekLast.get()) != null && l.R("MainFrameActivity", pageStack.getPageType()) && (w = l.w(linkedList)) > 1) {
            try {
                peekLast = linkedList.get(w - 2);
            } catch (Exception e) {
                Logger.e("Router.PageStack", e);
            }
        }
        if (peekLast != null) {
            return peekLast.get();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public PageStack r() {
        int w = l.w(this.C);
        if (w > 1) {
            return N(w - 2);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public void s(a.InterfaceC0354a interfaceC0354a) {
        if (interfaceC0354a != null && !this.G.contains(interfaceC0354a)) {
            Logger.logI("Router.PageStack", "addPageChangeListener " + interfaceC0354a, "0");
            this.G.add(interfaceC0354a);
        }
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public void t(a.InterfaceC0354a interfaceC0354a) {
        Logger.logI("Router.PageStack", "removePageChangeListener " + interfaceC0354a, "0");
        this.G.remove(interfaceC0354a);
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public void u(a.b bVar) {
        if (bVar != null && !this.H.contains(bVar)) {
            Logger.logI("Router.PageStack", "addPageVisibilityListener " + bVar, "0");
            this.H.add(bVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public void v(a.b bVar) {
        Logger.logI("Router.PageStack", "removePageVisibilityListener " + bVar, "0");
        this.H.remove(bVar);
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public void z(int i) {
        int w = l.w(this.D);
        int i2 = -1;
        for (int i3 = 0; i3 < l.w(this.D); i3++) {
            if (((PageStack) l.A(this.D, i3)).getPageHash() == i) {
                i2 = i3;
            }
            if (((PageStack) l.A(this.D, i3)).getPageHash() == this.F) {
                w = i3;
            }
        }
        if (i2 == -1) {
            return;
        }
        while (true) {
            i2++;
            if (i2 >= w) {
                break;
            }
            this.E.add(Integer.valueOf(((PageStack) l.A(this.D, i2)).getPageHash()));
        }
        com.xunmeng.pinduoduo.router.utils.c.b("Pdd.PageStackRecord", "获取到的clearTop清除的hashList " + this.E);
        Iterator<PageStack> it = this.D.iterator();
        while (it.hasNext()) {
            PageStack next = it.next();
            if (this.E.contains(Integer.valueOf(next.page_hash))) {
                com.xunmeng.pinduoduo.router.utils.c.b("Pdd.PageStackRecord", "纠正recordList 移除 pageStack hash " + next.page_hash);
                it.remove();
            }
        }
        this.E.clear();
        if (com.xunmeng.pinduoduo.router.utils.c.a()) {
            List<Integer> J = J();
            com.xunmeng.pinduoduo.router.utils.c.b("Pdd.PageStackRecord", "纠正后 mRecordStack: pageHashList: " + J);
        }
    }

    private Pair<Integer, PageStack> I(String str, String str2) {
        LinkedList linkedList;
        PageStack N;
        boolean T = com.xunmeng.pinduoduo.router.utils.a.T();
        Logger.logI("Router.PageStack", "abCheckHistory: " + T, "0");
        if (T) {
            linkedList = this.D;
        } else {
            linkedList = this.C;
        }
        int w = l.w(linkedList);
        PageStack pageStack = null;
        int i = 0;
        for (int i2 = 0; i2 < w; i2++) {
            if (T) {
                N = M(i2);
            } else {
                N = N(i2);
            }
            if (N != null && N.page_type != null && l.R(N.page_type, str)) {
                if (str2 != null) {
                    if (!TextUtils.isEmpty(N.page_url)) {
                        String path = r.a(N.page_url).getPath();
                        String path2 = r.a(str2).getPath();
                        if (path != null && l.m(path) > 0 && l.R(path, path2)) {
                            i++;
                            if (T) {
                                if (pageStack == null) {
                                    if (N.finished) {
                                    }
                                    pageStack = N;
                                }
                            } else {
                                if (pageStack != null) {
                                }
                                pageStack = N;
                            }
                        }
                    }
                } else {
                    i++;
                    if (T) {
                        if (pageStack == null) {
                            if (N.finished) {
                            }
                            pageStack = N;
                        }
                    } else {
                        if (pageStack != null) {
                        }
                        pageStack = N;
                    }
                }
            }
        }
        return new Pair<>(Integer.valueOf(i), pageStack);
    }

    private void L(PageStack pageStack) {
        if (f.l(pageStack)) {
            HashMap hashMap = new HashMap();
            l.K(hashMap, "type", pageStack.page_type);
            l.K(hashMap, "activity", pageStack.getActivityName());
            l.K(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, pageStack.page_url);
            PageStack p = p();
            if (p != null) {
                l.K(hashMap, "last_url", p.page_url);
                l.K(hashMap, "last_type", p.page_type);
                l.K(hashMap, "last_activity", p.getActivityName());
            }
            ITracker.error().e(30509).b(true).d(56700).f("page in use").g(hashMap).l();
        }
    }

    @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
    public void b(boolean z) {
        super.b(z);
        Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.router.proxy.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.A != null && l.u(a.this.A) > 0) {
                    ThreadPool.getInstance().singleTask(ThreadBiz.Router, "PageStackImpl#page_notify_cold", new Runnable() { // from class: com.xunmeng.pinduoduo.router.proxy.a.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Message0 message0 = new Message0("msc_page_change");
                            JSONArray jSONArray = new JSONArray();
                            Iterator V = l.V(a.this.A);
                            while (V.hasNext()) {
                                Pair pair = (Pair) V.next();
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.putOpt("type", pair.first);
                                    jSONObject.putOpt("page_stack", JSONFormatUtils.toJson(pair.second));
                                } catch (JSONException e) {
                                    Logger.e("Router.PageStack", e);
                                }
                                jSONArray.put(jSONObject);
                            }
                            message0.put("cold_list", jSONArray);
                            Logger.logI("Router.PageStack", "send code_list : " + message0.payload, "0");
                            MessageCenter.getInstance().send(message0, true);
                            a.this.A.clear();
                            a.this.A = null;
                        }
                    });
                }
            }
        };
        if (Looper.getMainLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Router).post("PageStackImpl#onStartupIdle", runnable);
        }
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public void g(PageStack pageStack) {
        pageStack.hideTime = SystemClock.elapsedRealtime();
        U(pageStack);
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public String n() {
        if (com.xunmeng.pinduoduo.router.utils.a.n()) {
            if (!com.aimi.android.common.build.b.i()) {
                String str = (String) IPCTask.h("com.xunmeng.pinduoduo").j(IPCTask.ExecTaskStrategy.REMOTE_AND_NOT_LAUNCH_PROCESS).l(com.xunmeng.pinduoduo.router.i.a.class).b("last_page_stack").c();
                Logger.logI("Router.PageStack", "getLastPageStack: " + str, "0");
                return str;
            }
            return JSONFormatUtils.toJson(p());
        } else if (!l.R("com.xunmeng.pinduoduo", PddActivityThread.currentProcessName())) {
            String str2 = (String) IPCTask.h("com.xunmeng.pinduoduo").l(com.xunmeng.pinduoduo.router.i.a.class).b("last_page_stack").c();
            Logger.logI("Router.PageStack", "getLastPageStack: " + str2, "0");
            return str2;
        } else {
            return JSONFormatUtils.toJson(p());
        }
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public String o() {
        List<PageStack> a2 = a();
        if (!a2.isEmpty() && (a2 instanceof Deque)) {
            Object peekLast = ((Deque) a2).peekLast();
            if (peekLast instanceof PageStack) {
                String str = ((PageStack) peekLast).page_url;
                if (!TextUtils.isEmpty(str)) {
                    return str;
                }
            }
        }
        return "unknow";
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public void x(Map<String, String> map) {
        AMNotification.get().broadcast("onPageChangeAction", new JSONObject(map));
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public void f(PageStack pageStack) {
        T(pageStack);
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public void h(PageStack pageStack) {
        R(pageStack);
    }

    @Override // com.xunmeng.pinduoduo.api_router.interfaces.a
    public void l(String str) {
        com.xunmeng.pinduoduo.router.utils.d.b(str);
    }
}
