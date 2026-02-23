package com.xunmeng.pinduoduo.apm.common.utils;

import android.os.Build;
import com.xunmeng.pinduoduo.apm.common.utils.TombstoneProtos;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Base64;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class m {
    public static String a(InputStream inputStream) {
        try {
            TombstoneProtos.k U = TombstoneProtos.k.U(inputStream);
            TombstoneProtos.i Q = U.Q();
            if (Q != null && Q.K() != 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("signal ");
                sb.append(Q.K());
                sb.append(" (");
                sb.append(Q.L());
                sb.append(")");
                sb.append("\n");
                sb.append("abortMessage:");
                sb.append(U.R());
                sb.append("\n");
                List<TombstoneProtos.Cause> S = U.S();
                if (S != null) {
                    for (TombstoneProtos.Cause cause : S) {
                        sb.append("cause:");
                        sb.append(cause.L());
                        sb.append("\n");
                    }
                }
                TombstoneProtos.j jVar = (TombstoneProtos.j) com.xunmeng.pinduoduo.aop_defensor.l.h(U.T(), Integer.valueOf(U.N()));
                if (jVar != null) {
                    sb.append("backtraceFrames:");
                    sb.append("\n");
                    List<TombstoneProtos.b> N = jVar.N();
                    if (N != null) {
                        for (int i = 0; i < N.size(); i++) {
                            TombstoneProtos.b bVar = N.get(i);
                            sb.append("#");
                            sb.append(i);
                            sb.append(" pc ");
                            sb.append(bVar.K());
                            sb.append(" ");
                            sb.append(bVar.N());
                            sb.append(" (");
                            sb.append(bVar.L());
                            sb.append(bVar.M());
                            sb.append(")");
                            sb.append("\n");
                        }
                    }
                }
                return sb.toString();
            }
            return b(inputStream);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.ApplicationExitInfo", "parse tombstone throw " + th);
            return null;
        }
    }

    private static String b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (Build.VERSION.SDK_INT >= 26) {
            return Base64.getEncoder().encodeToString(byteArray);
        }
        return null;
    }
}
