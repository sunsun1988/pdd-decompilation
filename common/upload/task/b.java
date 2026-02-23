package com.xunmeng.pinduoduo.common.upload.task;

import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.common.upload.c.i;
import com.xunmeng.pinduoduo.common.upload.c.j;
import com.xunmeng.pinduoduo.common.upload.constants.UploadFileConstant;
import com.xunmeng.pinduoduo.common.upload.entity.a;
import com.xunmeng.pinduoduo.common.upload.entity.k;
import com.xunmeng.pinduoduo.pdddiinterface.network.a.a;
import com.xunmeng.pinduoduo.pdddiinterface.network.a.a.a;
import com.xunmeng.pinduoduo.util.ac;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    protected final int f13840a = (int) com.xunmeng.pinduoduo.common.upload.a.a.o().z();
    k b = k.a.h().p();
    UploadFileConstant.UploadTaskType c;

    abstract void e();

    /* JADX INFO: Access modifiers changed from: package-private */
    public k f(com.xunmeng.pinduoduo.common.upload.entity.a aVar, boolean z) {
        String str;
        String str2;
        if (z) {
            String aC = aVar.aC();
            if (TextUtils.isEmpty(aC)) {
                Logger.logI("Galerie.Upload.BaseTask", "Filepath Empty", "0");
                return k.a.h().i(1).j("Filepath Empty").p();
            }
            File file = new File(aC);
            if (!l.G(file)) {
                Logger.logI("Galerie.Upload.BaseTask", "File Not Exist", "0");
                return k.a.h().i(1).j("File Not Exist").p();
            } else if (file.length() <= 0) {
                Logger.logI("Galerie.Upload.BaseTask", "File Empty", "0");
                return k.a.h().i(2).j("File Empty").p();
            } else if (!file.canRead()) {
                Logger.logI("Galerie.Upload.BaseTask", "File Unread", "0");
                return k.a.h().i(3).j("File Unread").p();
            }
        }
        if ((aVar instanceof com.xunmeng.pinduoduo.common.upload.entity.e) && TextUtils.isEmpty(aVar.aE())) {
            if (com.xunmeng.pinduoduo.common.upload.a.a.o().L()) {
                com.xunmeng.pinduoduo.common.upload.entity.e eVar = (com.xunmeng.pinduoduo.common.upload.entity.e) aVar;
                if (eVar.bQ() != null && eVar.bQ().length > 0) {
                    str = i.c(eVar.bQ());
                } else if (!TextUtils.isEmpty(aVar.aC())) {
                    str = i.d(aVar.aC());
                } else {
                    str = null;
                }
                Logger.logI("Galerie.Upload.BaseTask", "getImageMediaTypeByContent:" + str, "0");
                if (str == null) {
                    str2 = "empty";
                } else {
                    str2 = str;
                }
                aVar.aG(str2);
                if (!TextUtils.isEmpty(str)) {
                    aVar.aF(str);
                } else {
                    String b = i.b(aVar.aC());
                    aVar.aF(b);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073da\u0005\u0007%s", "0", b);
                }
            }
            if (TextUtils.isEmpty(aVar.aE())) {
                String b2 = i.b(aVar.aC());
                aVar.aF(b2);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073di\u0005\u0007%s", "0", b2);
            }
        }
        if (TextUtils.isEmpty(aVar.aE())) {
            Logger.logI("Galerie.Upload.BaseTask", "MediaType Unknown", "0");
            return k.a.h().i(10).j("MediaType Unknown").p();
        } else if (!TextUtils.isEmpty(aVar.aD())) {
            return null;
        } else {
            Logger.logI("Galerie.Upload.BaseTask", "No Bucket", "0");
            return k.a.h().i(24).j("No Bucket").p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0266 A[Catch: all -> 0x02ec, TryCatch #7 {all -> 0x02ec, blocks: (B:36:0x00a0, B:37:0x00a4, B:39:0x00d5, B:40:0x00d7, B:43:0x00f3, B:46:0x011b, B:51:0x0146, B:55:0x014e, B:57:0x0154, B:64:0x0167, B:66:0x0178, B:71:0x018c, B:74:0x0193, B:70:0x0188, B:132:0x0241, B:136:0x026a, B:140:0x0275, B:139:0x0271, B:135:0x0266, B:145:0x029b, B:149:0x02c3, B:153:0x02ce, B:152:0x02ca, B:148:0x02bf, B:49:0x013e, B:16:0x0054, B:17:0x005a, B:19:0x0060, B:21:0x0066, B:23:0x0074, B:25:0x007a, B:27:0x0080, B:28:0x008d), top: B:162:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0271 A[Catch: all -> 0x02ec, TryCatch #7 {all -> 0x02ec, blocks: (B:36:0x00a0, B:37:0x00a4, B:39:0x00d5, B:40:0x00d7, B:43:0x00f3, B:46:0x011b, B:51:0x0146, B:55:0x014e, B:57:0x0154, B:64:0x0167, B:66:0x0178, B:71:0x018c, B:74:0x0193, B:70:0x0188, B:132:0x0241, B:136:0x026a, B:140:0x0275, B:139:0x0271, B:135:0x0266, B:145:0x029b, B:149:0x02c3, B:153:0x02ce, B:152:0x02ca, B:148:0x02bf, B:49:0x013e, B:16:0x0054, B:17:0x005a, B:19:0x0060, B:21:0x0066, B:23:0x0074, B:25:0x007a, B:27:0x0080, B:28:0x008d), top: B:162:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02bf A[Catch: all -> 0x02ec, TryCatch #7 {all -> 0x02ec, blocks: (B:36:0x00a0, B:37:0x00a4, B:39:0x00d5, B:40:0x00d7, B:43:0x00f3, B:46:0x011b, B:51:0x0146, B:55:0x014e, B:57:0x0154, B:64:0x0167, B:66:0x0178, B:71:0x018c, B:74:0x0193, B:70:0x0188, B:132:0x0241, B:136:0x026a, B:140:0x0275, B:139:0x0271, B:135:0x0266, B:145:0x029b, B:149:0x02c3, B:153:0x02ce, B:152:0x02ca, B:148:0x02bf, B:49:0x013e, B:16:0x0054, B:17:0x005a, B:19:0x0060, B:21:0x0066, B:23:0x0074, B:25:0x007a, B:27:0x0080, B:28:0x008d), top: B:162:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02ca A[Catch: all -> 0x02ec, TryCatch #7 {all -> 0x02ec, blocks: (B:36:0x00a0, B:37:0x00a4, B:39:0x00d5, B:40:0x00d7, B:43:0x00f3, B:46:0x011b, B:51:0x0146, B:55:0x014e, B:57:0x0154, B:64:0x0167, B:66:0x0178, B:71:0x018c, B:74:0x0193, B:70:0x0188, B:132:0x0241, B:136:0x026a, B:140:0x0275, B:139:0x0271, B:135:0x0266, B:145:0x029b, B:149:0x02c3, B:153:0x02ce, B:152:0x02ca, B:148:0x02bf, B:49:0x013e, B:16:0x0054, B:17:0x005a, B:19:0x0060, B:21:0x0066, B:23:0x0074, B:25:0x007a, B:27:0x0080, B:28:0x008d), top: B:162:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0178 A[Catch: JSONException -> 0x01ff, IOException -> 0x0202, all -> 0x02ec, TRY_LEAVE, TryCatch #7 {all -> 0x02ec, blocks: (B:36:0x00a0, B:37:0x00a4, B:39:0x00d5, B:40:0x00d7, B:43:0x00f3, B:46:0x011b, B:51:0x0146, B:55:0x014e, B:57:0x0154, B:64:0x0167, B:66:0x0178, B:71:0x018c, B:74:0x0193, B:70:0x0188, B:132:0x0241, B:136:0x026a, B:140:0x0275, B:139:0x0271, B:135:0x0266, B:145:0x029b, B:149:0x02c3, B:153:0x02ce, B:152:0x02ca, B:148:0x02bf, B:49:0x013e, B:16:0x0054, B:17:0x005a, B:19:0x0060, B:21:0x0066, B:23:0x0074, B:25:0x007a, B:27:0x0080, B:28:0x008d), top: B:162:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair<java.lang.String, com.xunmeng.pinduoduo.common.upload.entity.k> g(com.xunmeng.pinduoduo.common.upload.entity.a r18) {
        /*
            Method dump skipped, instructions count: 755
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.common.upload.task.b.g(com.xunmeng.pinduoduo.common.upload.entity.a):android.util.Pair");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x025a A[Catch: all -> 0x01dd, TryCatch #11 {all -> 0x01dd, blocks: (B:3:0x000b, B:4:0x0016, B:6:0x0049, B:12:0x005f, B:14:0x0078, B:15:0x007a, B:18:0x0092, B:21:0x00b6, B:26:0x00e1, B:30:0x00e9, B:32:0x00ef, B:39:0x0102, B:41:0x0108, B:44:0x0120, B:46:0x0126, B:48:0x0130, B:49:0x0133, B:50:0x0136, B:90:0x01e5, B:94:0x020d, B:98:0x0218, B:97:0x0214, B:93:0x0209, B:104:0x0237, B:108:0x025e, B:112:0x0269, B:111:0x0265, B:107:0x025a, B:24:0x00d9), top: B:118:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0265 A[Catch: all -> 0x01dd, TryCatch #11 {all -> 0x01dd, blocks: (B:3:0x000b, B:4:0x0016, B:6:0x0049, B:12:0x005f, B:14:0x0078, B:15:0x007a, B:18:0x0092, B:21:0x00b6, B:26:0x00e1, B:30:0x00e9, B:32:0x00ef, B:39:0x0102, B:41:0x0108, B:44:0x0120, B:46:0x0126, B:48:0x0130, B:49:0x0133, B:50:0x0136, B:90:0x01e5, B:94:0x020d, B:98:0x0218, B:97:0x0214, B:93:0x0209, B:104:0x0237, B:108:0x025e, B:112:0x0269, B:111:0x0265, B:107:0x025a, B:24:0x00d9), top: B:118:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0108 A[Catch: JSONException -> 0x01ca, IOException -> 0x01cc, all -> 0x01dd, TryCatch #11 {all -> 0x01dd, blocks: (B:3:0x000b, B:4:0x0016, B:6:0x0049, B:12:0x005f, B:14:0x0078, B:15:0x007a, B:18:0x0092, B:21:0x00b6, B:26:0x00e1, B:30:0x00e9, B:32:0x00ef, B:39:0x0102, B:41:0x0108, B:44:0x0120, B:46:0x0126, B:48:0x0130, B:49:0x0133, B:50:0x0136, B:90:0x01e5, B:94:0x020d, B:98:0x0218, B:97:0x0214, B:93:0x0209, B:104:0x0237, B:108:0x025e, B:112:0x0269, B:111:0x0265, B:107:0x025a, B:24:0x00d9), top: B:118:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0209 A[Catch: all -> 0x01dd, TryCatch #11 {all -> 0x01dd, blocks: (B:3:0x000b, B:4:0x0016, B:6:0x0049, B:12:0x005f, B:14:0x0078, B:15:0x007a, B:18:0x0092, B:21:0x00b6, B:26:0x00e1, B:30:0x00e9, B:32:0x00ef, B:39:0x0102, B:41:0x0108, B:44:0x0120, B:46:0x0126, B:48:0x0130, B:49:0x0133, B:50:0x0136, B:90:0x01e5, B:94:0x020d, B:98:0x0218, B:97:0x0214, B:93:0x0209, B:104:0x0237, B:108:0x025e, B:112:0x0269, B:111:0x0265, B:107:0x025a, B:24:0x00d9), top: B:118:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0214 A[Catch: all -> 0x01dd, TryCatch #11 {all -> 0x01dd, blocks: (B:3:0x000b, B:4:0x0016, B:6:0x0049, B:12:0x005f, B:14:0x0078, B:15:0x007a, B:18:0x0092, B:21:0x00b6, B:26:0x00e1, B:30:0x00e9, B:32:0x00ef, B:39:0x0102, B:41:0x0108, B:44:0x0120, B:46:0x0126, B:48:0x0130, B:49:0x0133, B:50:0x0136, B:90:0x01e5, B:94:0x020d, B:98:0x0218, B:97:0x0214, B:93:0x0209, B:104:0x0237, B:108:0x025e, B:112:0x0269, B:111:0x0265, B:107:0x025a, B:24:0x00d9), top: B:118:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair<java.lang.String, com.xunmeng.pinduoduo.common.upload.entity.k> h(com.xunmeng.pinduoduo.common.upload.entity.a r18) {
        /*
            Method dump skipped, instructions count: 649
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.common.upload.task.b.h(com.xunmeng.pinduoduo.common.upload.entity.a):android.util.Pair");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x030b A[Catch: all -> 0x02ce, TryCatch #8 {all -> 0x02ce, blocks: (B:42:0x0153, B:44:0x0171, B:47:0x0197, B:52:0x01c2, B:56:0x01ca, B:58:0x01d0, B:65:0x01e3, B:67:0x01fc, B:103:0x02d5, B:107:0x030f, B:111:0x031a, B:110:0x0316, B:106:0x030b, B:116:0x033c, B:120:0x0377, B:124:0x0382, B:123:0x037e, B:119:0x0373, B:50:0x01ba), top: B:134:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0316 A[Catch: all -> 0x02ce, TryCatch #8 {all -> 0x02ce, blocks: (B:42:0x0153, B:44:0x0171, B:47:0x0197, B:52:0x01c2, B:56:0x01ca, B:58:0x01d0, B:65:0x01e3, B:67:0x01fc, B:103:0x02d5, B:107:0x030f, B:111:0x031a, B:110:0x0316, B:106:0x030b, B:116:0x033c, B:120:0x0377, B:124:0x0382, B:123:0x037e, B:119:0x0373, B:50:0x01ba), top: B:134:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0373 A[Catch: all -> 0x02ce, TryCatch #8 {all -> 0x02ce, blocks: (B:42:0x0153, B:44:0x0171, B:47:0x0197, B:52:0x01c2, B:56:0x01ca, B:58:0x01d0, B:65:0x01e3, B:67:0x01fc, B:103:0x02d5, B:107:0x030f, B:111:0x031a, B:110:0x0316, B:106:0x030b, B:116:0x033c, B:120:0x0377, B:124:0x0382, B:123:0x037e, B:119:0x0373, B:50:0x01ba), top: B:134:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x037e A[Catch: all -> 0x02ce, TryCatch #8 {all -> 0x02ce, blocks: (B:42:0x0153, B:44:0x0171, B:47:0x0197, B:52:0x01c2, B:56:0x01ca, B:58:0x01d0, B:65:0x01e3, B:67:0x01fc, B:103:0x02d5, B:107:0x030f, B:111:0x031a, B:110:0x0316, B:106:0x030b, B:116:0x033c, B:120:0x0377, B:124:0x0382, B:123:0x037e, B:119:0x0373, B:50:0x01ba), top: B:134:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01fc A[Catch: JSONException -> 0x02c0, IOException -> 0x02c2, all -> 0x02ce, TRY_LEAVE, TryCatch #8 {all -> 0x02ce, blocks: (B:42:0x0153, B:44:0x0171, B:47:0x0197, B:52:0x01c2, B:56:0x01ca, B:58:0x01d0, B:65:0x01e3, B:67:0x01fc, B:103:0x02d5, B:107:0x030f, B:111:0x031a, B:110:0x0316, B:106:0x030b, B:116:0x033c, B:120:0x0377, B:124:0x0382, B:123:0x037e, B:119:0x0373, B:50:0x01ba), top: B:134:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0283  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair<java.lang.String, com.xunmeng.pinduoduo.common.upload.entity.k> i(com.xunmeng.pinduoduo.common.upload.entity.d r19) {
        /*
            Method dump skipped, instructions count: 977
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.common.upload.task.b.i(com.xunmeng.pinduoduo.common.upload.entity.d):android.util.Pair");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Pair<String, k> j(final com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        HashMap<String, List<String>> hashMap;
        com.xunmeng.pinduoduo.pdddiinterface.network.b<com.xunmeng.pinduoduo.pdddiinterface.network.a.b> a2;
        String str;
        String str2;
        int i;
        String str3;
        HashMap<String, String> hashMap2 = new HashMap<>();
        l.K(hashMap2, TitanApiRequest.CONTENT_TYPE, "multipart/form-data; boundary=---011000010111000001101001");
        Map<String, String> br = dVar.br();
        if (br != null && !br.isEmpty()) {
            for (String str4 : br.keySet()) {
                l.K(hashMap2, str4, (String) l.h(br, str4));
            }
        }
        HashMap hashMap3 = new HashMap();
        Pair<String, String> f = com.xunmeng.pinduoduo.common.upload.c.l.f(dVar, this.c);
        if (f != null) {
            l.K(hashMap3, (String) f.first, (String) f.second);
        }
        boolean c = ac.c(dVar.aN());
        String str5 = com.pushsdk.a.d;
        if (!c) {
            JSONObject jSONObject = new JSONObject();
            try {
                for (String str6 : dVar.aN().keySet()) {
                    jSONObject.put(str6, l.h(dVar.aN(), str6));
                }
                l.K(hashMap3, "ext_info", jSONObject.toString());
            } catch (JSONException e) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073hK\u0005\u0007%s", "0", e.getMessage());
                return new Pair<>(null, k.a.h().i(8).j("File JSONException").m(e).p());
            }
        }
        if (dVar.ba()) {
            l.K(hashMap3, "bucket_tag", dVar.aD());
            l.K(hashMap2, "AccessToken", dVar.aA());
        } else {
            l.K(hashMap3, "sign", dVar.aY());
        }
        if (this.c == UploadFileConstant.UploadTaskType.VIDEO_UPLOAD || this.c == UploadFileConstant.UploadTaskType.VIDEO_PIPELINE_UPLOAD) {
            if (dVar.cE() && !TextUtils.isEmpty(dVar.cF())) {
                l.K(hashMap3, "enable_quick_upload", "true");
                l.K(hashMap3, "quick_upload_md5", dVar.cF());
                l.K(hashMap3, "quick_upload_crc64", String.valueOf(dVar.cG()));
            }
            l.K(hashMap3, "create_media", "true");
            if (dVar.cp() != null) {
                l.K(hashMap3, "extra_params", dVar.cp().toString());
            }
        }
        String d = com.xunmeng.pinduoduo.common.upload.c.f.d(dVar, this.c);
        String g = com.xunmeng.pinduoduo.common.upload.c.f.g(dVar, dVar.aL());
        String l = com.xunmeng.pinduoduo.common.upload.c.f.l(t(), g);
        if (B(dVar.aQ()) && !TextUtils.equals(l, g) && !dVar.bk() && !TextUtils.isEmpty(l) && !TextUtils.isEmpty(g)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(l);
            hashMap = new HashMap<>(1);
            l.K(hashMap, g, arrayList);
        } else {
            hashMap = null;
        }
        String e2 = com.xunmeng.pinduoduo.common.upload.c.l.e(com.xunmeng.pinduoduo.common.upload.c.l.d(d, dVar), dVar);
        String a3 = com.xunmeng.pinduoduo.common.upload.c.l.a(dVar, e2);
        if (!TextUtils.isEmpty(a3)) {
            l.K(hashMap2, "anti-token", a3);
        }
        l.K(hashMap2, "User-Agent", com.xunmeng.pinduoduo.common.upload.c.l.b());
        String aC = dVar.aC();
        if (!TextUtils.isEmpty(dVar.bl())) {
            l.K(hashMap3, "filename", dVar.bl());
        } else {
            l.K(hashMap3, "filename", com.xunmeng.pinduoduo.aop_defensor.i.a(aC, l.o(aC, "/") + 1));
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073i4\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", e2, com.xunmeng.pinduoduo.net_base.hera.a.b.b(hashMap2), hashMap3);
        com.xunmeng.pinduoduo.pdddiinterface.network.a.a l2 = a.C0773a.a().d(dVar.aE()).e("file", aC).f(hashMap2).g(hashMap3).c(aC, null).b(e2).i(hashMap).l();
        HashMap hashMap4 = new HashMap();
        if (p.c(dVar.bj()) <= 0) {
            hashMap4 = null;
        } else {
            l.I(hashMap4, "speedLimit", String.valueOf(dVar.bj()));
        }
        a.C0601a ae = dVar.ae();
        if (ae != null) {
            ae.b = e2;
        }
        if (dVar.bk()) {
            a2 = com.xunmeng.pinduoduo.pdddiinterface.a.e().b(l2, com.xunmeng.pinduoduo.common.upload.c.l.c("*.pinduoduo.com"), GalerieService.getInstance().getDns(), hashMap4);
        } else {
            a2 = com.xunmeng.pinduoduo.pdddiinterface.a.e().a(l2, GalerieService.getInstance().getDns(), hashMap4);
        }
        if (dVar.am()) {
            return new Pair<>(null, k.a.h().i(18).j("Task Is Canceled").n(e2).o(hashMap).p());
        }
        dVar.ag(a2);
        Logger.logI("Galerie.Upload.BaseTask", "current call type is:" + dVar.Q, "0");
        com.xunmeng.pinduoduo.pdddiinterface.network.a.b a4 = a2.a(new com.xunmeng.pinduoduo.pdddiinterface.network.a<com.xunmeng.pinduoduo.pdddiinterface.network.a.b>() { // from class: com.xunmeng.pinduoduo.common.upload.task.b.1
            @Override // com.xunmeng.pinduoduo.pdddiinterface.network.c
            public void g(long j, long j2) {
                long g2 = com.xunmeng.pinduoduo.common.upload.c.l.g(j, j2, dVar.be());
                Logger.logD("Galerie.Upload.BaseTask", "upload file origin progress/total: " + j + "/" + j2 + " realCallback progress/total: " + g2 + "/" + dVar.be(), "0");
                b.this.q(g2, dVar.be(), dVar, false);
            }
        });
        dVar.ah();
        if (a4.a() == 424) {
            String newAccesstoken = GalerieService.getInstance().getGalerieInnerImpl().getNewAccesstoken();
            if (!TextUtils.isEmpty(newAccesstoken) && !TextUtils.equals(dVar.aA(), newAccesstoken)) {
                Logger.logI("Galerie.Upload.BaseTask", "response code 424, fresh new token:" + com.xunmeng.pinduoduo.net_base.hera.a.b.a(newAccesstoken), "0");
                dVar.bg(newAccesstoken);
            }
        }
        if (a4 != null) {
            str = a4.toString();
        } else {
            str = com.pushsdk.a.d;
        }
        if (a4 != null && a4.c() != null) {
            str2 = a4.c();
        } else {
            str2 = com.pushsdk.a.d;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ie\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        try {
            if (!TextUtils.isEmpty(str2)) {
                JSONObject a5 = com.xunmeng.pinduoduo.aop_defensor.k.a(str2);
                str5 = a5.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
                if (this.c == UploadFileConstant.UploadTaskType.VIDEO_UPLOAD) {
                    dVar.cd(a5.optString("vid"));
                }
                dVar.bZ(str5);
            }
            String str7 = str5;
            if (TextUtils.isEmpty(str7)) {
                if (a4.b() instanceof IOException) {
                    i = 7;
                    str3 = "File IOException";
                } else {
                    i = 13;
                    str3 = "File Fail";
                }
                Logger.logI("Galerie.Upload.BaseTask", "upload responseBody url is null && response string is:" + str, "0");
                return new Pair<>(null, k.a.h().i(i).j(str3).k(a4.d()).l(a4.c()).m(a4.b()).n(e2).o(hashMap).p());
            }
            q(dVar.be(), dVar.be(), dVar, true);
            return new Pair<>(str7, k.a.h().i(0).j("File Upload Success").k(a4.d()).m(a4.b()).n(e2).o(hashMap).p());
        } catch (JSONException e3) {
            Logger.logE("Galerie.Upload.BaseTask", "File JsonException: " + e3.getMessage() + "&& response string is:" + str, "0");
            return new Pair<>(null, k.a.h().i(8).j("File JSONException").k(a4.d()).l(a4.c()).m(e3).n(e2).o(hashMap).p());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02a8 A[Catch: JSONException -> 0x03c0, IOException -> 0x03c2, all -> 0x03ce, TryCatch #9 {all -> 0x03ce, blocks: (B:76:0x0205, B:78:0x0223, B:81:0x0249, B:86:0x0274, B:90:0x027c, B:92:0x0282, B:99:0x0295, B:101:0x02a8, B:103:0x02b2, B:105:0x02b8, B:108:0x02bf, B:109:0x02c9, B:160:0x03d5, B:164:0x0411, B:168:0x041c, B:167:0x0418, B:163:0x040d, B:173:0x043e, B:177:0x0479, B:181:0x0484, B:180:0x0480, B:176:0x0475, B:84:0x026c), top: B:195:0x0205 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x040d A[Catch: all -> 0x03ce, TryCatch #9 {all -> 0x03ce, blocks: (B:76:0x0205, B:78:0x0223, B:81:0x0249, B:86:0x0274, B:90:0x027c, B:92:0x0282, B:99:0x0295, B:101:0x02a8, B:103:0x02b2, B:105:0x02b8, B:108:0x02bf, B:109:0x02c9, B:160:0x03d5, B:164:0x0411, B:168:0x041c, B:167:0x0418, B:163:0x040d, B:173:0x043e, B:177:0x0479, B:181:0x0484, B:180:0x0480, B:176:0x0475, B:84:0x026c), top: B:195:0x0205 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0418 A[Catch: all -> 0x03ce, TryCatch #9 {all -> 0x03ce, blocks: (B:76:0x0205, B:78:0x0223, B:81:0x0249, B:86:0x0274, B:90:0x027c, B:92:0x0282, B:99:0x0295, B:101:0x02a8, B:103:0x02b2, B:105:0x02b8, B:108:0x02bf, B:109:0x02c9, B:160:0x03d5, B:164:0x0411, B:168:0x041c, B:167:0x0418, B:163:0x040d, B:173:0x043e, B:177:0x0479, B:181:0x0484, B:180:0x0480, B:176:0x0475, B:84:0x026c), top: B:195:0x0205 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0475 A[Catch: all -> 0x03ce, TryCatch #9 {all -> 0x03ce, blocks: (B:76:0x0205, B:78:0x0223, B:81:0x0249, B:86:0x0274, B:90:0x027c, B:92:0x0282, B:99:0x0295, B:101:0x02a8, B:103:0x02b2, B:105:0x02b8, B:108:0x02bf, B:109:0x02c9, B:160:0x03d5, B:164:0x0411, B:168:0x041c, B:167:0x0418, B:163:0x040d, B:173:0x043e, B:177:0x0479, B:181:0x0484, B:180:0x0480, B:176:0x0475, B:84:0x026c), top: B:195:0x0205 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0480 A[Catch: all -> 0x03ce, TryCatch #9 {all -> 0x03ce, blocks: (B:76:0x0205, B:78:0x0223, B:81:0x0249, B:86:0x0274, B:90:0x027c, B:92:0x0282, B:99:0x0295, B:101:0x02a8, B:103:0x02b2, B:105:0x02b8, B:108:0x02bf, B:109:0x02c9, B:160:0x03d5, B:164:0x0411, B:168:0x041c, B:167:0x0418, B:163:0x040d, B:173:0x043e, B:177:0x0479, B:181:0x0484, B:180:0x0480, B:176:0x0475, B:84:0x026c), top: B:195:0x0205 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ed A[Catch: JSONException -> 0x04a6, TRY_ENTER, TryCatch #4 {JSONException -> 0x04a6, blocks: (B:33:0x00e1, B:36:0x00ed, B:40:0x010a, B:42:0x0112, B:43:0x011b, B:45:0x0125, B:46:0x0136, B:48:0x013c, B:49:0x014e, B:37:0x00f5, B:39:0x00fb, B:21:0x007f, B:23:0x0096, B:25:0x00ad, B:27:0x00b7, B:28:0x00bd, B:30:0x00c3, B:32:0x00cd), top: B:192:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f5 A[Catch: JSONException -> 0x04a6, TryCatch #4 {JSONException -> 0x04a6, blocks: (B:33:0x00e1, B:36:0x00ed, B:40:0x010a, B:42:0x0112, B:43:0x011b, B:45:0x0125, B:46:0x0136, B:48:0x013c, B:49:0x014e, B:37:0x00f5, B:39:0x00fb, B:21:0x007f, B:23:0x0096, B:25:0x00ad, B:27:0x00b7, B:28:0x00bd, B:30:0x00c3, B:32:0x00cd), top: B:192:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0112 A[Catch: JSONException -> 0x04a6, TryCatch #4 {JSONException -> 0x04a6, blocks: (B:33:0x00e1, B:36:0x00ed, B:40:0x010a, B:42:0x0112, B:43:0x011b, B:45:0x0125, B:46:0x0136, B:48:0x013c, B:49:0x014e, B:37:0x00f5, B:39:0x00fb, B:21:0x007f, B:23:0x0096, B:25:0x00ad, B:27:0x00b7, B:28:0x00bd, B:30:0x00c3, B:32:0x00cd), top: B:192:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0125 A[Catch: JSONException -> 0x04a6, TryCatch #4 {JSONException -> 0x04a6, blocks: (B:33:0x00e1, B:36:0x00ed, B:40:0x010a, B:42:0x0112, B:43:0x011b, B:45:0x0125, B:46:0x0136, B:48:0x013c, B:49:0x014e, B:37:0x00f5, B:39:0x00fb, B:21:0x007f, B:23:0x0096, B:25:0x00ad, B:27:0x00b7, B:28:0x00bd, B:30:0x00c3, B:32:0x00cd), top: B:192:0x007f }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0197 A[LOOP:1: B:62:0x0191->B:64:0x0197, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0223 A[Catch: all -> 0x03ce, JSONException -> 0x03d1, IOException -> 0x043a, TRY_LEAVE, TryCatch #9 {all -> 0x03ce, blocks: (B:76:0x0205, B:78:0x0223, B:81:0x0249, B:86:0x0274, B:90:0x027c, B:92:0x0282, B:99:0x0295, B:101:0x02a8, B:103:0x02b2, B:105:0x02b8, B:108:0x02bf, B:109:0x02c9, B:160:0x03d5, B:164:0x0411, B:168:0x041c, B:167:0x0418, B:163:0x040d, B:173:0x043e, B:177:0x0479, B:181:0x0484, B:180:0x0480, B:176:0x0475, B:84:0x026c), top: B:195:0x0205 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0249 A[Catch: all -> 0x03ce, JSONException -> 0x03d1, IOException -> 0x043a, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x03ce, blocks: (B:76:0x0205, B:78:0x0223, B:81:0x0249, B:86:0x0274, B:90:0x027c, B:92:0x0282, B:99:0x0295, B:101:0x02a8, B:103:0x02b2, B:105:0x02b8, B:108:0x02bf, B:109:0x02c9, B:160:0x03d5, B:164:0x0411, B:168:0x041c, B:167:0x0418, B:163:0x040d, B:173:0x043e, B:177:0x0479, B:181:0x0484, B:180:0x0480, B:176:0x0475, B:84:0x026c), top: B:195:0x0205 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair<java.lang.String, com.xunmeng.pinduoduo.common.upload.entity.k> k(com.xunmeng.pinduoduo.common.upload.entity.d r21) {
        /*
            Method dump skipped, instructions count: 1240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.common.upload.task.b.k(com.xunmeng.pinduoduo.common.upload.entity.d):android.util.Pair");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Pair<String, k> l(com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        String a2;
        boolean z;
        FileInputStream fileInputStream;
        Object obj;
        b bVar;
        com.xunmeng.pinduoduo.pdddiinterface.network.a.a.a aVar;
        int i;
        byte[] bArr;
        int i2;
        long j;
        b bVar2;
        int i3;
        int i4;
        b bVar3 = this;
        dVar.bS();
        String aC = dVar.aC();
        File file = new File(aC);
        long be = dVar.be();
        if (!TextUtils.isEmpty(dVar.bl())) {
            a2 = dVar.bl();
        } else {
            a2 = com.xunmeng.pinduoduo.aop_defensor.i.a(aC, l.o(aC, "/") + 1);
        }
        int i5 = (int) (((be - 1) / bVar3.f13840a) + 1);
        dVar.bV(i5);
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            long freeMemory = Runtime.getRuntime().freeMemory();
            int i6 = (int) (freeMemory / bVar3.f13840a);
            dVar.bw(i6);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073jS\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(freeMemory), Integer.valueOf(i6));
            if (dVar.bT() && p.c(dVar.bj()) <= 0 && x() && com.xunmeng.pinduoduo.common.upload.a.b.a().e() && i6 > 3) {
                z = true;
            } else {
                z = false;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ka\u0005\u0007%b", "0", Boolean.valueOf(z));
            if (z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073kw\u0005\u0007%s", "0", Integer.valueOf(i5));
                dVar.bX(new CountDownLatch(1));
                com.xunmeng.pinduoduo.common.upload.a.c cVar = new com.xunmeng.pinduoduo.common.upload.a.c(dVar, fileInputStream2, bVar3.c, bVar3.f13840a);
                dVar.ao(true);
                int min = Math.min(i5, 3);
                for (int i7 = 0; i7 < min; i7++) {
                    com.xunmeng.pinduoduo.common.upload.a.b.a().d(new a(dVar, cVar, bVar3.c));
                }
                try {
                    try {
                        if (!(!dVar.bW().await(3600000L, TimeUnit.MILLISECONDS))) {
                            try {
                                com.xunmeng.pinduoduo.common.upload.a.b.a().f();
                                fileInputStream2.close();
                            } catch (IOException unused) {
                            }
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073kR", "0");
                            if (cVar.c() && cVar.e() != null) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00073l8", "0");
                                return new Pair<>(null, cVar.e());
                            }
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00073l9", "0");
                            return n(dVar);
                        }
                        throw new Exception("latch wait too long");
                    } catch (Throwable th) {
                        try {
                            com.xunmeng.pinduoduo.common.upload.a.b.a().f();
                            fileInputStream2.close();
                        } catch (IOException unused2) {
                        }
                        throw th;
                    }
                } catch (Exception e) {
                    dVar.al();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073kQ", "0", e.toString());
                    Pair<String, k> pair = new Pair<>(null, k.a.h().i(25).j("Parallel Latch Exception").m(e).p());
                    try {
                        com.xunmeng.pinduoduo.common.upload.a.b.a().f();
                        fileInputStream2.close();
                    } catch (IOException unused3) {
                    }
                    return pair;
                }
            }
            int i8 = i5;
            Object obj2 = null;
            try {
                try {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073lt\u0005\u0007%s", "0", Integer.valueOf(i8));
                    com.xunmeng.pinduoduo.pdddiinterface.network.a.a.a aVar2 = null;
                    byte[] bArr2 = null;
                    long j2 = 0;
                    int i9 = 0;
                    while (i9 < i8) {
                        int i10 = i9 + 1;
                        if (com.xunmeng.pinduoduo.common.upload.a.a.o().I() && dVar.bj().longValue() <= 0) {
                            if (i10 != i8) {
                                i4 = bVar3.f13840a;
                            } else {
                                try {
                                    i4 = (int) (be - ((i10 - 1) * bVar3.f13840a));
                                } catch (IOException e2) {
                                    e = e2;
                                    fileInputStream = fileInputStream2;
                                    obj = null;
                                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073mi\u0005\u0007%s", "0", e.getMessage());
                                    Pair<String, k> pair2 = new Pair<>(obj, k.a.h().i(7).j("Big File Part IOException").m(e).p());
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException unused4) {
                                    }
                                    return pair2;
                                }
                            }
                            try {
                                bVar = this;
                                try {
                                    bArr = bArr2;
                                    aVar = new a.C0774a().f(dVar.aC()).g(i10).h(i4).i((int) com.xunmeng.pinduoduo.common.upload.a.a.o().A()).j((i10 - 1) * bVar.f13840a).k();
                                    i = i4;
                                } catch (IOException e3) {
                                    e = e3;
                                    fileInputStream = fileInputStream2;
                                    obj = null;
                                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073mi\u0005\u0007%s", "0", e.getMessage());
                                    Pair<String, k> pair22 = new Pair<>(obj, k.a.h().i(7).j("Big File Part IOException").m(e).p());
                                    fileInputStream.close();
                                    return pair22;
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileInputStream = fileInputStream2;
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException unused5) {
                                    }
                                    throw th;
                                }
                            } catch (IOException e4) {
                                e = e4;
                                fileInputStream = fileInputStream2;
                                obj = null;
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00073mi\u0005\u0007%s", "0", e.getMessage());
                                Pair<String, k> pair222 = new Pair<>(obj, k.a.h().i(7).j("Big File Part IOException").m(e).p());
                                fileInputStream.close();
                                return pair222;
                            } catch (Throwable th3) {
                                th = th3;
                                fileInputStream = fileInputStream2;
                                fileInputStream.close();
                                throw th;
                            }
                        } else {
                            bVar = bVar3;
                            int i11 = bVar.f13840a;
                            byte[] bArr3 = new byte[i11];
                            int read = fileInputStream2.read(bArr3, 0, i11);
                            if (read > 0 && read != bVar.f13840a) {
                                bArr3 = Arrays.copyOf(bArr3, read);
                            }
                            aVar = aVar2;
                            i = read;
                            bArr = bArr3;
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073lG\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(i), Integer.valueOf(i10));
                        if (dVar.cs() && dVar.cw().i() >= i10) {
                            long j3 = i;
                            j2 += j3;
                            fileInputStream = fileInputStream2;
                            long j4 = be;
                            j = be;
                            bVar2 = bVar;
                            i2 = i8;
                            try {
                                try {
                                    q(j2, j4, dVar, false);
                                    dVar.bm(j3);
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073lX\u0005\u0007%d", "0", Integer.valueOf(i10));
                                    aVar2 = aVar;
                                    i3 = i10;
                                    obj = null;
                                    obj2 = obj;
                                    bVar3 = bVar2;
                                    i9 = i3;
                                    i8 = i2;
                                    fileInputStream2 = fileInputStream;
                                    bArr2 = bArr;
                                    be = j;
                                } catch (IOException e5) {
                                    e = e5;
                                    obj = null;
                                    Logger.logE(com.pushsdk.a.d, "\u0005\u00073mi\u0005\u0007%s", "0", e.getMessage());
                                    Pair<String, k> pair2222 = new Pair<>(obj, k.a.h().i(7).j("Big File Part IOException").m(e).p());
                                    fileInputStream.close();
                                    return pair2222;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                fileInputStream.close();
                                throw th;
                            }
                        } else {
                            int i12 = i10;
                            fileInputStream = fileInputStream2;
                            i2 = i8;
                            j = be;
                            bVar2 = bVar;
                            Pair<Boolean, k> m = m(bArr, aVar, a2, i12, dVar, i2, i);
                            while (!((Boolean) m.first).booleanValue()) {
                                if (dVar.aX() < dVar.aW() && !dVar.am()) {
                                    dVar.aS();
                                    int i13 = i12;
                                    dVar.aT(i13);
                                    Logger.logI("Galerie.Upload.BaseTask", "big part retry count is:" + dVar.aX(), "0");
                                    if (com.xunmeng.pinduoduo.common.upload.a.a.o().I() && dVar.bj().longValue() <= 0) {
                                        aVar = new a.C0774a().f(dVar.aC()).g(i13).h(i).i((int) com.xunmeng.pinduoduo.common.upload.a.a.o().A()).j((i13 - 1) * bVar2.f13840a).k();
                                    }
                                    m = m(bArr, aVar, a2, i13, dVar, i2, i);
                                    i12 = i13;
                                }
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00073lY", "0");
                                obj = null;
                                Pair<String, k> pair3 = new Pair<>(null, (k) m.second);
                                try {
                                    fileInputStream.close();
                                } catch (IOException unused6) {
                                }
                                return pair3;
                            }
                            i3 = i12;
                            obj = null;
                            try {
                                if (dVar.cy()) {
                                    dVar.cw().j(i3);
                                    com.xunmeng.pinduoduo.common.upload.c.k.a().c(dVar.cu(), dVar.cw());
                                }
                                j2 += i;
                                aVar2 = aVar;
                                obj2 = obj;
                                bVar3 = bVar2;
                                i9 = i3;
                                i8 = i2;
                                fileInputStream2 = fileInputStream;
                                bArr2 = bArr;
                                be = j;
                            } catch (IOException e6) {
                                e = e6;
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00073mi\u0005\u0007%s", "0", e.getMessage());
                                Pair<String, k> pair22222 = new Pair<>(obj, k.a.h().i(7).j("Big File Part IOException").m(e).p());
                                fileInputStream.close();
                                return pair22222;
                            }
                        }
                    }
                    try {
                        fileInputStream2.close();
                    } catch (IOException unused7) {
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073mj", "0");
                    return n(dVar);
                } catch (Throwable th5) {
                    th = th5;
                    fileInputStream = fileInputStream2;
                }
            } catch (IOException e7) {
                e = e7;
                fileInputStream = fileInputStream2;
                obj = obj2;
            }
        } catch (FileNotFoundException e8) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073jR\u0005\u0007%s", "0", e8.getMessage());
            return new Pair<>(null, k.a.h().i(1).j("File Not Exist").m(e8).p());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    android.util.Pair<java.lang.Boolean, com.xunmeng.pinduoduo.common.upload.entity.k> m(byte[] r20, com.xunmeng.pinduoduo.pdddiinterface.network.a.a.a r21, java.lang.String r22, final int r23, final com.xunmeng.pinduoduo.common.upload.entity.d r24, int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 1109
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.common.upload.task.b.m(byte[], com.xunmeng.pinduoduo.pdddiinterface.network.a.a.a, java.lang.String, int, com.xunmeng.pinduoduo.common.upload.entity.d, int, int):android.util.Pair");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02fb A[Catch: all -> 0x02ba, TryCatch #7 {all -> 0x02ba, blocks: (B:31:0x00d7, B:33:0x00f5, B:36:0x011e, B:38:0x013d, B:39:0x0157, B:44:0x0169, B:48:0x0171, B:50:0x0177, B:57:0x018c, B:59:0x0192, B:62:0x019e, B:73:0x01cb, B:75:0x01d4, B:79:0x01e1, B:77:0x01da, B:64:0x01a6, B:66:0x01aa, B:68:0x01ae, B:71:0x01b5, B:72:0x01bc, B:118:0x02c3, B:122:0x02ff, B:126:0x030a, B:125:0x0306, B:121:0x02fb, B:131:0x032c, B:135:0x0367, B:139:0x0372, B:138:0x036e, B:134:0x0363, B:42:0x0161), top: B:152:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0306 A[Catch: all -> 0x02ba, TryCatch #7 {all -> 0x02ba, blocks: (B:31:0x00d7, B:33:0x00f5, B:36:0x011e, B:38:0x013d, B:39:0x0157, B:44:0x0169, B:48:0x0171, B:50:0x0177, B:57:0x018c, B:59:0x0192, B:62:0x019e, B:73:0x01cb, B:75:0x01d4, B:79:0x01e1, B:77:0x01da, B:64:0x01a6, B:66:0x01aa, B:68:0x01ae, B:71:0x01b5, B:72:0x01bc, B:118:0x02c3, B:122:0x02ff, B:126:0x030a, B:125:0x0306, B:121:0x02fb, B:131:0x032c, B:135:0x0367, B:139:0x0372, B:138:0x036e, B:134:0x0363, B:42:0x0161), top: B:152:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0363 A[Catch: all -> 0x02ba, TryCatch #7 {all -> 0x02ba, blocks: (B:31:0x00d7, B:33:0x00f5, B:36:0x011e, B:38:0x013d, B:39:0x0157, B:44:0x0169, B:48:0x0171, B:50:0x0177, B:57:0x018c, B:59:0x0192, B:62:0x019e, B:73:0x01cb, B:75:0x01d4, B:79:0x01e1, B:77:0x01da, B:64:0x01a6, B:66:0x01aa, B:68:0x01ae, B:71:0x01b5, B:72:0x01bc, B:118:0x02c3, B:122:0x02ff, B:126:0x030a, B:125:0x0306, B:121:0x02fb, B:131:0x032c, B:135:0x0367, B:139:0x0372, B:138:0x036e, B:134:0x0363, B:42:0x0161), top: B:152:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x036e A[Catch: all -> 0x02ba, TryCatch #7 {all -> 0x02ba, blocks: (B:31:0x00d7, B:33:0x00f5, B:36:0x011e, B:38:0x013d, B:39:0x0157, B:44:0x0169, B:48:0x0171, B:50:0x0177, B:57:0x018c, B:59:0x0192, B:62:0x019e, B:73:0x01cb, B:75:0x01d4, B:79:0x01e1, B:77:0x01da, B:64:0x01a6, B:66:0x01aa, B:68:0x01ae, B:71:0x01b5, B:72:0x01bc, B:118:0x02c3, B:122:0x02ff, B:126:0x030a, B:125:0x0306, B:121:0x02fb, B:131:0x032c, B:135:0x0367, B:139:0x0372, B:138:0x036e, B:134:0x0363, B:42:0x0161), top: B:152:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f5 A[Catch: all -> 0x02ba, JSONException -> 0x02bd, IOException -> 0x0328, TRY_LEAVE, TryCatch #7 {all -> 0x02ba, blocks: (B:31:0x00d7, B:33:0x00f5, B:36:0x011e, B:38:0x013d, B:39:0x0157, B:44:0x0169, B:48:0x0171, B:50:0x0177, B:57:0x018c, B:59:0x0192, B:62:0x019e, B:73:0x01cb, B:75:0x01d4, B:79:0x01e1, B:77:0x01da, B:64:0x01a6, B:66:0x01aa, B:68:0x01ae, B:71:0x01b5, B:72:0x01bc, B:118:0x02c3, B:122:0x02ff, B:126:0x030a, B:125:0x0306, B:121:0x02fb, B:131:0x032c, B:135:0x0367, B:139:0x0372, B:138:0x036e, B:134:0x0363, B:42:0x0161), top: B:152:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011e A[Catch: all -> 0x02ba, JSONException -> 0x02bd, IOException -> 0x0328, TRY_ENTER, TryCatch #7 {all -> 0x02ba, blocks: (B:31:0x00d7, B:33:0x00f5, B:36:0x011e, B:38:0x013d, B:39:0x0157, B:44:0x0169, B:48:0x0171, B:50:0x0177, B:57:0x018c, B:59:0x0192, B:62:0x019e, B:73:0x01cb, B:75:0x01d4, B:79:0x01e1, B:77:0x01da, B:64:0x01a6, B:66:0x01aa, B:68:0x01ae, B:71:0x01b5, B:72:0x01bc, B:118:0x02c3, B:122:0x02ff, B:126:0x030a, B:125:0x0306, B:121:0x02fb, B:131:0x032c, B:135:0x0367, B:139:0x0372, B:138:0x036e, B:134:0x0363, B:42:0x0161), top: B:152:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0192 A[Catch: JSONException -> 0x02a8, IOException -> 0x02ac, all -> 0x02ba, TRY_LEAVE, TryCatch #6 {JSONException -> 0x02a8, blocks: (B:57:0x018c, B:59:0x0192, B:62:0x019e, B:64:0x01a6), top: B:151:0x018c }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair<java.lang.String, com.xunmeng.pinduoduo.common.upload.entity.k> n(com.xunmeng.pinduoduo.common.upload.entity.d r21) {
        /*
            Method dump skipped, instructions count: 962
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.common.upload.task.b.n(com.xunmeng.pinduoduo.common.upload.entity.d):android.util.Pair");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o(com.xunmeng.pinduoduo.common.upload.entity.a aVar) {
        if (this.c == UploadFileConstant.UploadTaskType.IMAGE_UPLOAD) {
            com.xunmeng.pinduoduo.common.upload.entity.e eVar = (com.xunmeng.pinduoduo.common.upload.entity.e) aVar;
            com.xunmeng.pinduoduo.common.upload.b.f bT = eVar.bT();
            if (bT != null) {
                aVar.bz(System.currentTimeMillis());
                bT.onStart(eVar);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.common.upload.entity.d dVar = (com.xunmeng.pinduoduo.common.upload.entity.d) aVar;
        com.xunmeng.pinduoduo.common.upload.b.e bS = dVar.bS();
        if (bS != null) {
            aVar.bz(System.currentTimeMillis());
            bS.b(dVar);
        }
    }

    public void p(long j, com.xunmeng.pinduoduo.common.upload.entity.a aVar) {
        com.xunmeng.pinduoduo.common.upload.entity.d dVar;
        com.xunmeng.pinduoduo.common.upload.b.e bS;
        if (this.c == UploadFileConstant.UploadTaskType.VIDEO_PIPELINE_UPLOAD && (bS = (dVar = (com.xunmeng.pinduoduo.common.upload.entity.d) aVar).bS()) != null) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00073oe\u0005\u0007%d", "0", Long.valueOf(j));
            bS.c(j, 0L, dVar);
        }
    }

    public void q(long j, long j2, com.xunmeng.pinduoduo.common.upload.entity.a aVar, boolean z) {
        if (j2 == 0) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073oF", "0");
        } else if (this.c == UploadFileConstant.UploadTaskType.IMAGE_UPLOAD) {
            com.xunmeng.pinduoduo.common.upload.entity.e eVar = (com.xunmeng.pinduoduo.common.upload.entity.e) aVar;
            com.xunmeng.pinduoduo.common.upload.b.f bT = eVar.bT();
            if (bT != null) {
                if (z) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("callback progress percent:");
                    double d = j;
                    double d2 = j2;
                    Double.isNaN(d);
                    Double.isNaN(d2);
                    sb.append(Math.floor((d / d2) * 100.0d));
                    Logger.logI("Galerie.Upload.BaseTask", sb.toString(), "0");
                    C(aVar);
                    bT.onProgressChange(j, j2, eVar);
                } else if (aVar.bD(j) > j) {
                } else {
                    if (!z && j >= j2 && j2 > 0) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("callback progress percent:");
                        long j3 = j2 - 1;
                        double d3 = j3;
                        double d4 = j2;
                        Double.isNaN(d3);
                        Double.isNaN(d4);
                        sb2.append(Math.floor((d3 / d4) * 100.0d));
                        Logger.logI("Galerie.Upload.BaseTask", sb2.toString(), "0");
                        C(aVar);
                        bT.onProgressChange(j3, j2, eVar);
                        return;
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("callback progress percent:");
                    double d5 = j;
                    double d6 = j2;
                    Double.isNaN(d5);
                    Double.isNaN(d6);
                    sb3.append(Math.floor((d5 / d6) * 100.0d));
                    Logger.logD("Galerie.Upload.BaseTask", sb3.toString(), "0");
                    C(aVar);
                    bT.onProgressChange(j, j2, eVar);
                }
            }
        } else {
            com.xunmeng.pinduoduo.common.upload.entity.d dVar = (com.xunmeng.pinduoduo.common.upload.entity.d) aVar;
            com.xunmeng.pinduoduo.common.upload.b.e bS = dVar.bS();
            if (bS != null) {
                if (z) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("callback progress percent:");
                    double d7 = j;
                    double d8 = j2;
                    Double.isNaN(d7);
                    Double.isNaN(d8);
                    sb4.append(Math.floor((d7 / d8) * 100.0d));
                    Logger.logI("Galerie.Upload.BaseTask", sb4.toString(), "0");
                    C(aVar);
                    bS.c(j, j2, dVar);
                } else if (aVar.bD(j) > j) {
                } else {
                    if (!z && j >= j2 && j2 > 0) {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append("callback progress percent:");
                        long j4 = j2 - 1;
                        double d9 = j4;
                        double d10 = j2;
                        Double.isNaN(d9);
                        Double.isNaN(d10);
                        sb5.append(Math.floor((d9 / d10) * 100.0d));
                        Logger.logI("Galerie.Upload.BaseTask", sb5.toString(), "0");
                        C(aVar);
                        bS.c(j4, j2, dVar);
                        return;
                    }
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append("callback progress percent:");
                    double d11 = j;
                    double d12 = j2;
                    Double.isNaN(d11);
                    Double.isNaN(d12);
                    sb6.append(Math.floor((d11 / d12) * 100.0d));
                    Logger.logD("Galerie.Upload.BaseTask", sb6.toString(), "0");
                    C(aVar);
                    bS.c(j, j2, dVar);
                }
            }
        }
    }

    Pair<String, k> s(com.xunmeng.pinduoduo.common.upload.entity.d dVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073pC", "0");
        return new Pair<>(null, this.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean A() {
        return com.xunmeng.pinduoduo.common.upload.a.a.o().E();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean B(int i) {
        return j.a().b(i);
    }

    void C(com.xunmeng.pinduoduo.common.upload.entity.a aVar) {
        long currentTimeMillis = System.currentTimeMillis();
        long by = currentTimeMillis - aVar.by();
        Logger.logD(com.pushsdk.a.d, "\u0005\u00073pY\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(by), Long.valueOf(aVar.bA()));
        aVar.bB(Math.max(by, aVar.bA()));
        aVar.bz(currentTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(k kVar, com.xunmeng.pinduoduo.common.upload.entity.a aVar, Object obj) {
        if (!aVar.ap()) {
            synchronized (c.class) {
                if (!aVar.ap()) {
                    aVar.aq(true);
                    aVar.bo(kVar);
                    String j = kVar.j();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073p8\u0005\u0007%s", "0", j);
                    com.xunmeng.pinduoduo.common.upload.c.c.a(aVar, kVar, this);
                    if (kVar.b() == 18) {
                        com.xunmeng.pinduoduo.common.upload.c.c.c(aVar, kVar);
                    }
                    if (this.c == UploadFileConstant.UploadTaskType.IMAGE_UPLOAD) {
                        com.xunmeng.pinduoduo.common.upload.entity.e eVar = (com.xunmeng.pinduoduo.common.upload.entity.e) aVar;
                        com.xunmeng.pinduoduo.common.upload.b.f bT = eVar.bT();
                        if (bT != null) {
                            bT.onFinish(kVar.b(), j, eVar, (com.xunmeng.pinduoduo.common.upload.entity.c) obj);
                            return;
                        }
                        return;
                    }
                    if (aVar.c == 1) {
                        com.xunmeng.pinduoduo.common.upload.entity.d dVar = (com.xunmeng.pinduoduo.common.upload.entity.d) aVar;
                        if (dVar.cy()) {
                            com.xunmeng.pinduoduo.common.upload.c.k.a().e(dVar.cu());
                        }
                    }
                    com.xunmeng.pinduoduo.common.upload.entity.d dVar2 = (com.xunmeng.pinduoduo.common.upload.entity.d) aVar;
                    com.xunmeng.pinduoduo.common.upload.b.e bS = dVar2.bS();
                    if (bS != null) {
                        bS.d(kVar.b(), j, dVar2, (String) obj);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, List<String>> t() {
        return com.xunmeng.pinduoduo.common.upload.a.a.o().p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, List<String>> u() {
        return com.xunmeng.pinduoduo.common.upload.a.a.o().q();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, List<String>> v() {
        return com.xunmeng.pinduoduo.common.upload.a.a.o().r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, List<String>> w() {
        return com.xunmeng.pinduoduo.common.upload.a.a.o().s();
    }

    boolean x() {
        return com.xunmeng.pinduoduo.common.upload.a.a.o().B();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean y() {
        return com.xunmeng.pinduoduo.common.upload.a.a.o().C();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean z() {
        return com.xunmeng.pinduoduo.common.upload.a.a.o().D();
    }

    public UploadFileConstant.UploadTaskType d() {
        return this.c;
    }
}
