package com.xunmeng.pinduoduo.lego.d;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.lego.d.f;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okio.m;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class e {
    protected static final Map<String, Integer> e = new ConcurrentHashMap();
    static final char[] h = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private Context c;
    private File d = null;
    e f;
    protected String g;
    private a t;

    public abstract int a();

    public abstract void b(String str, f.b bVar);

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean k(String str, String str2) {
        if (str == null || str2 == null || l.m(str2) == 0) {
            return false;
        }
        String l = l.l(str2);
        if (str.endsWith(".js")) {
            return l.endsWith(");");
        }
        if (str.endsWith(".json")) {
            return l.startsWith("{") && l.endsWith("}");
        }
        return true;
    }

    private static String u(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            char[] cArr = new char[digest.length * 2];
            int i = 0;
            for (byte b : digest) {
                int i2 = i + 1;
                char[] cArr2 = h;
                cArr[i] = l.f(cArr2, (b >>> 4) & 15);
                i = i2 + 1;
                cArr[i2] = l.f(cArr2, b & 15);
            }
            return new String(cArr);
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
            return null;
        }
    }

    private String v(String str) {
        int indexOf;
        int indexOf2 = str.indexOf("--");
        if (indexOf2 != -1 && (indexOf = str.indexOf(".lego", indexOf2)) != -1) {
            return com.xunmeng.pinduoduo.aop_defensor.i.b(str, indexOf2 + 2, indexOf);
        }
        return com.pushsdk.a.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(a aVar) {
        this.t = aVar;
        e eVar = this.f;
        if (eVar != null) {
            eVar.i(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(String str) {
        this.g = str;
        e eVar = this.f;
        if (eVar != null) {
            eVar.j(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(String str, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        File n = n(str);
        String absolutePath = n.getAbsolutePath();
        String str3 = absolutePath + ".temp";
        File file = new File(str3);
        try {
            okio.d c = m.c(m.h(file));
            c.az(str2);
            c.flush();
            com.xunmeng.pinduoduo.lego.log.d.g("LegoV8.Loader", "writeBundleFile %s ok, cost %s", str3, Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            if (n.exists() && s(n)) {
                com.xunmeng.pinduoduo.lego.log.d.g("LegoV8.Loader", "delete old targetFile: %s", absolutePath);
            }
            com.xunmeng.pinduoduo.lego.log.d.g("LegoV8.Loader", "move file: from %s to %s, success: %s, cost: %d", str3, absolutePath, Boolean.valueOf(StorageApi.b(file, n, "com.xunmeng.pinduoduo.lego.loader.d_4")), Long.valueOf(System.currentTimeMillis() - System.currentTimeMillis()));
            if (c != null) {
                c.close();
            }
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
            com.xunmeng.pinduoduo.lego.log.d.d("LegoV8.Loader", "writeBundleFile fail: " + str3, e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String p(InputStream inputStream) {
        try {
            if (inputStream == null) {
                return null;
            }
            try {
                byte[] bArr = new byte[inputStream.available()];
                inputStream.read(bArr);
                return new String(bArr);
            } catch (FileNotFoundException e2) {
                PLog.e("LegoV8.Loader", "FileNotFoundException", e2);
                ThrowableExtension.printStackTrace(e2);
                return null;
            } catch (IOException e3) {
                PLog.e("LegoV8.Loader", "IOException", e3);
                ThrowableExtension.printStackTrace(e3);
                return null;
            }
        } finally {
            i.a(inputStream);
        }
    }

    public e(Context context, e eVar) {
        this.f = eVar;
        this.c = context;
    }

    static boolean s(File file) {
        return com.xunmeng.pinduoduo.lego.dependency.a.g().U(file, "com.xunmeng.pinduoduo.lego.loader.JSLoader");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean l(String str, String str2) {
        String str3;
        String r = r(str);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Mv\u0005\u0007%s\u0005\u0007%s", "0", str, r);
        if (!TextUtils.isEmpty(r)) {
            long currentTimeMillis = System.currentTimeMillis();
            String u = u(str2);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073MV\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, r, u, Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            if (!TextUtils.isEmpty(r) && !TextUtils.isEmpty(u) && !l.R(r, u)) {
                Object[] objArr = new Object[5];
                objArr[0] = str;
                objArr[1] = r;
                objArr[2] = u;
                String str4 = "null";
                if (str2 == null) {
                    str3 = "null";
                } else {
                    str3 = com.xunmeng.pinduoduo.aop_defensor.i.b(str2, 0, Math.min(100, l.m(str2)));
                }
                objArr[3] = str3;
                if (str2 != null) {
                    str4 = com.xunmeng.pinduoduo.aop_defensor.i.a(str2, Math.max(0, l.m(str2) - 100));
                }
                objArr[4] = str4;
                PLog.logW("LegoV8.Loader", "bundle url-content md5 check fail, %s, md5 should be %s, but calculated is %s, the head and tail of script is %s and %s", "0", objArr);
                a aVar = this.t;
                if (aVar != null) {
                    this.t = null;
                    aVar.a(a());
                }
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public File m(String str) {
        return n(str);
    }

    File n(String str) {
        File u = com.xunmeng.pinduoduo.app_lego.v8.preload.i.u();
        String encode = Uri.encode(str);
        if (u != null && encode != null) {
            return new File(u, "/lib/" + encode);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public String q(String str) {
        FileInputStream fileInputStream;
        ?? isEmpty = TextUtils.isEmpty(str);
        InputStream inputStream = null;
        try {
            try {
                if (isEmpty != 0) {
                    return null;
                }
                try {
                    fileInputStream = new FileInputStream(new File(str));
                } catch (FileNotFoundException e2) {
                    e = e2;
                    fileInputStream = null;
                } catch (IOException e3) {
                    e = e3;
                    fileInputStream = null;
                } catch (Throwable th) {
                    th = th;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e4) {
                            ThrowableExtension.printStackTrace(e4);
                        }
                    }
                    throw th;
                }
                try {
                    byte[] bArr = new byte[fileInputStream.available()];
                    fileInputStream.read(bArr);
                    String str2 = new String(bArr);
                    try {
                        fileInputStream.close();
                    } catch (IOException e5) {
                        ThrowableExtension.printStackTrace(e5);
                    }
                    return str2;
                } catch (FileNotFoundException e6) {
                    e = e6;
                    ThrowableExtension.printStackTrace(e);
                    if (fileInputStream == null) {
                        return null;
                    }
                    fileInputStream.close();
                    isEmpty = fileInputStream;
                    return null;
                } catch (IOException e7) {
                    e = e7;
                    ThrowableExtension.printStackTrace(e);
                    if (fileInputStream == null) {
                        return null;
                    }
                    fileInputStream.close();
                    isEmpty = fileInputStream;
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = isEmpty;
            }
        } catch (IOException e8) {
            ThrowableExtension.printStackTrace(e8);
            return null;
        }
    }

    protected String r(String str) {
        Uri a2 = r.a(str);
        if (l.S("1", q.a(a2, "bundle_protocol"))) {
            return q.a(a2, "bundle_hash");
        }
        return v(str);
    }
}
