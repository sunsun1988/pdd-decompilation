package com.xunmeng.pinduoduo.basekit.http.dns.b;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.dns.DnsConfigInfo;
import com.xunmeng.pinduoduo.basekit.http.dns.c;
import com.xunmeng.pinduoduo.basekit.http.dns.j;
import com.xunmeng.pinduoduo.basekit.http.dns.model.HttpDnsPack;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import okhttp3.OkHttpClient;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.v;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements com.xunmeng.pinduoduo.basekit.http.dns.b.b {

    /* renamed from: a  reason: collision with root package name */
    public static String f8764a = "&";
    public static String b = "ty";
    public static String c = "pe";
    public static String d = "=";
    public static String e = "A";
    public static String f = "ad";
    public static String g = "drs";
    public static String h = "G";
    public static String i = "ET";

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.basekit.http.dns.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    static class C0490a {
        public static String a(String str) {
            if (com.xunmeng.pinduoduo.basekit.http.dns.a.d().h() == null) {
                return str;
            }
            DnsConfigInfo h = com.xunmeng.pinduoduo.basekit.http.dns.a.d().h();
            if (TextUtils.isEmpty(h.encryKey)) {
                return str;
            }
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(h.encryKey.getBytes("utf-8"), "DES");
                Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
                cipher.init(1, secretKeySpec);
                return c(cipher.doFinal(str.getBytes("utf-8")));
            } catch (Throwable th) {
                Logger.logE("HttpDnsProvider", Log.getStackTraceString(th), "0");
                return com.pushsdk.a.d;
            }
        }

        public static String c(byte[] bArr) {
            StringBuilder sb = new StringBuilder(com.pushsdk.a.d);
            if (bArr != null && bArr.length > 0) {
                for (byte b : bArr) {
                    String hexString = Integer.toHexString(b & 255);
                    if (hexString.length() < 2) {
                        sb.append(0);
                    }
                    sb.append(hexString);
                }
                return sb.toString();
            }
            return null;
        }

        public static byte[] d(String str) {
            if (str != null && !str.equals(com.pushsdk.a.d)) {
                String upperCase = str.toUpperCase();
                int length = upperCase.length() / 2;
                char[] charArray = upperCase.toCharArray();
                byte[] bArr = new byte[length];
                for (int i = 0; i < length; i++) {
                    int i2 = i * 2;
                    bArr[i] = (byte) (e(charArray[i2 + 1]) | (e(charArray[i2]) << 4));
                }
                return bArr;
            }
            return null;
        }

        private static byte e(char c) {
            return (byte) "0123456789ABCDEF".indexOf(c);
        }

        public static String b(String str) {
            if (com.xunmeng.pinduoduo.basekit.http.dns.a.d().h() == null) {
                return str;
            }
            DnsConfigInfo h = com.xunmeng.pinduoduo.basekit.http.dns.a.d().h();
            if (TextUtils.isEmpty(h.encryKey)) {
                return str;
            }
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(h.encryKey.getBytes("utf-8"), "DES");
                Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
                cipher.init(2, secretKeySpec);
                return new String(cipher.doFinal(d(str)));
            } catch (Throwable th) {
                Logger.logE("HttpDnsProvider", Log.getStackTraceString(th), "0");
                return com.pushsdk.a.d;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        int f8765a = 0;
        String b = com.pushsdk.a.d;
        int c = 0;
        String d = com.pushsdk.a.d;
        String e = com.pushsdk.a.d;
        boolean f = false;
        String g = com.pushsdk.a.d;

        public String toString() {
            return "HttpDnsCallResult{errorCode=" + this.f8765a + ", errorMsg='" + this.b + "', httpStatusCode=" + this.c + ", result='" + this.d + "', headerString='" + this.e + "', useQuickcall=" + this.f + ", clientIp='" + this.g + "'}";
        }
    }

    public static String l(List<String> list) {
        if (list != null && list.size() > 0) {
            StringBuilder sb = new StringBuilder();
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    sb.append(",");
                }
            }
            String sb2 = sb.toString();
            if (sb2.length() > 1) {
                return sb2.substring(0, sb2.length() - 1);
            }
            return sb2;
        }
        return com.pushsdk.a.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b5 A[Catch: Exception -> 0x026d, TRY_ENTER, TryCatch #2 {Exception -> 0x026d, blocks: (B:3:0x0010, B:5:0x0076, B:7:0x0082, B:9:0x0089, B:12:0x0090, B:14:0x0096, B:16:0x0099, B:19:0x00a8, B:22:0x00b5, B:24:0x00bb, B:43:0x00eb, B:62:0x0132, B:66:0x01a3, B:70:0x01d9, B:69:0x01d2, B:60:0x0122, B:25:0x00c0, B:28:0x00c5, B:31:0x00cc, B:33:0x00d0, B:34:0x00d5, B:35:0x00d8, B:38:0x00e1, B:41:0x00e8, B:17:0x009c), top: B:79:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d8 A[Catch: Exception -> 0x026d, TryCatch #2 {Exception -> 0x026d, blocks: (B:3:0x0010, B:5:0x0076, B:7:0x0082, B:9:0x0089, B:12:0x0090, B:14:0x0096, B:16:0x0099, B:19:0x00a8, B:22:0x00b5, B:24:0x00bb, B:43:0x00eb, B:62:0x0132, B:66:0x01a3, B:70:0x01d9, B:69:0x01d2, B:60:0x0122, B:25:0x00c0, B:28:0x00c5, B:31:0x00cc, B:33:0x00d0, B:34:0x00d5, B:35:0x00d8, B:38:0x00e1, B:41:0x00e8, B:17:0x009c), top: B:79:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d2 A[Catch: Exception -> 0x026d, TryCatch #2 {Exception -> 0x026d, blocks: (B:3:0x0010, B:5:0x0076, B:7:0x0082, B:9:0x0089, B:12:0x0090, B:14:0x0096, B:16:0x0099, B:19:0x00a8, B:22:0x00b5, B:24:0x00bb, B:43:0x00eb, B:62:0x0132, B:66:0x01a3, B:70:0x01d9, B:69:0x01d2, B:60:0x0122, B:25:0x00c0, B:28:0x00c5, B:31:0x00cc, B:33:0x00d0, B:34:0x00d5, B:35:0x00d8, B:38:0x00e1, B:41:0x00e8, B:17:0x009c), top: B:79:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m(java.lang.String r17, int r18, long r19, com.xunmeng.pinduoduo.basekit.http.dns.b.a.b r21, long r22, int r24, boolean r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.basekit.http.dns.b.a.m(java.lang.String, int, long, com.xunmeng.pinduoduo.basekit.http.dns.b.a$b, long, int, boolean, java.lang.String):void");
    }

    private HttpDnsPack n(String str, String str2, int i2) {
        String valueOf;
        String valueOf2;
        String valueOf3;
        if (i2 == 2) {
            String[] split = str2.split("-");
            if (split.length < 2) {
                return null;
            }
            HttpDnsPack httpDnsPack = new HttpDnsPack();
            httpDnsPack.domain = str;
            String[] split2 = split[0].split(",");
            if (split2.length > 0 && !split2[0].equals("0")) {
                String str3 = split2[0];
                if (split2.length == 2) {
                    valueOf3 = split2[1];
                } else {
                    valueOf3 = String.valueOf(com.xunmeng.pinduoduo.basekit.http.dns.a.d().h().dns_ttl_max);
                }
                httpDnsPack.IPv4 = new com.xunmeng.pinduoduo.basekit.http.dns.model.a();
                httpDnsPack.IPv4.f8771a = Arrays.asList(str3.split(";"));
                httpDnsPack.IPv4.b = com.xunmeng.pinduoduo.basekit.commonutil.b.e(valueOf3, com.xunmeng.pinduoduo.basekit.http.dns.a.d().h().dns_ttl_max);
                httpDnsPack.IPv4.c = "0";
            }
            String[] split3 = split[1].split(",");
            if (split3.length > 0 && !split3[0].equals("0")) {
                String str4 = split3[0];
                if (split3.length == 2) {
                    valueOf2 = split3[1];
                } else {
                    valueOf2 = String.valueOf(com.xunmeng.pinduoduo.basekit.http.dns.a.d().h().dns_ttl_max);
                }
                httpDnsPack.IPv6 = new com.xunmeng.pinduoduo.basekit.http.dns.model.a();
                httpDnsPack.IPv6.f8771a = Arrays.asList(str4.split(";"));
                httpDnsPack.IPv6.b = com.xunmeng.pinduoduo.basekit.commonutil.b.e(valueOf2, com.xunmeng.pinduoduo.basekit.http.dns.a.d().h().dns_ttl_max);
                httpDnsPack.IPv6.c = "0";
            }
            return httpDnsPack;
        }
        String[] split4 = str2.split(",");
        if (split4.length <= 0) {
            return null;
        }
        String str5 = split4[0];
        if (split4.length == 2) {
            valueOf = split4[1];
        } else {
            valueOf = String.valueOf(com.xunmeng.pinduoduo.basekit.http.dns.a.d().h().dns_ttl_max);
        }
        HttpDnsPack httpDnsPack2 = new HttpDnsPack();
        httpDnsPack2.domain = str;
        if (i2 == 0) {
            httpDnsPack2.IPv4 = new com.xunmeng.pinduoduo.basekit.http.dns.model.a();
            httpDnsPack2.IPv4.f8771a = Arrays.asList(str5.split(";"));
            httpDnsPack2.IPv4.b = com.xunmeng.pinduoduo.basekit.commonutil.b.e(valueOf, com.xunmeng.pinduoduo.basekit.http.dns.a.d().h().dns_ttl_max);
            httpDnsPack2.IPv4.c = "0";
            return httpDnsPack2;
        }
        httpDnsPack2.IPv6 = new com.xunmeng.pinduoduo.basekit.http.dns.model.a();
        httpDnsPack2.IPv6.f8771a = Arrays.asList(str5.split(";"));
        httpDnsPack2.IPv6.b = com.xunmeng.pinduoduo.basekit.commonutil.b.e(valueOf, com.xunmeng.pinduoduo.basekit.http.dns.a.d().h().dns_ttl_max);
        httpDnsPack2.IPv6.c = "0";
        return httpDnsPack2;
    }

    private List<HttpDnsPack> o(String str, String str2, int i2) {
        String[] split;
        String[] split2;
        HttpDnsPack n;
        ArrayList arrayList = new ArrayList();
        try {
            if (!TextUtils.isEmpty(str) && (split = str.split("\n")) != null && split.length > 1) {
                for (String str3 : split) {
                    if (!TextUtils.isEmpty(str3) && (split2 = str3.split("\\.:")) != null && split2.length == 2) {
                        String str4 = split2[0];
                        String str5 = split2[1];
                        if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5) && !TextUtils.equals("0", str5) && (n = n(str4, str5, i2)) != null) {
                            if (!n.getIPs().isEmpty() && AbTest.instance().isFlowControl("ab_monitor_abnormal_httpdns_4730", true)) {
                                j.a(str4, str5, com.pushsdk.a.d, n.getIPs().toString());
                            }
                            n.clientIp = str2;
                            arrayList.add(n);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Nj\u0005\u0007%s", "0", e2.toString());
        }
        return arrayList;
    }

    private b p(Object obj, String str, HashMap<String, String> hashMap, int i2, boolean z, long j) {
        b bVar = new b();
        if (hashMap == null) {
            try {
                hashMap = new HashMap<>();
            } catch (IOException e2) {
                Logger.logE("HttpDnsProvider", "url:%s, e:%s ", "0", str, e2.toString());
                bVar.f8765a = -101;
                bVar.b = e2.toString();
            } catch (Exception e3) {
                Logger.logE("HttpDnsProvider", "url:%s, e:%s", "0", str, e3.toString());
                bVar.f8765a = -201;
                bVar.b = e3.toString();
            }
        }
        bVar.f = false;
        af y = new af.a().u(obj).l(str).q(v.m(str, hashMap)).w(i2).y();
        OkHttpClient i3 = com.xunmeng.pinduoduo.basekit.http.dns.a.d().i();
        String str2 = com.pushsdk.a.d;
        if (i3 != null) {
            OkHttpClient i4 = com.xunmeng.pinduoduo.basekit.http.dns.a.d().i();
            if (j > 0) {
                i4 = i4.aS().O(j, TimeUnit.MILLISECONDS).ao();
            }
            ah execute = i4.aQ(y).execute();
            if (execute.x() != null) {
                str2 = execute.x().l();
            }
            bVar.d = str2;
            bVar.c = execute.p();
            if (execute.v() != null) {
                bVar.e = execute.v().toString();
                bVar.g = execute.v().a("Cip");
            }
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072NK\u0005\u0007%s", "0", str);
            bVar.f8765a = -1;
        }
        return bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0210, code lost:
        if (android.text.TextUtils.isEmpty(r3) == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0212, code lost:
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0213, code lost:
        r10 = com.xunmeng.pinduoduo.basekit.http.dns.b.a.C0490a.b(r3);
        r0 = new java.lang.Object[r12];
        r0[0] = r36;
        r0[1] = r10;
        r0[2] = r14;
        com.xunmeng.core.log.Logger.logI(r13, "\u0005\u00072M1\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x022b, code lost:
        if (android.text.TextUtils.isEmpty(r10) == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x022d, code lost:
        r11.f8765a = -202;
        m(r36, r37, r29, r11, r21, -1, false, r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0243, code lost:
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x024b, code lost:
        r0 = n(r36, r10, r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x024f, code lost:
        if (r0 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0251, code lost:
        r0.clientIp = r11.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0255, code lost:
        r34 = r10;
        r19 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x025a, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x025b, code lost:
        com.xunmeng.core.log.Logger.logE(r13, "\u0005\u00072Ma\u0005\u0007%s\u0005\u0007%s", "0", r36, r0.toString());
        r11.f8765a = -203;
        r34 = r10;
        r19 = r11;
        m(r36, r37, r29, r11, r21, -1, false, r17);
        r0 = null;
     */
    @Override // com.xunmeng.pinduoduo.basekit.http.dns.b.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.xunmeng.pinduoduo.basekit.http.dns.model.HttpDnsPack j(java.lang.String r36, int r37, long r38) {
        /*
            Method dump skipped, instructions count: 742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.basekit.http.dns.b.a.j(java.lang.String, int, long):com.xunmeng.pinduoduo.basekit.http.dns.model.HttpDnsPack");
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.b.b
    public List<HttpDnsPack> k(String str, int i2, long j) {
        String str2;
        List<HttpDnsPack> list;
        int i3;
        b bVar;
        String str3;
        List<HttpDnsPack> list2;
        int i4;
        int i5;
        com.xunmeng.pinduoduo.basekit.http.dns.model.a aVar;
        String str4;
        String str5;
        String str6;
        int i6;
        ArrayList arrayList;
        DnsConfigInfo dnsConfigInfo;
        String str7;
        b bVar2;
        DnsConfigInfo h2 = com.xunmeng.pinduoduo.basekit.http.dns.a.d().h();
        List<HttpDnsPack> list3 = null;
        int i7 = 1;
        String str8 = com.pushsdk.a.d;
        if (h2 == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072MA\u0005\u0007%s", "0", str);
            return null;
        }
        DnsConfigInfo h3 = com.xunmeng.pinduoduo.basekit.http.dns.a.d().h();
        ArrayList arrayList2 = new ArrayList(h3.getHttpdnsRequestUrls());
        int i8 = 3;
        int min = Math.min(arrayList2.size(), 3);
        b bVar3 = new b();
        long uptimeMillis = SystemClock.uptimeMillis();
        long j2 = j;
        String str9 = com.pushsdk.a.d;
        String str10 = str9;
        String str11 = str10;
        long j3 = 0;
        int i9 = 0;
        while (true) {
            if (i9 < min) {
                String str12 = (String) arrayList2.get(i9);
                int i10 = i9 + 1;
                String str13 = str12 + "&dn=" + C0490a.a(str);
                Object[] objArr = new Object[i7];
                objArr[0] = str;
                Logger.logI(str8, "\u0005\u00072MB\u0005\u0007%s", "0", objArr);
                if (i7 == i2) {
                    str13 = str13 + f8764a + b + c + d + e + e + e + e;
                } else if (2 == i2) {
                    str13 = str13 + f8764a + b + c + d + f + g;
                }
                b p = p(null, str13, null, 0, false, j2);
                j3 = SystemClock.uptimeMillis() - uptimeMillis;
                String str14 = p.d;
                String str15 = p.e;
                if (TextUtils.isEmpty(str14)) {
                    if (p.c != 0) {
                        Object[] objArr2 = new Object[i8];
                        objArr2[0] = str;
                        objArr2[i7] = Integer.valueOf(i10);
                        objArr2[2] = Integer.valueOf(min);
                        Logger.logW(str8, "\u0005\u00072Lt\u0005\u0007%s\u0005\u0007%d\u0005\u0007%d", "0", objArr2);
                        p.f8765a = -2;
                        str4 = str15;
                        str5 = str14;
                        str6 = str12;
                        i6 = min;
                        arrayList = arrayList2;
                        dnsConfigInfo = h3;
                        m(str, i2, j2, p, j3, -1, false, str6);
                        bVar2 = p;
                        str7 = str8;
                    } else {
                        str4 = str15;
                        str5 = str14;
                        str6 = str12;
                        i6 = min;
                        arrayList = arrayList2;
                        dnsConfigInfo = h3;
                        String str16 = str8;
                        Object[] objArr3 = new Object[4];
                        objArr3[0] = str;
                        objArr3[i7] = Integer.valueOf(i10);
                        objArr3[2] = Integer.valueOf(i6);
                        objArr3[3] = p.b;
                        Logger.logW(str16, "\u0005\u00072LG\u0005\u0007%s\u0005\u0007%d\u0005\u0007%d\u0005\u0007%s", "0", objArr3);
                        str7 = str16;
                        bVar2 = p;
                        m(str, i2, j2, p, j3, -1, false, str6);
                    }
                    if (j2 > 0) {
                        j2 -= j3;
                        if (j2 < 20) {
                            return null;
                        }
                    }
                    if (bVar2.f8765a == -101 && c.b().m()) {
                        String str17 = str6;
                        DnsConfigInfo dnsConfigInfo2 = dnsConfigInfo;
                        dnsConfigInfo2.banRequestUrl(str17);
                        h3 = dnsConfigInfo2;
                        str9 = str17;
                        bVar3 = bVar2;
                        str11 = str4;
                        str10 = str5;
                        min = i6;
                        i9 = i10;
                        arrayList2 = arrayList;
                        str8 = str7;
                        i8 = 3;
                        list3 = null;
                        i7 = 1;
                    } else {
                        return null;
                    }
                } else {
                    bVar = p;
                    str2 = str8;
                    list = list3;
                    i3 = 3;
                    str3 = str12;
                    str11 = str15;
                    str10 = str14;
                    break;
                }
            } else {
                str2 = str8;
                list = list3;
                i3 = 3;
                bVar = bVar3;
                str3 = str9;
                break;
            }
        }
        if (TextUtils.isEmpty(str10)) {
            return list;
        }
        String b2 = C0490a.b(str10);
        Object[] objArr4 = new Object[i3];
        objArr4[0] = str;
        objArr4[1] = b2;
        objArr4[2] = str11;
        String str18 = str2;
        Logger.logI(str18, "\u0005\u00072Nd\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr4);
        if (TextUtils.isEmpty(b2)) {
            bVar.f8765a = -202;
            m(str, i2, j2, bVar, j3, -1, true, str3);
            return null;
        }
        List<HttpDnsPack> o = o(b2, bVar.g, i2);
        if (o != null && !o.isEmpty()) {
            HttpDnsPack httpDnsPack = o.get(0);
            if (httpDnsPack.IPv4 != null) {
                aVar = httpDnsPack.IPv4;
            } else if (httpDnsPack.IPv6 != null) {
                aVar = httpDnsPack.IPv6;
            } else {
                i5 = -1;
                i4 = 2;
                list2 = o;
                m(str, i2, j2, bVar, j3, i5, true, str3);
            }
            i5 = aVar.b;
            i4 = 2;
            list2 = o;
            m(str, i2, j2, bVar, j3, i5, true, str3);
        } else {
            list2 = o;
            bVar.f8765a = -203;
            i4 = 2;
            m(str, i2, j2, bVar, j3, -1, true, str3);
        }
        Object[] objArr5 = new Object[i4];
        objArr5[0] = str;
        objArr5[1] = list2;
        Logger.logI(str18, "\u0005\u00072Ne\u0005\u0007%s\u0005\u0007%s", "0", objArr5);
        return list2;
    }
}
