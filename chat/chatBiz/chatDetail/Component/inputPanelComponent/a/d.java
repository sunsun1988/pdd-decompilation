package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a;

import android.media.AudioTrack;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private final int e;
    private final int f;
    private final int g;
    private AudioTrack h;

    private int i() {
        return AudioTrack.getMinBufferSize(this.e, this.f, this.g);
    }

    private static void j(Exception exc) {
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "errorStack", Log.getStackTraceString(exc));
        com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30007")).d(25).g(hashMap).l();
    }

    public void b() {
        AudioTrack audioTrack = this.h;
        if (audioTrack != null) {
            audioTrack.flush();
        }
    }

    public void c() {
        AudioTrack audioTrack = this.h;
        if (audioTrack != null) {
            audioTrack.flush();
            this.h.stop();
            this.h.release();
            this.h = null;
        }
    }

    public void d(byte[] bArr, int i, int i2) {
        if (bArr != null && bArr.length != 0) {
            try {
                this.h.write(bArr, i, i2);
            } catch (Exception e) {
                j(e);
                PLog.logI("ChatAudioTrack", "AudioTrack Exception : " + e.toString(), "0");
            }
        }
    }

    public d(int i, int i2, int i3) {
        this.e = i;
        this.f = i2;
        this.g = i3;
    }

    public void a(boolean z) {
        int i = i();
        if (z) {
            this.h = new AudioTrack(0, this.e, this.f, this.g, i, 1);
        } else {
            this.h = new AudioTrack(3, this.e, this.f, this.g, i, 1);
        }
        this.h.play();
    }
}
