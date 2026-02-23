package com.xunmeng.pinduoduo.app_mall_video.a;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_mall_video.view.slidemediaview.ProgressView;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.text.SimpleDateFormat;
import java.util.Date;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends com.xunmeng.pinduoduo.app_mall_video.a.a {
    private Drawable A;
    public TextView o;
    public TextView p;
    public a q;
    long r;
    private View y;
    private final SeekBar.OnSeekBarChangeListener z;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a();

        void b();
    }

    public static String x(long j) {
        return new SimpleDateFormat("mm:ss").format(new Date(j));
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.a.a
    void n(Context context) {
        this.b = new ProgressView(context);
        this.c = (SeekBar) this.b.findViewById(R.id.pdd_res_0x7f0914b4);
        this.o = (TextView) this.b.findViewById(R.id.pdd_res_0x7f091c08);
        this.p = (TextView) this.b.findViewById(R.id.pdd_res_0x7f091804);
        this.y = this.b.findViewById(R.id.pdd_res_0x7f091566);
        if (this.c != null) {
            this.c.setProgress(0);
            this.c.setMax(1000);
            this.c.setEnabled(false);
            this.c.setPadding(0, 0, 0, 0);
            this.c.setOnSeekBarChangeListener(this.z);
            this.c.setThumb(null);
        }
        l.T(this.b, 0);
        this.A = this.b.getResources().getDrawable(R.drawable.pdd_res_0x7f07048b);
    }

    public void s() {
        View view = this.y;
        if (view != null) {
            view.setBackgroundColor(-16777216);
        }
    }

    public void u(boolean z) {
        if (this.c != null) {
            v(this.c, z);
            this.c.setSelected(z);
        }
    }

    public void v(SeekBar seekBar, boolean z) {
        Drawable drawable;
        if (seekBar == null) {
            return;
        }
        this.c.setSelected(z);
        if (z) {
            drawable = this.b.getResources().getDrawable(R.drawable.pdd_res_0x7f070489);
        } else {
            drawable = this.b.getResources().getDrawable(R.drawable.pdd_res_0x7f07048b);
        }
        Rect bounds = this.A.getBounds();
        this.A = drawable;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int i = ((bounds.left + bounds.right) - intrinsicWidth) / 2;
        int i2 = ((bounds.top + bounds.bottom) - intrinsicHeight) / 2;
        drawable.setBounds(new Rect(i, i2, intrinsicWidth + i, intrinsicHeight + i2));
        seekBar.setThumb(drawable);
        seekBar.setSelected(z);
        seekBar.requestLayout();
    }

    public c(Context context) {
        super(context);
        this.r = 0L;
        this.z = new SeekBar.OnSeekBarChangeListener() { // from class: com.xunmeng.pinduoduo.app_mall_video.a.c.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (!z || c.this.d == null) {
                    return;
                }
                long duration = c.this.d.getDuration();
                long j = (i * duration) / 1000;
                c.this.d.c((int) j);
                l.O(c.this.o, c.x(duration));
                l.O(c.this.p, c.x(j));
                if (seekBar != null && c.this.b != null) {
                    seekBar.setThumb(c.this.b.getResources().getDrawable(R.drawable.pdd_res_0x7f070489));
                }
                if (j > c.this.r) {
                    EventTrackSafetyUtils.with(c.this.f7583a).pageElSn(4251120).rightSlide().track();
                } else {
                    EventTrackSafetyUtils.with(c.this.f7583a).pageElSn(4251120).leftSlide().track();
                }
                c.this.r = j;
                if (i == 100) {
                    c.this.r = 0L;
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                if (c.this.q != null) {
                    c.this.q.a();
                }
                if (seekBar != null && c.this.b != null) {
                    seekBar.setSelected(true);
                    c.this.v(seekBar, true);
                    ThreadPool.getInstance().removeUiTask(c.this.f);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (c.this.q != null) {
                    c.this.q.b();
                }
                ThreadPool.getInstance().uiTask(ThreadBiz.Mall, "NoteVideoController#onStopTrackingTouch", c.this.f);
            }
        };
    }

    public void t(a aVar) {
        this.q = aVar;
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.a.a, com.xunmeng.pinduoduo.app_mall_video.e.d
    public void g() {
        super.g();
    }

    public SeekBar w() {
        return this.c;
    }
}
