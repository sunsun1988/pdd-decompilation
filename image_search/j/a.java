package com.xunmeng.pinduoduo.image_search.j;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.image_search.entity.ImageSearchRecord;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private int q;
    private String r;
    private final List<ImageSearchRecord> s;
    private volatile boolean t;
    private InterfaceC0688a u;
    private com.xunmeng.pinduoduo.image_search.h.c v;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.image_search.j.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0688a {
        void a(int i, ImageSearchRecord imageSearchRecord);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final a f16485a = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public synchronized void n(List<String> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (!TextUtils.isEmpty(str)) {
                File file = new File(str);
                if (file.isFile()) {
                    StorageApi.a.a(file, "com.xunmeng.pinduoduo.image_search.model.ImageSearchHistoryModel");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B */
    public synchronized void p() {
        this.t = false;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.s) == 0) {
            com.aimi.android.common.util.c.f1119a.remove(this.r);
        } else {
            com.aimi.android.common.util.c.f1119a.put(this.r, new Gson().toJson(this.s));
        }
    }

    private synchronized void C(List<ImageSearchRecord> list) {
        this.s.clear();
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ImageSearchRecord imageSearchRecord = (ImageSearchRecord) V.next();
                if (imageSearchRecord != null && imageSearchRecord.isValid()) {
                    this.s.add(imageSearchRecord);
                }
            }
        }
        l(1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z */
    public synchronized void m(String str) {
        File file = new File(str);
        if (!file.isDirectory()) {
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null && listFiles.length != 0) {
            for (File file2 : listFiles) {
                if (file2.isFile()) {
                    StorageApi.a.a(file2, "com.xunmeng.pinduoduo.image_search.model.ImageSearchHistoryModel");
                }
            }
        }
    }

    public void d() {
        this.t = true;
        ThreadPool.getInstance().computeTask(ThreadBiz.Search, "ImageSearchHistoryModel#readFromCache", new Runnable(this) { // from class: com.xunmeng.pinduoduo.image_search.j.b

            /* renamed from: a  reason: collision with root package name */
            private final a f16486a;

            @Override // java.lang.Runnable
            public void run() {
                this.f16486a.o();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16486a = this;
            }
        });
    }

    public synchronized void e(ImageSearchRecord imageSearchRecord) {
        if (imageSearchRecord == null) {
            return;
        }
        this.s.remove(imageSearchRecord);
        com.xunmeng.pinduoduo.aop_defensor.l.C(this.s, 0, imageSearchRecord);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.s) > this.q) {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.s) - 1;
            String filePath = ((ImageSearchRecord) com.xunmeng.pinduoduo.aop_defensor.l.y(this.s, u)).getFilePath();
            this.s.remove(u);
            D(filePath);
        }
        l(0, imageSearchRecord);
        w();
    }

    public synchronized void f() {
        this.s.clear();
        l(2, null);
        w();
        y(com.xunmeng.pinduoduo.image_search.h.h.g());
    }

    public void i() {
        this.u = null;
    }

    private void D(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        x(arrayList);
    }

    public List<ImageSearchRecord> b() {
        return new ArrayList(this.s);
    }

    public boolean c() {
        return this.s.isEmpty();
    }

    public boolean g() {
        return !this.t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o() {
        C(JSONFormatUtils.fromJson2List(com.aimi.android.common.util.c.f1119a.get(this.r), ImageSearchRecord.class));
    }

    private a() {
        this.q = 99;
        this.r = "CFE1BDB3D6657FA67452EC804B5A0FF7";
        this.s = new CopyOnWriteArrayList();
        this.v = new com.xunmeng.pinduoduo.image_search.h.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E */
    public void l(final int i, final ImageSearchRecord imageSearchRecord) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            InterfaceC0688a interfaceC0688a = this.u;
            if (interfaceC0688a != null) {
                interfaceC0688a.a(i, imageSearchRecord);
                return;
            }
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("ImageSearchHistoryModel#notifyOnMainThread", new Runnable(this, i, imageSearchRecord) { // from class: com.xunmeng.pinduoduo.image_search.j.f

            /* renamed from: a  reason: collision with root package name */
            private final a f16490a;
            private final int b;
            private final ImageSearchRecord c;

            @Override // java.lang.Runnable
            public void run() {
                this.f16490a.l(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16490a = this;
                this.b = i;
                this.c = imageSearchRecord;
            }
        });
    }

    private void w() {
        ThreadPool.getInstance().computeTask(ThreadBiz.Search, "ImageSearchHistoryModel#asyncToSaveRecords", new Runnable(this) { // from class: com.xunmeng.pinduoduo.image_search.j.c

            /* renamed from: a  reason: collision with root package name */
            private final a f16487a;

            @Override // java.lang.Runnable
            public void run() {
                this.f16487a.p();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16487a = this;
            }
        });
    }

    private void x(final List<String> list) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Search, "ImageSearchHistoryModel#asyncToClearFiles", new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.image_search.j.d

            /* renamed from: a  reason: collision with root package name */
            private final a f16488a;
            private final List b;

            @Override // java.lang.Runnable
            public void run() {
                this.f16488a.n(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16488a = this;
                this.b = list;
            }
        });
    }

    private void y(final String str) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Search, "ImageSearchHistoryModel#asyncToClearAllFilesByDir", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.image_search.j.e

            /* renamed from: a  reason: collision with root package name */
            private final a f16489a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f16489a.m(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16489a = this;
                this.b = str;
            }
        });
    }

    public void j(Context context, ImageSearchRecord imageSearchRecord, ImageView imageView) {
        if (imageSearchRecord.isNewEncrypted()) {
            if (com.aimi.android.common.util.g.c(imageSearchRecord.getFilePath())) {
                k(context, imageSearchRecord.getFilePath(), imageView);
            } else {
                com.xunmeng.pinduoduo.image_search.constants.a.a(1, imageSearchRecord.getFilePath());
            }
        }
    }

    public void k(Context context, String str, ImageView imageView) {
        Object tag = imageView.getTag(R.id.pdd_res_0x7f090238);
        com.bumptech.glide.c<ModelType> j = Glide.with(context).l(this.v).c(str).O();
        if (tag instanceof com.xunmeng.pinduoduo.image_search.m) {
            j.J((com.xunmeng.pinduoduo.image_search.m) tag);
        }
        j.B(imageView);
    }

    public void h(InterfaceC0688a interfaceC0688a) {
        this.u = interfaceC0688a;
    }

    public static a a() {
        return b.f16485a;
    }
}
