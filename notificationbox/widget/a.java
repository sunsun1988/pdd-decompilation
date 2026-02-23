package com.xunmeng.pinduoduo.notificationbox.widget;

import android.content.Context;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.notificationbox.widget.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends o {
    private ArrayList<Map<String, ?>> c;
    private SimpleAdapter d;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.notificationbox.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0760a {
        void a();
    }

    private void e() {
        this.c = new ArrayList<>();
        if (getWindow() != null) {
            getWindow().requestFeature(1);
        }
        setContentView(R.layout.pdd_res_0x7f0c038a);
        ListView listView = (ListView) findViewById(R.id.pdd_res_0x7f090fee);
        SimpleAdapter simpleAdapter = new SimpleAdapter(getContext(), this.c, R.layout.pdd_res_0x7f0c038b, new String[]{"title"}, new int[]{R.id.tv_title});
        this.d = simpleAdapter;
        listView.setAdapter((ListAdapter) simpleAdapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener(this) { // from class: com.xunmeng.pinduoduo.notificationbox.widget.b

            /* renamed from: a  reason: collision with root package name */
            private final a f18572a;

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i, long j) {
                this.f18572a.b(adapterView, view, i, j);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18572a = this;
            }
        });
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            double displayWidth = ScreenUtil.getDisplayWidth(getContext());
            Double.isNaN(displayWidth);
            attributes.width = (int) (displayWidth * 0.8d);
            window.setAttributes(attributes);
            window.setDimAmount(0.75f);
            window.setBackgroundDrawableResource(R.color.pdd_res_0x7f060089);
        }
    }

    public void a(final String str, final InterfaceC0760a interfaceC0760a) {
        this.c.add(new HashMap<String, Object>(str, interfaceC0760a) { // from class: com.xunmeng.pinduoduo.notificationbox.widget.FloatMenuDialog$1
            final /* synthetic */ a.InterfaceC0760a val$listener;
            final /* synthetic */ String val$title;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.val$title = str;
                this.val$listener = interfaceC0760a;
                put("title", str);
                put("listener", interfaceC0760a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(AdapterView adapterView, View view, int i, long j) {
        InterfaceC0760a interfaceC0760a;
        Map map = (Map) com.xunmeng.pinduoduo.aop_defensor.l.z(this.c, i);
        if (map.containsKey("listener") && (interfaceC0760a = (InterfaceC0760a) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "listener")) != null) {
            interfaceC0760a.a();
        }
        dismiss();
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        this.d.notifyDataSetChanged();
        super.show();
    }

    public a(Context context) {
        super(context);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        e();
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }
}
