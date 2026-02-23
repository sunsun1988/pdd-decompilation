package com.xunmeng.pinduoduo.sensitive_api_impl.storage;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sensitive_api_impl.d.a;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static e f20599a = new e();
    private final Map<String, List<String>> n = new HashMap();
    private final Map<String, List<String>> o = new HashMap();
    private final Set<String> p = new HashSet();
    public final com.xunmeng.pinduoduo.sensitive_api_impl.d.a<String> b = new com.xunmeng.pinduoduo.sensitive_api_impl.d.a<>("sensitive_api.media_file_suffixes_5870", String.class);
    public final Map<String, List<String>> c = new ConcurrentHashMap();
    public final Map<String, List<String>> d = new ConcurrentHashMap();
    public final com.xunmeng.pinduoduo.sensitive_api_impl.d.a<String> e = new com.xunmeng.pinduoduo.sensitive_api_impl.d.a<>("sensitive_api.not_report_paths_5900", String.class);
    public final com.xunmeng.pinduoduo.sensitive_api_impl.d.a<String> f = new com.xunmeng.pinduoduo.sensitive_api_impl.d.a<>("sensitive_api.native_delete_white_list_5980", String.class);
    private final String[] q = {"/dcim/", "/camera/", "/pictures/", "/movies/", "/music/"};

    static List<String> g(d dVar) {
        ArrayList arrayList = new ArrayList();
        if (dVar != null && dVar.b != null) {
            String a2 = com.xunmeng.pinduoduo.sensitive_api.storage.b.a();
            if (!TextUtils.isEmpty(a2)) {
                a2 = "/storage/emulated/0";
            }
            for (String str : dVar.b) {
                if (str.startsWith("sa_dir:")) {
                    arrayList.add(str.replaceFirst("sa_dir:", a2));
                } else {
                    arrayList.add(str);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    private void r() {
        s(new d("com.xunmeng.pinduoduo.calendar_reminder.CalendarProviderModel", Arrays.asList("com.android.calendar")));
        s(new d("com.xunmeng.pinduoduo.calendar_reminder.CalendarUtil", Arrays.asList("com.android.calendar")));
        s(new d("com.huawei.android.pushselfshow.richpush.a.c", Arrays.asList("ALL_URI_HOST")));
    }

    private void s(d dVar) {
        this.o.put(dVar.f20598a, dVar.b);
    }

    private void t() {
        this.p.addAll(Arrays.asList(".wav", ".aif", ".au", ".mp3", ".ram", ".wma", ".mmf", ".amr", ".aac", ".flac", ".avi", ".mpg", ".mov", ".swf", ".mp4", ".flv", ".bmp", ".gif", ".jpg", ".jpeg", ".pic", ".png", ".tif", ".webp"));
    }

    public boolean h(String str, String str2) {
        List<String> list = this.n.get(str2);
        if (list != null && !list.isEmpty()) {
            for (String str3 : list) {
                if (str.startsWith(str3)) {
                    return true;
                }
            }
        }
        List<String> list2 = this.c.get(str2);
        if (list2 != null && !list2.isEmpty()) {
            for (String str4 : list2) {
                if (str.startsWith(str4)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean i(String str) {
        Object[] array = this.f.b().toArray();
        if (array != null) {
            for (Object obj : array) {
                if (str.startsWith((String) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean l(String str) {
        Object[] array = this.e.b().toArray();
        if (array != null) {
            for (Object obj : array) {
                if (str.startsWith((String) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public e() {
        t();
        r();
        ThreadPool.getInstance().ioTask(ThreadBiz.SA, "DeleteFileManager#init", new Runnable() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.storage.e.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    e.this.b.a(null);
                    new com.xunmeng.pinduoduo.sensitive_api_impl.d.a("sensitive_api.intercept_delete_datas_5870", d.class).a(new a.InterfaceC0842a<d>() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.storage.e.1.1
                        @Override // com.xunmeng.pinduoduo.sensitive_api_impl.d.a.InterfaceC0842a
                        public void a(List<d> list) {
                            e.this.c.clear();
                            if (list != null) {
                                for (d dVar : list) {
                                    if (list != null && !list.isEmpty()) {
                                        e.this.c.put(dVar.f20598a, e.g(dVar));
                                    }
                                }
                            }
                        }
                    });
                    new com.xunmeng.pinduoduo.sensitive_api_impl.d.a("sensitive_api.intercept_delete_uri_datas_5930", d.class).a(new a.InterfaceC0842a<d>() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.storage.e.1.2
                        @Override // com.xunmeng.pinduoduo.sensitive_api_impl.d.a.InterfaceC0842a
                        public void a(List<d> list) {
                            e.this.d.clear();
                            if (list != null) {
                                for (d dVar : list) {
                                    if (list != null && !list.isEmpty()) {
                                        e.this.d.put(dVar.f20598a, dVar.b);
                                    }
                                }
                            }
                        }
                    });
                    e.this.e.a(null);
                    e.this.f.a(null);
                } catch (Throwable th) {
                    Logger.e("SAStorage.DeleteFileManager", th);
                }
            }
        });
    }

    public boolean j(String str) {
        String lowerCase = str.toLowerCase();
        for (String str2 : this.p) {
            if (lowerCase.endsWith(str2)) {
                return true;
            }
        }
        Object[] array = this.b.b().toArray();
        if (array != null) {
            for (Object obj : array) {
                if (lowerCase.endsWith((String) obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean k(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        for (String str2 : this.q) {
            if (lowerCase.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = r5.o
            java.lang.Object r0 = r0.get(r7)
            java.util.List r0 = (java.util.List) r0
            r2 = 1
            if (r0 == 0) goto L39
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L39
            java.util.Iterator r0 = r0.iterator()
        L1d:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L39
            java.lang.Object r3 = r0.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "ALL_URI_HOST"
            boolean r4 = android.text.TextUtils.equals(r4, r3)
            if (r4 == 0) goto L32
            return r2
        L32:
            boolean r3 = android.text.TextUtils.equals(r6, r3)
            if (r3 == 0) goto L1d
            return r2
        L39:
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = r5.d
            java.lang.Object r7 = r0.get(r7)
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L60
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto L60
            java.util.Iterator r7 = r7.iterator()
        L4d:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L60
            java.lang.Object r0 = r7.next()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = android.text.TextUtils.equals(r6, r0)
            if (r0 == 0) goto L4d
            return r2
        L60:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.sensitive_api_impl.storage.e.m(java.lang.String, java.lang.String):boolean");
    }
}
