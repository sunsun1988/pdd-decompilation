package com.xunmeng.pinduoduo.classification.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PrimaryClassification extends TitleHeaderEntity {
    @SerializedName("banner_info")
    private BannerEntity bannerInfo;
    @SerializedName("activity_list")
    private List<k> bannerList;
    @SerializedName("brand_list")
    private List<BrandEntity> brandList;
    @SerializedName("children")
    private List<SecondaryClassification> childrenList;
    @SerializedName("has_more")
    private boolean hasMore;
    private boolean isSelected = false;
    @SerializedName("preload_screen")
    private int preloadScreen;

    public static List<Object> getListData(int i, PrimaryClassification primaryClassification) {
        ArrayList arrayList = new ArrayList();
        if (primaryClassification == null) {
            return arrayList;
        }
        int i2 = 0;
        BannerEntity bannerInfo = primaryClassification.getBannerInfo();
        if (bannerInfo != null && !TextUtils.isEmpty(bannerInfo.getImageUrl())) {
            if (TitleHeaderEntity.isValidOptName(bannerInfo)) {
                TitleHeaderEntity titleHeaderEntity = new TitleHeaderEntity();
                titleHeaderEntity.setOptName(bannerInfo.getOptName());
                titleHeaderEntity.setIconUrl(bannerInfo.getIconUrl());
                titleHeaderEntity.setTitlePos(0);
                titleHeaderEntity.setMainOptId(primaryClassification.getOptId());
                arrayList.add(titleHeaderEntity);
                i2 = 1;
            }
            arrayList.add(bannerInfo);
        }
        List<BrandEntity> brandList = primaryClassification.getBrandList();
        if (!brandList.isEmpty()) {
            Iterator V = l.V(brandList);
            while (V.hasNext()) {
                BrandEntity brandEntity = (BrandEntity) V.next();
                if (brandEntity != null) {
                    brandEntity.setOprCate1Id(primaryClassification.getOptId());
                    brandEntity.setOprCate1Idx(String.valueOf(i));
                    brandEntity.setOprCate2Id(brandEntity.getOptCate2Id());
                    brandEntity.setOprCate3Id(brandEntity.getOptId());
                    brandEntity.setOprCate3Idx(String.valueOf(brandList.indexOf(brandEntity)));
                }
            }
            arrayList.add(brandList);
        }
        List<SecondaryClassification> childrenList = primaryClassification.getChildrenList();
        Iterator V2 = l.V(childrenList);
        while (V2.hasNext()) {
            SecondaryClassification secondaryClassification = (SecondaryClassification) V2.next();
            if (secondaryClassification != null) {
                if (TitleHeaderEntity.isValidOptName(secondaryClassification) && !secondaryClassification.getChildrenList().isEmpty()) {
                    arrayList.add(TitleHeaderEntity.newInstance(secondaryClassification, i2, primaryClassification.getOptId()));
                    i2++;
                }
                if (!secondaryClassification.getChildrenList().isEmpty()) {
                    secondaryClassification.getChildrenList().removeAll(Collections.singleton(null));
                }
                Iterator V3 = l.V(secondaryClassification.getChildrenList());
                while (V3.hasNext()) {
                    Object next = V3.next();
                    if (next != null && (next instanceof BaseChildData)) {
                        BaseChildData baseChildData = (BaseChildData) next;
                        baseChildData.setOprCate1Id(primaryClassification.getOptId());
                        baseChildData.setOprCate1Idx(String.valueOf(i));
                        baseChildData.setOprCate2Id(secondaryClassification.getOptId());
                        baseChildData.setOprCate2Idx(String.valueOf(childrenList.indexOf(secondaryClassification)));
                        baseChildData.setOprCate3Id(baseChildData.getOptId());
                        baseChildData.setOprCate3Idx(String.valueOf(secondaryClassification.getChildrenList().indexOf(baseChildData)));
                    }
                }
                if (secondaryClassification.getOptType() == 1) {
                    arrayList.addAll(secondaryClassification.getBrandDiscountListEntities());
                } else {
                    arrayList.add(secondaryClassification);
                }
            }
        }
        return arrayList;
    }

    public List<BrandEntity> getBrandList() {
        List<BrandEntity> list = this.brandList;
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        return list;
    }

    public List<SecondaryClassification> getChildrenList() {
        List<SecondaryClassification> list = this.childrenList;
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        return list;
    }

    public boolean needLoadRecGoods() {
        if (this.preloadScreen != -1) {
            return true;
        }
        return false;
    }

    public boolean needRefresh() {
        if (!this.hasMore && this.preloadScreen < 0) {
            return false;
        }
        return true;
    }

    public BannerEntity getBannerInfo() {
        return this.bannerInfo;
    }

    public List<k> getBannerList() {
        return this.bannerList;
    }

    public int getPreloadScreen() {
        return this.preloadScreen;
    }
}
