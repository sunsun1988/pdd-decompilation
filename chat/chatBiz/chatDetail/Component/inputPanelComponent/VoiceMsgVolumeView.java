package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class VoiceMsgVolumeView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private boolean f9803a;
    private View b;
    private View c;
    private View d;
    private View e;
    private View f;
    private View g;
    private View h;

    private void setLevel(int i) {
        if (this.f9803a) {
            if (i <= 0) {
                this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            } else if (i == 1) {
                this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            } else if (i == 2) {
                this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            } else if (i == 3) {
                this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            } else if (i == 4) {
                this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            } else if (i == 5) {
                this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            } else if (i == 6) {
                this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
                this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            } else {
                this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
                this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            }
        } else if (i <= 0) {
            this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
        } else if (i == 1) {
            this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
        } else if (i == 2) {
            this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
        } else if (i == 3) {
            this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
        } else if (i == 4) {
            this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
        } else if (i == 5) {
            this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
            this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
        } else if (i == 6) {
            this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070124);
        } else {
            this.b.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.c.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.d.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.e.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.g.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
            this.h.setBackgroundResource(R.drawable.pdd_res_0x7f070125);
        }
    }

    public void setVolume(int i) {
        if (i < 33) {
            setLevel(0);
        } else if (i < 38) {
            setLevel(1);
        } else if (i < 43) {
            setLevel(2);
        } else if (i < 48) {
            setLevel(3);
        } else if (i < 53) {
            setLevel(4);
        } else if (i < 58) {
            setLevel(5);
        } else if (i < 63) {
            setLevel(6);
        } else {
            setLevel(7);
        }
    }

    public VoiceMsgVolumeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        i(context);
    }

    private void i(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0168, (ViewGroup) this, true);
        this.b = inflate.findViewById(R.id.pdd_res_0x7f091e4f);
        this.c = inflate.findViewById(R.id.pdd_res_0x7f091e50);
        this.d = inflate.findViewById(R.id.pdd_res_0x7f091e51);
        this.e = inflate.findViewById(R.id.pdd_res_0x7f091e52);
        this.f = inflate.findViewById(R.id.pdd_res_0x7f091e53);
        this.g = inflate.findViewById(R.id.pdd_res_0x7f091e54);
        this.h = inflate.findViewById(R.id.pdd_res_0x7f091e55);
    }

    public void setLeftDirection(boolean z) {
        this.f9803a = z;
    }
}
