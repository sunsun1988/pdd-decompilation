package com.xunmeng.pinduoduo.http;

import android.net.TrafficStats;
import com.xunmeng.core.log.Logger;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import javax.net.SocketFactory;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a extends SocketFactory {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f16386a = null;
    public static boolean c = true;
    SocketFactory b = SocketFactory.getDefault();

    public static void d(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, null, f16386a, true, 8439).f1422a) {
            return;
        }
        c = z;
        Logger.logI("CompatSocketFactory", "setEnableUseStaticTag:" + z, "0");
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() throws IOException {
        int id;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f16386a, false, 8440);
        if (c2.f1422a) {
            return (Socket) c2.b;
        }
        Socket createSocket = this.b.createSocket();
        if (c) {
            id = 110;
        } else {
            id = (int) Thread.currentThread().getId();
        }
        TrafficStats.setThreadStatsTag(id);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i) throws IOException, UnknownHostException {
        int id;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f16386a, false, 8441);
        if (c2.f1422a) {
            return (Socket) c2.b;
        }
        Socket createSocket = this.b.createSocket(str, i);
        if (c) {
            id = 110;
        } else {
            id = (int) Thread.currentThread().getId();
        }
        TrafficStats.setThreadStatsTag(id);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException, UnknownHostException {
        int id;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, new Integer(i), inetAddress, new Integer(i2)}, this, f16386a, false, 8442);
        if (c2.f1422a) {
            return (Socket) c2.b;
        }
        Socket createSocket = this.b.createSocket(str, i, inetAddress, i2);
        if (c) {
            id = 110;
        } else {
            id = (int) Thread.currentThread().getId();
        }
        TrafficStats.setThreadStatsTag(id);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i) throws IOException {
        int id;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{inetAddress, new Integer(i)}, this, f16386a, false, 8443);
        if (c2.f1422a) {
            return (Socket) c2.b;
        }
        Socket createSocket = this.b.createSocket(inetAddress, i);
        if (c) {
            id = 110;
        } else {
            id = (int) Thread.currentThread().getId();
        }
        TrafficStats.setThreadStatsTag(id);
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
        int id;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{inetAddress, new Integer(i), inetAddress2, new Integer(i2)}, this, f16386a, false, 8444);
        if (c2.f1422a) {
            return (Socket) c2.b;
        }
        Socket createSocket = this.b.createSocket(inetAddress, i, inetAddress2, i2);
        if (c) {
            id = 110;
        } else {
            id = (int) Thread.currentThread().getId();
        }
        TrafficStats.setThreadStatsTag(id);
        return createSocket;
    }
}
