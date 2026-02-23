package com.xunmeng.pinduoduo.network_diagnose;

import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.dynamic_so.aa;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NetSocket {
    private static final int CONN_TIMES = 4;
    private static final String HOSTERR = "DNS解析失败,主机地址不可达";
    private static final String IOERR = "DNS解析正常,IO异常,TCP建立失败";
    private static final int PORT = 80;
    private static final String TIMEOUT = "DNS解析正常,连接超时,TCP建立失败";
    private static NetSocket instance;
    static boolean loaded;
    public InetAddress[] _remoteInet;
    public List<String> _remoteIpList;
    private boolean[] isConnnected;
    private a listener;
    private int timeOut = 6000;
    private final long[] RttTimes = new long[4];
    public boolean isCConn = true;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void b(String str);

        void f(String str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void execSocket(InetSocketAddress inetSocketAddress, int i, int i2) {
        Socket socket = null;
        try {
            try {
                try {
                    Socket socket2 = new Socket();
                    try {
                        long currentTimeMillis = System.currentTimeMillis();
                        socket2.connect(inetSocketAddress, i);
                        long currentTimeMillis2 = System.currentTimeMillis();
                        long[] jArr = this.RttTimes;
                        jArr[i2] = currentTimeMillis2 - currentTimeMillis;
                        socket2.close();
                        socket = jArr;
                    } catch (SocketTimeoutException e) {
                        e = e;
                        socket = socket2;
                        this.RttTimes[i2] = -1;
                        ThrowableExtension.printStackTrace(e);
                        if (socket != null) {
                            socket.close();
                            socket = socket;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        socket = socket2;
                        this.RttTimes[i2] = -2;
                        ThrowableExtension.printStackTrace(e);
                        if (socket != null) {
                            socket.close();
                            socket = socket;
                        }
                    } catch (Throwable th) {
                        th = th;
                        socket = socket2;
                        if (socket != null) {
                            try {
                                socket.close();
                            } catch (IOException e3) {
                                ThrowableExtension.printStackTrace(e3);
                            }
                        }
                        throw th;
                    }
                } catch (SocketTimeoutException e4) {
                    e = e4;
                } catch (IOException e5) {
                    e = e5;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e6) {
            ThrowableExtension.printStackTrace(e6);
        }
    }

    public native void startJNITelnet(String str, String str2);

    static {
        try {
            aa.a("tracepath");
            loaded = true;
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        } catch (UnsatisfiedLinkError e2) {
            ThrowableExtension.printStackTrace(e2);
        }
    }

    private boolean execIP(InetAddress inetAddress, String str) {
        char c;
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        z = false;
        z = false;
        z = false;
        if (inetAddress != null && str != null) {
            InetSocketAddress inetSocketAddress = new InetSocketAddress(inetAddress, (int) PORT);
            this.listener.f("Connect to host: " + str + "...\n");
            int i = 0;
            while (true) {
                if (i < 4) {
                    execSocket(inetSocketAddress, this.timeOut, i);
                    if (l.c(this.RttTimes, i) == -1) {
                        this.listener.f((i + 1) + "'s time=TimeOut,  ");
                        this.timeOut = this.timeOut + 4000;
                        if (i > 0 && l.c(this.RttTimes, i - 1) == -1) {
                            c = 65535;
                            break;
                        }
                        i++;
                    } else {
                        if (l.c(this.RttTimes, i) == -2) {
                            this.listener.f((i + 1) + "'s time=IOException");
                            if (i > 0 && l.c(this.RttTimes, i - 1) == -2) {
                                c = 65534;
                                break;
                            }
                        } else {
                            this.listener.f((i + 1) + "'s time=" + l.c(this.RttTimes, i) + "ms,  ");
                        }
                        i++;
                    }
                } else {
                    c = 0;
                    break;
                }
            }
            if (c != 65535 && c != 65534) {
                long j = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < 4; i3++) {
                    if (l.c(this.RttTimes, i3) > 0) {
                        j += l.c(this.RttTimes, i3);
                        i2++;
                    }
                }
                if (i2 > 0) {
                    sb.append("average=");
                    sb.append(j / i2);
                    sb.append("ms");
                }
                z = true;
            }
        }
        this.listener.f(sb.toString());
        return z;
    }

    private boolean execUseJava(String str) {
        InetAddress[] inetAddressArr = this._remoteInet;
        if (inetAddressArr != null && this._remoteIpList != null) {
            int length = inetAddressArr.length;
            this.isConnnected = new boolean[length];
            for (int i = 0; i < length; i++) {
                if (i != 0) {
                    this.listener.f("\n");
                }
                this.isConnnected[i] = execIP(this._remoteInet[i], (String) l.y(this._remoteIpList, i));
            }
            for (boolean z : this.isConnnected) {
                if (p.g(Boolean.valueOf(z))) {
                    this.listener.b("\n");
                    return true;
                }
            }
        } else {
            this.listener.b(HOSTERR);
        }
        this.listener.b("\n");
        return false;
    }

    public static NetSocket getInstance() {
        if (instance == null) {
            instance = new NetSocket();
        }
        return instance;
    }

    public boolean exec(String str) {
        if (this.isCConn && loaded) {
            try {
                startJNITelnet(str, "80");
                return true;
            } catch (UnsatisfiedLinkError e) {
                ThrowableExtension.printStackTrace(e);
                Log.i("LDNetSocket", "call jni failed, call execUseJava");
                return execUseJava(str);
            }
        }
        return execUseJava(str);
    }

    public void printSocketInfo(String str) {
        this.listener.f(str);
    }

    public void resetInstance() {
        if (instance != null) {
            instance = null;
        }
    }

    private NetSocket() {
    }

    public void initListener(a aVar) {
        this.listener = aVar;
    }
}
