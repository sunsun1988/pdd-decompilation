package com.xunmeng.pinduoduo.arch.quickcall;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import okhttp3.af;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static volatile c g;

    /* renamed from: a  reason: collision with root package name */
    public List<String> f8354a;

    public static c b() {
        if (g == null) {
            synchronized (c.class) {
                if (g == null) {
                    g = new c();
                }
            }
        }
        return g;
    }

    public static com.xunmeng.pinduoduo.net_base.hera.model.b e(okhttp3.f fVar) {
        if (fVar != null && fVar.request() != null) {
            return (com.xunmeng.pinduoduo.net_base.hera.model.b) fVar.request().r(com.xunmeng.pinduoduo.net_base.hera.model.b.class);
        }
        return null;
    }

    public static com.xunmeng.pinduoduo.net_base.hera.model.b f(af afVar) {
        if (afVar != null) {
            return (com.xunmeng.pinduoduo.net_base.hera.model.b) afVar.r(com.xunmeng.pinduoduo.net_base.hera.model.b.class);
        }
        return null;
    }

    public void d(com.xunmeng.pinduoduo.net_base.hera.model.b bVar) {
        Object obj;
        Object obj2;
        String str = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072qp", "0");
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        hashMap.put("t_code", String.valueOf(bVar.y));
        hashMap.put("t_host", bVar.C);
        hashMap.put("t_path", bVar.D);
        hashMap.put("t_scheme", bVar.B);
        String str2 = "true";
        if (bVar.I) {
            obj = "true";
        } else {
            obj = "false";
        }
        hashMap.put("t_is_multi_active_func_enable", obj);
        if (bVar.J) {
            obj2 = "true";
        } else {
            obj2 = "false";
        }
        hashMap.put("t_is_multi_active_config_enable", obj2);
        if (!bVar.K) {
            str2 = "false";
        }
        hashMap.put("t_is_multi_active_success", str2);
        if (bVar.L != null) {
            str = bVar.L;
        }
        hashMap2.put("t_multi_active_redirect_host", str);
        if (bVar.M > 0 && bVar.N > 0 && bVar.N > bVar.M) {
            hashMap3.put("v_multi_active_cost_time", Long.valueOf(bVar.N - bVar.M));
        } else {
            hashMap3.put("v_multi_active_cost_time", -1L);
        }
        ITracker.PMMReport().customReport(new c.a().q(91018L).l(hashMap).n(hashMap2).o(hashMap3).v());
    }

    private c() {
        this.f8354a = new ArrayList();
        String configuration = Configuration.getInstance().getConfiguration("Network.config_for_fast_web_part_report", "[\"/sub_often_buy_goods.html\"]");
        if (!TextUtils.isEmpty(configuration)) {
            try {
                List<String> list = (List) JSONFormatUtils.fromJson(configuration, List.class);
                if (list != null) {
                    this.f8354a = list;
                }
            } catch (Exception e) {
                Logger.logE("FastWebRequestMonitor", "fastWebPartReportConfig parse error" + e.toString(), "0");
            }
        }
        Logger.logI("FastWebRequestMonitor", "fastWebPartReportConfig: " + this.f8354a, "0");
        Configuration.getInstance().registerListener("Network.config_for_fast_web_part_report", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.1
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if ("Network.config_for_fast_web_part_report".equals(str) && !TextUtils.isEmpty(str3)) {
                    try {
                        List<String> list2 = (List) JSONFormatUtils.fromJson(str3, List.class);
                        if (list2 != null) {
                            c.this.f8354a = list2;
                            Logger.logI("FastWebRequestMonitor", "fastWebPartReportConfig changed: " + c.this.f8354a, "0");
                        }
                    } catch (Exception e2) {
                        Logger.logE("FastWebRequestMonitor", "fastWebPartReportConfig parse error" + e2.toString(), "0");
                    }
                }
            }
        });
    }

    public void c(final com.xunmeng.pinduoduo.net_base.hera.model.b bVar) {
        com.xunmeng.pinduoduo.net_interface.hera.c.a().postDelayed("FastWebRequestMonitor#report", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.2
            @Override // java.lang.Runnable
            public void run() {
                long j;
                long j2;
                long j3;
                long j4;
                long j5;
                long j6;
                long j7;
                long j8;
                long j9;
                long j10;
                long j11;
                long j12;
                long j13;
                long j14;
                Object obj;
                Object obj2;
                Object obj3;
                Object obj4;
                Object obj5;
                Object obj6;
                Object obj7;
                String str;
                String str2;
                long j15;
                long j16;
                if (bVar != null) {
                    HashMap hashMap = new HashMap();
                    HashMap hashMap2 = new HashMap();
                    HashMap hashMap3 = new HashMap();
                    if (bVar.f18288a > 0 && bVar.H > 0) {
                        j = bVar.H - bVar.f18288a;
                    } else {
                        j = 0;
                    }
                    if (bVar.f18288a > 0 && bVar.s > 0) {
                        j2 = bVar.s - bVar.f18288a;
                    } else {
                        j2 = 0;
                    }
                    long j17 = j2;
                    if (j > 0) {
                        j17 = j2 - j;
                    }
                    if (bVar.b > 0 && bVar.c > 0) {
                        j3 = bVar.b - bVar.c;
                    } else {
                        j3 = 0;
                    }
                    if (bVar.d > 0 && bVar.e > 0) {
                        j4 = j17;
                        j5 = bVar.d - bVar.e;
                    } else {
                        j4 = j17;
                        j5 = 0;
                    }
                    if (bVar.f > 0 && bVar.g > 0) {
                        j6 = j;
                        j7 = bVar.f - bVar.g;
                    } else {
                        j6 = j;
                        j7 = 0;
                    }
                    long j18 = j7 + j5;
                    if (bVar.h > 0 && bVar.i > 0) {
                        j8 = bVar.h - bVar.i;
                    } else {
                        j8 = 0;
                    }
                    if (bVar.j > 0 && bVar.k > 0) {
                        j9 = j8;
                        j10 = bVar.j - bVar.k;
                    } else {
                        j9 = j8;
                        j10 = 0;
                    }
                    if (bVar.l > 0 && bVar.m > 0) {
                        j11 = j10;
                        j12 = bVar.l - bVar.m;
                    } else {
                        j11 = j10;
                        j12 = 0;
                    }
                    if (bVar.p > 0 && bVar.o > 0) {
                        j13 = j18;
                        j14 = (bVar.p - bVar.o) - j12;
                    } else {
                        j13 = j18;
                        j14 = 0;
                    }
                    if (bVar.n > 0 && bVar.o > 0) {
                        j14 = (bVar.n - bVar.o) - j12;
                    }
                    hashMap.put("t_code", String.valueOf(bVar.y));
                    hashMap.put("t_host", bVar.C);
                    hashMap.put("t_path", bVar.D);
                    hashMap.put("t_scheme", bVar.B);
                    hashMap.put("t_has_dns_process", String.valueOf(bVar.A));
                    if (!bVar.E) {
                        obj = "0";
                        obj2 = "1";
                    } else {
                        obj = "1";
                        obj2 = obj;
                    }
                    hashMap.put("t_valid_report", obj);
                    if (!bVar.F) {
                        obj3 = "0";
                    } else {
                        obj3 = obj2;
                    }
                    hashMap.put("t_is_backup_retry", obj3);
                    if (bVar.I) {
                        obj5 = "true";
                        obj4 = obj5;
                    } else {
                        obj4 = "true";
                        obj5 = "false";
                    }
                    hashMap.put("t_is_multi_active_func_enable", obj5);
                    if (!bVar.J) {
                        obj6 = "false";
                    } else {
                        obj6 = obj4;
                    }
                    hashMap.put("t_is_multi_active_config_enable", obj6);
                    if (!bVar.K) {
                        obj7 = "false";
                    } else {
                        obj7 = obj4;
                    }
                    hashMap.put("t_is_multi_active_success", obj7);
                    if (bVar.z != null) {
                        str = bVar.z;
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    hashMap2.put("f_error_msg", str);
                    if (bVar.L == null) {
                        str2 = com.pushsdk.a.d;
                    } else {
                        str2 = bVar.L;
                    }
                    hashMap2.put("t_multi_active_redirect_host", str2);
                    if (bVar.w != null) {
                        hashMap2.putAll(bVar.w);
                    }
                    if (bVar.x != null) {
                        hashMap3.putAll(bVar.x);
                    }
                    hashMap2.put("af_pquic_errorcode", String.valueOf(bVar.v));
                    if (AbTest.instance().isFlowControl("ab_enable_fill_all_info_61000", true)) {
                        String bVar2 = bVar.toString();
                        hashMap2.put("af_fastweb_detail", bVar2);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072qm\u0005\u0007%s", "0", bVar2);
                    }
                    hashMap2.put("f_resp_from_quic", bVar.t ? obj2 : "0");
                    hashMap3.put("v_SL_total", Long.valueOf(j2));
                    hashMap3.put("v_SL_dns", Long.valueOf(j3));
                    hashMap3.put("v_SL_send", Long.valueOf(j13));
                    hashMap3.put("v_SL_recv", Long.valueOf(j9));
                    hashMap3.put("v_SL_transfer", Long.valueOf(j11));
                    hashMap3.put("v_SL_ssl", Long.valueOf(j12));
                    hashMap3.put("v_SL_tcp", Long.valueOf(j14));
                    hashMap3.put("av_proc_duration", Long.valueOf(bVar.u));
                    hashMap3.put("v_SL_backup_retry_gap", Long.valueOf(j6));
                    hashMap3.put("v_SL_real_total", Long.valueOf(j4));
                    if (bVar.M > 0 && bVar.N > 0 && bVar.N > bVar.M) {
                        hashMap3.put("v_multi_active_cost_time", Long.valueOf(bVar.N - bVar.M));
                    } else {
                        hashMap3.put("v_multi_active_cost_time", -1L);
                    }
                    if (bVar.f18288a > 0) {
                        hashMap3.put("v_start_to_dns_start_cost", Long.valueOf((bVar.c <= 0 || bVar.c <= bVar.f18288a) ? 0L : bVar.c - bVar.f18288a));
                        hashMap3.put("v_start_to_connect_start_cost", Long.valueOf((bVar.o <= 0 || bVar.o <= bVar.f18288a) ? 0L : bVar.o - bVar.f18288a));
                        if (bVar.g > 0 && bVar.g > bVar.f18288a) {
                            j15 = bVar.g - bVar.f18288a;
                        } else {
                            j15 = 0;
                        }
                        hashMap3.put("v_start_to_send_header_start_cost", Long.valueOf(j15));
                        if (bVar.k > 0 && bVar.k > bVar.f18288a) {
                            j16 = bVar.k - bVar.f18288a;
                        } else {
                            j16 = 0;
                        }
                        hashMap3.put("v_start_to_send_body_end_cost", Long.valueOf(j16));
                        long j19 = 0;
                        if (bVar.j > 0 && bVar.j > bVar.f18288a) {
                            j19 = bVar.j - bVar.f18288a;
                        }
                        hashMap3.put("v_start_to_read_header_start_cost", Long.valueOf(j19));
                    }
                    ITracker.PMMReport().customReport(new c.a().q(90362L).l(hashMap).n(hashMap2).o(hashMap3).v());
                    if (c.this.f8354a != null && c.this.f8354a.contains(bVar.D)) {
                        c.this.d(bVar);
                    }
                    Logger.logD(com.pushsdk.a.d, "\u0005\u00072qJ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2, hashMap3);
                    return;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072qV", "0");
            }
        }, 1000L);
    }
}
