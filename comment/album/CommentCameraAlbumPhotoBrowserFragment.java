package com.xunmeng.pinduoduo.comment.album;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.BarUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import com.xunmeng.pinduoduo.app_base_photo_browser.widgets.PhotoBrowserViewPager;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.comment.ui.continuous.g;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CommentCameraAlbumPhotoBrowserFragment extends BasePhotoBrowserFragment implements View.OnClickListener, g.a {

    /* renamed from: a  reason: collision with root package name */
    private g f13406a;
    private ImageView b;
    private ImageView c;
    private ImageView d;
    private boolean h;
    private int i;
    private boolean j;
    private boolean k = true;
    private final LinkedList<Integer> l = new LinkedList<>();
    private final List<String> m = new ArrayList();
    private final List<String> n = new ArrayList();
    private boolean o;
    private int p;
    private String q;

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        s(null, false);
        return true;
    }

    private void u() {
        PhotoBrowserItemConfig photoBrowserItemConfig;
        ImageView imageView;
        g gVar;
        if (!this.h && (gVar = this.f13406a) != null && gVar.v() >= this.i) {
            ActivityToastUtil.showActivityToast(getActivity(), ImString.getString(R.string.app_comment_camera_album_photo_max_item_toast, Integer.valueOf(this.i)));
            return;
        }
        this.h = !this.h;
        int currentItem = this.mViewPager.getCurrentItem();
        if (currentItem >= l.u(t().N().getDataList()) || (photoBrowserItemConfig = (PhotoBrowserItemConfig) l.y(t().N().getDataList(), currentItem)) == null) {
            return;
        }
        String imgUrl = photoBrowserItemConfig.getImgUrl();
        if (this.f13406a != null && (imageView = this.c) != null) {
            if (this.h) {
                imageView.setImageResource(R.drawable.pdd_res_0x7f07019b);
                this.l.add(Integer.valueOf(currentItem));
                BaseMedia baseMedia = new BaseMedia();
                baseMedia.path = imgUrl;
                baseMedia.isVideo = false;
                this.f13406a.j(baseMedia);
                this.f13406a.s(imgUrl);
                return;
            }
            imageView.setImageResource(R.drawable.pdd_res_0x7f07019a);
            int indexOf = this.l.indexOf(Integer.valueOf(currentItem));
            if (indexOf == -1) {
                Logger.logD("CommentCameraAlbumPhotoBrowserFragment", "item not found in checkList: " + imgUrl, "0");
                return;
            }
            this.l.remove(indexOf);
            this.f13406a.u(imgUrl);
        }
    }

    private void v(int i, List<BaseMedia> list) {
        String str;
        int i2;
        if (this.f13406a == null) {
            return;
        }
        BaseMedia baseMedia = (BaseMedia) l.y(list, i);
        if (baseMedia != null) {
            str = baseMedia.path;
        } else {
            str = com.pushsdk.a.d;
        }
        this.f13406a.u(str);
        if (l.u(list) <= 1) {
            s(null, true);
        } else if (TextUtils.equals(this.f13406a.x(), str)) {
            this.o = true;
            this.p = i;
            this.q = str;
            PhotoBrowserViewPager photoBrowserViewPager = this.mViewPager;
            int i3 = 0;
            if (i >= l.u(list) - 1) {
                i2 = 0;
            } else {
                i2 = i + 1;
            }
            photoBrowserViewPager.setCurrentItem(i2, true);
            g gVar = this.f13406a;
            if (i != l.u(list) - 1) {
                i3 = i + 1;
            }
            gVar.y(i3);
        } else if ((this.mPagerAdapter instanceof com.xunmeng.pinduoduo.comment.browse.b) && ((com.xunmeng.pinduoduo.comment.browse.b) this.mPagerAdapter).ag(i, str)) {
            this.mPagerAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.ui.continuous.g.a
    public void e(int i, List<BaseMedia> list) {
        g gVar;
        Logger.logI("CommentCameraAlbumPhotoBrowserFragment", "clickSmallMedia, pos:" + i, "0");
        if (l.u(list) > i && l.y(list, i) != null && (gVar = this.f13406a) != null) {
            gVar.s(((BaseMedia) l.y(list, i)).path);
        }
        if (!this.k) {
            if (l.w(this.l) > i) {
                this.mViewPager.setCurrentItem(p.b((Integer) l.A(this.l, i)));
                return;
            }
            return;
        }
        this.mViewPager.setCurrentItem(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment
    public void exitViewTapAnimation() {
        ImageView imageView;
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007385", "0");
        if (!this.k && this.f13406a != null && (imageView = this.d) != null && this.b != null && this.c != null) {
            boolean z = !this.j;
            this.j = z;
            if (z) {
                l.U(imageView, 8);
                l.U(this.b, 8);
                l.U(this.c, 8);
                this.f13406a.m(8);
                return;
            }
            l.U(imageView, 0);
            l.U(this.b, 0);
            l.U(this.c, 0);
            this.f13406a.m(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.ui.continuous.g.a
    public void f(int i, List<BaseMedia> list) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000736U", "0");
        if (this.k) {
            v(i, list);
        } else if (l.w(this.l) > i && this.f13406a != null) {
            if (p.b((Integer) l.A(this.l, i)) == this.mViewPager.getCurrentItem()) {
                u();
                return;
            }
            if (l.u(list) > i && l.y(list, i) != null) {
                this.f13406a.u(((BaseMedia) l.y(list, i)).path);
            }
            this.l.remove(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.comment.ui.continuous.g.a
    public void g() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000737t", "0");
        g gVar = this.f13406a;
        if (gVar != null) {
            s(gVar.A(), true);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment
    protected com.xunmeng.pinduoduo.app_base_photo_browser.b.b getPagerAdapter() {
        if (this.mPagerAdapter == null) {
            this.mPagerAdapter = new com.xunmeng.pinduoduo.comment.browse.b(this.mActivity, this.mViewPager, getPhotoBrowserConfig());
        }
        return this.mPagerAdapter;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
        if (this.k && this.o && i == 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007387", "0");
            this.o = false;
            if ((this.mPagerAdapter instanceof com.xunmeng.pinduoduo.comment.browse.b) && ((com.xunmeng.pinduoduo.comment.browse.b) this.mPagerAdapter).ag(this.p, this.q)) {
                this.mPagerAdapter.notifyDataSetChanged();
                return;
            }
            return;
        }
        Logger.logI("CommentCameraAlbumPhotoBrowserFragment", "onPageScrollStateChanged.state:" + i, "0");
    }

    private void r() {
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            BaseActivity baseActivity = (BaseActivity) activity;
            if (baseActivity.isSuitForDarkMode()) {
                baseActivity.setStatusBarDarkMode(true);
                BarUtils.n(baseActivity.getWindow(), 0);
            }
        }
    }

    private void s(List<String> list, boolean z) {
        int i;
        FragmentActivity activity = getActivity();
        if (com.xunmeng.pinduoduo.util.a.d(activity)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000737p", "0");
            return;
        }
        Intent intent = new Intent();
        if (list != null) {
            intent.putExtra("select_result", JSONFormatUtils.toJson(list));
        }
        if (z) {
            i = -1;
        } else {
            i = 0;
        }
        activity.setResult(i, intent);
        finish();
    }

    private com.xunmeng.pinduoduo.app_base_photo_browser.b.b t() {
        return getPagerAdapter();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment
    public void initViews(View view) {
        int i;
        super.initViews(view);
        g.b i2 = g.b.i();
        if (!this.k) {
            i = this.i;
        } else {
            i = Integer.MAX_VALUE;
        }
        g l = i2.k(i).j(false).h(this).m(false).l(view.findViewById(R.id.pdd_res_0x7f090477));
        this.f13406a = l;
        l.n(Integer.MIN_VALUE);
        this.f13406a.m(0);
        this.b = (ImageView) view.findViewById(R.id.pdd_res_0x7f09015b);
        this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f09120b);
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f09087c);
        this.d = imageView;
        ImageView imageView2 = this.b;
        if (imageView2 != null && this.c != null && imageView != null) {
            imageView2.setOnClickListener(this);
            if (!this.k) {
                this.c.setOnClickListener(this);
            } else {
                l.U(this.c, 8);
                l.U(this.d, 8);
            }
        }
        r();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ArrayList arrayList = new ArrayList();
        if (!this.k) {
            Iterator V = l.V(this.m);
            while (V.hasNext()) {
                BaseMedia baseMedia = new BaseMedia();
                baseMedia.path((String) V.next());
                arrayList.add(baseMedia);
            }
        } else {
            Iterator V2 = l.V(t().N().getDataList());
            while (V2.hasNext()) {
                PhotoBrowserItemConfig photoBrowserItemConfig = (PhotoBrowserItemConfig) V2.next();
                if (photoBrowserItemConfig != null) {
                    BaseMedia baseMedia2 = new BaseMedia();
                    baseMedia2.path(photoBrowserItemConfig.getImgUrl());
                    arrayList.add(baseMedia2);
                }
            }
        }
        g gVar = this.f13406a;
        if (gVar != null) {
            gVar.r(arrayList);
        }
        if (!this.k && this.f13406a != null) {
            List<PhotoBrowserItemConfig> dataList = t().N().getDataList();
            Iterator W = l.W(this.f13406a.A());
            while (W.hasNext()) {
                String str = (String) W.next();
                Iterator V3 = l.V(dataList);
                boolean z = false;
                int i = 0;
                while (true) {
                    if (!V3.hasNext()) {
                        break;
                    }
                    PhotoBrowserItemConfig photoBrowserItemConfig2 = (PhotoBrowserItemConfig) V3.next();
                    if (photoBrowserItemConfig2 != null && TextUtils.equals(str, photoBrowserItemConfig2.getImgUrl())) {
                        this.l.add(Integer.valueOf(i));
                        z = true;
                        break;
                    }
                    i++;
                }
                if (!z) {
                    this.l.add(Integer.valueOf(i));
                    Logger.logI("CommentCameraAlbumPhotoBrowserFragment", "check list item not exist in the data list: " + str, "0");
                }
            }
        }
        onPageSelected(getPhotoBrowserConfig().getDefaultDataIndex());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f09015b) {
            s(null, false);
            Logger.logI(com.pushsdk.a.d, "\u0005\u000737u", "0");
        } else if (id == R.id.pdd_res_0x7f09120b) {
            u();
            Logger.logI(com.pushsdk.a.d, "\u0005\u000737v", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        Intent intent;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && j.n(intent) != null) {
            try {
                boolean booleanExtra = intent.getBooleanExtra("only_read", true);
                this.k = booleanExtra;
                if (!booleanExtra) {
                    this.i = intent.getIntExtra("maxSelectCount", 6);
                    this.m.addAll(intent.getStringArrayListExtra("album_checklist_path"));
                }
                String stringExtra = intent.getStringExtra("data_key");
                if (!TextUtils.isEmpty(stringExtra)) {
                    this.n.addAll(com.xunmeng.pinduoduo.app_album_resource.entity.a.f6925a.e(stringExtra));
                    ArrayList arrayList = new ArrayList();
                    for (String str : this.n) {
                        if (!TextUtils.isEmpty(str)) {
                            PhotoBrowserItemConfig photoBrowserItemConfig = new PhotoBrowserItemConfig();
                            photoBrowserItemConfig.setImgUrl(str);
                            arrayList.add(photoBrowserItemConfig);
                        }
                    }
                    if (this.mPhotoBrowserConfig != null) {
                        this.mPhotoBrowserConfig.setDataList(arrayList);
                    }
                }
            } catch (Exception e) {
                Logger.logE("CommentCameraAlbumPhotoBrowserFragment", "onCreate: " + e, "0");
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        super.onPageSelected(i);
        PhotoBrowserItemEntity k = t().k(i);
        if (k != null && !TextUtils.isEmpty(k.getImgUrl()) && this.f13406a != null) {
            Logger.logI("CommentCameraAlbumPhotoBrowserFragment", "onPageSelected:" + k.getImgUrl(), "0");
            if (!this.k && this.c != null) {
                if (this.l.contains(Integer.valueOf(i))) {
                    this.f13406a.s(k.getImgUrl());
                    this.h = true;
                    this.c.setImageResource(R.drawable.pdd_res_0x7f07019b);
                    return;
                }
                this.h = false;
                this.c.setImageResource(R.drawable.pdd_res_0x7f07019a);
                return;
            }
            this.f13406a.s(k.getImgUrl());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment
    public int getCustomLayoutId() {
        return R.layout.pdd_res_0x7f0c0184;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment
    protected boolean showVideoAb() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.drag.DragLayout.a
    public boolean supportDrag() {
        return false;
    }
}
