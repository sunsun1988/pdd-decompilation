package com.xunmeng.pinduoduo.arch.config.internal.util;

import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.config.internal.abexp.ABExpTrackModel;
import com.xunmeng.pinduoduo.arch.config.internal.abexp.AbExpTrackConfigModel;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8242a;

    private static List<AbExpTrackConfigModel.KeyValue> c(com.google.gson.stream.a aVar) throws IOException {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f8242a, true, 4212);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (aVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.a();
        while (aVar.e()) {
            AbExpTrackConfigModel.KeyValue keyValue = new AbExpTrackConfigModel.KeyValue();
            aVar.c();
            while (aVar.e()) {
                String g = aVar.g();
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("group_id", g)) {
                    keyValue.setGroupId(aVar.l());
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("key_vals", g)) {
                    aVar.c();
                    HashMap hashMap = new HashMap();
                    while (aVar.e()) {
                        String g2 = aVar.g();
                        ArrayList arrayList2 = new ArrayList();
                        aVar.a();
                        while (aVar.e()) {
                            arrayList2.add(aVar.h());
                        }
                        aVar.b();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, g2, arrayList2);
                    }
                    aVar.d();
                    keyValue.setKeyValues(hashMap);
                }
            }
            arrayList.add(keyValue);
            aVar.d();
        }
        aVar.b();
        return arrayList;
    }

    public static List<AbExpTrackConfigModel> b(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f8242a, true, 4194);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.google.gson.stream.a aVar = new com.google.gson.stream.a(new StringReader(str));
        ArrayList arrayList = new ArrayList();
        try {
            try {
                aVar.a();
                while (aVar.e()) {
                    AbExpTrackConfigModel abExpTrackConfigModel = new AbExpTrackConfigModel();
                    aVar.c();
                    while (aVar.e()) {
                        String g = aVar.g();
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R("exp_id", g)) {
                            abExpTrackConfigModel.setExpId(aVar.h());
                        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("key", g)) {
                            abExpTrackConfigModel.setKey(aVar.h());
                        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("track_type", g)) {
                            abExpTrackConfigModel.setTrackType(aVar.m());
                        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("frequency", g)) {
                            abExpTrackConfigModel.setFrequency(aVar.m());
                        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("manual_track", g)) {
                            abExpTrackConfigModel.setManualTrack(aVar.m());
                        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("match_log", g)) {
                            ArrayList arrayList2 = new ArrayList();
                            aVar.a();
                            while (aVar.e()) {
                                aVar.c();
                                ABExpTrackModel aBExpTrackModel = new ABExpTrackModel();
                                while (aVar.e()) {
                                    String g2 = aVar.g();
                                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("page_sn", g2)) {
                                        aBExpTrackModel.setPageSn(aVar.h());
                                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("page_el_sn", g2)) {
                                        aBExpTrackModel.setPageElSn(aVar.h());
                                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("op", g2)) {
                                        aBExpTrackModel.setOp(aVar.h());
                                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("sub_op", g2)) {
                                        aBExpTrackModel.setSubOp(aVar.h());
                                    }
                                }
                                arrayList2.add(aBExpTrackModel);
                                aVar.d();
                            }
                            aVar.b();
                            abExpTrackConfigModel.setMatchLogList(arrayList2);
                        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("related_flag", g)) {
                            ArrayList arrayList3 = new ArrayList();
                            aVar.a();
                            while (aVar.e()) {
                                arrayList3.add(aVar.h());
                            }
                            aVar.b();
                            abExpTrackConfigModel.setRelatedFlag(arrayList3);
                        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("pmm", g)) {
                            abExpTrackConfigModel.setPmmList(c(aVar));
                        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("cmt", g)) {
                            abExpTrackConfigModel.setCmtList(c(aVar));
                        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("pmm_error", g)) {
                            abExpTrackConfigModel.setPmmErrorList(c(aVar));
                        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("report_strategy", g)) {
                            ArrayList arrayList4 = new ArrayList();
                            while (aVar.e()) {
                                aVar.c();
                                AbExpTrackConfigModel.ReportStrategy reportStrategy = new AbExpTrackConfigModel.ReportStrategy();
                                while (aVar.e()) {
                                    String g3 = aVar.g();
                                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("delay", g3)) {
                                        reportStrategy.setDelay(aVar.m());
                                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("vids", g3)) {
                                        aVar.a();
                                        ArrayList arrayList5 = new ArrayList();
                                        while (aVar.e()) {
                                            arrayList5.add(Integer.valueOf(aVar.m()));
                                        }
                                        int[] iArr = new int[com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList5)];
                                        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList5); i++) {
                                            iArr[i] = p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList5, i));
                                        }
                                        aVar.b();
                                        reportStrategy.setVids(iArr);
                                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("times", g3)) {
                                        aVar.a();
                                        ArrayList arrayList6 = new ArrayList();
                                        while (aVar.e()) {
                                            arrayList6.add(Integer.valueOf(aVar.m()));
                                        }
                                        int[] iArr2 = new int[com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList6)];
                                        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList6); i2++) {
                                            iArr2[i2] = p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList6, i2));
                                        }
                                        aVar.b();
                                        reportStrategy.setTimes(iArr2);
                                    }
                                }
                                arrayList4.add(reportStrategy);
                                aVar.d();
                            }
                            abExpTrackConfigModel.setReportStrategy(arrayList4);
                        }
                    }
                    arrayList.add(abExpTrackConfigModel);
                    aVar.d();
                }
                aVar.b();
                try {
                    aVar.close();
                } catch (IOException e) {
                    Log.e("PinRC.JsonUtils", "abExpTrackConfigModelFromJson", e);
                }
                return arrayList;
            } catch (IOException e2) {
                Log.e("PinRC.JsonUtils", "abExpTrackConfigModelFromJson", e2);
                try {
                    aVar.close();
                } catch (IOException e3) {
                    Log.e("PinRC.JsonUtils", "abExpTrackConfigModelFromJson", e3);
                }
                return null;
            }
        } catch (Throwable th) {
            try {
                aVar.close();
            } catch (IOException e4) {
                Log.e("PinRC.JsonUtils", "abExpTrackConfigModelFromJson", e4);
            }
            throw th;
        }
    }
}
