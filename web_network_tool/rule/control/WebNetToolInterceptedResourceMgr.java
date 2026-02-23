package com.xunmeng.pinduoduo.web_network_tool.rule.control;

import android.text.TextUtils;
import com.aimi.android.common.util.g;
import com.pushsdk.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web_network_tool.d;
import com.xunmeng.pinduoduo.web_network_tool.e;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WebNetToolInterceptedResourceMgr {
    public long RESOURCE_CHECK_INTERVAL = TimeUnit.DAYS.toMillis(7);
    public long WEBVIEW_LOAD_TIMED_OUT = TimeUnit.SECONDS.toMillis(60);
    public WebNetToolInterceptedResourceDataCenter dataCenter = new WebNetToolInterceptedResourceDataCenter();
    private String dataFilePath;

    private void recoverDataCenter() {
        if (TextUtils.isEmpty(this.dataFilePath)) {
            return;
        }
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).postDelayed("WebNetToolInterceptedResourceMgr#recoverDataCenter", new Runnable(this) { // from class: com.xunmeng.pinduoduo.web_network_tool.rule.control.WebNetToolInterceptedResourceMgr$$Lambda$1
            private final WebNetToolInterceptedResourceMgr arg$1;

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$recoverDataCenter$1$WebNetToolInterceptedResourceMgr();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
            }
        }, 5000L);
    }

    private void tryCheckAvailable() {
        Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.web_network_tool.rule.control.WebNetToolInterceptedResourceMgr.1
            @Override // java.lang.Runnable
            public void run() {
                d i = e.f26160a.i();
                if (i != null && i.d()) {
                    Logger.logI(a.d, "\u0005\u0007693", "0");
                    return;
                }
                boolean i2 = e.f26160a.i().i();
                Logger.logI(a.d, "\u0005\u0007694\u0005\u0007%b", "0", Boolean.valueOf(i2));
                int i3 = 0;
                for (Map.Entry<Integer, WebNetToolInterceptedResource> entry : WebNetToolInterceptedResourceMgr.this.dataCenter.getAll().entrySet()) {
                    if (System.currentTimeMillis() - entry.getValue().getStartTimestamp() > WebNetToolInterceptedResourceMgr.this.RESOURCE_CHECK_INTERVAL) {
                        i3++;
                        if (i2 && !com.xunmeng.pinduoduo.web_network_tool.util.e.a(entry.getValue().getUrl(), WebNetToolInterceptedResourceMgr.this.WEBVIEW_LOAD_TIMED_OUT)) {
                            Logger.logI(a.d, "\u0005\u000769o\u0005\u0007%s", "0", entry.getValue().getUrl());
                            WebNetToolInterceptedResourceMgr.this.dataCenter.addOrUpdate(entry.getValue().getUrl());
                        } else {
                            Logger.logI(a.d, "\u0005\u000769n\u0005\u0007%s", "0", entry.getValue().getUrl());
                            WebNetToolInterceptedResourceMgr.this.dataCenter.remove(entry.getValue().getUrl());
                            com.xunmeng.pinduoduo.web_network_tool.a.a.c(a.d, entry.getValue().getUrl(), a.d);
                        }
                    }
                    if (i3 > 3) {
                        break;
                    }
                }
                if (i3 > 0) {
                    Logger.logI(a.d, "\u0005\u000769L\u0005\u0007%d", "0", Integer.valueOf(i3));
                    WebNetToolInterceptedResourceMgr.this.saveDataCenter();
                }
            }
        };
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_try_check_available_in_io_thread", false)) {
            Logger.logI(a.d, "\u0005\u0007697", "0");
            ThreadPool.getInstance().delayTask(ThreadBiz.Uno, "WebNetToolInterceptedResourceMgr#tryCheckAvailable", runnable, TimeUnit.MINUTES.toMillis(10L));
            return;
        }
        Logger.logI(a.d, "\u0005\u0007698", "0");
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).postDelayed("WebNetToolInterceptedResourceMgr#tryCheckAvailable", runnable, TimeUnit.MINUTES.toMillis(10L));
    }

    public void addInterceptedResource(String str) {
        WebNetToolInterceptedResourceDataCenter webNetToolInterceptedResourceDataCenter = this.dataCenter;
        if (webNetToolInterceptedResourceDataCenter != null) {
            webNetToolInterceptedResourceDataCenter.addOrUpdate(str);
            saveDataCenter();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$recoverDataCenter$1$WebNetToolInterceptedResourceMgr() {
        ObjectInputStream objectInputStream;
        Logger.logI(a.d, "\u0005\u000769l", "0");
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(g.h(this.dataFilePath));
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream2);
            } catch (Exception e) {
                e = e;
                objectInputStream = null;
            } catch (Throwable th) {
                th = th;
                objectInputStream = null;
            }
            try {
                Map<Integer, WebNetToolInterceptedResource> map = (Map) objectInputStream.readObject();
                if (map != null) {
                    Map<Integer, WebNetToolInterceptedResource> all = this.dataCenter.getAll();
                    this.dataCenter.addAll(map);
                    this.dataCenter.addAll(all);
                }
                com.xunmeng.pinduoduo.web_network_tool.a.a.d(this.dataCenter.getSize());
                Logger.logI(a.d, "\u0005\u000769N", "0");
                g.d(byteArrayInputStream2);
            } catch (Exception e2) {
                e = e2;
                byteArrayInputStream = byteArrayInputStream2;
                try {
                    Logger.w("WebNetTool.WebNetToolInterceptedResourceMgr", "recoverDataCenter: failed", e);
                    g.d(byteArrayInputStream);
                    g.d(objectInputStream);
                } catch (Throwable th2) {
                    th = th2;
                    g.d(byteArrayInputStream);
                    g.d(objectInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                byteArrayInputStream = byteArrayInputStream2;
                g.d(byteArrayInputStream);
                g.d(objectInputStream);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            objectInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            objectInputStream = null;
        }
        g.d(objectInputStream);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$saveDataCenter$0$WebNetToolInterceptedResourceMgr() {
        ByteArrayOutputStream byteArrayOutputStream;
        Logger.logI(a.d, "\u0005\u000769X", "0");
        ObjectOutputStream objectOutputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                try {
                    ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                    try {
                        objectOutputStream2.writeObject(this.dataCenter.getAll());
                        com.android.meco.base.utils.d.g(this.dataFilePath);
                        g.e(this.dataFilePath, byteArrayOutputStream.toByteArray());
                        Logger.logI(a.d, "\u0005\u00076ar", "0");
                        g.d(objectOutputStream2);
                    } catch (IOException e) {
                        e = e;
                        objectOutputStream = objectOutputStream2;
                        Logger.e("WebNetTool.WebNetToolInterceptedResourceMgr", "saveDataCenter: save failed", e);
                        g.d(objectOutputStream);
                        g.d(byteArrayOutputStream);
                    } catch (Throwable th) {
                        th = th;
                        objectOutputStream = objectOutputStream2;
                        g.d(objectOutputStream);
                        g.d(byteArrayOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException e2) {
                e = e2;
            }
        } catch (IOException e3) {
            e = e3;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        g.d(byteArrayOutputStream);
    }

    public void saveDataCenter() {
        if (TextUtils.isEmpty(this.dataFilePath)) {
            return;
        }
        if (this.dataCenter.getSize() == 0) {
            Logger.logW(a.d, "\u0005\u0007696", "0");
            com.android.meco.base.utils.d.p(new File(this.dataFilePath));
            return;
        }
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).postDelayed("WebNetToolInterceptedResourceMgr#saveDataCenter", new Runnable(this) { // from class: com.xunmeng.pinduoduo.web_network_tool.rule.control.WebNetToolInterceptedResourceMgr$$Lambda$0
            private final WebNetToolInterceptedResourceMgr arg$1;

            @Override // java.lang.Runnable
            public void run() {
                this.arg$1.lambda$saveDataCenter$0$WebNetToolInterceptedResourceMgr();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = this;
            }
        }, 5000L);
    }

    public void setMaxInterceptedCount(int i) {
        if (i == 0) {
            return;
        }
        this.dataCenter.setMaxSize(i);
    }

    public boolean shouldInterceptResource(String str) {
        WebNetToolInterceptedResourceDataCenter webNetToolInterceptedResourceDataCenter = this.dataCenter;
        if (webNetToolInterceptedResourceDataCenter != null && webNetToolInterceptedResourceDataCenter.find(str) != null) {
            return true;
        }
        return false;
    }

    public WebNetToolInterceptedResourceMgr() {
        File filesDir = NewBaseApplication.c().getFilesDir();
        if (filesDir != null) {
            this.dataFilePath = filesDir.getAbsolutePath() + File.separator + "web" + File.separator + "webnettool_intercepted.dat";
            recoverDataCenter();
        }
        tryCheckAvailable();
    }
}
