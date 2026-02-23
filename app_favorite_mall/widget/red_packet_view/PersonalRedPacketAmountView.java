package com.xunmeng.pinduoduo.app_favorite_mall.widget.red_packet_view;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.r;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PersonalRedPacketAmountView extends ConstraintLayout {
    private Animation A;
    private int B;
    private boolean C;
    private com.xunmeng.android_ui.transforms.d D;
    private Context u;
    private View v;
    private TextView w;
    private ViewSwitcher x;
    private List<r> y;
    private Animation z;

    public PersonalRedPacketAmountView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    private void E() {
        View inflate = LayoutInflater.from(this.u).inflate(R.layout.pdd_res_0x7f0c023a, this);
        this.v = inflate;
        this.w = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09133d);
        this.x = (ViewSwitcher) this.v.findViewById(R.id.pdd_res_0x7f091349);
        this.z = AnimationUtils.loadAnimation(this.u, R.anim.pdd_res_0x7f010044);
        this.A = AnimationUtils.loadAnimation(this.u, R.anim.pdd_res_0x7f010045);
        this.x.setInAnimation(this.z);
        this.x.setOutAnimation(this.A);
        this.x.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.widget.red_packet_view.PersonalRedPacketAmountView.1
            @Override // android.widget.ViewSwitcher.ViewFactory
            public View makeView() {
                return LayoutInflater.from(PersonalRedPacketAmountView.this.u).inflate(R.layout.pdd_res_0x7f0c0245, (ViewGroup) PersonalRedPacketAmountView.this.x, false);
            }
        });
    }

    private void F(r rVar, ImageView imageView, TextView textView) {
        GlideUtils.with(this.u).load(rVar.a()).build().imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).transform(this.D).into(imageView);
        String b = rVar.b();
        String format = ImString.format(R.string.app_favorite_mall_grab_red_packet, SourceReFormat.regularReFormatPrice(rVar.c()));
        int displayWidth = (int) ((ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(130.0f)) - textView.getPaint().measureText(String.valueOf(this.w.getText())));
        textView.getLayoutParams().width = displayWidth;
        l.O(textView, e.a(b + format, textView, displayWidth, l.m(format)));
    }

    private void getSwitcherView() {
        if (l.u(this.y) == 0) {
            this.x.setVisibility(8);
            return;
        }
        this.x.setVisibility(0);
        View nextView = this.x.getNextView();
        ImageView imageView = (ImageView) nextView.findViewById(R.id.pdd_res_0x7f0902fd);
        TextView textView = (TextView) nextView.findViewById(R.id.pdd_res_0x7f091345);
        if (this.B >= l.u(this.y)) {
            this.B = 0;
        }
        F((r) l.y(this.y, this.B), imageView, textView);
        this.x.showNext();
    }

    public boolean q() {
        if (l.u(this.y) > 1) {
            return true;
        }
        return false;
    }

    public void r() {
        int i = this.B + 1;
        this.B = i;
        if (i >= l.u(this.y)) {
            this.B = 0;
        }
        getSwitcherView();
    }

    public PersonalRedPacketAmountView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.y = new ArrayList();
        this.B = 0;
        this.C = false;
        this.u = context;
        this.D = new com.xunmeng.android_ui.transforms.d(context, 0.0f);
        E();
    }

    public void n(String str, List<r> list, Runnable runnable) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(runnable);
        this.B = 0;
        if (l.u(this.y) > 7) {
            this.y.clear();
            this.y.addAll(list.subList(0, 7));
        } else {
            this.y.clear();
            this.y.addAll(list);
        }
        PLog.logI("PersonalRedPacketAmountView", String.valueOf(runnable), "0");
        this.C = true;
        if (l.u(this.y) > 0) {
            TextView textView = this.w;
            l.O(textView, str + ",");
        } else {
            l.O(this.w, str);
        }
        getSwitcherView();
        if (l.u(this.y) > 1) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).postDelayed("PersonalRedPacketAmountView#red_packet_view.bindFooterData", runnable, 3000L);
        }
    }

    public void o(Runnable runnable) {
        PLog.logI("PersonalRedPacketAmountView remove runnable", String.valueOf(runnable), "0");
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(runnable);
    }

    public void p(Runnable runnable) {
        PLog.logI("PersonalRedPacketAmountView attache runnable", String.valueOf(runnable), "0");
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(runnable);
        if (l.u(this.y) > 1) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).postDelayed("PersonalRedPacketAmountView#red_packet_view.attacheHolder", runnable, 3000L);
        }
    }
}
