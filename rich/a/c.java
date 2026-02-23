package com.xunmeng.pinduoduo.rich.a;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends RecyclerView.ViewHolder {
    private final ImageView d;

    public static c a(ViewGroup viewGroup) {
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c045e, viewGroup, false));
    }

    public void b() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074FY", "0");
        if (this.d.getAnimation() != null) {
            this.d.getAnimation().cancel();
        }
        this.d.startAnimation(AnimationUtils.loadAnimation(this.itemView.getContext(), R.anim.pdd_res_0x7f01002c));
    }

    public void c() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074FZ", "0");
        if (this.d.getAnimation() != null) {
            this.d.getAnimation().cancel();
        }
    }

    public c(View view) {
        super(view);
        this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b19);
        l.O((TextView) view.findViewById(R.id.tv_content), ImString.get(R.string.app_rich_emotion_loading_text));
        b();
    }
}
