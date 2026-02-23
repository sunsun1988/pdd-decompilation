package com.xunmeng.pinduoduo.apm.anr;

import android.app.Application;
import android.app.ApplicationExitInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.anr.a;
import com.xunmeng.pinduoduo.apm.anr.b;
import com.xunmeng.pinduoduo.apm.anr.cause.AnrCause;
import com.xunmeng.pinduoduo.apm.common.b.f;
import com.xunmeng.pinduoduo.apm.common.protocol.AndroidIssuseInfo;
import com.xunmeng.pinduoduo.apm.common.protocol.AppBase;
import com.xunmeng.pinduoduo.apm.common.protocol.DeviceBase;
import com.xunmeng.pinduoduo.apm.common.protocol.IssuseInfoBase;
import com.xunmeng.pinduoduo.apm.common.protocol.IssuseItemBase;
import com.xunmeng.pinduoduo.apm.common.protocol.IssuseSceneBase;
import com.xunmeng.pinduoduo.apm.common.utils.g;
import com.xunmeng.pinduoduo.apm.common.utils.j;
import com.xunmeng.pinduoduo.apm.crash.processexit.ProcessExitMonitor;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pcrash.TombstoneParser;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f6477a;
    private static String j = com.xunmeng.pinduoduo.apm.crash.a.c.b();
    private static final String k = j + "latest_anr_info";

    public static a b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f6477a, true, 3141);
        if (c.f1422a) {
            return (a) c.b;
        }
        File file = new File(k);
        if (l.G(file) && file.canRead()) {
            String d = com.xunmeng.pinduoduo.apm.common.utils.d.d(l.H(file));
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "getLatestAnrCallbackInfo content is: " + d);
            if (TextUtils.isEmpty(d)) {
                return null;
            }
            a aVar = (a) g.d(d, a.class);
            StringBuilder sb = new StringBuilder();
            sb.append("getLatestAnrCallbackInfo anrInfo is null: ");
            sb.append(aVar == null);
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", sb.toString());
            return aVar;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "getLatestAnrCallbackInfo file not exist or can not read.");
        return null;
    }

    public static void c(String str, boolean z, Set<com.xunmeng.pinduoduo.apm.b.a> set) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), set}, null, f6477a, true, 3160).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "parseAndUploadAnrInfo logPath: " + str + " isCache: " + z);
        File file = new File(str);
        String str2 = l.k(file.getName(), "_")[2];
        String str3 = j;
        File file2 = new File(str3, str2 + ".extra");
        b l = l(str, z);
        if (l == null) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "parseAndUploadAnrInfo, anrInfo is null.");
            file.delete();
            if (l.G(file2)) {
                file2.delete();
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.apm.crash.a.b.e(l.t());
        a q = q(l);
        if (q == null) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "parseAndUploadAnrInfo, anrCallbackInfo is null, return.");
            file.delete();
            if (l.G(file2)) {
                file2.delete();
                return;
            }
            return;
        }
        String e = com.xunmeng.pinduoduo.apm.common.utils.b.e(q.f.toString());
        JSONObject r = r(l, z, e);
        if (r == null) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "parseAndUploadAnrInfo, anr json is null.");
            file.delete();
            if (l.G(file2)) {
                file2.delete();
                return;
            }
            return;
        }
        String i = i(r, l.t());
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "parseAndUploadAnrInfo, saveAnrInfo2File: " + i);
        file.delete();
        if (l.G(file2)) {
            file2.delete();
        }
        try {
            com.xunmeng.pinduoduo.apm.b.g q2 = com.xunmeng.pinduoduo.apm.crash.core.a.l().q();
            if (q2 != null) {
                q2.d(l, z);
            }
        } catch (Exception e2) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Anr.Uploader", "observer onAnrHappenBeforeUpload error!", e2);
        }
        if (!z) {
            if (!com.xunmeng.pinduoduo.apm.crash.a.a.b(2, l.t(), e)) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "parseAndUploadAnrInfo, can not upload frequent.");
                new File(i).delete();
                p(q, set);
                return;
            }
            d(l.x(), r, i, l.t(), e);
            p(q, set);
        }
    }

    public static void d(String str, final JSONObject jSONObject, final String str2, final long j2, final String str3) {
        if (com.android.efix.d.c(new Object[]{str, jSONObject, str2, new Long(j2), str3}, null, f6477a, true, 3172).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.apm.common.d.b.b(jSONObject, new com.xunmeng.pinduoduo.apm.common.b.e() { // from class: com.xunmeng.pinduoduo.apm.anr.d.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f6478a;

            @Override // com.xunmeng.pinduoduo.apm.common.b.e
            public void f() {
                if (com.android.efix.d.c(new Object[0], this, f6478a, false, 3135).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "uploadAnrInfo, success. filePath: " + str2);
                if (!TextUtils.isEmpty(str2)) {
                    new File(str2).delete();
                }
                com.xunmeng.pinduoduo.apm.crash.a.a.d(2, j2, str3);
                com.xunmeng.pinduoduo.apm.crash.a.b.f(com.xunmeng.pinduoduo.apm.crash.a.b.a(str2), "ANR_PARSED", false);
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.e
            public void g(int i, String str4) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), str4}, this, f6478a, false, 3137).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "uploadAnrInfo, fail, filePath: " + str2 + " error: " + str4);
                if (i == 413) {
                    try {
                        jSONObject.optJSONObject(LiveChatRichSpan.CONTENT_TYPE_CONTENT).optJSONArray("catonItems").optJSONObject(0).optJSONObject("catonSceneBase").put("pageLog", com.pushsdk.a.d);
                        new File(str2).delete();
                        d.i(jSONObject, j2);
                    } catch (Throwable th) {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", Log.getStackTraceString(th));
                    }
                }
            }
        }, com.xunmeng.pinduoduo.apm.common.c.h().o().g());
    }

    public static JSONObject e(com.xunmeng.pinduoduo.apm.common.protocol.g gVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{gVar}, null, f6477a, true, 3180);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        if (gVar == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(gVar.f6550a)) {
            return null;
        }
        try {
            jSONObject.put("objectName", gVar.f6550a);
            jSONObject.put("stackFrameNo", gVar.e);
            if (gVar.c > 0) {
                jSONObject.put("offset", gVar.c);
            }
            if (!TextUtils.isEmpty(gVar.b)) {
                jSONObject.put("symbolName", gVar.b);
            }
            if (!TextUtils.isEmpty(gVar.d)) {
                jSONObject.put("imageUuid", gVar.d);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void f() {
        int i = 0;
        if (com.android.efix.d.c(new Object[0], null, f6477a, true, 3182).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.apm.common.utils.b.j(com.xunmeng.pinduoduo.apm.common.c.h().n())) {
            File[] listFiles = com.xunmeng.pinduoduo.apm.crash.a.c.k().listFiles(new FileFilter() { // from class: com.xunmeng.pinduoduo.apm.anr.d.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f6479a;

                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{file}, this, f6479a, false, 3133);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    if (file == null || !file.isFile()) {
                        return false;
                    }
                    String name = file.getName();
                    if (TextUtils.isEmpty(name)) {
                        return false;
                    }
                    return name.endsWith(".pddanr");
                }
            });
            if (listFiles == null) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "checkCachedAnrFiles files is null, return.");
                return;
            }
            Arrays.sort(listFiles, new Comparator<File>() { // from class: com.xunmeng.pinduoduo.apm.anr.d.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f6480a;

                @Override // java.util.Comparator
                /* renamed from: b */
                public int compare(File file, File file2) {
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{file, file2}, this, f6480a, false, 3134);
                    if (c.f1422a) {
                        return ((Integer) c.b).intValue();
                    }
                    return file.getName().compareTo(file2.getName());
                }
            });
            int length = listFiles.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                final File file = listFiles[i2];
                if (file != null) {
                    String name = file.getName();
                    final String a2 = com.xunmeng.pinduoduo.apm.crash.a.b.a(file.getAbsolutePath());
                    final long a3 = com.xunmeng.pinduoduo.apm.common.c.b.a(i.b(name, i, name.indexOf(".")));
                    if (com.xunmeng.pinduoduo.apm.crash.core.a.R() - a3 > 1209600000) {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "checkCachedAnrFiles too old file. anrTime: " + a3 + " currentTime: " + com.xunmeng.pinduoduo.apm.crash.core.a.R());
                        file.delete();
                        com.xunmeng.pinduoduo.apm.crash.a.b.g(a2, "ANR_FULL", true, "too old");
                    } else if (i3 > 5) {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "checkCachedAnrFiles upload > 20 one time, return.");
                        return;
                    } else {
                        final JSONObject g = g(file);
                        if (g == null) {
                            file.delete();
                            com.xunmeng.pinduoduo.apm.crash.a.b.g(a2, "ANR_FULL", true, "no match");
                        } else {
                            try {
                                final String optString = g.optJSONObject(LiveChatRichSpan.CONTENT_TYPE_CONTENT).optJSONObject("appBase").optJSONObject("otherData").optString("mainThreadStackMd5");
                                if (!com.xunmeng.pinduoduo.apm.crash.a.a.b(2, a3, optString)) {
                                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "checkCachedAnrFiles can not upload frequent. anrTime: " + a3 + " currentTime: " + com.xunmeng.pinduoduo.apm.crash.core.a.R());
                                    file.delete();
                                } else {
                                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "checkCachedAnrFiles upload file: " + file.getName());
                                    com.xunmeng.pinduoduo.apm.common.d.b.b(g, new com.xunmeng.pinduoduo.apm.common.b.e() { // from class: com.xunmeng.pinduoduo.apm.anr.d.4

                                        /* renamed from: a  reason: collision with root package name */
                                        public static com.android.efix.a f6481a;

                                        @Override // com.xunmeng.pinduoduo.apm.common.b.e
                                        public void f() {
                                            if (com.android.efix.d.c(new Object[0], this, f6481a, false, 3136).f1422a) {
                                                return;
                                            }
                                            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "upload saved files success: " + file.getName());
                                            file.delete();
                                            com.xunmeng.pinduoduo.apm.crash.a.a.d(2, a3, optString);
                                            com.xunmeng.pinduoduo.apm.crash.a.b.f(a2, "ANR_FULL", true);
                                        }

                                        @Override // com.xunmeng.pinduoduo.apm.common.b.e
                                        public void g(int i4, String str) {
                                            if (com.android.efix.d.c(new Object[]{new Integer(i4), str}, this, f6481a, false, 3138).f1422a) {
                                                return;
                                            }
                                            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "upload saved files failed： " + file.getName());
                                            if (i4 == 413) {
                                                try {
                                                    JSONObject optJSONObject = g.optJSONObject(LiveChatRichSpan.CONTENT_TYPE_CONTENT).optJSONArray("catonItems").optJSONObject(0).optJSONObject("catonSceneBase");
                                                    optJSONObject.put("pageLog", com.pushsdk.a.d);
                                                    optJSONObject.put("logcat", com.pushsdk.a.d);
                                                    file.delete();
                                                    d.i(g, a3);
                                                } catch (Throwable th) {
                                                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", Log.getStackTraceString(th));
                                                }
                                            }
                                        }
                                    }, com.xunmeng.pinduoduo.apm.common.c.h().o().g());
                                    i3++;
                                }
                            } catch (Throwable th) {
                                com.xunmeng.pinduoduo.apm.common.b.i("Papm.Anr.Uploader", "checkCachedAnrFiles : " + Log.getStackTraceString(th));
                            }
                        }
                    }
                }
                i2++;
                i = 0;
            }
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "checkCachedAnrFiles not main process, return.");
    }

    public static void h() {
        String[] split;
        String str;
        if (com.android.efix.d.c(new Object[0], null, f6477a, true, 3186).f1422a) {
            return;
        }
        File file = new File(j);
        if (l.G(file) && file.canRead()) {
            File[] listFiles = file.listFiles(new FilenameFilter() { // from class: com.xunmeng.pinduoduo.apm.anr.d.5

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f6482a;

                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str2) {
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{file2, str2}, this, f6482a, false, 3132);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    if (TextUtils.isEmpty(str2) || !str2.startsWith("tombstone")) {
                        return false;
                    }
                    if (!str2.endsWith(".anr.xcrash") && !str2.endsWith(".trace.xcrash")) {
                        return false;
                    }
                    return true;
                }
            });
            if (listFiles != null && listFiles.length != 0) {
                Arrays.sort(listFiles);
                for (File file2 : listFiles) {
                    try {
                        split = file2.getName().split("_");
                        str = split[2];
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "checkCachedAnrTombstone pid: " + str);
                    } catch (Throwable th) {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", Log.getStackTraceString(th));
                        file2.delete();
                    }
                    if (String.valueOf(Process.myPid()).equals(str)) {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "checkCachedAnrTombstone pid == Process.myPid(), return.");
                    } else {
                        if (com.xunmeng.pinduoduo.apm.crash.core.a.R() - com.xunmeng.pinduoduo.apm.common.c.b.a(split[1]) >= 1209600000) {
                            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "checkCachedAnrTombstone too old. delete: " + file2.getPath());
                            file2.delete();
                        }
                        c(l.H(file2), true, null);
                    }
                }
                return;
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "checkCachedAnrTombstone anr file is empty, return.");
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "checkCachedAnrTombstone dir not exist or unread, return.");
    }

    public static String i(JSONObject jSONObject, long j2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONObject, new Long(j2)}, null, f6477a, true, 3188);
        if (c.f1422a) {
            return (String) c.b;
        }
        File n = com.xunmeng.pinduoduo.apm.crash.a.c.n(j2);
        com.xunmeng.pinduoduo.apm.common.utils.d.a(jSONObject.toString().getBytes(), n);
        return l.H(n);
    }

    private static boolean m(boolean z, ApplicationExitInfo applicationExitInfo, long j2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), applicationExitInfo, new Long(j2)}, null, f6477a, true, 3157);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (Build.VERSION.SDK_INT < 30) {
            return z;
        }
        if (applicationExitInfo == null) {
            return z;
        }
        if (applicationExitInfo.getReason() != 6) {
            return z;
        }
        if (applicationExitInfo.getTimestamp() - j2 > 60000) {
            return z;
        }
        String description = applicationExitInfo.getDescription();
        if (TextUtils.isEmpty(description)) {
            return z;
        }
        return !description.contains("bg anr");
    }

    private static Map<String, String> n(Map<String, String> map, Map<String, String> map2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map, map2}, null, f6477a, true, 3158);
        if (c.f1422a) {
            return (Map) c.b;
        }
        if (com.xunmeng.pinduoduo.apm.crash.core.a.l().p().q()) {
            return map;
        }
        return map2;
    }

    private static String o(AnrCause anrCause, String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{anrCause, str, str2}, null, f6477a, true, 3159);
        if (c.f1422a) {
            return (String) c.b;
        }
        StringBuilder sb = new StringBuilder();
        if (anrCause != null && !TextUtils.isEmpty(anrCause.d())) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "parse anr cause:\n" + anrCause);
            sb.append(anrCause);
            sb.append("---------------------------------------------\n");
        }
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "origin cause:\n" + str);
            sb.append("ORIGIN CAUSE:\n");
            sb.append(str);
            sb.append("---------------------------------------------\n");
        }
        sb.append(str2);
        return sb.toString();
    }

    private static void p(a aVar, Set<com.xunmeng.pinduoduo.apm.b.a> set) {
        if (com.android.efix.d.c(new Object[]{aVar, set}, null, f6477a, true, 3166).f1422a) {
            return;
        }
        if (aVar == null) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "notifyAnrCallbacks anrCallback info is null.");
        } else if (set == null) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "notifyAnrCallbacks anrCallbacks is null.");
        } else {
            synchronized (set) {
                Iterator V = l.V(new ArrayList(set));
                while (V.hasNext()) {
                    ((com.xunmeng.pinduoduo.apm.b.a) V.next()).c(aVar);
                }
            }
        }
    }

    private static a q(b bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, null, f6477a, true, 3169);
        if (c.f1422a) {
            return (a) c.b;
        }
        List<String> k2 = ((e) l.y(bVar.w(), 0)).k();
        if (k2 != null && !k2.isEmpty()) {
            a k3 = a.C0355a.a().d(bVar.t()).c(bVar.s()).e(bVar.J()).b(k2).f(bVar.K()).g(bVar.x()).h(bVar.D()).i(bVar.C()).j(bVar.z()).k();
            if (k3 != null) {
                String f = g.f(k3);
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "AnrCallbackInfo is: " + f);
                if (!TextUtils.isEmpty(f)) {
                    File file = new File(k);
                    if (l.G(file)) {
                        file.delete();
                    }
                    try {
                        file.createNewFile();
                        com.xunmeng.pinduoduo.apm.common.utils.d.a(f.getBytes(), file);
                    } catch (IOException e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
            } else {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "AnrCallbackInfo anrInfo is null.");
            }
            return k3;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "recordAnrCallbackInfo main thread stack is empty.");
        return null;
    }

    private static JSONObject r(b bVar, boolean z, String str) {
        Map<String, String> o;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar, new Byte(z ? (byte) 1 : (byte) 0), str}, null, f6477a, true, 3173);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        String H = bVar.H();
        Map<String, String> J = bVar.J();
        if (J == null) {
            J = new HashMap<>();
        }
        if (!TextUtils.isEmpty(bVar.E())) {
            l.I(J, "reasonAndCpuUsage", bVar.E());
        }
        if (!TextUtils.isEmpty(bVar.F())) {
            l.I(J, "memoryInfo", bVar.F());
        }
        if (!TextUtils.isEmpty(bVar.G())) {
            l.I(J, "dataStorageSize", j.c(bVar.G()));
        }
        if (!TextUtils.isEmpty(str)) {
            l.I(J, "mainThreadStackMd5", str);
        }
        l.I(J, "isCache", String.valueOf(z));
        if (z && (o = com.xunmeng.pinduoduo.apm.common.c.h().o().o()) != null && !o.isEmpty()) {
            J.putAll(o);
        }
        try {
            return s(bVar, 0.0f, H, J);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    private static JSONObject s(b bVar, float f, String str, Map<String, String> map) throws JSONException {
        String str2;
        JSONArray c;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{bVar, new Float(f), str, map}, null, f6477a, true, 3174);
        if (c2.f1422a) {
            return (JSONObject) c2.b;
        }
        String x = bVar.x();
        long R = com.xunmeng.pinduoduo.apm.crash.core.a.R() / 1000;
        long s = bVar.s() / 1000;
        long t = bVar.t() / 1000;
        if (str != null && l.m(str) > 204800) {
            str2 = com.pushsdk.a.d;
        } else {
            str2 = str;
        }
        com.xunmeng.pinduoduo.apm.common.b.g o = com.xunmeng.pinduoduo.apm.common.c.h().o();
        Application n = com.xunmeng.pinduoduo.apm.common.c.h().n();
        JSONObject buildAppBase = AppBase.buildAppBase(l.F(n), "ANDROID", bVar.C(), bVar.z(), o.e(), bVar.A(), o.f(), bVar.B(), o.a(), !o.w(), o.x(), t(map));
        JSONObject buildDeviceBase = DeviceBase.buildDeviceBase(com.xunmeng.pinduoduo.apm.common.protocol.a.a().h(), com.xunmeng.pinduoduo.apm.common.protocol.a.a().d(), com.xunmeng.pinduoduo.apm.common.utils.b.p(), o.n(), Build.DISPLAY, Build.CPU_ABI, Build.VERSION.RELEASE, com.xunmeng.pinduoduo.apm.common.protocol.a.a().i(), n.getResources().getConfiguration().locale.getCountry(), Float.valueOf((float) com.xunmeng.pinduoduo.apm.common.utils.c.d()));
        JSONObject buildIssuseInfoBaseObject = IssuseInfoBase.buildIssuseInfoBaseObject(R, x, s);
        JSONArray u = u(bVar.w());
        JSONObject v = v(bVar.v(), str2, bVar.y());
        String I = bVar.I();
        if (TextUtils.isEmpty(I)) {
            c = new JSONArray();
        } else {
            c = k.c(I);
        }
        JSONObject buildAndroidIssuseInfoObject = AndroidIssuseInfo.buildAndroidIssuseInfoObject(x, bVar.u(), buildAppBase, buildDeviceBase, buildIssuseInfoBaseObject, IssuseItemBase.buildIssuseItemBaseObject(x, v, u, c, f, t, bVar.D()), new JSONArray());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "ANDROID_CATON");
        jSONObject.put(LiveChatRichSpan.CONTENT_TYPE_CONTENT, buildAndroidIssuseInfoObject);
        return jSONObject;
    }

    private static JSONObject t(Map<String, String> map) throws JSONException {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map}, null, f6477a, true, 3176);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    private static JSONArray u(List<e> list) throws JSONException {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, f6477a, true, 3178);
        if (c.f1422a) {
            return (JSONArray) c.b;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            e eVar = (e) V.next();
            if (eVar != null) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator V2 = l.V(eVar.g());
                while (V2.hasNext()) {
                    JSONObject e = e((com.xunmeng.pinduoduo.apm.common.protocol.g) V2.next());
                    if (e != null) {
                        jSONArray2.put(e);
                    }
                }
                JSONObject a2 = com.xunmeng.pinduoduo.apm.common.protocol.e.a(eVar.i(), jSONArray2.length(), eVar.e(), eVar.h(), jSONArray2);
                a2.put("catonDetail", eVar.f());
                jSONArray.put(a2);
            }
        }
        return jSONArray;
    }

    private static JSONObject v(String str, String str2, String str3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3}, null, f6477a, true, 3181);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        Application n = com.xunmeng.pinduoduo.apm.common.c.h().n();
        return IssuseSceneBase.buildIssuseSceneBase(com.xunmeng.pinduoduo.apm.common.c.h().p(), (float) com.xunmeng.pinduoduo.apm.common.utils.c.h(), (float) com.xunmeng.pinduoduo.apm.common.utils.c.f(n), (float) com.xunmeng.pinduoduo.apm.common.utils.c.e(n), (float) com.xunmeng.pinduoduo.apm.common.utils.c.d(), str2, str3, 0.0f, str, com.pushsdk.a.d, Build.MANUFACTURER);
    }

    public static JSONObject g(File file) {
        JSONObject jSONObject = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{file}, null, f6477a, true, 3185);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        try {
            byte[] c2 = com.xunmeng.pinduoduo.apm.common.utils.d.c(file);
            if (c2 == null) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject(new String(c2, Charset.forName("UTF-8")));
            try {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(LiveChatRichSpan.CONTENT_TYPE_CONTENT);
                JSONObject jSONObject4 = jSONObject3.getJSONObject("catonInfoBase");
                jSONObject4.put("reportTime", com.xunmeng.pinduoduo.apm.crash.core.a.R() / 1000);
                jSONObject3.put("catonInfoBase", jSONObject4);
                jSONObject2.put(LiveChatRichSpan.CONTENT_TYPE_CONTENT, jSONObject3);
                return jSONObject2;
            } catch (Throwable th) {
                th = th;
                jSONObject = jSONObject2;
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Anr.Uploader", com.pushsdk.a.d, th);
                return jSONObject;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static b l(String str, boolean z) {
        String trim;
        String str2;
        Object[] objArr;
        String str3;
        long j2;
        String c;
        String str4;
        String str5;
        String str6;
        String trim2;
        long j3;
        String trim3;
        String str7;
        String trim4;
        String trim5;
        String str8;
        String str9;
        String str10;
        String str11;
        boolean z2;
        ApplicationExitInfo applicationExitInfo;
        String str12;
        String str13;
        List<e> list;
        HashMap hashMap;
        HashMap hashMap2;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, null, f6477a, true, 3146);
        if (c2.f1422a) {
            return (b) c2.b;
        }
        try {
            Map<String, String> b = TombstoneParser.b(str);
            if (b == null) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "parseAnrInfo tombstoneParer parse logPath fail, map is null.");
                return null;
            }
            String str14 = (String) l.h(b, "other threads");
            if (TextUtils.isEmpty(str14)) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Uploader", "parseAnrInfo threadsInfo is null.");
                return null;
            }
            String str15 = (String) l.h(b, "logcat");
            long f = com.xunmeng.pinduoduo.apm.common.utils.b.f((String) l.h(b, "Crash time"));
            if (f <= 0) {
                f = com.xunmeng.pinduoduo.apm.crash.core.a.R();
            }
            long j4 = f;
            String str16 = (String) l.h(b, "Start time");
            String[] split = ((String) l.h(b, "App version")).trim().split("#");
            String str17 = split[0];
            File file = new File(str);
            String str18 = file.getName().split("_")[2];
            String f2 = com.xunmeng.pinduoduo.apm.common.utils.d.f(file);
            String str19 = (String) l.h(b, "reasonAndCpuUsage");
            if (TextUtils.isEmpty(str19)) {
                trim = com.pushsdk.a.d;
            } else {
                trim = str19.trim();
            }
            File file2 = new File(com.xunmeng.pinduoduo.apm.crash.a.c.b(), str18 + ".extra");
            if (file2.exists()) {
                str2 = com.xunmeng.pinduoduo.apm.common.utils.d.d(file2.getPath());
            } else {
                str2 = com.pushsdk.a.d;
            }
            Map map = (Map) g.i(str2, TypeToken.get(Map.class));
            if (map == null) {
                map = new HashMap();
            }
            Map<String, String> n = n(b, map);
            String str20 = (String) l.h(n, "msgLogData");
            com.xunmeng.pinduoduo.apm.anr.cause.b.a().d(str20);
            f F = com.xunmeng.pinduoduo.apm.crash.core.a.l().p().F();
            if (!n.isEmpty() || F == null) {
                objArr = "msgLogData";
            } else {
                objArr = "msgLogData";
                F.d("custom_data_empty", null);
            }
            if (F == null) {
                str3 = "Papm.Anr.Uploader";
                j2 = j4;
                c = null;
            } else {
                str3 = "Papm.Anr.Uploader";
                j2 = j4;
                try {
                    c = F.c(str20, j2);
                } catch (Exception e) {
                    e = e;
                    str4 = str3;
                    com.xunmeng.pinduoduo.apm.common.b.h(str4, "parse anr info error!", e);
                    return null;
                }
            }
            if (!TextUtils.isEmpty(c)) {
                str20 = com.pushsdk.a.d;
            }
            str4 = str3;
            try {
                String str21 = (String) l.h(n, "isDumpStack");
                String str22 = str20;
                String str23 = (String) l.h(n, "msgInQueue");
                if (!TextUtils.isEmpty(str23)) {
                    str6 = str21;
                    str5 = c;
                    com.xunmeng.pinduoduo.apm.anr.cause.b.a().f(str23.split("\n"));
                } else {
                    str5 = c;
                    str6 = str21;
                }
                String str24 = (String) l.h(n, "frozenLogData");
                String str25 = (String) l.h(n, "liveTime");
                if (str25 == null) {
                    trim2 = com.pushsdk.a.d;
                } else {
                    trim2 = str25.trim();
                }
                if (!TextUtils.isEmpty(trim2)) {
                    j3 = com.xunmeng.pinduoduo.apm.common.c.b.a(trim2);
                } else {
                    long f3 = com.xunmeng.pinduoduo.apm.common.utils.b.f(str16);
                    if (f3 <= 0) {
                        f3 = com.xunmeng.pinduoduo.apm.crash.core.a.R();
                    }
                    j3 = j2 - f3;
                }
                long j5 = j3;
                Map map2 = (Map) g.i((String) l.h(n, "basicData"), TypeToken.get(Map.class));
                if (map2 == null) {
                    map2 = new HashMap();
                }
                com.xunmeng.pinduoduo.apm.common.b.g o = com.xunmeng.pinduoduo.apm.common.c.h().o();
                String str26 = (String) l.h(map2, GroupMemberFTSPO.UID);
                if (TextUtils.isEmpty(str26)) {
                    trim3 = o.k();
                } else {
                    trim3 = str26.trim();
                }
                String str27 = (String) l.h(map2, "foreground");
                if (TextUtils.isEmpty(str27)) {
                    str7 = trim3;
                    trim4 = com.pushsdk.a.d;
                } else {
                    str7 = trim3;
                    trim4 = str27.trim();
                }
                boolean equals = "1".equals(trim4);
                String str28 = (String) l.h(map2, "memoryInfo");
                if (TextUtils.isEmpty(str28)) {
                    trim5 = com.pushsdk.a.d;
                } else {
                    trim5 = str28.trim();
                }
                String str29 = (String) l.h(map2, "dataStorageSize");
                if (TextUtils.isEmpty(str29)) {
                    str8 = com.pushsdk.a.d;
                } else {
                    str8 = str29;
                }
                String str30 = (String) l.h(map2, "pageLog");
                if (TextUtils.isEmpty(str30)) {
                    str30 = com.pushsdk.a.d;
                }
                String c3 = o.c();
                String str31 = str30;
                if (split.length == 1) {
                    str9 = (String) l.h(map2, "detailVersionCode");
                    str10 = (String) l.h(map2, "internalNo");
                    if (TextUtils.isEmpty(str9)) {
                        str9 = c3;
                    }
                    if (TextUtils.isEmpty(str10)) {
                        str10 = com.xunmeng.pinduoduo.apm.common.protocol.a.a().e();
                    }
                } else {
                    String str32 = split[1];
                    str9 = split[2];
                    str10 = str32;
                }
                if (z || str9.equals(c3)) {
                    c3 = str9;
                }
                Map map3 = (Map) g.i((String) l.h(n, "papm_common_other_data"), TypeToken.get(Map.class));
                String str33 = (String) l.h(map, "allThreadNameAndPriority");
                String str34 = (String) l.h(map, "methodTraceData");
                String str35 = (String) l.h(map, "gcInfo");
                String str36 = str10;
                Map map4 = (Map) g.i((String) l.h(map, "extraData"), TypeToken.get(Map.class));
                String str37 = c3;
                Map map5 = (Map) g.i((String) l.h(map, "businessData"), TypeToken.get(Map.class));
                HashMap hashMap3 = new HashMap();
                if (map3 != null) {
                    hashMap3.putAll(map3);
                }
                if (map4 != null) {
                    hashMap3.putAll(map4);
                }
                if (map5 != null) {
                    hashMap3.putAll(map5);
                }
                if (z && !hashMap3.containsKey("lastPageUrl")) {
                    Map<String, String> i = com.xunmeng.pinduoduo.apm.crash.core.b.i(str18);
                    if (i != null) {
                        z2 = "1".equals(l.h(i, "foreground"));
                        hashMap3.putAll(i);
                    } else {
                        z2 = equals;
                    }
                    str11 = str4;
                    try {
                        com.xunmeng.pinduoduo.apm.common.b.d(str11, "parseAnrInfo pageInfo is: " + i);
                    } catch (Exception e2) {
                        e = e2;
                        str4 = str11;
                        com.xunmeng.pinduoduo.apm.common.b.h(str4, "parse anr info error!", e);
                        return null;
                    }
                } else {
                    str11 = str4;
                    z2 = equals;
                }
                if (!TextUtils.isEmpty(str34)) {
                    hashMap3.put("methodTraceData", str34);
                }
                if (z && com.xunmeng.pinduoduo.apm.crash.core.a.l().p().C()) {
                    applicationExitInfo = ProcessExitMonitor.instance().getApplicationExitInfo(com.xunmeng.pinduoduo.apm.common.c.a.a(str18));
                    Map<String, String> cacheProcessExitInfo = ProcessExitMonitor.instance().getCacheProcessExitInfo(applicationExitInfo);
                    if (cacheProcessExitInfo != null) {
                        hashMap3.putAll(cacheProcessExitInfo);
                    }
                } else {
                    applicationExitInfo = null;
                }
                if (TextUtils.isEmpty(str5)) {
                    str12 = str5;
                } else {
                    str12 = str5;
                    hashMap3.put(objArr, str12);
                    hashMap3.put("isDumpStack", str6);
                }
                if (!TextUtils.isEmpty(str35)) {
                    hashMap3.put("gcInfo", str35);
                }
                List<e> b2 = c.b(str14, true);
                com.xunmeng.pinduoduo.apm.anr.cause.b.a().e(b2);
                com.xunmeng.pinduoduo.apm.anr.cause.b.a().b(j2);
                com.xunmeng.pinduoduo.apm.anr.cause.b.a().c(z2);
                AnrCause g = com.xunmeng.pinduoduo.apm.anr.cause.b.a().g();
                String h = com.xunmeng.pinduoduo.apm.anr.cause.b.a().h(g, b2);
                com.xunmeng.pinduoduo.apm.anr.cause.b.a().i();
                String str38 = (String) l.h(map, "previousComponent");
                str4 = str11;
                String str39 = (String) l.h(map, "launchTimeCost");
                if (str15 == null) {
                    str13 = com.pushsdk.a.d;
                } else {
                    str13 = str15;
                }
                if (TextUtils.isEmpty(str23)) {
                    list = b2;
                    hashMap = hashMap3;
                } else {
                    list = b2;
                    StringBuilder sb = new StringBuilder();
                    hashMap = hashMap3;
                    sb.append("pending msg in main thread:\n");
                    sb.append(str23);
                    sb.append(str13);
                    str13 = sb.toString();
                }
                if (!TextUtils.isEmpty(str24)) {
                    str13 = "process may frozen:\n" + str24 + str13;
                }
                if (!TextUtils.isEmpty(str38)) {
                    str13 = "recent component:\n" + str38 + str13;
                }
                if (!TextUtils.isEmpty(str22)) {
                    str13 = "history msg in main thread:\n" + str22 + str13;
                }
                if (!TextUtils.isEmpty(str39)) {
                    str13 = "time cost in launch:\n" + str39 + str13;
                }
                if (!TextUtils.isEmpty(str12)) {
                    str13 = "looper monitor origin record:\n" + str12 + "\n" + str13;
                }
                String o2 = o(g, h, str13 + c.a(str14));
                if (z && com.xunmeng.pinduoduo.apm.crash.core.a.l().p().M()) {
                    if (applicationExitInfo == null) {
                        applicationExitInfo = ProcessExitMonitor.instance().getApplicationExitInfo(com.xunmeng.pinduoduo.apm.common.c.a.a(str18));
                    }
                    boolean m = m(z2, applicationExitInfo, j2);
                    hashMap2 = hashMap;
                    hashMap2.put("rectify_is_foreground", "raw:" + z2 + " rectified:" + m);
                    if (z2 != m) {
                        com.xunmeng.pinduoduo.apm.crash.core.a.l().p().N(z2, m);
                        z2 = m;
                    }
                } else {
                    hashMap2 = hashMap;
                }
                return b.a.a().d(j5).c(j2).e(f2).b("ANR").g(str17).h(str37).i(str36).l(z2).f(str7).j(o2).k(list).m(trim).p(str31).n(trim5).o(str8).q(str33).r(hashMap2).s(com.xunmeng.pinduoduo.apm.common.c.a.a(str18)).t();
            } catch (Exception e3) {
                e = e3;
            }
        }
    }
}
