package com.xunmeng.pinduoduo.pisces.a;

import android.graphics.BitmapFactory;
import android.support.v4.view.PagerAdapter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bumptech.glide.request.target.Target;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.pisces.entity.MediaEntity;
import com.xunmeng.pinduoduo.widget.PhotoFixView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import uk.co.senab.photoview.d;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends PagerAdapter implements d.f {

    /* renamed from: a  reason: collision with root package name */
    public View f19260a;
    private q g;
    private List<MediaEntity> f = new ArrayList();
    private HashMap<Integer, q> h = new HashMap<>();
    private int i = -1;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        public void a(View view, MediaEntity mediaEntity) {
            PhotoFixView photoFixView = (PhotoFixView) view.findViewById(R.id.pdd_res_0x7f090b9f);
            String path = mediaEntity.getPath();
            BitmapFactory.Options p = com.xunmeng.pinduoduo.sensitive_api.c.p(path, ScreenUtil.getDisplayWidth(), ScreenUtil.getDisplayHeight());
            if (p == null) {
                PLog.logI("ImagePreviewPagerAdapter", "ImagePreviewHolder bindView options is null iamgePath is " + path, "0");
                return;
            }
            int i = p.outWidth / p.inSampleSize;
            int i2 = p.outHeight / p.inSampleSize;
            if (i < 1) {
                i = 1;
            }
            if (i2 < 1) {
                i2 = 1;
            }
            final LoadingViewHolder loadingViewHolder = new LoadingViewHolder();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074nT\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
            loadingViewHolder.showLoading(view);
            com.xunmeng.pinduoduo.social.common.util.e.b(view.getContext()).load(path).override(i, i2).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.pisces.a.d.a.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074nS", "0");
                    loadingViewHolder.hideLoading();
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    loadingViewHolder.hideLoading();
                    return false;
                }
            }).error(R.drawable.pdd_res_0x7f070570).into(photoFixView);
        }
    }

    public q b(int i) {
        return (q) com.xunmeng.pinduoduo.aop_defensor.l.L(this.h, Integer.valueOf(i));
    }

    public void c() {
        Collection<q> values = this.h.values();
        if (values.isEmpty()) {
            return;
        }
        for (q qVar : values) {
            if (qVar != null) {
                qVar.c();
            }
        }
    }

    public void d() {
        Collection<q> values = this.h.values();
        if (values.isEmpty()) {
            return;
        }
        for (q qVar : values) {
            if (qVar != null) {
                qVar.d();
            }
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        q qVar;
        PLog.logI("ImagePreviewPagerAdapter", "destroyItem position is " + i, "0");
        if ((obj instanceof View) && (qVar = (q) com.xunmeng.pinduoduo.aop_defensor.l.L(this.h, Integer.valueOf(i))) != null) {
            qVar.d();
            this.h.remove(Integer.valueOf(i));
        }
        viewGroup.removeView((View) obj);
    }

    public void e(List<MediaEntity> list) {
        if (list != null && !list.isEmpty()) {
            this.f.clear();
            this.f.addAll(list);
            notifyDataSetChanged();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074nU", "0");
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.f);
    }

    @Override // android.support.v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        View view;
        MediaEntity mediaEntity = (MediaEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, i);
        if (mediaEntity.isVideo()) {
            q qVar = new q(viewGroup, mediaEntity);
            this.g = qVar;
            view = qVar.b;
            com.xunmeng.pinduoduo.aop_defensor.l.K(this.h, Integer.valueOf(i), this.g);
            if (i == this.i) {
                this.i = -1;
                this.g.e();
            }
        } else {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c040b, viewGroup, false);
            new a().a(inflate, mediaEntity);
            view = inflate;
        }
        viewGroup.addView(view);
        return view;
    }

    @Override // android.support.v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }

    @Override // android.support.v4.view.PagerAdapter
    public void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        super.setPrimaryItem(viewGroup, i, obj);
        if (obj instanceof View) {
            this.f19260a = (View) obj;
        }
    }

    @Override // uk.co.senab.photoview.d.f
    public void onViewTap(View view, float f, float f2) {
    }
}
