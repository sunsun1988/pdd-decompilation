package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.request.target.Target;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.app_favorite_mall.apm.ArrivalApmViewModel;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavIconTag;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.page_time.f;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public ImageView f7346a;
    public ArrivalApmViewModel b;
    private ImageView e;
    private ImageView f;
    private TextView g;
    private FavoriteMallInfo h;
    private Transformation i;
    private int j;

    public void d(FavoriteMallInfo favoriteMallInfo, int i) {
        if (favoriteMallInfo == null) {
            return;
        }
        this.j = i;
        this.h = favoriteMallInfo;
        if (this.i == null) {
            this.i = new com.xunmeng.pinduoduo.glide.c(this.itemView.getContext(), ScreenUtil.dip2px(2.0f));
        }
        if (!TextUtils.isEmpty(favoriteMallInfo.logo)) {
            GlideUtils.with(NewBaseApplication.c()).load(favoriteMallInfo.logo).fade().transform(this.i).placeHolder(R.drawable.pdd_res_0x7f07020e).error(R.drawable.pdd_res_0x7f07020e).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.b.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    if (b.this.b != null && com.xunmeng.pinduoduo.app_apm_page.apm.a.d(com.xunmeng.pinduoduo.aop_defensor.l.q(b.this.itemView.getContext())) && !com.xunmeng.pinduoduo.app_favorite_mall.f.p.l()) {
                        b.this.b.k();
                    }
                    if (com.xunmeng.pinduoduo.app_favorite_mall.f.p.n() && b.this.b.n()) {
                        com.xunmeng.pinduoduo.util.page_time.f.a(b.this.f7346a, new f.a() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.b.1.1
                            @Override // com.xunmeng.pinduoduo.util.page_time.f.a
                            public void b() {
                                if (b.this.b != null && com.xunmeng.pinduoduo.app_apm_page.apm.a.d(com.xunmeng.pinduoduo.aop_defensor.l.q(b.this.itemView.getContext()))) {
                                    b.this.b.o();
                                }
                            }
                        });
                        return false;
                    }
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    return false;
                }
            }).build().into(this.f7346a);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.e, 8);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(favoriteMallInfo.getTitleIconList());
        if (!arrayList.isEmpty()) {
            FavIconTag favIconTag = (FavIconTag) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, 0);
            String url = favIconTag.getUrl();
            if (!TextUtils.isEmpty(favIconTag.getUrl())) {
                GlideUtils.with(this.itemView.getContext()).load(url).fade().build().into(this.e);
                ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
                double width = favIconTag.getWidth();
                Double.isNaN(width);
                double height = favIconTag.getHeight();
                Double.isNaN(height);
                if (((int) (((width * 1.0d) / height) * 16.0d)) > 62) {
                    layoutParams.width = ScreenUtil.dip2px(62.0f);
                } else {
                    layoutParams.width = ScreenUtil.dip2px(favIconTag.getWidth());
                }
                layoutParams.height = ScreenUtil.dip2px(16.0f);
                this.e.setLayoutParams(layoutParams);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.e, 0);
            }
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.e, 8);
            String publisherTagUrl = favoriteMallInfo.getPublisherTagUrl();
            if (!TextUtils.isEmpty(publisherTagUrl)) {
                GlideUtils.with(this.itemView.getContext()).load(publisherTagUrl).fade().build().into(this.e);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.e, 0);
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.f, 8);
        FavIconTag publisherSpecialIcon = favoriteMallInfo.getPublisherSpecialIcon();
        if (FavoriteMallInfo.publisherSpecialIconIsValid(favoriteMallInfo) && publisherSpecialIcon != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.f, 0);
            GlideUtils.with(this.itemView.getContext()).load(publisherSpecialIcon.getUrl()).into(this.f);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, TextUtils.ellipsize(favoriteMallInfo.getMallName(), this.g.getPaint(), ScreenUtil.dip2px(72.0f), TextUtils.TruncateAt.END).toString());
        this.g.getPaint().setFakeBoldText(true);
    }

    private b(View view, ArrivalApmViewModel arrivalApmViewModel) {
        super(view);
        this.b = arrivalApmViewModel;
        this.f7346a = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b66);
        this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b67);
        this.f = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b68);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f0919f0);
        view.setOnClickListener(this);
    }

    public static b c(LayoutInflater layoutInflater, ViewGroup viewGroup, ArrivalApmViewModel arrivalApmViewModel) {
        return new b(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0231, viewGroup, false), arrivalApmViewModel);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FavoriteMallInfo favoriteMallInfo;
        if (!com.xunmeng.pinduoduo.util.aa.a() && (favoriteMallInfo = this.h) != null) {
            Map<String, String> map = null;
            if (!TextUtils.isEmpty(favoriteMallInfo.getPublisherId())) {
                FavIconTag publisherSpecialIcon = this.h.getPublisherSpecialIcon();
                int i = 0;
                if (publisherSpecialIcon != null) {
                    i = publisherSpecialIcon.getBizType();
                }
                if (i == 3) {
                    if (this.f.getVisibility() == 0) {
                        com.xunmeng.pinduoduo.aop_defensor.l.U(this.f, 8);
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("mall_id", this.h.getPublisherId());
                        jSONObject.put(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, 3);
                        HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.aj.b.i("/api/light/mall/fav/integration/report", null)).params(jSONObject.toString()).callback(new CMTCallback<JsonElement>() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.b.2
                            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                            /* renamed from: b */
                            public void onResponseSuccess(int i2, JsonElement jsonElement) {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u000724H", "0");
                            }

                            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                            public void onFailure(Exception exc) {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u000724J", "0");
                            }

                            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                            public void onResponseError(int i2, HttpError httpError) {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u000724I", "0");
                            }
                        }).build().execute();
                    } catch (JSONException e) {
                        Logger.e("ArrivalOftenItemHolder", e);
                    }
                }
                if (this.b != null) {
                    map = com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).pageElSn(802021).appendSafely("publisher_id", this.h.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.h.getPublisherType())).append("live_show", this.h.getIsOnLive()).append("mall_id", (Object) Long.valueOf(this.h.getMallId())).append("rank_index", this.j).appendSafely("tag_type", (Object) Integer.valueOf(i)).appendSafely("p_rec", (Object) this.h.getPRec()).click().track();
                } else {
                    map = EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(802021).appendSafely("publisher_id", this.h.getPublisherId()).appendSafely("publisher_type", (Object) Integer.valueOf(this.h.getPublisherType())).append("live_show", this.h.getIsOnLive()).append("mall_id", (Object) Long.valueOf(this.h.getMallId())).append("rank_index", this.j).appendSafely("tag_type", (Object) Integer.valueOf(i)).click().track();
                }
            }
            com.xunmeng.pinduoduo.app_favorite_mall.f.y.a(view.getContext(), this.h.getPublisherLink(), map);
        }
    }
}
