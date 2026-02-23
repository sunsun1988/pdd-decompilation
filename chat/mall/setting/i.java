package com.xunmeng.pinduoduo.chat.mall.setting;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.mall.setting.MallSettingResponse;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i extends RecyclerView.ViewHolder implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final Switch f11835a;
    public MallSettingResponse.MallSettingData b;
    private final TextView j;
    private final View k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        e(true);
    }

    private void l(JsonObject jsonObject) {
        if (this.j != null && this.f11835a != null) {
            boolean g = p.g((Boolean) m.b.a(jsonObject).g(j.f11836a).g(k.f11837a).c(false));
            this.f11835a.setClickable(true);
            this.f11835a.setChecked(g);
            this.f11835a.setOnCheckedChangeListener(this);
        }
    }

    private void m(boolean z) {
        String str;
        String str2;
        Switch r0 = this.f11835a;
        if (r0 != null && this.b != null) {
            r0.setClickable(false);
            if (z) {
                List<String> b = a.b(this.b.getStateType());
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(b) >= 3) {
                    str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(b, 1);
                } else {
                    str = "要拒收消息吗";
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(b) >= 3) {
                    str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(b, 2);
                } else {
                    str2 = com.pushsdk.a.d;
                }
                AlertDialogHelper.build(this.itemView.getContext()).showCloseBtn(true).title(str).content(str2).confirm("确定").onConfirm(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.mall.setting.l

                    /* renamed from: a  reason: collision with root package name */
                    private final i f11838a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f11838a.h(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11838a = this;
                    }
                }).cancel().onCancel(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.mall.setting.m

                    /* renamed from: a  reason: collision with root package name */
                    private final i f11839a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f11839a.g(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11839a = this;
                    }
                }).setOnCloseBtnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.mall.setting.n

                    /* renamed from: a  reason: collision with root package name */
                    private final i f11840a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f11840a.f(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f11840a = this;
                    }
                }).cancelable(false).canceledOnTouchOutside(false).showCloseBtn(true).show();
                return;
            }
            e(false);
        }
    }

    public void d(MallSettingResponse.MallSettingData mallSettingData, boolean z) {
        TextView textView;
        this.b = mallSettingData;
        l(mallSettingData.getStateInfo());
        List<String> b = a.b(mallSettingData.getStateType());
        int i = 0;
        if (!b.isEmpty() && (textView = this.j) != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, (CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(b, 0));
        }
        View view = this.k;
        if (view != null) {
            if (z) {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    public void e(final boolean z) {
        if (this.b == null) {
            return;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("chat_type_id", (Number) 1);
        jsonObject.addProperty("conv_uid", this.b.getConvUid());
        jsonObject.addProperty("state_type", Integer.valueOf(this.b.getStateType()));
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("status", Boolean.valueOf(z));
        jsonObject.add("state_info", jsonObject2);
        NetworkWrapV2.c("/api/zaire_biz/conv/update_conv_state_config", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject), com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.f.a(), new NetworkWrapV2.a<JsonObject>(JsonObject.class) { // from class: com.xunmeng.pinduoduo.chat.mall.setting.i.1
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrapV2.a
            /* renamed from: g */
            public void a(NetworkWrapV2.b bVar, JsonObject jsonObject3) {
                if (i.this.f11835a == null) {
                    return;
                }
                if (bVar != null) {
                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_chat_like_network_error));
                    i.this.f11835a.setOnCheckedChangeListener(null);
                    i.this.f11835a.setChecked(!z);
                    i.this.f11835a.setOnCheckedChangeListener(i.this);
                } else if (i.this.b != null) {
                    i.this.b.getStateInfo().addProperty("status", Boolean.valueOf(z));
                }
                i.this.f11835a.setClickable(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        Switch r2 = this.f11835a;
        if (r2 != null) {
            r2.setOnCheckedChangeListener(null);
            this.f11835a.setChecked(false);
            this.f11835a.setOnCheckedChangeListener(this);
            this.f11835a.setClickable(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        Switch r2 = this.f11835a;
        if (r2 != null) {
            r2.setOnCheckedChangeListener(null);
            this.f11835a.setChecked(false);
            this.f11835a.setOnCheckedChangeListener(this);
            this.f11835a.setClickable(true);
        }
    }

    public i(View view) {
        super(view);
        this.f11835a = (Switch) view.findViewById(R.id.pdd_res_0x7f0915f3);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f091bf1);
        this.k = view.findViewById(R.id.pdd_res_0x7f091dc9);
    }

    public static i c(ViewGroup viewGroup) {
        return new i(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0137, viewGroup, false));
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        m(z);
        EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(7812655).click().track();
    }
}
