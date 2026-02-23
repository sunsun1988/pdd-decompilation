package com.xunmeng.pinduoduo.chat.messagebox.service.convDb;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private String b;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.messagebox.service.convDb.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0544a<T> {
        T a();
    }

    private String c() {
        return "file_locker_" + this.b;
    }

    public <T> T a(InterfaceC0544a<T> interfaceC0544a) {
        FileOutputStream fileOutputStream;
        FileChannel fileChannel;
        FileChannel fileChannel2;
        Exception e;
        FileLock fileLock = null;
        try {
            try {
                File file = new File(NewBaseApplication.getContext().getFilesDir(), this.b + ".txt");
                if (!file.exists()) {
                    StorageApi.a(file, "com.xunmeng.pinduoduo.chat.messagebox.service.convDb.CommonFileLocker");
                }
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e2) {
                fileChannel2 = null;
                e = e2;
                fileOutputStream = null;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
                fileChannel = null;
            }
            try {
                fileChannel2 = fileOutputStream.getChannel();
            } catch (Exception e3) {
                e = e3;
                fileChannel2 = null;
            } catch (Throwable th2) {
                th = th2;
                fileChannel = null;
                if (0 != 0) {
                    try {
                        fileLock.release();
                    } catch (IOException e4) {
                        PLog.e(c(), e4);
                    }
                } else {
                    PLog.logI(c(), "\u0005\u00072ZT", "0");
                }
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (IOException e5) {
                        PLog.e(c(), e5);
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e6) {
                        PLog.e(c(), e6);
                    }
                }
                throw th;
            }
            try {
                fileLock = fileChannel2.lock();
                T a2 = interfaceC0544a.a();
                if (fileLock != null) {
                    try {
                        fileLock.release();
                    } catch (IOException e7) {
                        PLog.e(c(), e7);
                    }
                } else {
                    PLog.logI(c(), "\u0005\u00072ZT", "0");
                }
                if (fileChannel2 != null) {
                    try {
                        fileChannel2.close();
                    } catch (IOException e8) {
                        PLog.e(c(), e8);
                    }
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e9) {
                    PLog.e(c(), e9);
                }
                return a2;
            } catch (Exception e10) {
                e = e10;
                PLog.e(c(), e);
                T a3 = interfaceC0544a.a();
                if (fileLock != null) {
                    try {
                        fileLock.release();
                    } catch (IOException e11) {
                        PLog.e(c(), e11);
                    }
                } else {
                    PLog.logI(c(), "\u0005\u00072ZT", "0");
                }
                if (fileChannel2 != null) {
                    try {
                        fileChannel2.close();
                    } catch (IOException e12) {
                        PLog.e(c(), e12);
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e13) {
                        PLog.e(c(), e13);
                    }
                }
                return a3;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public a(String str) {
        this.b = str;
    }
}
