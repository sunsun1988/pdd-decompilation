package com.xunmeng.pinduoduo.timeline.share;

import android.content.Context;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.v;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.util.MarmotErrorEvent;
import com.xunmeng.pinduoduo.social.common.util.bn;
import com.xunmeng.pinduoduo.timeline.extension.utils.ExtensionMeasureUtils;
import com.xunmeng.pinduoduo.timeline.share.a.b;
import com.xunmeng.pinduoduo.timeline.share.c.aa;
import com.xunmeng.pinduoduo.timeline.share.c.ac;
import com.xunmeng.pinduoduo.timeline.share.c.o;
import com.xunmeng.pinduoduo.timeline.share.c.q;
import com.xunmeng.pinduoduo.timeline.share.c.s;
import com.xunmeng.pinduoduo.timeline.share.c.u;
import com.xunmeng.pinduoduo.timeline.share.c.w;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.widget.c implements View.OnClickListener, b.a {
    private static final int k = ScreenUtil.dip2px(100.0f);
    private JSONObject A;
    private JSONObject B;
    private EditText e;
    private ImageView g;
    private TextView h;
    private final Context i;
    private TextView j;
    private TextView l;
    private IconView m;
    private TextView n;
    private View o;
    private TextView p;
    private TextView q;
    private ImageView r;
    private RecyclerView s;
    private RecyclerView t;
    private View u;
    private com.xunmeng.pinduoduo.timeline.share.c.a v;
    private JSONObject w;
    private com.xunmeng.pinduoduo.social.common.interfaces.c<JSONObject> x;
    private List<User> y;
    private String z;

    private void F() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = this.B;
        if (jSONObject != null) {
            z = jSONObject.optBoolean("show_quick_replies");
            JSONArray optJSONArray = this.B.optJSONArray("reply_text_list");
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    arrayList.add(optJSONArray.optString(i));
                }
            }
        } else {
            z = false;
        }
        if (z && !com.xunmeng.pinduoduo.social.common.util.a.c(arrayList)) {
            this.t.setVisibility(0);
            this.t.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            com.xunmeng.pinduoduo.timeline.share.a.b bVar = new com.xunmeng.pinduoduo.timeline.share.a.b(getContext(), this);
            this.t.setAdapter(bVar);
            bVar.a(arrayList);
            return;
        }
        this.t.setVisibility(8);
    }

    private String G() {
        return com.xunmeng.pinduoduo.aop_defensor.l.l(this.e.getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(com.xunmeng.pinduoduo.social.common.interfaces.c cVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BotMessageConstants.SHARE_RESULT, 2);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        cVar.a(jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.timeline.share.a.b.a
    public void a(String str) {
        int selectionStart = this.e.getSelectionStart();
        Editable editableText = this.e.getEditableText();
        if (selectionStart >= 0 && selectionStart < editableText.length()) {
            editableText.insert(selectionStart, str);
        } else {
            editableText.append((CharSequence) str);
        }
    }

    public void b(Context context) {
        if (context == null) {
            return;
        }
        if (getWindow() != null) {
            getWindow().setSoftInputMode(18);
            getWindow().setGravity(17);
        }
        setContentView(R.layout.pdd_res_0x7f0c0636);
        View findViewById = findViewById(R.id.pdd_res_0x7f090dfb);
        this.u = findViewById;
        findViewById.getLayoutParams().width = ScreenUtil.getDialogWidth();
        setCanceledOnTouchOutside(true);
        TextView textView = (TextView) findViewById(R.id.tv_title);
        this.n = textView;
        TextPaint paint = textView.getPaint();
        if (paint != null) {
            paint.setFakeBoldText(true);
        }
        TextView textView2 = (TextView) findViewById(R.id.pdd_res_0x7f091783);
        this.l = textView2;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.get(R.string.app_timeline_share_cancel));
        this.m = (IconView) findViewById(R.id.pdd_res_0x7f090032);
        TextView textView3 = (TextView) findViewById(R.id.pdd_res_0x7f0919f1);
        this.j = textView3;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, ImString.get(R.string.app_timeline_share_ok_v2));
        EditText editText = (EditText) findViewById(R.id.pdd_res_0x7f090622);
        this.e = editText;
        editText.setHint(ImString.get(R.string.app_timeline_share_chat_hint));
        this.e.setOnClickListener(this);
        this.g = (ImageView) findViewById(R.id.pdd_res_0x7f090034);
        this.h = (TextView) findViewById(R.id.pdd_res_0x7f091811);
        this.p = (TextView) findViewById(R.id.pdd_res_0x7f0919bc);
        this.q = (TextView) findViewById(R.id.pdd_res_0x7f0918df);
        this.r = (ImageView) findViewById(R.id.pdd_res_0x7f0909c6);
        this.o = findViewById(R.id.pdd_res_0x7f090f69);
        this.s = (RecyclerView) findViewById(R.id.pdd_res_0x7f09144f);
        this.t = (RecyclerView) findViewById(R.id.pdd_res_0x7f091481);
        View findViewById2 = findViewById(R.id.pdd_res_0x7f090e2a);
        this.l.setOnClickListener(this);
        this.m.setOnClickListener(this);
        this.j.setOnClickListener(this);
        EventTrackSafetyUtils.with(getContext()).pageElSn(2512468).impr().track();
        com.xunmeng.pinduoduo.social.common.util.l.b(getWindow(), new WeakReference(findViewById2), new WeakReference(this.u));
        this.v.d(findViewById2);
    }

    public a(Context context, List<User> list, JSONObject jSONObject, com.xunmeng.pinduoduo.social.common.interfaces.c<JSONObject> cVar) {
        super(context, R.style.pdd_res_0x7f110267);
        JSONObject jSONObject2;
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.BaseDialog");
        this.z = StringUtil.get32UUID();
        this.i = context;
        this.x = cVar;
        this.y = list;
        if (jSONObject != null) {
            this.w = jSONObject.optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
            int optInt = jSONObject.optInt("type");
            JSONObject optJSONObject = jSONObject.optJSONObject("extra_info");
            this.A = optJSONObject;
            if (optJSONObject != null) {
                jSONObject2 = optJSONObject.optJSONObject("quick_replies_info");
            } else {
                jSONObject2 = null;
            }
            this.B = jSONObject2;
            com.xunmeng.pinduoduo.timeline.share.c.a E = E(optInt);
            this.v = E;
            E.b = this.z;
            C(optInt);
        }
        b(context);
        if (list != null) {
            CollectionUtils.removeNull(list);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                c(list);
            }
        }
        F();
    }

    private void C(int i) {
        if (com.xunmeng.pinduoduo.timeline.share.e.a.f(i)) {
            String a2 = bn.a(getContext());
            if (D(a2)) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", String.valueOf(i));
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_sn", String.valueOf(a2));
                com.xunmeng.pinduoduo.social.common.q.b.b.a(MarmotErrorEvent.MOMENTS_INVALID_SHARE, hashMap);
            }
        }
    }

    private boolean D(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArr = {"85934", "68248", "29561", "29446"};
        for (int i = 0; i < 4; i++) {
            if (TextUtils.equals(str, strArr[i])) {
                return false;
            }
        }
        return true;
    }

    private com.xunmeng.pinduoduo.timeline.share.c.a E(int i) {
        switch (i) {
            case 1:
                return new com.xunmeng.pinduoduo.timeline.share.c.f(this.i);
            case 2:
                return new q(this.i);
            case 3:
                return new s(this.i);
            case 4:
                return new ac(this.i);
            case 5:
                return new o(this.i);
            case 6:
                return new aa(this.i);
            case 7:
                return new q(this.i, true);
            case 8:
                return new com.xunmeng.pinduoduo.timeline.share.c.c(this.i);
            case 9:
                return new com.xunmeng.pinduoduo.timeline.share.c.j(this.i);
            case 10:
                return new u(this.i);
            case 11:
                return new com.xunmeng.pinduoduo.timeline.share.c.m(this.i);
            case 12:
                return new com.xunmeng.pinduoduo.timeline.share.c.h(this.i);
            case 13:
                return new w(this.i);
            default:
                return new com.xunmeng.pinduoduo.timeline.share.c.e();
        }
    }

    public void c(List<User> list) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 1) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, ImString.get(R.string.app_timeline_share_chat_title_v3));
            User user = (User) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.o, 0);
            this.s.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, user.getDisplayName());
            com.xunmeng.pinduoduo.social.common.util.e.e(this.i).load(user.getAvatar()).centerCrop().transform(new com.xunmeng.pinduoduo.glide.a(this.i, ScreenUtil.dip2px(0.5f), 167772160)).build().into(this.r);
            if (user.getChatType() == 1 && user.getGroupMemberCount() > 0) {
                this.q.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, ImString.getString(R.string.app_timeline_share_chat_group_member_count, Integer.valueOf(user.getGroupMemberCount())));
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.q.getLayoutParams();
                if (AbTest.instance().isFlowControl("app_timeline_fix_chat_share_dialog_title_wrap", true)) {
                    layoutParams.width = -2;
                    this.p.setMaxWidth((int) ((ScreenUtil.getDialogWidth() - ScreenUtil.dip2px(92.0f)) - ExtensionMeasureUtils.measureTextWidth(this.q.getPaint(), this.q.getText().toString())));
                } else {
                    layoutParams.width = ScreenUtil.dip2px(62.0f);
                    this.p.setMaxWidth(ScreenUtil.dip2px(160.0f));
                }
                this.q.setLayoutParams(layoutParams);
            }
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, ImString.get(R.string.app_timeline_share_chat_title_v4));
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.o, 8);
            this.s.setVisibility(0);
            this.s.setLayoutManager(new GridLayoutManager(this.i, 6));
            this.s.addItemDecoration(new com.xunmeng.pinduoduo.timeline.share.b.a());
            com.xunmeng.pinduoduo.timeline.share.a.a aVar = new com.xunmeng.pinduoduo.timeline.share.a.a();
            this.s.setAdapter(aVar);
            aVar.a(list);
        }
        this.v.e(list, this.w, this.x);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        int id = view.getId();
        if (id != R.id.pdd_res_0x7f091783 && id != R.id.pdd_res_0x7f090032) {
            if (id == R.id.pdd_res_0x7f0919f1) {
                v.a(this.i, view);
                int h = com.xunmeng.pinduoduo.timeline.share.c.a.h(this.y);
                List<User> list = this.y;
                if (list != null) {
                    i = com.xunmeng.pinduoduo.aop_defensor.l.u(list) - h;
                } else {
                    i = 0;
                }
                EventTrackSafetyUtils.with(this.i).op(EventStat.Op.EVENT).subOp("share").append("share_channel", "pxq_msg").append("scid_num", h).append("pxqgp_num", i).append("share_id", this.z).append("share_method", "internal").track();
                this.v.j(G());
                EventTrackSafetyUtils.with(getContext()).pageElSn(2512471).click().track();
                dismiss();
                return;
            } else if (id == R.id.pdd_res_0x7f090622) {
                EventTrackSafetyUtils.with(getContext()).pageElSn(2512474).click().track();
                return;
            } else {
                return;
            }
        }
        v.a(this.i, view);
        dismiss();
        EventTrackSafetyUtils.with(getContext()).pageElSn(2512473).click().track();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.x).f(b.b);
        n.a().c("cancel", "moments_chat_share");
    }
}
