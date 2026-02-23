package com.xunmeng.pinduoduo.mall.holder.new_star_head;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.transitions.ViewAttrs;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.c.ac;
import com.xunmeng.pinduoduo.mall.entity.aa;
import com.xunmeng.pinduoduo.mall.entity.ai;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17744a;
    private Context d;
    private View e;
    private View f;
    private View g;
    private List<aa.b> h;
    private ImageView[] i;
    private TextView[] j;

    public static c b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup}, null, f17744a, true, 9599);
        if (c.f1422a) {
            return (c) c.b;
        }
        return new c(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0326, viewGroup, false));
    }

    private void k(ImageView imageView, TextView textView, aa.b bVar) {
        if (com.android.efix.d.c(new Object[]{imageView, textView, bVar}, this, f17744a, false, 9601).f1422a || bVar == null) {
            return;
        }
        ai.b b = bVar.b();
        if (b != null && !TextUtils.isEmpty(b.b)) {
            GlideUtils.with(this.d).load(b.b).into(imageView);
        }
        ai.a a2 = bVar.a();
        if (a2 != null) {
            l.O(textView, a2.j());
            try {
                textView.setTextColor(ac.b(a2.l()));
            } catch (Exception e) {
                Logger.e("NewStarHeadVideoVH", e);
            }
        }
    }

    private void l(int i, View view) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), view}, this, f17744a, false, 9603).f1422a) {
            return;
        }
        PhotoBrowserConfig photoBrowserConfig = new PhotoBrowserConfig();
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(this.h);
        while (V.hasNext()) {
            PhotoBrowserItemConfig photoBrowserItemConfig = new PhotoBrowserItemConfig();
            photoBrowserItemConfig.setVideoUrl(((aa.b) V.next()).c());
            arrayList.add(photoBrowserItemConfig);
        }
        photoBrowserConfig.setDataList(arrayList);
        photoBrowserConfig.setDefaultDataIndex(i);
        photoBrowserConfig.setVideoBusinessId("pdd_mall_video");
        photoBrowserConfig.setVideoSubBusinessId("pdd_mall_video");
        photoBrowserConfig.setSceneId("pdd_mall_video");
        photoBrowserConfig.setEnablePagerLoop(false);
        photoBrowserConfig.setEnableVideoAutoPlay(true);
        photoBrowserConfig.setEnableDrag(true);
        ArrayList arrayList2 = new ArrayList();
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        arrayList2.add(new ViewAttrs(i, l.b(iArr, 0), l.b(iArr, 1), view.getMeasuredWidth(), view.getMeasuredHeight()));
        photoBrowserConfig.setViewAttrsList(arrayList2);
        Bundle bundle = new Bundle();
        bundle.putParcelable("photo_browser_config", photoBrowserConfig);
        bundle.putString("activity_style_", String.valueOf(1));
        Uri.Builder buildUpon = r.a("video_container_common.html").buildUpon();
        buildUpon.appendQueryParameter("activity_style_", String.valueOf(1));
        buildUpon.appendQueryParameter("current_index", String.valueOf(i));
        RouterService.getInstance().builder(this.d, buildUpon.build().toString()).A(bundle).r();
    }

    public void c(List<aa.b> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f17744a, false, 9600).f1422a) {
            return;
        }
        if (l.u(list) < 3) {
            l.T(this.itemView, 8);
            return;
        }
        this.h.clear();
        this.h.addAll(list);
        for (int i = 0; i < 3; i++) {
            k(this.i[i], this.j[i], (aa.b) l.y(list, i));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f17744a, false, 9604).f1422a) {
            return;
        }
        if (view.getId() == R.id.pdd_res_0x7f09087f || view.getId() == R.id.pdd_res_0x7f090880 || view.getId() == R.id.pdd_res_0x7f090881) {
            l(p.b((Integer) view.getTag()), view);
            NewEventTrackerUtils.with(this.d).pageElSn(5275707).click().track();
        }
    }

    private c(View view) {
        super(view);
        this.h = new ArrayList();
        this.i = new ImageView[3];
        this.j = new TextView[3];
        this.d = view.getContext();
        this.e = view.findViewById(R.id.pdd_res_0x7f09087f);
        this.f = view.findViewById(R.id.pdd_res_0x7f090880);
        this.g = view.findViewById(R.id.pdd_res_0x7f090881);
        this.i[0] = (ImageView) this.e.findViewById(R.id.pdd_res_0x7f090c6c);
        this.i[1] = (ImageView) this.f.findViewById(R.id.pdd_res_0x7f090c6c);
        this.i[2] = (ImageView) this.g.findViewById(R.id.pdd_res_0x7f090c6c);
        this.j[0] = (TextView) this.e.findViewById(R.id.pdd_res_0x7f091c51);
        this.j[1] = (TextView) this.f.findViewById(R.id.pdd_res_0x7f091c51);
        this.j[2] = (TextView) this.g.findViewById(R.id.pdd_res_0x7f091c51);
        this.e.setTag(0);
        this.e.setOnClickListener(this);
        this.f.setTag(1);
        this.f.setOnClickListener(this);
        this.g.setTag(2);
        this.g.setOnClickListener(this);
    }
}
