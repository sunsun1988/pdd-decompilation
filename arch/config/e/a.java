package com.xunmeng.pinduoduo.arch.config.e;

import android.app.ActivityManager;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.config.bean.ConfigBean;
import com.xunmeng.pinduoduo.arch.config.bean.FullValue;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.ah;
import okhttp3.ai;
import okio.ByteString;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static String N = "RSA/ECB/PKCS1Padding";
    private static String O = "AES/CBC/PKCS5Padding";
    private static String P = "AES/CBC/PKCS7Padding";
    private static byte[] Q;
    private static IvParameterSpec R;
    private static String S;
    private static String T;
    private static Map<String, Pair<String, Boolean>> U = new ConcurrentHashMap();
    private static final Random V = new Random();

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8149a;

    public static ConcurrentHashMap<String, FullValue> A(byte[] bArr) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bArr}, null, f8149a, true, 21136);
        if (c.f1422a) {
            return (ConcurrentHashMap) c.b;
        }
        return new ConcurrentHashMap<>(z(bArr));
    }

    public static boolean B() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8149a, true, 21138);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static boolean C(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, null, f8149a, true, 21152);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (str2 == null) {
            return true;
        }
        if (str == null) {
            str = com.pushsdk.a.d;
        }
        return l.R(str, str2);
    }

    public static boolean D(int[] iArr, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{iArr, new Integer(i)}, null, f8149a, true, 21158);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (iArr != null && iArr.length != 0) {
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (i == l.b(iArr, i2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean E(String str) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f8149a, true, 21160);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.isEmpty(str)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072qM", "0");
            return false;
        }
        try {
            ActivityManager activityManager = (ActivityManager) com.xunmeng.pinduoduo.arch.foundation.c.c().d().getSystemService("activity");
            if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo != null && str.equals(runningAppProcessInfo.processName)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            Logger.e("PinRC.MUtils", "isProcessRunning exception", th);
        }
        return false;
    }

    public static long F(List<String> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, f8149a, true, 21163);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        long j = 0;
        if (list != null && !list.isEmpty()) {
            Iterator V2 = l.V(list);
            while (V2.hasNext()) {
                String str = (String) V2.next();
                if (!TextUtils.isEmpty(str)) {
                    j += l.m(str);
                }
            }
        }
        return j;
    }

    public static boolean G() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8149a, true, 21168);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (m.j().x("ab_migrate_old_module_data", false) && !v()) {
            return !E(com.xunmeng.pinduoduo.arch.foundation.c.c().d().getPackageName()) && w();
        }
        return true;
    }

    public static String H() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8149a, true, 21169);
        if (c.f1422a) {
            return (String) c.b;
        }
        String e = com.xunmeng.pinduoduo.arch.foundation.c.c().e().e();
        return "KEY_AB_UPGRADED_FOR_APP_VER_" + e;
    }

    public static String I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8149a, true, 21170);
        if (c.f1422a) {
            return (String) c.b;
        }
        String str = com.aimi.android.common.build.a.h;
        return "exp_updated_for_app_ver_" + str;
    }

    public static String J(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, null, f8149a, true, 21175);
        if (c.f1422a) {
            return (String) c.b;
        }
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            Random random = V;
            int nextInt = random.nextInt(3);
            if (nextInt != 0) {
                if (nextInt != 1) {
                    if (nextInt == 2) {
                        sb.append(random.nextInt(10));
                    }
                } else {
                    sb.append((char) Math.round((Math.random() * 25.0d) + 97.0d));
                }
            } else {
                sb.append((char) Math.round((Math.random() * 25.0d) + 65.0d));
            }
        }
        return sb.toString();
    }

    public static String K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8149a, true, 21177);
        if (c.f1422a) {
            return (String) c.b;
        }
        String J = J(25);
        String b = com.xunmeng.pinduoduo.aop_defensor.i.b(MD5Utils.digest(J.getBytes()), 0, 7);
        return J + b;
    }

    public static int L(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f8149a, true, 21183);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        try {
            return Integer.parseInt(str);
        } catch (Throwable th) {
            Logger.e("PinRC.MUtils", "parseInt exception", th);
            return 0;
        }
    }

    public static byte[] M(InputStream inputStream) {
        byte[] bArr = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{inputStream}, null, f8149a, true, 21184);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(byteArrayOutputStream);
        byte[] bArr2 = new byte[4096];
        while (true) {
            try {
                try {
                    int read = bufferedInputStream.read(bArr2);
                    if (read <= 0) {
                        break;
                    }
                    bufferedOutputStream.write(bArr2, 0, read);
                } catch (IOException e) {
                    ThrowableExtension.printStackTrace(e);
                }
            } finally {
                com.aimi.android.common.util.g.d(bufferedOutputStream);
                com.aimi.android.common.util.g.d(bufferedInputStream);
            }
        }
        bufferedOutputStream.flush();
        bArr = byteArrayOutputStream.toByteArray();
        return bArr;
    }

    private static byte[] W() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8149a, true, 20997);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        byte[] bArr = Q;
        if (bArr == null || bArr.length == 0) {
            Q = m.d().g(3);
        }
        return Q;
    }

    private static void X(File file) {
        if (!com.android.efix.d.c(new Object[]{file}, null, f8149a, true, 21013).f1422a && file != null && l.G(file) && file.isFile()) {
            boolean d = com.xunmeng.pinduoduo.sensitive_api.storage.l.d(file, "BS");
            Logger.logI("PinRC.MUtils", "write file fail, delete temp file: " + d, "0");
        }
    }

    private static byte[] Y(byte[] bArr, Key key, IvParameterSpec ivParameterSpec) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bArr, key, ivParameterSpec}, null, f8149a, true, 21016);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        try {
            Cipher cipher = Cipher.getInstance(P);
            cipher.init(1, key, ivParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            Logger.logE("PinRC.MUtils", "AESEncrypt fail. " + l.s(e), "0");
            com.xunmeng.pinduoduo.arch.config.i.c(ErrorCode.EncryptDataNUll.code, l.s(e));
            return null;
        }
    }

    private static byte[] Z(byte[] bArr, Key key, IvParameterSpec ivParameterSpec, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bArr, key, ivParameterSpec, str}, null, f8149a, true, 21020);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        try {
            Cipher cipher = Cipher.getInstance(str);
            cipher.init(2, key, ivParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            Logger.logE("PinRC.MUtils", "AESDecrypt fail. " + l.s(e), "0");
            com.xunmeng.pinduoduo.arch.config.i.c(ErrorCode.DecryptFailure.code, l.s(e));
            return null;
        }
    }

    private static PublicKey aa(byte[] bArr) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bArr}, null, f8149a, true, 21028);
        if (c.f1422a) {
            return (PublicKey) c.b;
        }
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            Logger.logE("PinRC.MUtils", "restorePublicKey fails. msg: " + e.getMessage(), "0");
            return null;
        }
    }

    private static boolean ab(String str, boolean z, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), str2}, null, f8149a, true, 21117);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.equals(str2, "-∞")) {
            return true;
        }
        if (z) {
            return !s(str, str2, true);
        }
        return s(str2, str, false);
    }

    private static boolean ac(String str, boolean z, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), str2}, null, f8149a, true, 21126);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.equals(str2, "+∞")) {
            return true;
        }
        if (z) {
            return !s(str2, str, true);
        }
        return s(str, str2, false);
    }

    public static IvParameterSpec b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8149a, true, 20999);
        if (c.f1422a) {
            return (IvParameterSpec) c.b;
        }
        try {
            if (R == null) {
                R = new IvParameterSpec(W());
            }
        } catch (Throwable th) {
            Logger.e("PinRC.MUtils", "generate iv exception ", th);
            com.xunmeng.pinduoduo.arch.config.i.c(ErrorCode.GenerateIvException.code, l.r(th));
        }
        return R;
    }

    public static void c(Closeable closeable) {
        if (!com.android.efix.d.c(new Object[]{closeable}, null, f8149a, true, 21003).f1422a && closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                Logger.logE("PinRC.MUtils", l.s(e), "0");
            }
        }
    }

    public static byte[] d(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{inputStream}, null, f8149a, true, 21005);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    c(byteArrayOutputStream);
                    return byteArray;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream2 = byteArrayOutputStream;
            c(byteArrayOutputStream2);
            throw th;
        }
    }

    public static byte[] e(String str) throws IOException {
        InputStream inputStream = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f8149a, true, 21006);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        try {
            inputStream = com.xunmeng.pinduoduo.arch.foundation.c.c().d().getAssets().open(str);
            return d(inputStream);
        } finally {
            c(inputStream);
        }
    }

    public static byte[] f(File file) throws IOException {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{file}, null, f8149a, true, 21007);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] d = d(bufferedInputStream);
            c(bufferedInputStream);
            return d;
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStream2 = bufferedInputStream;
            c(bufferedInputStream2);
            throw th;
        }
    }

    public static byte[] h(byte[] bArr, String str) {
        byte[] k;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bArr, str}, null, f8149a, true, 21014);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        if (bArr == null || (k = k(str)) == null) {
            return null;
        }
        PublicKey aa = aa(k);
        try {
            Cipher cipher = Cipher.getInstance(N);
            cipher.init(2, aa);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            Logger.logE("PinRC.MUtils", "RSADecrypt fail. " + l.s(e), "0");
            return null;
        }
    }

    public static byte[] i(byte[] bArr, Key key, IvParameterSpec ivParameterSpec) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bArr, key, ivParameterSpec}, null, f8149a, true, 21018);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        return Z(bArr, key, ivParameterSpec, P);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] j(byte[] bArr, byte[] bArr2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bArr, bArr2}, null, f8149a, true, 21022);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        if (bArr == null) {
            return null;
        }
        return i(bArr, new SecretKeySpec(bArr2, "AES"), b());
    }

    public static byte[] k(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f8149a, true, 21023);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        ByteString decodeBase64 = ByteString.decodeBase64(str);
        if (decodeBase64 == null) {
            return null;
        }
        return decodeBase64.toByteArray();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean l(byte[] bArr, String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bArr, str, str2}, null, f8149a, true, 21025);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        try {
            Signature signature = Signature.getInstance("SHA256WithRSA");
            byte[] k = k(str2);
            byte[] k2 = k(str);
            if (k != null && k2 != null) {
                signature.initVerify(aa(k));
                signature.update(bArr);
                return signature.verify(k2);
            }
        } catch (Exception e) {
            Logger.logE("PinRC.MUtils", "verifySign fail: " + l.s(e), "0");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ah m(ah ahVar, byte[] bArr) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{ahVar, bArr}, null, f8149a, true, 21030);
        if (c.f1422a) {
            return (ah) c.b;
        }
        return ahVar.y().v(ai.n(ahVar.x().a(), bArr)).C();
    }

    public static byte[] n(byte[] bArr, Key key) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bArr, key}, null, f8149a, true, 21051);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        return Z(bArr, key, b(), O);
    }

    public static byte[] o(byte[] bArr, Key key) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bArr, key}, null, f8149a, true, 21053);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        return i(bArr, key, b());
    }

    public static byte[] p(byte[] bArr, Key key) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bArr, key}, null, f8149a, true, 21055);
        if (c.f1422a) {
            return (byte[]) c.b;
        }
        return Y(bArr, key, b());
    }

    public static String q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8149a, true, 21056);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!TextUtils.isEmpty(S)) {
            return S;
        }
        String e = com.xunmeng.pinduoduo.arch.foundation.c.c().e().e();
        String[] k = l.k(e, "\\.");
        if (k.length > 3) {
            Logger.logE("PinRC.MUtils", "versionName not Valid. " + e, "0");
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String str : k) {
            if (i <= 2) {
                sb.append(com.xunmeng.pinduoduo.aop_defensor.h.c(str));
                if (i < 2) {
                    sb.append("-");
                }
                i++;
            }
        }
        return sb.toString();
    }

    public static String r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8149a, true, 21096);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!TextUtils.isEmpty(T)) {
            return T;
        }
        String str = com.aimi.android.common.build.a.h;
        String[] k = l.k(str, "\\.");
        if (k.length > 3) {
            Logger.logE("PinRC.MUtils", "versionName not Valid. " + str, "0");
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (String str2 : k) {
            if (i <= 2) {
                int c2 = com.xunmeng.pinduoduo.aop_defensor.h.c(str2);
                if (c2 < 10) {
                    sb.append("0");
                }
                sb.append(c2);
                i++;
            }
        }
        String sb2 = sb.toString();
        T = sb2;
        return sb2;
    }

    public static boolean s(String str, String str2, boolean z) {
        int i;
        int i2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, new Byte(z ? (byte) 1 : (byte) 0)}, null, f8149a, true, 21097);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return true;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (TextUtils.equals(str, str2)) {
                return false;
            }
            String[] k = l.k(str, "\\.");
            String[] k2 = l.k(str2, "\\.");
            int max = Math.max(l.m(str), l.m(str2));
            for (int i3 = 0; i3 < max; i3++) {
                if (i3 < k.length) {
                    i = com.xunmeng.pinduoduo.basekit.commonutil.b.e(k[i3], -1);
                    if (i == -1) {
                        return z;
                    }
                } else {
                    i = 0;
                }
                if (i3 < k2.length) {
                    i2 = com.xunmeng.pinduoduo.basekit.commonutil.b.e(k2[i3], -1);
                    if (i2 == -1) {
                        return z;
                    }
                } else {
                    i2 = 0;
                }
                if (i != i2) {
                    if (i2 <= i) {
                        return false;
                    }
                    return true;
                }
            }
            return false;
        }
        return z;
    }

    public static boolean t(String str, String str2) {
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, null, f8149a, true, 21104);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.isEmpty(str2)) {
            return true;
        }
        Pair pair = (Pair) l.h(U, str2);
        if (pair != null && com.xunmeng.pinduoduo.arch.foundation.b.e.c(str, pair.first)) {
            return p.g((Boolean) pair.second);
        }
        if (TextUtils.equals("(-∞:+∞)", str2)) {
            return true;
        }
        String[] k = l.k(str2, ",");
        int length = k.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            String str3 = k[i];
            if (!TextUtils.isEmpty(str3) && u(str, str3)) {
                z = true;
                break;
            }
            i++;
        }
        l.I(U, str2, Pair.create(str, Boolean.valueOf(z)));
        return z;
    }

    public static boolean u(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, null, f8149a, true, 21111);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        String[] k = l.k(str2, ":");
        if (k.length == 2 && !TextUtils.isEmpty(k[0]) && !TextUtils.isEmpty(k[1])) {
            boolean ad = ad(k[0].charAt(0));
            String a2 = com.xunmeng.pinduoduo.aop_defensor.i.a(k[0], 1);
            int m = l.m(k[1]);
            if (m <= 1) {
                Logger.logE("PinRC.MUtils", "Error verSection: " + str2, "0");
                return false;
            }
            int i = m - 1;
            boolean ad2 = ad(k[1].charAt(i));
            String b = com.xunmeng.pinduoduo.aop_defensor.i.b(k[1], 0, i);
            if (!ab(str, ad, a2) || !ac(str, ad2, b)) {
                return false;
            }
            return true;
        }
        Logger.logE("PinRC.MUtils", "Error verSection: " + str2, "0");
        return false;
    }

    public static Map<String, String> x(Map<String, FullValue> map, Map<String, FullValue> map2) {
        String curVal;
        String curVal2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map, map2}, null, f8149a, true, 21130);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashSet<String> hashSet = new HashSet(map.keySet());
        hashSet.addAll(map2.keySet());
        HashMap hashMap = new HashMap();
        for (String str : hashSet) {
            FullValue fullValue = (FullValue) l.h(map, str);
            if (fullValue == null) {
                curVal = null;
            } else {
                curVal = fullValue.getCurVal();
            }
            FullValue fullValue2 = (FullValue) l.h(map2, str);
            if (fullValue2 == null) {
                curVal2 = null;
            } else {
                curVal2 = fullValue2.getCurVal();
            }
            if (!com.xunmeng.pinduoduo.arch.foundation.b.e.c(curVal, curVal2)) {
                if (curVal2 == null) {
                    curVal2 = com.pushsdk.a.d;
                }
                l.I(hashMap, str, curVal2);
            }
        }
        return hashMap;
    }

    public static void y(final String str, final Map<String, String> map, final String str2) {
        if (com.android.efix.d.c(new Object[]{str, map, str2}, null, f8149a, true, 21132).f1422a || map == null) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.BS, "RemoteConfig#printUpdatedKey", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.e.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f8150a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f8150a, false, 20983).f1422a) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                final ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    if (entry != null && entry.getKey() != null && entry.getValue() != null) {
                        if (sb.length() + l.m((String) entry.getKey()) + l.m((String) entry.getValue()) >= 14336) {
                            arrayList.add(sb);
                            sb = new StringBuilder();
                        }
                        if (l.R("PinRC.ABWorker", str)) {
                            sb.append((String) entry.getValue());
                        } else {
                            sb.append((String) entry.getKey());
                            sb.append(":");
                            sb.append((String) entry.getValue());
                        }
                    }
                }
                if (sb.length() > 0) {
                    arrayList.add(sb);
                }
                final int u = l.u(arrayList);
                for (final int i = 0; i < u; i++) {
                    HandlerBuilder.shareHandler(ThreadBiz.BS).postDelayed("RemoteConfig#delayPrintUpdatedKey", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.e.a.1.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f8151a;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (com.android.efix.d.c(new Object[0], this, f8151a, false, 20981).f1422a) {
                                return;
                            }
                            if (i == 0) {
                                Logger.logI(str, "\u0005\u00072qc\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(u), str2);
                            }
                            Logger.logI(str, "\u0005\u00072qd\u0005\u0007%s", "0", String.valueOf(l.y(arrayList, i)));
                            if (i == u - 1) {
                                Logger.logI(str, "\u0005\u00072qk\u0005\u0007%s", "0", str2);
                            }
                        }
                    }, i * 100);
                }
            }
        });
    }

    public static Map<String, FullValue> z(byte[] bArr) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bArr}, null, f8149a, true, 21134);
        if (c.f1422a) {
            return (Map) c.b;
        }
        if (bArr == null) {
            return Collections.emptyMap();
        }
        ConfigBean configBean = (ConfigBean) com.xunmeng.pinduoduo.arch.config.internal.util.a.c(new String(bArr), ConfigBean.class);
        if (configBean != null && configBean.configs != null) {
            return configBean.configs;
        }
        return Collections.emptyMap();
    }

    private static boolean ad(char c) {
        if (c != '[' && c != ']') {
            return false;
        }
        return true;
    }

    public static void g(byte[] bArr, String str, String str2) throws IOException {
        FileOutputStream fileOutputStream;
        BufferedInputStream bufferedInputStream = null;
        if (com.android.efix.d.c(new Object[]{bArr, str, str2}, null, f8149a, true, 21009).f1422a) {
            return;
        }
        File file = new File(str);
        if (!l.G(file)) {
            Logger.logI("PinRC.MUtils", str + " not exist, create dir result: " + com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.arch.config.util.MUtils#a"), "0");
        }
        File file2 = new File(str, str2);
        File file3 = new File(str, str2 + ".temp-" + System.currentTimeMillis());
        try {
            if (StorageApi.a(file3, "com.xunmeng.pinduoduo.arch.config.util.MUtils")) {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new ByteArrayInputStream(bArr));
                try {
                    fileOutputStream = new FileOutputStream(file3);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = null;
                }
                try {
                    byte[] bArr2 = new byte[4096];
                    while (true) {
                        int read = bufferedInputStream2.read(bArr2);
                        if (read == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr2, 0, read);
                    }
                    fileOutputStream.flush();
                    fileOutputStream.getFD().sync();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072qe\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(file2.length()), Long.valueOf(file3.length()));
                    if (StorageApi.b(file3, file2, "com.xunmeng.pinduoduo.arch.config.util.MUtils")) {
                        X(file3);
                        c(bufferedInputStream2);
                        c(fileOutputStream);
                        return;
                    }
                    throw new IOException("tempFile rename fail");
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    X(file3);
                    c(bufferedInputStream);
                    c(fileOutputStream);
                    throw th;
                }
            }
            throw new IOException("safelyWriteToFile: create temp file fails");
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    public static boolean v() {
        return com.xunmeng.pinduoduo.arch.config.internal.util.c.f8232a;
    }

    public static boolean w() {
        return com.xunmeng.pinduoduo.arch.config.internal.util.c.b;
    }
}
