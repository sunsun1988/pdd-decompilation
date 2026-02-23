package com.xunmeng.pinduoduo.effect.effect_ui.filter.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.xunmeng.effect_core_api.foundation.d;
import com.xunmeng.effect_core_api.foundation.o;
import com.xunmeng.pdd_av_foundation.gift_player_core.b.b;
import com.xunmeng.pdd_av_foundation.gift_player_core.config.b;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.effect.effect_ui.filter.m;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GiftEffectViewContainer extends FrameLayout {
    private final String g;
    private boolean h;
    private b i;
    private com.xunmeng.pdd_av_foundation.gift_player_core.config.b j;

    public GiftEffectViewContainer(Context context, AttributeSet attributeSet, m mVar) {
        this(context, attributeSet, 0, mVar);
    }

    public void a() {
        b bVar = this.i;
        if (bVar != null) {
            bVar.y(null);
            this.i.x(this);
            this.i.s();
            this.i = null;
        }
    }

    public GiftEffectViewContainer(Context context, AttributeSet attributeSet, int i, m mVar) {
        super(context, attributeSet, i);
        this.g = com.xunmeng.pinduoduo.effect.effect_ui.font.utils.b.a("GiftEffectViewContainer" + l.q(this));
        this.h = com.xunmeng.pinduoduo.effect.effect_ui.font.utils.a.b();
        k(context, attributeSet, mVar);
    }

    private void k(Context context, AttributeSet attributeSet, m mVar) {
        int i;
        o LOG = d.a().LOG();
        String str = this.g;
        LOG.e(str, "init() called with: context = [" + context + "], attrs = [" + attributeSet + "], filter = [" + mVar + "]");
        if (this.i == null) {
            b.a i2 = com.xunmeng.pdd_av_foundation.gift_player_core.config.b.i();
            if (this.h) {
                i = 2;
            } else {
                i = 1;
            }
            com.xunmeng.pdd_av_foundation.gift_player_core.config.b n = i2.k(i).j(1).i(mVar).h(false).l(true).n();
            this.j = n;
            this.i = com.xunmeng.pdd_av_foundation.gift_player_core.b.a.n(context, n);
        }
        d();
    }

    public void b(String str) {
        d.a().LOG().e(this.g, "start() called");
        com.xunmeng.pdd_av_foundation.gift_player_core.b.b bVar = this.i;
        if (bVar != null) {
            bVar.o(str);
        }
    }

    public void c() {
        d.a().LOG().e(this.g, "pause() called");
        com.xunmeng.pdd_av_foundation.gift_player_core.b.b bVar = this.i;
        if (bVar != null) {
            bVar.q();
        }
    }

    public void d() {
        d.a().LOG().e(this.g, "addView() called");
        com.xunmeng.pdd_av_foundation.gift_player_core.b.b bVar = this.i;
        if (bVar != null) {
            bVar.w(this);
        }
    }

    public void e() {
        d.a().LOG().e(this.g, "clear() called");
        com.xunmeng.pdd_av_foundation.gift_player_core.b.b bVar = this.i;
        if (bVar != null) {
            bVar.r();
            this.i.B();
        }
    }

    public void f() {
        d.a().LOG().e(this.g, com.pushsdk.a.c);
        com.xunmeng.pdd_av_foundation.gift_player_core.b.b bVar = this.i;
        if (bVar != null) {
            bVar.s();
        }
    }

    public void setGiftPlayerBizId(String str) {
        o LOG = d.a().LOG();
        String str2 = this.g;
        Object[] objArr = new Object[2];
        boolean z = false;
        objArr[0] = str;
        if (this.j == null) {
            z = true;
        }
        objArr[1] = Boolean.valueOf(z);
        LOG.f(str2, "setGiftPlayerBizId:%s， giftPlayerConfig isNull = %s", objArr);
        if (this.j != null && !TextUtils.isEmpty(str)) {
            this.j.h(str);
        }
    }

    public void setOnPlayerStateListener(com.xunmeng.pdd_av_foundation.gift_player_core.c.a aVar) {
        o LOG = d.a().LOG();
        String str = this.g;
        LOG.e(str, "setOnPlayerStateListener() called with: OnPlayerStateListener = [" + aVar + "]");
        com.xunmeng.pdd_av_foundation.gift_player_core.b.b bVar = this.i;
        if (bVar != null) {
            bVar.y(aVar);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        o LOG = d.a().LOG();
        String str = this.g;
        LOG.e(str, "setVisibility() called with: visibility = [" + i + "]");
        com.xunmeng.pdd_av_foundation.gift_player_core.b.b bVar = this.i;
        if (bVar != null) {
            bVar.v(i);
        }
    }
}
