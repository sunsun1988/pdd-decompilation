package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ay extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    protected LayoutInflater f17387a;
    public int b;
    private List<IconTag> e = new ArrayList();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    class a extends RecyclerView.ViewHolder {
        private final int c;
        private ImageView d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(View view) {
            super(view);
            this.c = ScreenUtil.dip2px(4.0f);
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f09268c);
        }

        public void b(IconTag iconTag) {
            if (iconTag != null && iconTag.getUrl() != null) {
                ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
                layoutParams.width = ScreenUtil.dip2px((iconTag.getWidth() * 15.0f) / iconTag.getHeight());
                ay ayVar = ay.this;
                int i = (ayVar.b - layoutParams.width) - this.c;
                ayVar.b = i;
                if (i < 0) {
                    return;
                }
                this.d.setLeft(0);
                this.d.setRight(0);
                this.d.setLayoutParams(layoutParams);
                GlideUtils.with(this.d.getContext()).load(iconTag.getUrl()).diskCacheStrategy(DiskCacheStrategy.SOURCE).build().into(this.d);
                return;
            }
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007tN", "0");
        }
    }

    public void c(List<IconTag> list) {
        this.e.clear();
        if (list != null) {
            this.e.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.e);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ((a) viewHolder).b((IconTag) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, i));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(this.f17387a.inflate(R.layout.pdd_res_0x7f0c0315, viewGroup, false));
    }

    public ay(Context context) {
        this.f17387a = LayoutInflater.from(context);
    }

    public void d(int i) {
        this.b = i;
    }
}
