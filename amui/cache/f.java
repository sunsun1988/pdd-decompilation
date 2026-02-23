package com.xunmeng.pinduoduo.amui.cache;

import android.text.TextUtils;
import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    public final Lock b;
    public d c;
    public com.xunmeng.pinduoduo.av.b d;
    private final ReadWriteLock u;
    private final Lock v;

    /* renamed from: a  reason: collision with root package name */
    protected String f6381a = "AmuiLockedDiskCacheAgent";
    private final boolean t = com.xunmeng.pinduoduo.amui.b.a.e();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void s(String str, String str2) {
        BufferedWriter bufferedWriter;
        this.v.lock();
        File d = this.c.d(str);
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                bufferedWriter = new BufferedWriter(StorageApi.b.a(d, "com.xunmeng.pinduoduo.amui.cache.AmuiLockedDiskCacheAgent"), 1024);
                try {
                    bufferedWriter.write(str2);
                } catch (IOException e) {
                    e = e;
                    bufferedWriter2 = bufferedWriter;
                    ThrowableExtension.printStackTrace(e);
                    if (bufferedWriter2 != null) {
                        try {
                            bufferedWriter2.flush();
                            bufferedWriter2.close();
                        } catch (IOException e2) {
                            e = e2;
                            ThrowableExtension.printStackTrace(e);
                            this.c.b(d);
                            this.v.unlock();
                        }
                    }
                    this.c.b(d);
                    this.v.unlock();
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter2 = bufferedWriter;
                    if (bufferedWriter2 != null) {
                        try {
                            bufferedWriter2.flush();
                            bufferedWriter2.close();
                        } catch (IOException e3) {
                            ThrowableExtension.printStackTrace(e3);
                        }
                    }
                    this.c.b(d);
                    this.v.unlock();
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
            }
            try {
                bufferedWriter.flush();
                bufferedWriter.close();
            } catch (IOException e5) {
                e = e5;
                ThrowableExtension.printStackTrace(e);
                this.c.b(d);
                this.v.unlock();
            }
            this.c.b(d);
            this.v.unlock();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void g(final String str, final l<String> lVar) {
        if (this.d != null && !TextUtils.isEmpty(str)) {
            this.d.a(new com.xunmeng.pinduoduo.av.a<Object, String>("AmuiLockedDiskCacheAgent#getAsString") { // from class: com.xunmeng.pinduoduo.amui.cache.f.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.xunmeng.pinduoduo.av.a
                /* renamed from: e */
                public String b(Object[] objArr) {
                    return f.this.h(str, false);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.xunmeng.pinduoduo.av.a
                /* renamed from: f */
                public void g(String str2) {
                    if (lVar != null) {
                        if (!TextUtils.isEmpty(str2)) {
                            PLog.logI(f.this.f6381a, "\u0005\u00071TK\u0005\u0007%s", "0", str2);
                            lVar.a(str2);
                            return;
                        }
                        PLog.logI(f.this.f6381a, "\u0005\u00071TL", "0");
                        lVar.b();
                    }
                }
            }, new Object[0]);
        } else {
            PLog.logI(this.f6381a, "\u0005\u00071Tt", "0");
        }
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0083: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:43:0x0083 */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String h(java.lang.String r6, boolean r7) {
        /*
            r5 = this;
            com.xunmeng.pinduoduo.amui.cache.d r0 = r5.c
            java.io.File r0 = r0.c(r6)
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.G(r0)
            r2 = 0
            if (r1 != 0) goto Le
            return r2
        Le:
            java.util.concurrent.locks.Lock r1 = r5.b
            r1.lock()
            r1 = 0
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6d
            java.io.FileReader r4 = new java.io.FileReader     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6d
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6d
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L6b java.io.IOException -> L6d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L82
            r0.<init>()     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L82
        L23:
            java.lang.String r4 = r3.readLine()     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L82
            if (r4 == 0) goto L37
            r0.append(r4)     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L82
            if (r7 == 0) goto L31
            java.lang.String r4 = "\n"
            goto L33
        L31:
            java.lang.String r4 = ""
        L33:
            r0.append(r4)     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L82
            goto L23
        L37:
            java.lang.String r4 = java.lang.String.valueOf(r0)     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L82
            boolean r4 = com.xunmeng.pinduoduo.amui.cache.c.a(r4)     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L82
            if (r4 != 0) goto L5a
            if (r7 == 0) goto L50
            java.lang.String r7 = java.lang.String.valueOf(r0)     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L82
            java.lang.String r7 = com.xunmeng.pinduoduo.amui.cache.c.e(r7)     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L82
            java.lang.String r7 = com.xunmeng.pinduoduo.aop_defensor.l.l(r7)     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L82
            goto L58
        L50:
            java.lang.String r7 = java.lang.String.valueOf(r0)     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L82
            java.lang.String r7 = com.xunmeng.pinduoduo.amui.cache.c.e(r7)     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L82
        L58:
            r2 = r7
            goto L5b
        L5a:
            r1 = 1
        L5b:
            r3.close()     // Catch: java.io.IOException -> L5f
            goto L63
        L5f:
            r7 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r7)
        L63:
            if (r1 == 0) goto L7c
            r5.o(r6)
            goto L7c
        L69:
            r6 = move-exception
            goto L6f
        L6b:
            r6 = move-exception
            goto L84
        L6d:
            r6 = move-exception
            r3 = r2
        L6f:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r6)     // Catch: java.lang.Throwable -> L82
            if (r3 == 0) goto L7c
            r3.close()     // Catch: java.io.IOException -> L78
            goto L7c
        L78:
            r6 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r6)
        L7c:
            java.util.concurrent.locks.Lock r6 = r5.b
            r6.unlock()
            return r2
        L82:
            r6 = move-exception
            r2 = r3
        L84:
            if (r2 == 0) goto L8e
            r2.close()     // Catch: java.io.IOException -> L8a
            goto L8e
        L8a:
            r7 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r7)
        L8e:
            java.util.concurrent.locks.Lock r7 = r5.b
            r7.unlock()
            goto L95
        L94:
            throw r6
        L95:
            goto L94
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.amui.cache.f.h(java.lang.String, boolean):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0061 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] k(java.lang.String r6) {
        /*
            r5 = this;
            java.util.concurrent.locks.Lock r0 = r5.b
            r0.lock()
            r0 = 0
            com.xunmeng.pinduoduo.amui.cache.d r1 = r5.c     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            java.io.File r1 = r1.c(r6)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            boolean r2 = r1.exists()     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            if (r2 != 0) goto L18
            java.util.concurrent.locks.Lock r6 = r5.b
            r6.unlock()
            return r0
        L18:
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            java.lang.String r3 = "r"
            r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L46 java.lang.Exception -> L48
            long r3 = r2.length()     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5d
            int r1 = (int) r3     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5d
            byte[] r1 = new byte[r1]     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5d
            r2.read(r1)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5d
            boolean r3 = com.xunmeng.pinduoduo.amui.cache.c.b(r1)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5d
            if (r3 != 0) goto L35
            byte[] r0 = com.xunmeng.pinduoduo.amui.cache.c.f(r1)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L5d
            r1 = 0
            goto L36
        L35:
            r1 = 1
        L36:
            r2.close()     // Catch: java.io.IOException -> L3a
            goto L3e
        L3a:
            r2 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r2)
        L3e:
            if (r1 == 0) goto L57
            r5.o(r6)
            goto L57
        L44:
            r6 = move-exception
            goto L4a
        L46:
            r6 = move-exception
            goto L5f
        L48:
            r6 = move-exception
            r2 = r0
        L4a:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r6)     // Catch: java.lang.Throwable -> L5d
            if (r2 == 0) goto L57
            r2.close()     // Catch: java.io.IOException -> L53
            goto L57
        L53:
            r6 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r6)
        L57:
            java.util.concurrent.locks.Lock r6 = r5.b
            r6.unlock()
            return r0
        L5d:
            r6 = move-exception
            r0 = r2
        L5f:
            if (r0 == 0) goto L69
            r0.close()     // Catch: java.io.IOException -> L65
            goto L69
        L65:
            r0 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r0)
        L69:
            java.util.concurrent.locks.Lock r0 = r5.b
            r0.unlock()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.amui.cache.f.k(java.lang.String):byte[]");
    }

    public void n(final String str, final l<Object> lVar) {
        if (this.d != null && !TextUtils.isEmpty(str)) {
            this.d.a(new com.xunmeng.pinduoduo.av.a<Object, Object>("AmuiLockedDiskCacheAgent#getAsObject") { // from class: com.xunmeng.pinduoduo.amui.cache.f.2
                /* JADX WARN: Removed duplicated region for block: B:52:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:60:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // com.xunmeng.pinduoduo.av.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                protected java.lang.Object b(java.lang.Object[] r5) {
                    /*
                        r4 = this;
                        com.xunmeng.pinduoduo.amui.cache.f r5 = com.xunmeng.pinduoduo.amui.cache.f.this
                        java.lang.String r0 = r3
                        byte[] r5 = r5.k(r0)
                        r0 = 0
                        if (r5 == 0) goto L7c
                        com.xunmeng.pinduoduo.amui.cache.f r1 = com.xunmeng.pinduoduo.amui.cache.f.this
                        java.util.concurrent.locks.Lock r1 = r1.b
                        r1.lock()
                        java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L47
                        r1.<init>(r5)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L47
                        java.io.ObjectInputStream r5 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3f
                        r5.<init>(r1)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3f
                        java.lang.Object r0 = r5.readObject()     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L5f
                        r1.close()     // Catch: java.io.IOException -> L24
                        goto L28
                    L24:
                        r1 = move-exception
                        com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r1)
                    L28:
                        r5.close()     // Catch: java.io.IOException -> L2c
                        goto L30
                    L2c:
                        r5 = move-exception
                    L2d:
                        com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r5)
                    L30:
                        com.xunmeng.pinduoduo.amui.cache.f r5 = com.xunmeng.pinduoduo.amui.cache.f.this
                        java.util.concurrent.locks.Lock r5 = r5.b
                        r5.unlock()
                        goto L7c
                    L38:
                        r2 = move-exception
                        goto L4a
                    L3a:
                        r5 = move-exception
                        r3 = r0
                        r0 = r5
                        r5 = r3
                        goto L60
                    L3f:
                        r2 = move-exception
                        r5 = r0
                        goto L4a
                    L42:
                        r5 = move-exception
                        r1 = r0
                        r0 = r5
                        r5 = r1
                        goto L60
                    L47:
                        r2 = move-exception
                        r5 = r0
                        r1 = r5
                    L4a:
                        com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r2)     // Catch: java.lang.Throwable -> L5f
                        if (r1 == 0) goto L57
                        r1.close()     // Catch: java.io.IOException -> L53
                        goto L57
                    L53:
                        r1 = move-exception
                        com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r1)
                    L57:
                        if (r5 == 0) goto L30
                        r5.close()     // Catch: java.io.IOException -> L5d
                        goto L30
                    L5d:
                        r5 = move-exception
                        goto L2d
                    L5f:
                        r0 = move-exception
                    L60:
                        if (r1 == 0) goto L6a
                        r1.close()     // Catch: java.io.IOException -> L66
                        goto L6a
                    L66:
                        r1 = move-exception
                        com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r1)
                    L6a:
                        if (r5 == 0) goto L74
                        r5.close()     // Catch: java.io.IOException -> L70
                        goto L74
                    L70:
                        r5 = move-exception
                        com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r5)
                    L74:
                        com.xunmeng.pinduoduo.amui.cache.f r5 = com.xunmeng.pinduoduo.amui.cache.f.this
                        java.util.concurrent.locks.Lock r5 = r5.b
                        r5.unlock()
                        throw r0
                    L7c:
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.amui.cache.f.AnonymousClass2.b(java.lang.Object[]):java.lang.Object");
                }

                @Override // com.xunmeng.pinduoduo.av.a
                protected void g(Object obj) {
                    l lVar2 = lVar;
                    if (lVar2 != null) {
                        if (obj != null) {
                            lVar2.a(obj);
                        } else {
                            lVar2.b();
                        }
                    }
                }
            }, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(String str) {
        this.v.lock();
        this.c.e(str);
        this.v.unlock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(Serializable serializable, int i, String str) {
        ObjectOutputStream objectOutputStream;
        this.v.lock();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream.writeObject(serializable);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (i != -1) {
                        j(str, byteArray, i);
                    } else {
                        i(str, byteArray);
                    }
                } catch (Exception e) {
                    e = e;
                    objectOutputStream2 = objectOutputStream;
                    ThrowableExtension.printStackTrace(e);
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e2) {
                        e = e2;
                        Log.e(this.f6381a, "IOException", e);
                        this.v.unlock();
                    }
                    this.v.unlock();
                } catch (Throwable th) {
                    th = th;
                    objectOutputStream2 = objectOutputStream;
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e3) {
                        Log.e(this.f6381a, "IOException", e3);
                    }
                    this.v.unlock();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e4) {
            e = e4;
        }
        try {
            objectOutputStream.close();
        } catch (IOException e5) {
            e = e5;
            Log.e(this.f6381a, "IOException", e);
            this.v.unlock();
        }
        this.v.unlock();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(String str, byte[] bArr) {
        this.v.lock();
        File d = this.c.d(str);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(d);
                try {
                    fileOutputStream2.write(bArr);
                } catch (Exception e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    ThrowableExtension.printStackTrace(e);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            e = e2;
                            ThrowableExtension.printStackTrace(e);
                            this.c.b(d);
                            this.v.unlock();
                        }
                    }
                    this.c.b(d);
                    this.v.unlock();
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (IOException e3) {
                            ThrowableExtension.printStackTrace(e3);
                        }
                    }
                    this.c.b(d);
                    this.v.unlock();
                    throw th;
                }
                try {
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                } catch (IOException e4) {
                    e = e4;
                    ThrowableExtension.printStackTrace(e);
                    this.c.b(d);
                    this.v.unlock();
                }
            } catch (Exception e5) {
                e = e5;
            }
            this.c.b(d);
            this.v.unlock();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public f(File file, long j, int i) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.u = reentrantReadWriteLock;
        this.b = reentrantReadWriteLock.readLock();
        this.v = reentrantReadWriteLock.writeLock();
        if (this.d == null) {
            this.d = new com.xunmeng.pinduoduo.av.b(ThreadBiz.PXQ);
        }
        if (this.c == null) {
            this.c = new d(file, j, i);
        }
    }

    public void e(final String str, final String str2, boolean z) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (z) {
                s(str, str2);
            } else {
                ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "AmuiLockedDiskCacheAgent#putAsString", new Runnable(this, str, str2) { // from class: com.xunmeng.pinduoduo.amui.cache.g

                    /* renamed from: a  reason: collision with root package name */
                    private final f f6384a;
                    private final String b;
                    private final String c;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f6384a.s(this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f6384a = this;
                        this.b = str;
                        this.c = str2;
                    }
                });
            }
        }
    }

    public void f(String str, String str2, int i, boolean z) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            e(str, c.c(str2, i), z);
        }
    }

    public void i(final String str, final byte[] bArr) {
        if (!TextUtils.isEmpty(str) && bArr != null) {
            ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "AmuiLockedDiskCacheAgent#putAsBinary", new Runnable(this, str, bArr) { // from class: com.xunmeng.pinduoduo.amui.cache.h

                /* renamed from: a  reason: collision with root package name */
                private final f f6385a;
                private final String b;
                private final byte[] c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6385a.r(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6385a = this;
                    this.b = str;
                    this.c = bArr;
                }
            });
        }
    }

    public void j(String str, byte[] bArr, int i) {
        if (!TextUtils.isEmpty(str) && bArr != null) {
            i(str, c.d(bArr, i));
        }
    }

    public void l(String str, Serializable serializable) {
        if (!TextUtils.isEmpty(str) && serializable != null) {
            m(str, serializable, -1);
        }
    }

    public void m(final String str, final Serializable serializable, final int i) {
        if (!TextUtils.isEmpty(str) && serializable != null) {
            ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "AmuiLockedDiskCacheAgent#putAsObject", new Runnable(this, serializable, i, str) { // from class: com.xunmeng.pinduoduo.amui.cache.i

                /* renamed from: a  reason: collision with root package name */
                private final f f6386a;
                private final Serializable b;
                private final int c;
                private final String d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6386a.q(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6386a = this;
                    this.b = serializable;
                    this.c = i;
                    this.d = str;
                }
            });
        }
    }

    public void o(final String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.t) {
            ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "AmuiLockedDiskCacheAgent#remove", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.amui.cache.j

                /* renamed from: a  reason: collision with root package name */
                private final f f6387a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6387a.p(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6387a = this;
                    this.b = str;
                }
            });
            return;
        }
        this.v.lock();
        this.c.e(str);
        this.v.unlock();
    }
}
