package com.xunmeng.pinduoduo.classification.entity;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SecondaryClassification extends TitleHeaderEntity {
    private transient List<BrandDiscountListEntity> brandDiscountListEntities;
    @SerializedName("children")
    private List<JsonElement> childrenList;
    @SerializedName("image_url")
    private String imageUrl;
    private transient List<ThreeLevelClassification> threeLevelClassifications;

    private void initBrandDiscountListEntities() {
        ArrayList arrayList = new ArrayList();
        if (this.childrenList == null) {
            this.childrenList = Collections.emptyList();
        }
        if (this.childrenList != null) {
            Gson gson = new Gson();
            Iterator V = l.V(this.childrenList);
            while (V.hasNext()) {
                arrayList.add((BrandDiscountListEntity) gson.fromJson((JsonElement) V.next(), (Class<Object>) BrandDiscountListEntity.class));
            }
        }
        this.brandDiscountListEntities = arrayList;
    }

    private void initThreeLevelClassifications() {
        ArrayList arrayList = new ArrayList();
        if (this.childrenList == null) {
            this.childrenList = Collections.emptyList();
        }
        List<JsonElement> list = this.childrenList;
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                ThreeLevelClassification threeLevelClassification = (ThreeLevelClassification) JSONFormatUtils.fromJson((JsonElement) V.next(), ThreeLevelClassification.class);
                if (threeLevelClassification != null) {
                    threeLevelClassification.setReferTab(getReferTab());
                    arrayList.add(threeLevelClassification);
                }
            }
        }
        this.threeLevelClassifications = arrayList;
    }

    public List<BrandDiscountListEntity> getBrandDiscountListEntities() {
        if (this.brandDiscountListEntities == null) {
            initBrandDiscountListEntities();
        }
        List<BrandDiscountListEntity> list = this.brandDiscountListEntities;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public List<ThreeLevelClassification> getThreeLevelClassifications() {
        if (this.threeLevelClassifications == null) {
            initThreeLevelClassifications();
        }
        List<ThreeLevelClassification> list = this.threeLevelClassifications;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public List<?> getChildrenList() {
        if (getOptType() == 1) {
            return getBrandDiscountListEntities();
        }
        return getThreeLevelClassifications();
    }
}
