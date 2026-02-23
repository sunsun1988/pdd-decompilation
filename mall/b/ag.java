package com.xunmeng.pinduoduo.mall.b;

import android.widget.RelativeLayout;
import com.xunmeng.pinduoduo.app_mall_video.videoview.MallVideoView;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.mall.b.ac;
import com.xunmeng.pinduoduo.mall.widget.MallCyclePicDisableSlideViewPage;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ag extends ac {
    private final com.xunmeng.pinduoduo.mall.holder.y o;
    private final WeakReference<BaseFragment> p;
    private boolean q;
    private boolean r;
    private RelativeLayout s;

    @Override // com.xunmeng.pinduoduo.mall.b.ac, android.support.v4.view.PagerAdapter
    public int getCount() {
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.b);
        if (u != 0 && u != 1) {
            return 1145;
        }
        return u;
    }

    public void l() {
        RelativeLayout relativeLayout;
        if (this.q) {
            if (!this.r && (relativeLayout = this.s) != null) {
                this.r = true;
                relativeLayout.performClick();
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.mall.holder.y yVar = this.o;
        if (yVar != null && (yVar.f instanceof MallCyclePicDisableSlideViewPage)) {
            ((MallCyclePicDisableSlideViewPage) this.o.f).startLoop(this.p);
        }
    }

    public ag(com.xunmeng.pinduoduo.mall.holder.y yVar, com.xunmeng.pinduoduo.mall.a.i iVar, WeakReference<BaseFragment> weakReference) {
        super(yVar, iVar);
        this.q = false;
        this.r = false;
        this.o = yVar;
        this.p = weakReference;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.mall.b.ac
    public void f(int i, ac.a aVar, boolean z) {
        super.f(i, aVar, z);
        this.s = aVar.f17366a;
        this.q = z;
        if (this.r) {
            if (z) {
                if (this.f17365a != null) {
                    this.f17365a.setHasVideoView(false);
                    this.f17365a.setNeedInitVideo(false);
                }
                RelativeLayout relativeLayout = this.s;
                if (relativeLayout != null) {
                    relativeLayout.performClick();
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.mall.holder.y yVar = this.o;
            if (yVar != null) {
                boolean z2 = yVar.f instanceof MallCyclePicDisableSlideViewPage;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.mall.b.ac
    public void g(MallVideoView mallVideoView, ac.a aVar, int i) {
        mallVideoView.aJ();
        super.g(mallVideoView, aVar, i);
        mallVideoView.setClickable(false);
        mallVideoView.aM();
    }

    @Override // com.xunmeng.pinduoduo.mall.b.ac
    protected int d() {
        return R.layout.pdd_res_0x7f0c030f;
    }
}
