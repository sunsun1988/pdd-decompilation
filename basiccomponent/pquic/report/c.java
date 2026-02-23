package com.xunmeng.pinduoduo.basiccomponent.pquic.report;

import com.xunmeng.core.log.Logger;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public boolean f8839a = false;
    public long b = 0;
    public String c = com.pushsdk.a.d;
    public boolean d = false;
    public long e = 0;
    public long f = 0;
    public long g = 0;
    public long h = 0;
    public int i = 0;
    public int j = 0;
    public int k = 0;
    public boolean l = false;
    public String m = com.pushsdk.a.d;
    public String n = com.pushsdk.a.d;
    public String o = com.pushsdk.a.d;
    public String p = com.pushsdk.a.d;
    public boolean q = false;
    public boolean r = false;
    public long s = 0;
    public long t = 0;
    public long u = 0;
    public long v = 0;
    public long w = 0;
    public long x = 0;
    public long y = 0;
    public long z = 0;
    public long A = 0;
    public long B = 0;
    public long C = 0;
    public long D = 0;
    public long E = 0;
    public long F = 0;
    public long G = 0;
    public long H = 0;
    public long I = 0;
    public long J = 0;
    public long K = 0;
    public long L = 0;
    public long M = 0;
    public long N = 0;
    public long O = 0;
    public long P = 0;
    public long Q = 0;
    public long R = 0;
    public long S = 0;
    public long T = -1;
    public boolean U = false;
    public boolean V = false;
    public boolean W = false;
    public int X = 0;
    public boolean Y = false;
    public boolean Z = false;
    public boolean aa = false;
    public boolean ab = false;
    public boolean ac = false;
    public String ad = com.pushsdk.a.d;
    public String ae = com.pushsdk.a.d;
    public String af = com.pushsdk.a.d;
    public long ag = 0;
    public long ah = 0;

    public static void ai(HashMap<String, String> hashMap, c cVar) {
        try {
            if (hashMap.containsKey("need_conn")) {
                cVar.l = "1".equals(hashMap.get("need_conn"));
            }
            if (hashMap.containsKey("session_type")) {
                cVar.m = hashMap.get("session_type");
            }
            if (hashMap.containsKey("early_data_type")) {
                cVar.n = hashMap.get("early_data_type");
            }
            if (hashMap.containsKey("start_net")) {
                cVar.o = hashMap.get("start_net");
            }
            if (hashMap.containsKey("end_net")) {
                cVar.p = hashMap.get("end_net");
            }
            if (hashMap.containsKey("start_ground")) {
                cVar.q = "1".equals(hashMap.get("start_ground"));
            }
            if (hashMap.containsKey("end_ground")) {
                cVar.r = "1".equals(hashMap.get("end_ground"));
            }
            if (hashMap.containsKey("restart_cnt")) {
                cVar.O = Long.parseLong(hashMap.get("restart_cnt"));
            }
            if (hashMap.containsKey("sdk2native_cost")) {
                cVar.s = Long.parseLong(hashMap.get("sdk2native_cost"));
            }
            if (hashMap.containsKey("wait_main_queue_cost")) {
                cVar.t = Long.parseLong(hashMap.get("wait_main_queue_cost"));
            }
            if (hashMap.containsKey("native_pre_check_cost")) {
                cVar.u = Long.parseLong(hashMap.get("native_pre_check_cost"));
            }
            if (hashMap.containsKey("wait_client_queue_cost")) {
                cVar.v = Long.parseLong(hashMap.get("wait_client_queue_cost"));
            }
            if (hashMap.containsKey("wait_dns_start_ts")) {
                cVar.w = Long.parseLong(hashMap.get("wait_dns_start_ts"));
            }
            if (hashMap.containsKey("wait_dns_end_ts")) {
                cVar.x = Long.parseLong(hashMap.get("wait_dns_end_ts"));
            }
            if (hashMap.containsKey("wait_dns_cost")) {
                cVar.y = Long.parseLong(hashMap.get("wait_dns_cost"));
            }
            if (hashMap.containsKey("wait_handshake_start_ts")) {
                cVar.z = Long.parseLong(hashMap.get("wait_handshake_start_ts"));
            }
            if (hashMap.containsKey("wait_handshake_end_ts")) {
                cVar.A = Long.parseLong(hashMap.get("wait_handshake_end_ts"));
            }
            if (hashMap.containsKey("wait_handshake_cost")) {
                cVar.B = Long.parseLong(hashMap.get("wait_handshake_cost"));
            }
            if (hashMap.containsKey("wait_send_cost")) {
                cVar.C = Long.parseLong(hashMap.get("wait_send_cost"));
            }
            if (hashMap.containsKey("send_start_ts")) {
                cVar.D = Long.parseLong(hashMap.get("send_start_ts"));
            }
            if (hashMap.containsKey("send_end_ts")) {
                cVar.E = Long.parseLong(hashMap.get("send_end_ts"));
            }
            if (hashMap.containsKey("send_cost")) {
                cVar.F = Long.parseLong(hashMap.get("send_cost"));
            }
            if (hashMap.containsKey("recv_start_ts")) {
                cVar.G = Long.parseLong(hashMap.get("recv_start_ts"));
            }
            if (hashMap.containsKey("recv_end_ts")) {
                cVar.H = Long.parseLong(hashMap.get("recv_end_ts"));
            }
            if (hashMap.containsKey("transfer_cost")) {
                cVar.I = Long.parseLong(hashMap.get("transfer_cost"));
            }
            if (hashMap.containsKey("recv_data_cost")) {
                cVar.J = Long.parseLong(hashMap.get("recv_data_cost"));
            }
            if (hashMap.containsKey("recv2close_cost")) {
                cVar.K = Long.parseLong(hashMap.get("recv2close_cost"));
            }
            if (hashMap.containsKey("body_compress_len")) {
                cVar.L = Long.parseLong(hashMap.get("body_compress_len"));
            }
            if (hashMap.containsKey("body_decompress_cost")) {
                cVar.M = Long.parseLong(hashMap.get("body_decompress_cost"));
            }
            if (hashMap.containsKey("body_decompress_len")) {
                cVar.N = Long.parseLong(hashMap.get("body_decompress_len"));
            }
            if (hashMap.containsKey("wait_restart_cost")) {
                cVar.P = Long.parseLong(hashMap.get("wait_restart_cost"));
            }
            if (hashMap.containsKey("taskend_wait_main_queue_cost")) {
                cVar.Q = Long.parseLong(hashMap.get("taskend_wait_main_queue_cost"));
            }
            if (hashMap.containsKey("native_cost")) {
                cVar.b = Long.parseLong(hashMap.get("native_cost"));
            }
            if (hashMap.containsKey("native2sdk_cost")) {
                cVar.R = Long.parseLong(hashMap.get("native2sdk_cost"));
            }
            cVar.b += cVar.g + cVar.h + cVar.s + cVar.R;
            if (hashMap.containsKey("ip")) {
                cVar.c = hashMap.get("ip");
            }
            if (hashMap.containsKey("pquic_ip_type")) {
                cVar.X = Integer.parseInt(hashMap.get("pquic_ip_type"));
            }
            if (hashMap.containsKey("errcode_detail")) {
                cVar.T = Long.parseLong(hashMap.get("errcode_detail"));
            }
            if (hashMap.containsKey("abtest_fast_req_callback")) {
                cVar.V = "1".equals(hashMap.get("abtest_fast_req_callback"));
            }
            if (hashMap.containsKey("smooth_exit")) {
                cVar.U = "1".equals(hashMap.get("smooth_exit"));
            }
            if (hashMap.containsKey("use_stream_callback")) {
                cVar.W = "1".equals(hashMap.get("use_stream_callback"));
            }
            if (hashMap.containsKey("send_ok")) {
                cVar.Y = "1".equals(hashMap.get("send_ok"));
            }
            if (hashMap.containsKey("send_done")) {
                cVar.Z = "1".equals(hashMap.get("send_done"));
            }
            if (hashMap.containsKey("congestion_control_limited")) {
                cVar.aa = "1".equals(hashMap.get("congestion_control_limited"));
            }
            if (hashMap.containsKey("flow_control_limited")) {
                cVar.ab = "1".equals(hashMap.get("flow_control_limited"));
            }
            if (hashMap.containsKey("concurrent_streams_limited")) {
                cVar.ac = "1".equals(hashMap.get("concurrent_streams_limited"));
            }
            if (hashMap.containsKey("congestion_control_algo")) {
                cVar.ae = hashMap.get("congestion_control_algo");
            }
            if (hashMap.containsKey("global_log_level")) {
                cVar.ad = hashMap.get("global_log_level");
            }
            if (hashMap.containsKey("channel_host")) {
                cVar.af = hashMap.get("channel_host");
            }
            if (cVar.ag == 0 && hashMap.containsKey("native2sdk_start_tick")) {
                cVar.ag = Long.parseLong(hashMap.get("native2sdk_start_tick"));
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Nc\u0005\u0007%s", "0", th.toString());
        }
    }
}
