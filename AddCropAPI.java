package com.github.teamhungry22.addcrop.api;

import com.github.teamhungry22.addcrop.AddCrop;
import com.github.teamhungry22.addcrop.core.objects.entity.AddCropEntity;
import com.github.teamhungry22.addcrop.core.objects.entity.EntityManager;
import com.github.teamhungry22.addcrop.core.objects.item.AddCropItem;
import com.github.teamhungry22.addcrop.core.objects.item.ItemManager;

import java.util.Optional;

public class AddCropAPI {
    private final ItemManager itemManager;
    private final EntityManager entityManager;

    public AddCropAPI(AddCrop plugin) {
        this.itemManager = plugin.getItemManager();
        this.entityManager = plugin.getEntityManager();
    }

    public boolean isAddCropItem(Object obj) {
        return getAddCropItem(obj).isPresent();
    }

    public Optional<AddCropItem> getAddCropItem(Object obj) {
        return itemManager.item(obj);
    }

    public boolean isAddCropEntity(Object obj) {
        return getAddCropEntity(obj).isPresent();
    }

    public Optional<AddCropEntity> getAddCropEntity(Object obj) {
        return entityManager.entity(obj);
    }
}
