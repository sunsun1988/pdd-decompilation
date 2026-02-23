package com.xunmeng.pinduoduo.goods.app_goods_video.longish.play;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.playcontrol.control.IPlayController;
import com.xunmeng.pdd_av_foundation.playcontrol.data.BitStream;
import com.xunmeng.pdd_av_foundation.playcontrol.data.b;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.i;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static WeakReference<a> y;
    private com.xunmeng.pdd_av_foundation.playcontrol.data.b A;
    private String B;

    /* renamed from: a  reason: collision with root package name */
    public boolean f15643a;
    public boolean b;
    public boolean c;
    public int d = -1;
    public int e = 1;
    private final IPlayController z;

    public void j(boolean z) {
        if (z) {
            this.z.q(1);
        } else {
            this.z.r(1);
        }
    }

    public static a u() {
        a aVar;
        WeakReference<a> weakReference = y;
        if (weakReference != null) {
            aVar = weakReference.get();
        } else {
            aVar = null;
        }
        y = null;
        return aVar;
    }

    public static void v(a aVar) {
        y = new WeakReference<>(aVar);
    }

    public void f(ViewGroup viewGroup) {
        if (viewGroup == null) {
            Logger.logE("GoodsDetail.GoodsVideoController", this.B + "initPlayModel, viewGroup is null", "0");
            return;
        }
        this.z.g(viewGroup);
    }

    public void g(String str, int i, int i2, String str2, String str3) {
        this.B = str2 + "#" + str3;
        if (str != null && i != 0 && i2 != 0) {
            BitStream build = new BitStream.Builder().setPlayUrl(str).setDefaultStream(true).setWidth(i).setHeight(i2).build();
            ArrayList arrayList = new ArrayList();
            arrayList.add(build);
            this.A = new b.a().K(1).R(arrayList).O(str2).P(str3).ak();
            this.z.r(0);
            this.z.B(1054, new com.xunmeng.pdd_av_foundation.playcontrol.data.c().a("bool_auto_snap_shot_when_pause", true));
            if (this.d >= 0) {
                this.z.B(1067, new com.xunmeng.pdd_av_foundation.playcontrol.data.c().c("int32_set_audio_focus_priority", this.d + 1));
                return;
            }
            return;
        }
        Logger.logE("GoodsDetail.GoodsVideoController", this.B + "_initPlayModel, playUrl = " + str + ", width = " + i + ", height = " + i2, "0");
    }

    public void h(IPlayEventListener iPlayEventListener) {
        this.z.a(iPlayEventListener);
    }

    public void i(IPlayErrorListener iPlayErrorListener) {
        this.z.b(iPlayErrorListener);
    }

    public void k() {
        com.xunmeng.pdd_av_foundation.playcontrol.data.b bVar = this.A;
        if (bVar != null) {
            this.z.k(bVar);
            return;
        }
        Logger.logE("GoodsDetail.GoodsVideoController", this.B + "_mPlayModel is null", "0");
    }

    public void l() {
        this.z.l();
    }

    public void m() {
        this.z.m();
    }

    public void n() {
        this.z.n();
    }

    public void o() {
        this.z.o();
    }

    public long p() {
        return this.z.w();
    }

    public long q() {
        return this.z.y();
    }

    public void r(long j) {
        this.z.p(j);
    }

    public int s() {
        return this.z.C(BotMessageConstants.LOGIN_CODE_GOODS_CODE).d("int32_get_video_width");
    }

    public int t() {
        return this.z.C(1014).d("int32_get_video_height");
    }

    public a(Context context, String str) {
        this.z = new com.xunmeng.pdd_av_foundation.playcontrol.control.d(context);
    }

    public static String w(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith("https")) {
                str = "http" + i.a(str, 5);
            }
            String configuration = Configuration.getInstance().getConfiguration("video.video_suffix", ".f30.mp4");
            if (!TextUtils.isEmpty(configuration)) {
                return str + configuration;
            }
            return str;
        }
        return str;
    }

    public static String x(String str) {
        if (com.xunmeng.pinduoduo.goods.app_goods_video.a.b.e() && !TextUtils.isEmpty(str) && str.startsWith("https")) {
            return "http" + i.a(str, 5);
        }
        return str;
    }
}
