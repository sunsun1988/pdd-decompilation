package com.xunmeng.pinduoduo.goods.app_goods_video.banner.play;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.an;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import java.lang.ref.WeakReference;
import java.util.Formatter;
import java.util.Locale;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public TextView f15638a;
    public View b;
    public com.xunmeng.pinduoduo.goods.app_goods_video.longish.play.a c;
    an e;
    private ImageView o;
    private TextView p;
    private final Context q;
    private final com.xunmeng.pinduoduo.goods.app_goods_video.banner.play.a r;
    private SeekBar s;
    private final StringBuilder t;
    private final Formatter u;
    public boolean d = false;
    final Runnable f = new a();
    private final SeekBar.OnSeekBarChangeListener v = new SeekBar.OnSeekBarChangeListener() { // from class: com.xunmeng.pinduoduo.goods.app_goods_video.banner.play.g.1
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (!z || g.this.c == null) {
                return;
            }
            long q = (int) ((g.this.c.q() * i) / 1000);
            g.this.c.r(q);
            if (g.this.f15638a != null) {
                l.O(g.this.f15638a, g.this.j(q));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            if (seekBar != null && g.this.b != null) {
                seekBar.setThumb(g.this.b.getResources().getDrawable(R.drawable.pdd_res_0x7f07047c));
            }
            if (g.this.c != null) {
                g.this.c.m();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (seekBar != null && g.this.b != null) {
                seekBar.setThumb(g.this.b.getResources().getDrawable(R.drawable.pdd_res_0x7f07047d));
            }
            if (g.this.c != null) {
                g.this.c.l();
            }
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<g> f15640a;

        @Override // java.lang.Runnable
        public void run() {
            g gVar = this.f15640a.get();
            if (gVar != null && gVar.b != null && gVar.d) {
                gVar.m();
                ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods).postDelayed("MediaBarHolder#ProgressRunnable#run#ProgressViewTask", gVar.f, 1000L);
            }
        }

        private a(g gVar) {
            this.f15640a = new WeakReference<>(gVar);
        }
    }

    private void w() {
        int i;
        ImageView imageView = this.o;
        if (this.r.b) {
            i = R.drawable.pdd_res_0x7f070238;
        } else {
            i = R.drawable.pdd_res_0x7f070237;
        }
        imageView.setImageResource(i);
    }

    public void g() {
        View view = this.b;
        if (view != null && !this.d) {
            this.d = true;
            l.T(view, 0);
            if (com.xunmeng.pinduoduo.goods.app_goods_video.a.b.c()) {
                this.e = ThreadPool.getInstance().postTaskWithView(this.b, ThreadBiz.Goods, "MediaBarHolder#show", this.f);
            } else {
                ThreadPool.getInstance().uiTaskWithView(this.b, ThreadBiz.Goods, "MediaBarHolder#show", this.f);
            }
            w();
        }
    }

    public void h() {
        if (this.b != null && this.d) {
            if (com.xunmeng.pinduoduo.goods.app_goods_video.a.b.c() && this.e != null) {
                ThreadPool.getInstance().removeCallbacksWithView(this.b, this.e);
            } else {
                this.b.removeCallbacks(this.f);
            }
            l.T(this.b, 8);
            this.d = false;
        }
    }

    public void i() {
        if (this.b != null) {
            if (com.xunmeng.pinduoduo.goods.app_goods_video.a.b.c() && this.e != null) {
                ThreadPool.getInstance().removeCallbacksWithView(this.b, this.e);
            } else {
                this.b.removeCallbacks(this.f);
            }
            l.T(this.b, 8);
        }
        this.d = false;
    }

    public String j(long j) {
        long j2 = j / 1000;
        long j3 = j2 % 60;
        long j4 = (j2 / 60) % 60;
        long j5 = j2 / 3600;
        this.t.setLength(0);
        if (j5 > 0) {
            return this.u.format(ImString.getString((int) R.string.app_goods_video_text_duration_time_with_hrs), Long.valueOf(j5), Long.valueOf(j4), Long.valueOf(j3)).toString();
        }
        return this.u.format(ImString.getString((int) R.string.app_goods_video_text_duration_time), Long.valueOf(j4), Long.valueOf(j3)).toString();
    }

    public void l(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        View view = this.b;
        if (view != null && viewGroup == view.getParent()) {
            return;
        }
        k(this.q, viewGroup);
        viewGroup.addView(this.b);
    }

    void m() {
        com.xunmeng.pinduoduo.goods.app_goods_video.longish.play.a aVar = this.c;
        if (aVar == null) {
            return;
        }
        long p = aVar.p();
        long q = this.c.q();
        SeekBar seekBar = this.s;
        if (seekBar != null) {
            int i = 0;
            if (q > 0) {
                i = (int) ((p * 1000) / q);
                seekBar.setProgress(i);
            }
            if (i >= 90 || q - ((i * q) / 100) < 1000) {
                i = 100;
            }
            this.s.setSecondaryProgress(i * 10);
        }
        TextView textView = this.p;
        if (textView != null) {
            l.O(textView, j(q));
        }
        TextView textView2 = this.f15638a;
        if (textView2 != null) {
            l.O(textView2, j(p));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073zs", "0");
        if (aa.a()) {
            return;
        }
        com.xunmeng.pinduoduo.goods.app_goods_video.banner.play.a aVar = this.r;
        aVar.g(!aVar.b);
        w();
    }

    public g(Context context, com.xunmeng.pinduoduo.goods.app_goods_video.banner.play.a aVar) {
        this.q = context;
        this.r = aVar;
        StringBuilder sb = new StringBuilder();
        this.t = sb;
        this.u = new Formatter(sb, Locale.getDefault());
    }

    void k(Context context, ViewGroup viewGroup) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c028b, viewGroup, false);
        this.b = inflate;
        this.o = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090b57);
        this.f15638a = (TextView) this.b.findViewById(R.id.pdd_res_0x7f091939);
        this.p = (TextView) this.b.findViewById(R.id.pdd_res_0x7f091b02);
        SeekBar seekBar = (SeekBar) this.b.findViewById(R.id.pdd_res_0x7f0914b4);
        this.s = seekBar;
        if (seekBar != null) {
            seekBar.setProgress(0);
            this.s.setMax(1000);
            this.s.setOnSeekBarChangeListener(this.v);
        }
        this.o.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.goods.app_goods_video.banner.play.h

            /* renamed from: a  reason: collision with root package name */
            private final g f15641a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15641a.n(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15641a = this;
            }
        });
    }
}
