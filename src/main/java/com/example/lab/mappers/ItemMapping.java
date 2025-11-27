package com.example.lab.mappers;

import com.example.lab.Entity.Country;
import com.example.lab.Entity.Item;
import com.example.lab.dtos.ItemDto;
import org.springframework.stereotype.Component;

@Component
public class ItemMapping {

    public ItemDto toDto(Item item) {
        ItemDto dto = new ItemDto();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setPrice(item.getPrice());
        dto.setQuantity(item.getQuantity());
        dto.setManufacturerId(item.getManufacturer().getId());
        return dto;
    }

    public Item toEntity(ItemDto dto, Country country) {
        Item item = new Item();
        item.setId(dto.getId());
        item.setName(dto.getName());
        item.setPrice(dto.getPrice());
        item.setQuantity(dto.getQuantity());
        item.setManufacturer(country);
        return item;
    }
}
