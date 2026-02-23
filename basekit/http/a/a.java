package com.xunmeng.pinduoduo.basekit.http.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.FileProps;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static File a(InputStream inputStream, final long j, FileProps fileProps, Object obj, int i) throws IOException {
        byte[] bArr = new byte[8192];
        File file = new File(fileProps.getDestDir());
        if (!l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.basekit.http.file.HttpFileUtils#saveFile");
        }
        File file2 = new File(file, fileProps.getDestName());
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        com.xunmeng.pinduoduo.basekit.http.callback.a aVar = null;
        if (obj != null && (obj instanceof com.xunmeng.pinduoduo.basekit.http.callback.a)) {
            aVar = (com.xunmeng.pinduoduo.basekit.http.callback.a) obj;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            try {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                fileOutputStream.write(bArr, i2, read);
                if (aVar != null) {
                    int i4 = i3 + read;
                    final long j2 = i4;
                    final com.xunmeng.pinduoduo.basekit.http.callback.a aVar2 = aVar;
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Network).post("HttpFileUtils#saveFile", new Runnable() { // from class: com.xunmeng.pinduoduo.basekit.http.a.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            com.xunmeng.pinduoduo.basekit.http.callback.a.this.a(j2, j);
                        }
                    });
                    i3 = i4;
                }
                if (i > 0) {
                    try {
                        Thread.sleep(i);
                    } catch (InterruptedException unused) {
                    }
                }
                i2 = 0;
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                try {
                    fileOutputStream.close();
                } catch (IOException unused3) {
                }
                throw th;
            }
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused4) {
            }
        }
        try {
            fileOutputStream.close();
        } catch (IOException unused5) {
        }
        return file2;
    }
}
