package com.xunmeng.pinduoduo.app_base_photo_browser;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_photo_browser.b.d;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import com.xunmeng.pinduoduo.app_base_photo_browser.widgets.PhotoBrowserViewPager;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.drag.DragLayout;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class NewMediaBrowseFragment extends BasePhotoBrowserFragment {

    /* renamed from: a  reason: collision with root package name */
    public ViewPager.OnPageChangeListener f6951a;
    private TextView f;
    private View g;
    private View h;
    private Map<String, String> j;
    private boolean k;
    @EventTrackInfo(key = "page_name", value = "video_whole_picture")
    private String c = "video_whole_picture";
    @EventTrackInfo(key = "page_sn", value = "82810")
    private String d = "82810";
    private int i = 0;

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.drag.DragLayout.a
    public void onDragging(float f, float f2) {
        onSwitchCustomUI(false);
        com.xunmeng.pinduoduo.app_base_photo_browser.c.b i = getPagerAdapter().i();
        if (i instanceof com.xunmeng.pinduoduo.app_base_photo_browser.c.a) {
            ((com.xunmeng.pinduoduo.app_base_photo_browser.c.a) i).m();
        }
        if (i != null && !this.isZoomSet) {
            if (i instanceof com.xunmeng.pinduoduo.app_base_photo_browser.c.c) {
                i.y();
            } else {
                i.q.setZoomable(false);
                this.isZoomSet = true;
            }
        }
        this.mBackView.setAlpha(f);
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment
    protected void exitDragAnimation(float f, float f2, float f3) {
        this.mActivity.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment
    protected com.xunmeng.pinduoduo.app_base_photo_browser.b.b getPagerAdapter() {
        if (this.mPagerAdapter == null) {
            this.mPagerAdapter = new d(this.mActivity, this.mViewPager, getPhotoBrowserConfig());
        }
        this.mPagerAdapter.G(true);
        return this.mPagerAdapter;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.app_base_photo_browser.d.d
    public boolean onAnimationIn(int i, com.xunmeng.pinduoduo.app_base_photo_browser.c.b bVar, PhotoBrowserItemEntity photoBrowserItemEntity, com.xunmeng.pinduoduo.app_base_photo_browser.b.b bVar2) {
        if (!this.isFirstComeInAnim) {
            return false;
        }
        this.isFirstComeInAnim = false;
        if (getPhotoBrowserConfig().getTransitionType() == 0) {
            onFirstComeInAnimFinished();
            return false;
        }
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.NewMediaBrowseFragment.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                NewMediaBrowseFragment.this.onFirstComeInAnimFinished();
            }
        };
        com.xunmeng.pinduoduo.app_base_photo_browser.transitions.a.b(this.mBackView, bVar.q, getTargetAnimViewDataPosViewAttrs(), animatorListenerAdapter);
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        ForwardProps forwardProps;
        super.onCreate(bundle);
        this.showVideo = showVideoAb();
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            String props = forwardProps.getProps();
            if (!TextUtils.isEmpty(props)) {
                l("path", "NewMediaBrowseFragment");
                try {
                    l("scene_id", getPhotoBrowserConfig().getSceneId());
                    l("video_business_id", getPhotoBrowserConfig().getVideoBusinessId());
                    l("video_business_sub_id", getPhotoBrowserConfig().getVideoSubBusinessId());
                    l("transition_type", Integer.valueOf(getPhotoBrowserConfig().getTransitionType()));
                    JSONObject a2 = k.a(props);
                    if (a2.has("browse_items")) {
                        String optString = a2.optString("scene_id");
                        getPhotoBrowserConfig().setSceneId(optString);
                        getPhotoBrowserConfig().setVideoBusinessId(optString);
                        getPhotoBrowserConfig().setDefaultDataIndex(a2.optInt("current_index", 0));
                        l("final_scene_id", optString);
                        int optInt = a2.optInt("show_index_title");
                        PhotoBrowserConfig photoBrowserConfig = getPhotoBrowserConfig();
                        boolean z = true;
                        if (optInt != 1) {
                            z = false;
                        }
                        photoBrowserConfig.setShowIndexTitle(z);
                        JSONArray jSONArray = a2.getJSONArray("browse_items");
                        List<PhotoBrowserItemConfig> arrayList = new ArrayList<>();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            PhotoBrowserItemConfig photoBrowserItemConfig = new PhotoBrowserItemConfig();
                            photoBrowserItemConfig.setImgUrl(jSONObject.optString("img_url"));
                            photoBrowserItemConfig.setVideoUrl(jSONObject.optString("video_url"));
                            photoBrowserItemConfig.setEffectInfo(jSONObject.optString("material_string"));
                            arrayList.add(photoBrowserItemConfig);
                        }
                        getPhotoBrowserConfig().setDataList(arrayList);
                        if (l.u(arrayList) < 2) {
                            getPhotoBrowserConfig().setEnablePagerLoop(false);
                        }
                    }
                    m();
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }
    }

    private void l(String str, Object obj) {
        if (com.xunmeng.pinduoduo.app_base_photo_browser.a.a.a()) {
            if (this.j == null) {
                this.j = new HashMap(8);
            }
            l.I(this.j, str, String.valueOf(obj));
        }
    }

    private void m() {
        Map<String, String> map;
        if (com.xunmeng.pinduoduo.app_base_photo_browser.a.a.a() && (map = this.j) != null && !this.k) {
            this.k = true;
            com.xunmeng.pinduoduo.app_base_photo_browser.a.c.a(map);
        }
    }

    public int b() {
        return ((d) getPagerAdapter()).ag();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.initView(layoutInflater, viewGroup, bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment
    public void initViews(View view) {
        int i;
        int i2;
        this.g = view.findViewById(R.id.pdd_res_0x7f090a04);
        this.mBackView = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f091207);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f0919e3);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f09165c);
        this.h = findViewById;
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) findViewById.getLayoutParams();
        layoutParams.topMargin = ScreenUtil.getStatusBarHeight(getContext());
        this.h.setLayoutParams(layoutParams);
        this.mViewPager = (PhotoBrowserViewPager) view.findViewById(R.id.pdd_res_0x7f091209);
        this.mDragLayout = (DragLayout) view.findViewById(R.id.pdd_res_0x7f091208);
        this.mViewStub = (ViewStub) view.findViewById(R.id.pdd_res_0x7f09120a);
        this.mViewPager.setOffscreenPageLimit(getOffscreenPageLimit());
        this.mViewPager.setAdapter(getPagerAdapter());
        this.mViewPager.addOnPageChangeListener(this);
        getPagerAdapter().P(this);
        getPagerAdapter().O(this);
        if (((d) getPagerAdapter()).ag() != 0) {
            if (getPhotoBrowserConfig().isEnablePagerLoop()) {
                i2 = 1073741823 - (1073741823 % ((d) getPagerAdapter()).ag());
            } else {
                i2 = 0;
            }
            this.mViewPager.setCurrentItem(getPhotoBrowserConfig().getDefaultDataIndex() + i2);
            this.i = getPhotoBrowserConfig().getDefaultDataIndex() + i2;
        }
        if (getCustomLayoutId() > 0) {
            this.mViewStub.setLayoutResource(getCustomLayoutId());
            this.mViewStub.inflate();
        }
        this.h.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.NewMediaBrowseFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                EventTrackSafetyUtils.with(NewMediaBrowseFragment.this.getContext()).pageElSn(4251122).click().track();
                if (NewMediaBrowseFragment.this.isAdded()) {
                    NewMediaBrowseFragment.this.mActivity.onBackPressed();
                }
                NewMediaBrowseFragment.this.finish();
            }
        });
        TextView textView = this.f;
        if (getPhotoBrowserConfig().isShowIndexTitle()) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        l.O(this.f, ImString.getString(R.string.app_base_photo_browser_indicator, Integer.valueOf(getPhotoBrowserConfig().getDefaultDataIndex() + 1), Integer.valueOf(b())));
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        int b = i % b();
        ViewPager.OnPageChangeListener onPageChangeListener = this.f6951a;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(b);
        }
        l.O(this.f, ImString.getString(R.string.app_base_photo_browser_indicator, Integer.valueOf(b + 1), Integer.valueOf(b())));
        int i2 = this.i;
        if (i > i2) {
            EventTrackSafetyUtils.with(getContext()).pageElSn(4251124).append("scene_id", getPhotoBrowserConfig().getSceneId()).rightSlide().track();
        } else if (i < i2) {
            EventTrackSafetyUtils.with(getContext()).pageElSn(4251124).append("scene_id", getPhotoBrowserConfig().getSceneId()).leftSlide().track();
        }
        this.i = i;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.drag.DragLayout.a
    public boolean supportDrag() {
        if (!getPhotoBrowserConfig().isEnableDrag()) {
            return false;
        }
        com.xunmeng.pinduoduo.app_base_photo_browser.c.b i = getPagerAdapter().i();
        if (getPagerAdapter().j() == null || i == null) {
            return false;
        }
        if (i instanceof com.xunmeng.pinduoduo.app_base_photo_browser.c.c) {
            return ((com.xunmeng.pinduoduo.app_base_photo_browser.c.c) i).b();
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
        super.onPageScrollStateChanged(i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment
    protected int getLayoutResId() {
        return R.layout.pdd_res_0x7f0c00b3;
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment
    protected boolean showVideoAb() {
        return true;
    }
}
