package com.xunmeng.pinduoduo.ut.track;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.aimi.android.common.util.RandomUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ut.util.UTConsts;
import com.xunmeng.pinduoduo.ut.util.Utils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25176a;
    private static final boolean k;

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b7, code lost:
        if (android.text.TextUtils.isEmpty(r7) != false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b() {
        /*
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            com.android.efix.a r2 = com.xunmeng.pinduoduo.ut.track.a.f25176a
            r3 = 0
            r4 = 1
            r5 = 23941(0x5d85, float:3.3548E-41)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r3, r2, r4, r5)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L12
            return
        L12:
            org.json.JSONObject r1 = n()
            if (r1 == 0) goto L62
            java.lang.String r2 = "mipush_registration_id"
            java.lang.String r2 = r1.optString(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L60
            java.lang.String r2 = "hwpush_registration_id"
            java.lang.String r2 = r1.optString(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L60
            java.lang.String r2 = "oppush_registration_id"
            java.lang.String r2 = r1.optString(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L60
            java.lang.String r2 = "mzpush_registration_id"
            java.lang.String r2 = r1.optString(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L60
            java.lang.String r2 = "hnpush_registration_id"
            java.lang.String r2 = r1.optString(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L60
            java.lang.String r2 = "vopush_registration_id"
            java.lang.String r1 = r1.optString(r2)
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L62
        L60:
            r1 = 0
            goto L63
        L62:
            r1 = 1
        L63:
            if (r1 == 0) goto Lba
            com.aimi.android.common.e.d r2 = com.aimi.android.common.e.d.a()
            java.lang.String r2 = r2.am()
            com.aimi.android.common.e.d r3 = com.aimi.android.common.e.d.a()
            java.lang.String r3 = r3.aa()
            com.aimi.android.common.e.d r5 = com.aimi.android.common.e.d.a()
            java.lang.String r5 = r5.as()
            com.aimi.android.common.e.d r6 = com.aimi.android.common.e.d.a()
            java.lang.String r6 = r6.al()
            com.aimi.android.common.e.d r7 = com.aimi.android.common.e.d.a()
            java.lang.String r7 = r7.aA()
            com.aimi.android.common.e.d r8 = com.aimi.android.common.e.d.a()
            java.lang.String r8 = r8.ac()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto Lba
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 == 0) goto Lba
            boolean r2 = android.text.TextUtils.isEmpty(r5)
            if (r2 == 0) goto Lba
            boolean r2 = android.text.TextUtils.isEmpty(r6)
            if (r2 == 0) goto Lba
            boolean r2 = android.text.TextUtils.isEmpty(r8)
            if (r2 == 0) goto Lba
            boolean r2 = android.text.TextUtils.isEmpty(r7)
            if (r2 == 0) goto Lba
            goto Lbb
        Lba:
            r0 = r1
        Lbb:
            if (r0 == 0) goto Lc2
            com.xunmeng.pinduoduo.ut.util.UTConsts$ACTION r0 = com.xunmeng.pinduoduo.ut.util.UTConsts.ACTION.NET_CHANGE
            c(r4, r0)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.ut.track.a.b():void");
    }

    public static void c(boolean z, UTConsts.ACTION action) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), action}, null, f25176a, true, 23942).f1422a) {
            return;
        }
        d(z, action, null);
    }

    public static void d(final boolean z, final UTConsts.ACTION action, final Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), action, map}, null, f25176a, true, 23943).f1422a) {
            return;
        }
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            ThreadPool.getInstance().computeTask(ThreadBiz.CS, "app_device_record", new Runnable(z, action, map) { // from class: com.xunmeng.pinduoduo.ut.track.b

                /* renamed from: a  reason: collision with root package name */
                private final boolean f25178a;
                private final UTConsts.ACTION b;
                private final Map c;

                @Override // java.lang.Runnable
                public void run() {
                    a.l(this.f25178a, this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25178a = z;
                    this.b = action;
                    this.c = map;
                }
            });
        } else {
            l(z, action, map);
        }
    }

    public static String e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25176a, true, 23947);
        if (c.f1422a) {
            return (String) c.b;
        }
        return o("mipush_registration_id");
    }

    public static String f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25176a, true, 23948);
        if (c.f1422a) {
            return (String) c.b;
        }
        return o("hwpush_registration_id");
    }

    public static String g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25176a, true, 23949);
        if (c.f1422a) {
            return (String) c.b;
        }
        return o("oppush_registration_id");
    }

    public static String h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25176a, true, 23951);
        if (c.f1422a) {
            return (String) c.b;
        }
        return o("hnpush_registration_id");
    }

    public static String i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25176a, true, 23952);
        if (c.f1422a) {
            return (String) c.b;
        }
        return o("vopush_registration_id");
    }

    private static JSONObject n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25176a, true, 23946);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        String ah = com.aimi.android.common.e.d.a().ah();
        if (TextUtils.isEmpty(ah)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(ah).getJSONObject("user_trace_vo");
            if (jSONObject == null) {
                return null;
            }
            return jSONObject.getJSONObject("ext");
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    private static String o(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f25176a, true, 23953);
        if (c.f1422a) {
            return (String) c.b;
        }
        JSONObject n = n();
        if (n == null) {
            return null;
        }
        return n.optString(str);
    }

    private static boolean p(UTConsts.ACTION action) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{action}, null, f25176a, true, 23954);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (action != UTConsts.ACTION.APP_START) {
            return false;
        }
        long c2 = p.c(com.xunmeng.pinduoduo.ut.util.b.g());
        long currentTimeMillis = System.currentTimeMillis();
        if (c2 == 0) {
            return false;
        }
        long j = currentTimeMillis - c2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075vW\u0005\u0007%s", "0", Long.valueOf(j));
        return j >= 259200000;
    }

    private static boolean q(UTConsts.ACTION action) {
        C0923a c0923a;
        List<Integer> c;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{action}, null, f25176a, true, 23955);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        String configuration = Configuration.getInstance().getConfiguration("cs_group.config_ut_device_info_track", com.pushsdk.a.d);
        if (TextUtils.isEmpty(configuration) || (c0923a = (C0923a) JSONFormatUtils.fromJson(configuration, C0923a.class)) == null || (c = c0923a.c()) == null) {
            return true;
        }
        long a2 = c0923a.a();
        long b = c0923a.b();
        long currentTimeMillis = System.currentTimeMillis();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075vY\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(a2), Long.valueOf(currentTimeMillis), Long.valueOf(b));
        if (currentTimeMillis < a2 || currentTimeMillis > b) {
            return true;
        }
        return c.contains(Integer.valueOf(action.aVal));
    }

    private static boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25176a, true, 23956);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_ut_trace_optimize_5410", false) || com.aimi.android.common.build.a.f883a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.ut.track.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0923a {
        @SerializedName("upload_action_list")
        private List<Integer> d = new ArrayList();
        @SerializedName("upload_start_time")
        private long e;
        @SerializedName("upload_end_time")
        private long f;

        private C0923a() {
        }

        public long a() {
            return this.e;
        }

        public long b() {
            return this.f;
        }

        public List<Integer> c() {
            return this.d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(56:10|(1:12)(1:375)|13|(1:15)(1:374)|16|(2:372|373)(1:18)|19|(1:21)|22|(1:24)(1:371)|25|(1:27)(1:370)|28|(1:30)(1:369)|31|(2:33|34)(1:368)|348|(44:350|(2:352|(41:354|355|(2:357|(1:359))(1:365)|360|(1:364)|37|38|(1:347)(5:42|(5:329|(6:331|(1:333)|334|(1:336)|337|(3:339|340|(3:342|47|(45:49|50|51|52|53|54|55|56|57|58|(1:60)(2:301|(1:303)(2:304|(1:306)(35:307|(1:309)(3:310|(1:312)(2:314|(1:316))|313)|62|63|(2:145|(3:147|148|(37:154|155|156|157|(1:295)(5:163|164|165|166|(1:291)(5:182|183|184|185|(5:187|188|189|190|(37:192|193|194|195|(1:277)(4:199|200|201|(6:203|204|205|206|207|(5:209|210|211|212|(5:214|215|216|217|(36:219|220|221|222|(5:224|225|226|227|(35:229|230|231|232|(34:234|235|236|237|(4:239|(2:68|(2:70|71)(1:72))(1:144)|73|(25:80|81|82|83|84|(3:86|(2:89|87)|90)|91|(1:93)|94|(1:96)|97|(1:99)|100|(1:102)|(1:104)|105|(4:109|(2:112|110)|113|114)|115|116|117|118|119|(2:121|(4:126|127|(1:129)(1:132)|130)(1:123))(1:136)|124|125)(3:77|78|79))|66|(0)(0)|73|(1:75)|80|81|82|83|84|(0)|91|(0)|94|(0)|97|(0)|100|(0)|(0)|105|(5:107|109|(1:110)|113|114)|115|116|117|118|119|(0)(0)|124|125)|245|66|(0)(0)|73|(0)|80|81|82|83|84|(0)|91|(0)|94|(0)|97|(0)|100|(0)|(0)|105|(0)|115|116|117|118|119|(0)(0)|124|125)(1:249))(1:255)|250|245|66|(0)(0)|73|(0)|80|81|82|83|84|(0)|91|(0)|94|(0)|97|(0)|100|(0)|(0)|105|(0)|115|116|117|118|119|(0)(0)|124|125)(1:259))(1:265))(1:269))(1:273))|260|250|245|66|(0)(0)|73|(0)|80|81|82|83|84|(0)|91|(0)|94|(0)|97|(0)|100|(0)|(0)|105|(0)|115|116|117|118|119|(0)(0)|124|125)(1:281))(1:287)))|282|250|245|66|(0)(0)|73|(0)|80|81|82|83|84|(0)|91|(0)|94|(0)|97|(0)|100|(0)|(0)|105|(0)|115|116|117|118|119|(0)(0)|124|125)))|65|66|(0)(0)|73|(0)|80|81|82|83|84|(0)|91|(0)|94|(0)|97|(0)|100|(0)|(0)|105|(0)|115|116|117|118|119|(0)(0)|124|125)))|61|62|63|(0)|65|66|(0)(0)|73|(0)|80|81|82|83|84|(0)|91|(0)|94|(0)|97|(0)|100|(0)|(0)|105|(0)|115|116|117|118|119|(0)(0)|124|125)(1:327))))|346|340|(0))|46|47|(0)(0))|328|63|(0)|65|66|(0)(0)|73|(0)|80|81|82|83|84|(0)|91|(0)|94|(0)|97|(0)|100|(0)|(0)|105|(0)|115|116|117|118|119|(0)(0)|124|125))(1:367)|366|355|(0)(0)|360|(2:362|364)|37|38|(1:40)|347|328|63|(0)|65|66|(0)(0)|73|(0)|80|81|82|83|84|(0)|91|(0)|94|(0)|97|(0)|100|(0)|(0)|105|(0)|115|116|117|118|119|(0)(0)|124|125)|36|37|38|(0)|347|328|63|(0)|65|66|(0)(0)|73|(0)|80|81|82|83|84|(0)|91|(0)|94|(0)|97|(0)|100|(0)|(0)|105|(0)|115|116|117|118|119|(0)(0)|124|125) */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x0742, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0744, code lost:
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0745, code lost:
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x0748, code lost:
        com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01a1, code lost:
        if (com.xunmeng.core.ab.AbTest.instance().isFlowControl("ab_stat_dev_settings_5250", true) != false) goto L348;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0288 A[Catch: all -> 0x07fe, TRY_LEAVE, TryCatch #22 {all -> 0x07fe, blocks: (B:5:0x0008, B:9:0x0029, B:16:0x0098, B:21:0x00a9, B:26:0x010c, B:29:0x011a, B:34:0x015a, B:39:0x016d, B:44:0x0180, B:74:0x0208, B:76:0x022c, B:78:0x0232, B:99:0x0284, B:101:0x0288, B:102:0x02c3, B:104:0x02cf, B:84:0x0247, B:96:0x0274, B:51:0x01aa), top: B:394:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03b4 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #21 {all -> 0x07fc, blocks: (B:106:0x02d8, B:110:0x02f6, B:112:0x02fa, B:130:0x0348, B:270:0x05b3, B:274:0x05bb, B:276:0x05c0, B:278:0x05c6, B:280:0x05cc, B:284:0x05d9, B:286:0x05e7, B:288:0x065f, B:289:0x0667, B:291:0x066d, B:292:0x0681, B:294:0x06b8, B:295:0x06bf, B:297:0x06c5, B:298:0x06cc, B:300:0x06d2, B:301:0x06d9, B:303:0x06df, B:305:0x06e8, B:308:0x06f5, B:310:0x06fb, B:311:0x0703, B:313:0x0709, B:314:0x071d, B:315:0x0735, B:317:0x073e, B:325:0x074b, B:327:0x07b1, B:329:0x07be, B:331:0x07ca, B:332:0x07d9, B:337:0x07e8, B:336:0x07df, B:338:0x07f7, B:324:0x0748, B:137:0x03b4, B:140:0x03c3, B:143:0x03d0, B:146:0x03d9, B:148:0x03e3, B:150:0x03e9, B:152:0x03f5, B:154:0x0401, B:156:0x040b, B:158:0x0411, B:160:0x041d, B:162:0x0429, B:164:0x0435, B:166:0x0441, B:168:0x044d, B:170:0x0459, B:172:0x0465, B:174:0x046d, B:176:0x0473, B:178:0x047d, B:180:0x0483, B:182:0x048d, B:184:0x0493, B:187:0x04a1, B:190:0x04a9, B:192:0x04b3, B:194:0x04b9, B:196:0x04c3, B:198:0x04c9, B:200:0x04d3, B:202:0x04d9, B:204:0x04e3, B:206:0x04e9, B:208:0x04f3, B:210:0x04f9, B:212:0x0503, B:214:0x0509, B:216:0x0511, B:267:0x05ad, B:114:0x0306, B:116:0x030a, B:117:0x0310, B:119:0x0314, B:120:0x031a, B:122:0x031e, B:123:0x032a, B:125:0x0330, B:126:0x0338, B:128:0x033e), top: B:367:0x02d8, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x05b3 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #21 {all -> 0x07fc, blocks: (B:106:0x02d8, B:110:0x02f6, B:112:0x02fa, B:130:0x0348, B:270:0x05b3, B:274:0x05bb, B:276:0x05c0, B:278:0x05c6, B:280:0x05cc, B:284:0x05d9, B:286:0x05e7, B:288:0x065f, B:289:0x0667, B:291:0x066d, B:292:0x0681, B:294:0x06b8, B:295:0x06bf, B:297:0x06c5, B:298:0x06cc, B:300:0x06d2, B:301:0x06d9, B:303:0x06df, B:305:0x06e8, B:308:0x06f5, B:310:0x06fb, B:311:0x0703, B:313:0x0709, B:314:0x071d, B:315:0x0735, B:317:0x073e, B:325:0x074b, B:327:0x07b1, B:329:0x07be, B:331:0x07ca, B:332:0x07d9, B:337:0x07e8, B:336:0x07df, B:338:0x07f7, B:324:0x0748, B:137:0x03b4, B:140:0x03c3, B:143:0x03d0, B:146:0x03d9, B:148:0x03e3, B:150:0x03e9, B:152:0x03f5, B:154:0x0401, B:156:0x040b, B:158:0x0411, B:160:0x041d, B:162:0x0429, B:164:0x0435, B:166:0x0441, B:168:0x044d, B:170:0x0459, B:172:0x0465, B:174:0x046d, B:176:0x0473, B:178:0x047d, B:180:0x0483, B:182:0x048d, B:184:0x0493, B:187:0x04a1, B:190:0x04a9, B:192:0x04b3, B:194:0x04b9, B:196:0x04c3, B:198:0x04c9, B:200:0x04d3, B:202:0x04d9, B:204:0x04e3, B:206:0x04e9, B:208:0x04f3, B:210:0x04f9, B:212:0x0503, B:214:0x0509, B:216:0x0511, B:267:0x05ad, B:114:0x0306, B:116:0x030a, B:117:0x0310, B:119:0x0314, B:120:0x031a, B:122:0x031e, B:123:0x032a, B:125:0x0330, B:126:0x0338, B:128:0x033e), top: B:367:0x02d8, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x05c6 A[Catch: all -> 0x07fc, TryCatch #21 {all -> 0x07fc, blocks: (B:106:0x02d8, B:110:0x02f6, B:112:0x02fa, B:130:0x0348, B:270:0x05b3, B:274:0x05bb, B:276:0x05c0, B:278:0x05c6, B:280:0x05cc, B:284:0x05d9, B:286:0x05e7, B:288:0x065f, B:289:0x0667, B:291:0x066d, B:292:0x0681, B:294:0x06b8, B:295:0x06bf, B:297:0x06c5, B:298:0x06cc, B:300:0x06d2, B:301:0x06d9, B:303:0x06df, B:305:0x06e8, B:308:0x06f5, B:310:0x06fb, B:311:0x0703, B:313:0x0709, B:314:0x071d, B:315:0x0735, B:317:0x073e, B:325:0x074b, B:327:0x07b1, B:329:0x07be, B:331:0x07ca, B:332:0x07d9, B:337:0x07e8, B:336:0x07df, B:338:0x07f7, B:324:0x0748, B:137:0x03b4, B:140:0x03c3, B:143:0x03d0, B:146:0x03d9, B:148:0x03e3, B:150:0x03e9, B:152:0x03f5, B:154:0x0401, B:156:0x040b, B:158:0x0411, B:160:0x041d, B:162:0x0429, B:164:0x0435, B:166:0x0441, B:168:0x044d, B:170:0x0459, B:172:0x0465, B:174:0x046d, B:176:0x0473, B:178:0x047d, B:180:0x0483, B:182:0x048d, B:184:0x0493, B:187:0x04a1, B:190:0x04a9, B:192:0x04b3, B:194:0x04b9, B:196:0x04c3, B:198:0x04c9, B:200:0x04d3, B:202:0x04d9, B:204:0x04e3, B:206:0x04e9, B:208:0x04f3, B:210:0x04f9, B:212:0x0503, B:214:0x0509, B:216:0x0511, B:267:0x05ad, B:114:0x0306, B:116:0x030a, B:117:0x0310, B:119:0x0314, B:120:0x031a, B:122:0x031e, B:123:0x032a, B:125:0x0330, B:126:0x0338, B:128:0x033e), top: B:367:0x02d8, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x065f A[Catch: JSONException -> 0x0744, all -> 0x07fc, TryCatch #4 {JSONException -> 0x0744, blocks: (B:286:0x05e7, B:288:0x065f, B:289:0x0667, B:291:0x066d, B:292:0x0681, B:294:0x06b8, B:295:0x06bf, B:297:0x06c5, B:298:0x06cc, B:300:0x06d2, B:301:0x06d9, B:303:0x06df, B:305:0x06e8, B:308:0x06f5, B:310:0x06fb, B:311:0x0703, B:313:0x0709, B:314:0x071d, B:315:0x0735), top: B:359:0x05e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x06b8 A[Catch: JSONException -> 0x0744, all -> 0x07fc, TryCatch #4 {JSONException -> 0x0744, blocks: (B:286:0x05e7, B:288:0x065f, B:289:0x0667, B:291:0x066d, B:292:0x0681, B:294:0x06b8, B:295:0x06bf, B:297:0x06c5, B:298:0x06cc, B:300:0x06d2, B:301:0x06d9, B:303:0x06df, B:305:0x06e8, B:308:0x06f5, B:310:0x06fb, B:311:0x0703, B:313:0x0709, B:314:0x071d, B:315:0x0735), top: B:359:0x05e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x06c5 A[Catch: JSONException -> 0x0744, all -> 0x07fc, TryCatch #4 {JSONException -> 0x0744, blocks: (B:286:0x05e7, B:288:0x065f, B:289:0x0667, B:291:0x066d, B:292:0x0681, B:294:0x06b8, B:295:0x06bf, B:297:0x06c5, B:298:0x06cc, B:300:0x06d2, B:301:0x06d9, B:303:0x06df, B:305:0x06e8, B:308:0x06f5, B:310:0x06fb, B:311:0x0703, B:313:0x0709, B:314:0x071d, B:315:0x0735), top: B:359:0x05e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x06d2 A[Catch: JSONException -> 0x0744, all -> 0x07fc, TryCatch #4 {JSONException -> 0x0744, blocks: (B:286:0x05e7, B:288:0x065f, B:289:0x0667, B:291:0x066d, B:292:0x0681, B:294:0x06b8, B:295:0x06bf, B:297:0x06c5, B:298:0x06cc, B:300:0x06d2, B:301:0x06d9, B:303:0x06df, B:305:0x06e8, B:308:0x06f5, B:310:0x06fb, B:311:0x0703, B:313:0x0709, B:314:0x071d, B:315:0x0735), top: B:359:0x05e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x06df A[Catch: JSONException -> 0x0744, all -> 0x07fc, TryCatch #4 {JSONException -> 0x0744, blocks: (B:286:0x05e7, B:288:0x065f, B:289:0x0667, B:291:0x066d, B:292:0x0681, B:294:0x06b8, B:295:0x06bf, B:297:0x06c5, B:298:0x06cc, B:300:0x06d2, B:301:0x06d9, B:303:0x06df, B:305:0x06e8, B:308:0x06f5, B:310:0x06fb, B:311:0x0703, B:313:0x0709, B:314:0x071d, B:315:0x0735), top: B:359:0x05e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x06e8 A[Catch: JSONException -> 0x0744, all -> 0x07fc, TryCatch #4 {JSONException -> 0x0744, blocks: (B:286:0x05e7, B:288:0x065f, B:289:0x0667, B:291:0x066d, B:292:0x0681, B:294:0x06b8, B:295:0x06bf, B:297:0x06c5, B:298:0x06cc, B:300:0x06d2, B:301:0x06d9, B:303:0x06df, B:305:0x06e8, B:308:0x06f5, B:310:0x06fb, B:311:0x0703, B:313:0x0709, B:314:0x071d, B:315:0x0735), top: B:359:0x05e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x06f5 A[Catch: JSONException -> 0x0744, all -> 0x07fc, TryCatch #4 {JSONException -> 0x0744, blocks: (B:286:0x05e7, B:288:0x065f, B:289:0x0667, B:291:0x066d, B:292:0x0681, B:294:0x06b8, B:295:0x06bf, B:297:0x06c5, B:298:0x06cc, B:300:0x06d2, B:301:0x06d9, B:303:0x06df, B:305:0x06e8, B:308:0x06f5, B:310:0x06fb, B:311:0x0703, B:313:0x0709, B:314:0x071d, B:315:0x0735), top: B:359:0x05e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0709 A[Catch: JSONException -> 0x0744, all -> 0x07fc, LOOP:1: B:311:0x0703->B:313:0x0709, LOOP_END, TryCatch #4 {JSONException -> 0x0744, blocks: (B:286:0x05e7, B:288:0x065f, B:289:0x0667, B:291:0x066d, B:292:0x0681, B:294:0x06b8, B:295:0x06bf, B:297:0x06c5, B:298:0x06cc, B:300:0x06d2, B:301:0x06d9, B:303:0x06df, B:305:0x06e8, B:308:0x06f5, B:310:0x06fb, B:311:0x0703, B:313:0x0709, B:314:0x071d, B:315:0x0735), top: B:359:0x05e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x07b1 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #21 {all -> 0x07fc, blocks: (B:106:0x02d8, B:110:0x02f6, B:112:0x02fa, B:130:0x0348, B:270:0x05b3, B:274:0x05bb, B:276:0x05c0, B:278:0x05c6, B:280:0x05cc, B:284:0x05d9, B:286:0x05e7, B:288:0x065f, B:289:0x0667, B:291:0x066d, B:292:0x0681, B:294:0x06b8, B:295:0x06bf, B:297:0x06c5, B:298:0x06cc, B:300:0x06d2, B:301:0x06d9, B:303:0x06df, B:305:0x06e8, B:308:0x06f5, B:310:0x06fb, B:311:0x0703, B:313:0x0709, B:314:0x071d, B:315:0x0735, B:317:0x073e, B:325:0x074b, B:327:0x07b1, B:329:0x07be, B:331:0x07ca, B:332:0x07d9, B:337:0x07e8, B:336:0x07df, B:338:0x07f7, B:324:0x0748, B:137:0x03b4, B:140:0x03c3, B:143:0x03d0, B:146:0x03d9, B:148:0x03e3, B:150:0x03e9, B:152:0x03f5, B:154:0x0401, B:156:0x040b, B:158:0x0411, B:160:0x041d, B:162:0x0429, B:164:0x0435, B:166:0x0441, B:168:0x044d, B:170:0x0459, B:172:0x0465, B:174:0x046d, B:176:0x0473, B:178:0x047d, B:180:0x0483, B:182:0x048d, B:184:0x0493, B:187:0x04a1, B:190:0x04a9, B:192:0x04b3, B:194:0x04b9, B:196:0x04c3, B:198:0x04c9, B:200:0x04d3, B:202:0x04d9, B:204:0x04e3, B:206:0x04e9, B:208:0x04f3, B:210:0x04f9, B:212:0x0503, B:214:0x0509, B:216:0x0511, B:267:0x05ad, B:114:0x0306, B:116:0x030a, B:117:0x0310, B:119:0x0314, B:120:0x031a, B:122:0x031e, B:123:0x032a, B:125:0x0330, B:126:0x0338, B:128:0x033e), top: B:367:0x02d8, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:338:0x07f7 A[Catch: all -> 0x07fc, TRY_LEAVE, TryCatch #21 {all -> 0x07fc, blocks: (B:106:0x02d8, B:110:0x02f6, B:112:0x02fa, B:130:0x0348, B:270:0x05b3, B:274:0x05bb, B:276:0x05c0, B:278:0x05c6, B:280:0x05cc, B:284:0x05d9, B:286:0x05e7, B:288:0x065f, B:289:0x0667, B:291:0x066d, B:292:0x0681, B:294:0x06b8, B:295:0x06bf, B:297:0x06c5, B:298:0x06cc, B:300:0x06d2, B:301:0x06d9, B:303:0x06df, B:305:0x06e8, B:308:0x06f5, B:310:0x06fb, B:311:0x0703, B:313:0x0709, B:314:0x071d, B:315:0x0735, B:317:0x073e, B:325:0x074b, B:327:0x07b1, B:329:0x07be, B:331:0x07ca, B:332:0x07d9, B:337:0x07e8, B:336:0x07df, B:338:0x07f7, B:324:0x0748, B:137:0x03b4, B:140:0x03c3, B:143:0x03d0, B:146:0x03d9, B:148:0x03e3, B:150:0x03e9, B:152:0x03f5, B:154:0x0401, B:156:0x040b, B:158:0x0411, B:160:0x041d, B:162:0x0429, B:164:0x0435, B:166:0x0441, B:168:0x044d, B:170:0x0459, B:172:0x0465, B:174:0x046d, B:176:0x0473, B:178:0x047d, B:180:0x0483, B:182:0x048d, B:184:0x0493, B:187:0x04a1, B:190:0x04a9, B:192:0x04b3, B:194:0x04b9, B:196:0x04c3, B:198:0x04c9, B:200:0x04d3, B:202:0x04d9, B:204:0x04e3, B:206:0x04e9, B:208:0x04f3, B:210:0x04f9, B:212:0x0503, B:214:0x0509, B:216:0x0511, B:267:0x05ad, B:114:0x0306, B:116:0x030a, B:117:0x0310, B:119:0x0314, B:120:0x031a, B:122:0x031e, B:123:0x032a, B:125:0x0330, B:126:0x0338, B:128:0x033e), top: B:367:0x02d8, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01da A[Catch: all -> 0x0091, TryCatch #13 {all -> 0x0091, blocks: (B:23:0x00fa, B:28:0x0112, B:47:0x0192, B:80:0x023f, B:86:0x0254, B:88:0x025c, B:89:0x0261, B:91:0x0265, B:92:0x026a, B:53:0x01b4, B:55:0x01be, B:57:0x01c7, B:60:0x01d0, B:62:0x01da, B:64:0x01e3, B:66:0x01ea, B:68:0x01f4, B:70:0x01fb), top: B:378:0x00fa }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x022c A[Catch: all -> 0x07fe, TryCatch #22 {all -> 0x07fe, blocks: (B:5:0x0008, B:9:0x0029, B:16:0x0098, B:21:0x00a9, B:26:0x010c, B:29:0x011a, B:34:0x015a, B:39:0x016d, B:44:0x0180, B:74:0x0208, B:76:0x022c, B:78:0x0232, B:99:0x0284, B:101:0x0288, B:102:0x02c3, B:104:0x02cf, B:84:0x0247, B:96:0x0274, B:51:0x01aa), top: B:394:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0283  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void l(boolean r39, com.xunmeng.pinduoduo.ut.util.UTConsts.ACTION r40, java.util.Map<java.lang.String, java.lang.String> r41) {
        /*
            Method dump skipped, instructions count: 2053
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.ut.track.a.l(boolean, com.xunmeng.pinduoduo.ut.util.UTConsts$ACTION, java.util.Map):void");
    }

    private static synchronized void m(Context context) {
        synchronized (a.class) {
            if (com.android.efix.d.c(new Object[]{context}, null, f25176a, true, 23945).f1422a) {
                return;
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_record_failed_4710", true) && !DateUtil.isSameDay(com.xunmeng.pinduoduo.ag.a.d("ut", true, "CS").e("last_device_report_time"), System.currentTimeMillis())) {
                com.xunmeng.pinduoduo.ag.a.d("ut", true, "CS").putLong("last_device_report_time", System.currentTimeMillis());
                HashMap hashMap = new HashMap();
                hashMap.put("uuid", DeviceUtil.getUUID(context));
                hashMap.put("is_first", String.valueOf(Utils.d()));
                ITracker.error().e(30003).f("app device record report failed").d(809).g(hashMap).c(NewBaseApplication.getContext()).l();
                Logger.logI("Pdd.AppDeviceRecord", "uuid: " + ((String) l.h(hashMap, "uuid")) + " is_first: " + ((String) l.h(hashMap, "is_first")), "0");
            }
        }
    }

    static {
        boolean z;
        if (RandomUtils.getInstance().nextInt(100) == 0) {
            z = true;
        } else {
            z = false;
        }
        k = z;
    }
}
