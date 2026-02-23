package com.xunmeng.pinduoduo.settings;

import android.content.Context;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.settings.entity.SettingData;
import com.xunmeng.pinduoduo.settings.entity.SettingItemData;
import com.xunmeng.pinduoduo.settings.entity.SettingRedDotData;
import com.xunmeng.pinduoduo.settings.m;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.r;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m extends BaseLoadingListAdapter {

    /* renamed from: a  reason: collision with root package name */
    public SettingData f20650a;
    public Context b;
    public Runnable c;
    public a d;
    private LayoutInflater g;
    private SettingData h = com.xunmeng.pinduoduo.settings.b.c.b();
    private int i = -1;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.settings.m$4  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass4 implements View.OnClickListener {

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.settings.m$4$1  reason: invalid class name */
        /* loaded from: classes5.dex */
        public class AnonymousClass1 implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ long f20655a;

            AnonymousClass1(long j) {
                this.f20655a = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                final long j = this.f20655a;
                com.xunmeng.pinduoduo.app_storage_cache_service.d.a(new com.xunmeng.pinduoduo.app_storage_cache_service.b(this, j) { // from class: com.xunmeng.pinduoduo.settings.n
                    private final m.AnonymousClass4.AnonymousClass1 b;
                    private final long c;

                    @Override // com.xunmeng.pinduoduo.app_storage_cache_service.b
                    public void a(String str) {
                        this.b.c(this.c, str);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = j;
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public final /* synthetic */ void c(long j, final String str) {
                long j2;
                long currentTimeMillis = System.currentTimeMillis() - j;
                Logger.logI("Pdd.SettingAdapter", "clean cache size:" + str + ", cost time(ms):" + currentTimeMillis, "0");
                long j3 = 1000;
                if (currentTimeMillis >= 0) {
                    j3 = 1000 - currentTimeMillis;
                }
                ThreadPool threadPool = ThreadPool.getInstance();
                ThreadBiz threadBiz = ThreadBiz.Personal;
                Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.settings.m.4.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (m.this.d != null) {
                            m.this.d.c(str, true);
                        }
                    }
                };
                if (j3 >= 0) {
                    j2 = j3;
                } else {
                    j2 = 0;
                }
                threadPool.uiTaskDelay(threadBiz, "SettingAdapter#showCleanCacheDialog#cleanCache", runnable, j2);
            }
        }

        AnonymousClass4() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074PM", "0");
            if (m.this.d != null) {
                m.this.d.b();
            }
            ThreadPool.getInstance().ioTask(ThreadBiz.Personal, "SettingAdapter#showCleanCacheDialog#onClick", new AnonymousClass1(System.currentTimeMillis()));
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void b();

        void c(String str, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public ImageView f20658a;
        public TextView b;
        public FrameLayout c;
        public ImageView d;
        public ImageView e;
        public ImageView f;
        public FlexibleTextView g;
        public ImageView h;
        public ImageView i;
        public Switch j;
        public View k;
        public View l;
        public View m;

        private b(View view) {
            super(view);
            this.l = view.findViewById(R.id.pdd_res_0x7f090f36);
            this.f20658a = (ImageView) view.findViewById(R.id.pdd_res_0x7f09268c);
            this.b = (TextView) view.findViewById(R.id.tv_title);
            this.c = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0913b2);
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f09090e);
            this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f09090f);
            this.f = (ImageView) view.findViewById(R.id.pdd_res_0x7f090910);
            this.g = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091be7);
            this.i = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b8c);
            this.h = (ImageView) view.findViewById(R.id.iv_red_dot);
            this.j = (Switch) view.findViewById(R.id.pdd_res_0x7f0915f6);
            this.k = view.findViewById(R.id.pdd_res_0x7f090bd5);
            this.m = view.findViewById(R.id.pdd_res_0x7f091e17);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v7 */
    private static String o(Context context, String str) {
        Throwable th;
        BufferedReader bufferedReader;
        Exception e;
        if (context == 0 || TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            try {
                context = context.getAssets().open(str);
            } catch (Exception e2) {
                bufferedReader = null;
                e = e2;
                context = 0;
            } catch (Throwable th2) {
                str = 0;
                th = th2;
                context = 0;
            }
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(context));
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                    } catch (Exception e3) {
                        e = e3;
                        Logger.logI("Pdd.SettingAdapter", "Setting Item Get Assets File Exception :" + e, "0");
                        com.aimi.android.common.util.g.d(context);
                        com.aimi.android.common.util.g.d(bufferedReader);
                        return sb.toString();
                    }
                }
            } catch (Exception e4) {
                e = e4;
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                str = 0;
                com.aimi.android.common.util.g.d(context);
                com.aimi.android.common.util.g.d(str);
                throw th;
            }
            com.aimi.android.common.util.g.d(context);
            com.aimi.android.common.util.g.d(bufferedReader);
            return sb.toString();
        } catch (Throwable th4) {
            th = th4;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new b(this.g.inflate(R.layout.pdd_res_0x7f0c04ef, viewGroup, false));
        }
        if (i == 2) {
            return new EmptyHolder(this.g.inflate(R.layout.pdd_res_0x7f0c04ee, viewGroup, false));
        }
        return null;
    }

    private void j(b bVar) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(bVar.l, 8);
        bVar.c.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.U(bVar.h, 8);
        bVar.g.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.U(bVar.d, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.U(bVar.e, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.U(bVar.f, 8);
        bVar.j.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.U(bVar.i, 8);
    }

    private void m(b bVar) {
        if (bVar.k.getVisibility() == 8) {
            if (bVar.h.getVisibility() == 0) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(bVar.h.getLayoutParams());
                layoutParams.setMargins(ScreenUtil.dip2px(4.0f), 0, ScreenUtil.dip2px(12.0f), 0);
                bVar.h.setLayoutParams(layoutParams);
            } else if (bVar.g.getVisibility() == 0) {
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(bVar.g.getLayoutParams());
                layoutParams2.setMargins(ScreenUtil.dip2px(4.0f), 0, ScreenUtil.dip2px(12.0f), 0);
                bVar.g.setLayoutParams(layoutParams2);
            } else if (bVar.c.getVisibility() == 0) {
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(bVar.c.getLayoutParams());
                layoutParams3.setMargins(ScreenUtil.dip2px(4.0f), 0, ScreenUtil.dip2px(12.0f), 0);
                bVar.c.setLayoutParams(layoutParams3);
            }
        }
    }

    public void e() {
        AlertDialogHelper.build(this.b).title(ImString.get(R.string.app_settings_check_clean_cache_toast)).cancel().confirm().showCloseBtn(true).onConfirm(new AnonymousClass4()).show();
    }

    public void f(SettingData settingData) {
        this.f20650a = settingData;
        ThreadPool.getInstance().ioTask(ThreadBiz.Personal, "SettingAdapter#setData", new Runnable() { // from class: com.xunmeng.pinduoduo.settings.m.5
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.settings.b.c.c(m.this.f20650a);
            }
        });
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        SettingData settingData = this.f20650a;
        if (settingData == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.v(settingData.getItemDataList());
    }

    public m(Context context, Runnable runnable, a aVar) {
        this.f20650a = new SettingData();
        this.b = context;
        this.c = runnable;
        this.d = aVar;
        this.g = LayoutInflater.from(context);
        SettingData settingData = this.h;
        if (settingData != null) {
            settingData.clearRedDotData();
            this.f20650a = settingData;
            return;
        }
        try {
            this.f20650a = (SettingData) JSONFormatUtils.fromJson(new JSONObject(o(this.b, "setting_config/setting_service.json")), SettingData.class);
        } catch (Exception unused) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074PQ", "0");
        }
    }

    private void k(b bVar, SettingItemData settingItemData) {
        if (settingItemData.getId() == 14 && com.xunmeng.pinduoduo.settings.b.b.j() && com.xunmeng.pinduoduo.settings.b.b.i(this.b)) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(bVar.l, 8);
            return;
        }
        SettingRedDotData redDotData = settingItemData.getRedDotData();
        switch (redDotData.getType()) {
            case 1:
                com.xunmeng.pinduoduo.aop_defensor.l.U(bVar.h, 0);
                break;
            case 2:
            case 3:
                l(bVar.g, redDotData.getFont(), redDotData.getContent(), redDotData.getTextColor(), redDotData.getBgColor());
                com.xunmeng.pinduoduo.aop_defensor.l.U(bVar.h, 8);
                break;
            case 4:
                List<String> images = redDotData.getImages();
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(images) > 0) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(bVar.i.getLayoutParams());
                    layoutParams.height = ScreenUtil.dip2px(redDotData.getImageHeight());
                    layoutParams.width = ScreenUtil.dip2px(redDotData.getImageWidth());
                    bVar.i.setLayoutParams(layoutParams);
                    GlideUtils.with(this.b).load((String) com.xunmeng.pinduoduo.aop_defensor.l.y(images, 0)).fitCenter().build().into(bVar.i);
                    com.xunmeng.pinduoduo.aop_defensor.l.U(bVar.i, 0);
                    break;
                }
                break;
            case 5:
                List<String> images2 = redDotData.getImages();
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(images2) > 0) {
                    bVar.c.setVisibility(0);
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(images2) > 0 && com.xunmeng.pinduoduo.aop_defensor.l.y(images2, 0) != null) {
                        n(bVar.d, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(images2, 0));
                    }
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(images2) > 1 && com.xunmeng.pinduoduo.aop_defensor.l.y(images2, 1) != null) {
                        n(bVar.e, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(images2, 1));
                    }
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(images2) > 2 && com.xunmeng.pinduoduo.aop_defensor.l.y(images2, 2) != null) {
                        n(bVar.f, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(images2, 2));
                    }
                } else {
                    bVar.c.setVisibility(8);
                }
                l(bVar.g, redDotData.getFont(), redDotData.getContent(), redDotData.getTextColor(), redDotData.getBgColor());
                com.xunmeng.pinduoduo.aop_defensor.l.U(bVar.h, 0);
                break;
            case 6:
                bVar.j.setChecked(redDotData.getSwitchStatus());
                bVar.j.setVisibility(0);
                break;
            case 7:
                List<String> images3 = redDotData.getImages();
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(images3) > 0) {
                    String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(images3, 0);
                    if (redDotData.getImageHeight() > 0 && redDotData.getImageWidth() > 0) {
                        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) bVar.i.getLayoutParams();
                        layoutParams2.height = ScreenUtil.dip2px(redDotData.getImageHeight());
                        layoutParams2.width = ScreenUtil.dip2px(redDotData.getImageWidth());
                        bVar.i.setLayoutParams(layoutParams2);
                    }
                    GlideUtils.with(this.b).load(str).build().into(bVar.i);
                    com.xunmeng.pinduoduo.aop_defensor.l.U(bVar.i, 0);
                }
                l(bVar.g, redDotData.getFont(), redDotData.getContent(), redDotData.getTextColor(), redDotData.getBgColor());
                com.xunmeng.pinduoduo.aop_defensor.l.U(bVar.h, 8);
                break;
            default:
                com.xunmeng.pinduoduo.aop_defensor.l.T(bVar.l, 8);
                Logger.logI("Pdd.SettingAdapter", "is illegal red type:" + redDotData.getType(), "0");
                return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(bVar.l, 0);
        m(bVar);
    }

    private void l(FlexibleTextView flexibleTextView, int i, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            flexibleTextView.setVisibility(8);
            return;
        }
        flexibleTextView.setTextSize(1, i);
        flexibleTextView.setText(str);
        flexibleTextView.getRender().aI(r.b(str2, com.xunmeng.pinduoduo.aop_defensor.h.a("#9C9C9C")));
        if (!TextUtils.isEmpty(str3)) {
            if (Build.VERSION.SDK_INT >= 16) {
                flexibleTextView.getRender().T(r.b(str3, com.xunmeng.pinduoduo.aop_defensor.h.a("#E02E24")));
                flexibleTextView.getRender().ai(ScreenUtil.dip2px(22.0f));
                flexibleTextView.setPadding(ScreenUtil.dip2px(8.0f), ScreenUtil.dip2px(2.0f), ScreenUtil.dip2px(8.0f), ScreenUtil.dip2px(2.0f));
            }
        } else if (Build.VERSION.SDK_INT >= 16) {
            flexibleTextView.setBackground(null);
        }
        flexibleTextView.setVisibility(0);
    }

    private void n(ImageView imageView, String str) {
        if (!TextUtils.isEmpty(str)) {
            GlideUtils.with(this.b).load(str).isWebp(true).asBitmap().build().into(imageView);
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (com.xunmeng.pinduoduo.settings.b.b.l()) {
            SettingItemData settingItemData = (SettingItemData) com.xunmeng.pinduoduo.aop_defensor.l.z(this.f20650a.getItemDataList(), i);
            if (settingItemData != null && settingItemData.getId() == 101) {
                return 2;
            }
            return 1;
        } else if (((SettingItemData) com.xunmeng.pinduoduo.aop_defensor.l.z(this.f20650a.getItemDataList(), i)).getId() == 101) {
            return 2;
        } else {
            return 1;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        super.onBindViewHolder(viewHolder, i);
        if (com.xunmeng.pinduoduo.aop_defensor.l.v(this.f20650a.getItemDataList()) > 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.v(this.f20650a.getItemDataList())) {
            final SettingItemData settingItemData = (SettingItemData) com.xunmeng.pinduoduo.aop_defensor.l.z(this.f20650a.getItemDataList(), i);
            if (settingItemData == null) {
                Logger.logI("Pdd.SettingAdapter", "onBindViewHolder() this data is null,position:" + i, "0");
                return;
            }
            boolean z = true;
            if (viewHolder instanceof b) {
                b bVar = (b) viewHolder;
                j(bVar);
                if (this.i == i) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(bVar.m, 8);
                    this.i = -1;
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(bVar.m, 0);
                }
                NewEventTrackerUtils.with(this.b).pageElSn(settingItemData.getPageElSn()).impr().track();
                com.xunmeng.pinduoduo.aop_defensor.l.O(bVar.b, settingItemData.getTitle());
                GlideUtils.with(this.b).load(settingItemData.getImage()).centerCrop().build().into(bVar.f20658a);
                z = (settingItemData.getId() == 2 && settingItemData.extra != null && settingItemData.extra.f20641a == 1) ? false : false;
                if (TextUtils.isEmpty(settingItemData.getLink()) && !z) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(bVar.k, 8);
                    bVar.itemView.setOnClickListener(null);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(bVar.k, 0);
                    if (settingItemData.getId() == 13) {
                        bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.settings.m.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                if (aa.a()) {
                                    return;
                                }
                                m.this.e();
                                NewEventTrackerUtils.with(m.this.b).pageElSn(settingItemData.getPageElSn()).click().track();
                            }
                        });
                    } else if (z && this.c != null) {
                        bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.settings.m.2
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                if (aa.a()) {
                                    return;
                                }
                                m.this.c.run();
                            }
                        });
                    } else {
                        bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.settings.m.3
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                if (aa.a()) {
                                    return;
                                }
                                NewEventTrackerUtils.with(m.this.b).pageElSn(settingItemData.getPageElSn()).click().track();
                                String link = settingItemData.getLink();
                                if (com.xunmeng.pinduoduo.settings.b.b.j() && !TextUtils.isEmpty(link) && settingItemData.getId() == 14 && com.xunmeng.pinduoduo.settings.b.b.i(view.getContext())) {
                                    link = link.replace("show_check_version=1", "show_check_version=0");
                                } else if (com.xunmeng.pinduoduo.settings.b.a.a() && !TextUtils.isEmpty(link) && settingItemData.getId() == 26 && com.aimi.android.common.build.a.r) {
                                    String builder = com.xunmeng.pinduoduo.aop_defensor.r.a(link).buildUpon().appendQueryParameter("is_yz", "1").appendQueryParameter("brand", Build.MANUFACTURER.toLowerCase()).toString();
                                    PLog.logI(com.pushsdk.a.d, "\u0005\u00074PP\u0005\u0007%s\u0005\u0007%s", "0", link, builder);
                                    link = builder;
                                }
                                RouterService.getInstance().go(m.this.b, link, null);
                            }
                        });
                    }
                }
                k(bVar, settingItemData);
            } else if (viewHolder instanceof EmptyHolder) {
                this.i = i + 1;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
    }
}
