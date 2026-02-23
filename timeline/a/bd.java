package com.xunmeng.pinduoduo.timeline.a;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.timeline.c.cc;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import com.xunmeng.pinduoduo.timeline.view.CustomSuffixTextView;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bd extends com.xunmeng.pinduoduo.widget.c {

    /* renamed from: a  reason: collision with root package name */
    public boolean f22899a;
    private EditText k;
    private ImageView l;
    private CustomSuffixTextView m;
    private final Context n;
    private TextView o;
    private TextView p;
    private IconView q;
    private View r;
    private RecyclerView s;
    private cc t;
    private GridLayoutManager u;
    private List<FriendInfo> v;
    private View w;
    private TextView x;
    private TextView y;

    public void b(final Context context) {
        if (context == null) {
            return;
        }
        if (getWindow() != null) {
            getWindow().setSoftInputMode(18);
            getWindow().setGravity(17);
        }
        setContentView(R.layout.pdd_res_0x7f0c063b);
        setCanceledOnTouchOutside(true);
        TextView textView = (TextView) findViewById(R.id.tv_title);
        TextPaint paint = textView.getPaint();
        if (paint != null) {
            paint.setFakeBoldText(true);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_timeline_share_title));
        TextView textView2 = (TextView) findViewById(R.id.pdd_res_0x7f091783);
        this.p = textView2;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.get(R.string.app_timeline_share_cancel));
        this.q = (IconView) findViewById(R.id.pdd_res_0x7f090032);
        TextView textView3 = (TextView) findViewById(R.id.pdd_res_0x7f0919f1);
        this.o = textView3;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, ImString.get(R.string.app_timeline_share_ok));
        EditText editText = (EditText) findViewById(R.id.pdd_res_0x7f090622);
        this.k = editText;
        editText.setHint(ImString.get(R.string.app_timeline_share_hint_v2));
        this.l = (ImageView) findViewById(R.id.pdd_res_0x7f090034);
        this.m = (CustomSuffixTextView) findViewById(R.id.pdd_res_0x7f091811);
        View findViewById = findViewById(R.id.pdd_res_0x7f090e2a);
        View findViewById2 = findViewById(R.id.pdd_res_0x7f090de9);
        this.w = findViewById(R.id.pdd_res_0x7f090eb6);
        this.x = (TextView) findViewById(R.id.pdd_res_0x7f091954);
        this.y = (TextView) findViewById(R.id.pdd_res_0x7f091953);
        View findViewById3 = findViewById(R.id.pdd_res_0x7f091da1);
        this.r = findViewById3;
        findViewById3.setOnClickListener(new View.OnClickListener(this, context) { // from class: com.xunmeng.pinduoduo.timeline.a.be

            /* renamed from: a  reason: collision with root package name */
            private final bd f22901a;
            private final Context b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22901a.j(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22901a = this;
                this.b = context;
            }
        });
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.pdd_res_0x7f09148d);
        this.s = recyclerView;
        recyclerView.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.bf

            /* renamed from: a  reason: collision with root package name */
            private final bd f22902a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f22902a.i(view, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22902a = this;
            }
        });
        cc ccVar = new cc();
        this.t = ccVar;
        this.s.setAdapter(ccVar);
        this.s.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.timeline.a.bd.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                rect.set(0, 0, ScreenUtil.dip2px(4.0f), ScreenUtil.dip2px(8.0f));
            }
        });
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 5);
        this.u = gridLayoutManager;
        this.s.setLayoutManager(gridLayoutManager);
        com.xunmeng.pinduoduo.social.common.util.l.b(getWindow(), new WeakReference(findViewById), new WeakReference(findViewById2));
    }

    public void c(View.OnClickListener onClickListener) {
        this.p.setOnClickListener(onClickListener);
        this.q.setOnClickListener(onClickListener);
    }

    public void d(View.OnClickListener onClickListener) {
        this.o.setOnClickListener(onClickListener);
    }

    public void e(int i, String str, String str2, String str3, String str4, String str5) {
        int i2;
        com.xunmeng.pinduoduo.social.common.util.e.a(this.n).load(str).centerCrop().build().into(this.l);
        int i3 = 0;
        if (i == 4) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.w, 0);
            this.m.setVisibility(8);
            z(str2, str3);
            TextView textView = this.x;
            if (!TextUtils.isEmpty(str2)) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            TextView textView2 = this.y;
            if (TextUtils.isEmpty(str3)) {
                i3 = 8;
            }
            textView2.setVisibility(i3);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.x, str2);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.y, str3);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.w, 8);
            this.m.setVisibility(0);
            this.m.a(str5, !TextUtils.isEmpty(str5));
            CustomSuffixTextView customSuffixTextView = this.m;
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            if (str5 == null) {
                str5 = com.pushsdk.a.d;
            }
            sb.append(str5);
            customSuffixTextView.setText(sb.toString());
        }
        if (!TextUtils.isEmpty(str4)) {
            this.k.setText(str4);
            EditText editText = this.k;
            editText.setSelection(editText.getText().length());
        }
    }

    public String g() {
        return com.xunmeng.pinduoduo.aop_defensor.l.l(this.k.getText().toString());
    }

    public JSONArray h() {
        JSONArray jSONArray = new JSONArray();
        List<FriendInfo> list = this.v;
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.v);
            while (V.hasNext()) {
                FriendInfo friendInfo = (FriendInfo) V.next();
                if (!TextUtils.isEmpty(friendInfo.getScid())) {
                    jSONArray.put(friendInfo.getScid());
                }
            }
        }
        return jSONArray;
    }

    @Override // com.xunmeng.pinduoduo.widget.c, com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("moments_msg_dialog_selected_friends_changed", message0.name)) {
            List<FriendInfo> fromJson2List = JSONFormatUtils.fromJson2List(message0.payload.optString("selected_friends"), FriendInfo.class);
            this.v = fromJson2List;
            if (fromJson2List.isEmpty()) {
                this.s.setVisibility(8);
            } else {
                this.s.setVisibility(0);
                this.u.setSpanCount(Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(this.v), 5));
                this.t.a(this.v);
            }
        }
        super.onReceive(message0);
    }

    public bd(Context context) {
        super(context, R.style.pdd_res_0x7f110267);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.BaseDialog");
        this.n = context;
        b(context);
    }

    private void z(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.x.setMaxLines(1);
            this.y.setMaxLines(1);
            return;
        }
        this.x.setMaxLines(2);
        this.y.setMaxLines(2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean i(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            this.r.performClick();
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(Context context, View view) {
        Selection.Builder.get().setMainTitle(ImString.getString((int) R.string.app_timeline_moment_chat_forward_title_share_timeline)).setSelectedFriends(this.v).setMessageName("moments_msg_dialog_selected_friends_changed").setSelectMode(Selection.SelectMode.MULTI_ONLY).setCanSelectNone(true).scene("REMIND_PANEL").build().c(context);
    }

    @Override // com.xunmeng.pinduoduo.widget.c, com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        super.show();
        MessageCenter.getInstance().register(this, "moments_msg_dialog_selected_friends_changed");
    }
}
