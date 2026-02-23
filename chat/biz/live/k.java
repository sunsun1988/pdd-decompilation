package com.xunmeng.pinduoduo.chat.biz.live;

import android.os.Bundle;
import android.view.ViewGroup;
import com.xunmeng.pdd_av_foundation.playcontrol.data.BitStream;
import com.xunmeng.pdd_av_foundation.playcontrol.data.PlayConstant;
import com.xunmeng.pdd_av_foundation.playcontrol.data.b;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public String f9548a;
    public boolean b = false;
    private com.xunmeng.pdd_av_foundation.playcontrol.control.d k;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void g(int i, Bundle bundle);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface b {
        void f(int i, Bundle bundle);
    }

    public void c(ViewGroup viewGroup) {
        if (viewGroup != null && this.k == null) {
            this.k = new com.xunmeng.pdd_av_foundation.playcontrol.control.d(viewGroup.getContext());
            com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
            cVar.c("int32_audio_focus_type", 2);
            this.k.B(1045, cVar);
            this.k.q(1);
            this.k.g(viewGroup);
        }
    }

    public void d() {
        if (this.k != null) {
            BitStream build = new BitStream.Builder().setPlayUrl(this.f9548a).setDefaultStream(true).build();
            ArrayList arrayList = new ArrayList();
            arrayList.add(build);
            b.a P = new b.a().K(0).R(arrayList).O(PlayConstant.BUSINESS_ID.APP_CHAT.value).P(PlayConstant.SUB_BUSINESS_ID.DEFAULT_NONE.value);
            this.b = true;
            this.k.k(P.ak());
        }
    }

    public void e() {
        com.xunmeng.pdd_av_foundation.playcontrol.control.d dVar = this.k;
        if (dVar != null) {
            this.b = true;
            dVar.l();
        }
    }

    public void f() {
        com.xunmeng.pdd_av_foundation.playcontrol.control.d dVar = this.k;
        if (dVar != null) {
            this.b = false;
            dVar.n();
        }
    }

    public void g() {
        com.xunmeng.pdd_av_foundation.playcontrol.control.d dVar = this.k;
        if (dVar != null) {
            this.b = false;
            dVar.o();
            this.k = null;
        }
    }

    public boolean h() {
        com.xunmeng.pdd_av_foundation.playcontrol.control.d dVar = this.k;
        if (dVar != null) {
            return dVar.t();
        }
        return false;
    }

    public void i(final a aVar) {
        com.xunmeng.pdd_av_foundation.playcontrol.control.d dVar;
        if (aVar != null && (dVar = this.k) != null) {
            dVar.a(new IPlayEventListener() { // from class: com.xunmeng.pinduoduo.chat.biz.live.k.1
                @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener
                public void onPlayerEvent(int i, Bundle bundle) {
                    if (i != 1001) {
                        if (i != 1002) {
                            if (i != 1011) {
                                if (i != 1012) {
                                    if (i == 1014) {
                                        aVar.g(BotMessageConstants.LOGIN_CODE_GOODS_CODE, bundle);
                                        return;
                                    }
                                    return;
                                }
                                aVar.g(BotMessageConstants.LOGIN_CODE_FAVORITE, bundle);
                                return;
                            }
                            aVar.g(BotMessageConstants.LOGIN_CODE_COUPON, bundle);
                            return;
                        }
                        aVar.g(1002, bundle);
                        return;
                    }
                    aVar.g(1001, bundle);
                }
            });
        }
    }

    public void j(final b bVar) {
        com.xunmeng.pdd_av_foundation.playcontrol.control.d dVar;
        if (bVar != null && (dVar = this.k) != null) {
            dVar.b(new IPlayErrorListener() { // from class: com.xunmeng.pinduoduo.chat.biz.live.k.2
                @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener
                public void onError(int i, Bundle bundle) {
                    bVar.f(i, bundle);
                }
            });
        }
    }
}
