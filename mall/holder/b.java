package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public RoundedImageView f17668a;
    private RoundedImageView f;
    private ImageView g;
    private TextView h;
    private View i;
    private View j;
    private Context k;
    private boolean l;
    private boolean m;

    public void b(final int i, final MallCombinationInfo.j jVar, final String str, final JsonElement jsonElement, int i2, int i3) {
        int i4;
        if (jVar == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        layoutParams.width = i3;
        layoutParams.height = i3;
        this.itemView.setLayoutParams(layoutParams);
        if (!TextUtils.isEmpty(jVar.b())) {
            GlideUtils.with(this.k).load(jVar.b()).build().into(this.f);
        }
        View view = this.j;
        int i5 = i2 - 1;
        if (i == i5) {
            i4 = 8;
        } else {
            i4 = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i4);
        if (i == i5) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.g, 8);
            this.h.setVisibility(0);
            this.i.setOnClickListener(new View.OnClickListener(this, i, str, jsonElement) { // from class: com.xunmeng.pinduoduo.mall.holder.c

                /* renamed from: a  reason: collision with root package name */
                private final b f17689a;
                private final int b;
                private final String c;
                private final JsonElement d;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f17689a.e(this.b, this.c, this.d, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17689a = this;
                    this.b = i;
                    this.c = str;
                    this.d = jsonElement;
                }
            });
            if (!this.m) {
                this.m = true;
                NewEventTrackerUtils.with(this.k).pageElSn(1810213).impr().track();
            }
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.g, 0);
            this.h.setVisibility(8);
            this.i.setOnClickListener(new View.OnClickListener(this, i, jVar, jsonElement) { // from class: com.xunmeng.pinduoduo.mall.holder.d

                /* renamed from: a  reason: collision with root package name */
                private final b f17729a;
                private final int b;
                private final MallCombinationInfo.j c;
                private final JsonElement d;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f17729a.d(this.b, this.c, this.d, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17729a = this;
                    this.b = i;
                    this.c = jVar;
                    this.d = jsonElement;
                }
            });
            if (!this.l) {
                this.l = true;
                NewEventTrackerUtils.with(this.k).pageElSn(1810212).append("v_idx", i).impr().track();
            }
        }
        this.i.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.mall.holder.b.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1 || action == 3) {
                        b.this.f17668a.setVisibility(8);
                    }
                } else {
                    b.this.f17668a.setVisibility(0);
                }
                return false;
            }
        });
    }

    public b(Context context, View view) {
        super(view);
        this.l = false;
        this.m = false;
        this.k = context;
        this.f = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090884);
        this.g = (ImageView) view.findViewById(R.id.pdd_res_0x7f090887);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f090888);
        this.f17668a = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090882);
        this.i = view.findViewById(R.id.pdd_res_0x7f090886);
        this.j = view.findViewById(R.id.pdd_res_0x7f090883);
    }

    public void c(int i, String str, JsonElement jsonElement) {
        int i2;
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (ScreenUtil.getDisplayWidth(this.k) < 1080) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        if (i != i2 && jsonElement != null) {
            try {
                jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(jsonElement.toString());
            } catch (JSONException e) {
                Logger.e("MallHeadVideoItemHolder", e);
            }
            com.xunmeng.pinduoduo.router.e.a(this.k, RouterService.getInstance().getForwardProps(str, jSONObject), null);
        }
        jSONObject = null;
        com.xunmeng.pinduoduo.router.e.a(this.k, RouterService.getInstance().getForwardProps(str, jSONObject), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(int i, MallCombinationInfo.j jVar, JsonElement jsonElement, View view) {
        c(i, jVar.a(), jsonElement);
        NewEventTrackerUtils.with(this.k).pageElSn(1810212).append("v_idx", i).click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(int i, String str, JsonElement jsonElement, View view) {
        c(i, str, jsonElement);
        NewEventTrackerUtils.with(this.k).pageElSn(1810213).click().track();
    }
}
