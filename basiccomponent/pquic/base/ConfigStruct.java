package com.xunmeng.pinduoduo.basiccomponent.pquic.base;

import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ConfigStruct {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class HostConfig {
        public int port;
        public String host = com.pushsdk.a.d;
        public ArrayList<String> ipList = new ArrayList<>();
        public ArrayList<String> reqHostList = new ArrayList<>();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class NetworkConfig {
        public ArrayList<HostConfig> hostConfigList;

        public String toString() {
            return this.hostConfigList.toString();
        }

        public NetworkConfig() {
            this.hostConfigList = new ArrayList<>();
        }

        public NetworkConfig(ArrayList<HostConfig> arrayList) {
            this.hostConfigList = new ArrayList<>(arrayList);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class ConnectionConfig {
        public int client_all_max;
        public int client_per_host_max;
        public int conn_2G_timeout;
        public int conn_3G_timeout;
        public int conn_4G_timeout;
        public int conn_default_timeout;
        public int conn_wifi_timeout;
        public int dns_timeout;
        public int idle_timeout;

        public ConnectionConfig(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            this.conn_default_timeout = i;
            this.conn_wifi_timeout = i2;
            this.conn_4G_timeout = i3;
            this.conn_3G_timeout = i4;
            this.conn_2G_timeout = i5;
            this.dns_timeout = i6;
            this.idle_timeout = i7;
            this.client_all_max = i8;
            this.client_per_host_max = i9;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class Http3Config {
        public int req_timeout;
        public int restart_max;
        public int restart_stateless_reset_gap;

        public Http3Config(int i, int i2, int i3) {
            this.req_timeout = i;
            this.restart_max = i2;
            this.restart_stateless_reset_gap = i3;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class NovaConfig {
        public boolean enable_ipv6;
        public int gslb_timeout;
        public int httpdns_timeout;

        public NovaConfig(boolean z, int i, int i2) {
            this.enable_ipv6 = z;
            this.gslb_timeout = i;
            this.httpdns_timeout = i2;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class StCCExpConfig {
        public String remoteIP;

        public StCCExpConfig(String str) {
            this.remoteIP = str;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class TransportConfig {
        public String http3_cc_algo;
        public boolean quiet_log;
        public boolean switch_0RTT;
        public boolean switch_conn_migration;
        public String transport_cc_algo;

        public TransportConfig(boolean z, boolean z2, boolean z3, String str, String str2) {
            this.http3_cc_algo = com.pushsdk.a.d;
            this.transport_cc_algo = com.pushsdk.a.d;
            this.quiet_log = z;
            this.switch_0RTT = z2;
            this.switch_conn_migration = z3;
            this.http3_cc_algo = str == null ? com.pushsdk.a.d : str;
            this.transport_cc_algo = str2 == null ? com.pushsdk.a.d : str2;
        }
    }
}
