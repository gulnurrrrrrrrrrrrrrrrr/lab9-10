package com.example.lab.services;

import com.example.lab.Entity.Item;
import com.example.lab.dtos.ItemDto;

import java.util.List;

public interface ItemService {
    List<ItemDto> getAll();
    ItemDto getById(Long id);
    void create(ItemDto dto);
}
