package com.example.lab.services.impl;

import com.example.lab.Entity.Country;
import com.example.lab.Entity.Item;
import com.example.lab.dtos.ItemDto;
import com.example.lab.mappers.ItemMapping;
import com.example.lab.repositories.CountryRepository;
import com.example.lab.repositories.ItemRepository;
import com.example.lab.services.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final CountryRepository countryRepository;
    private final ItemMapping mapping;

    @Override
    public List<ItemDto> getAll() {
        return itemRepository.findAll()
                .stream()
                .map(mapping::toDto)
                .toList();
    }

    @Override
    public ItemDto getById(Long id) {
        Item item = itemRepository.findById(id).orElseThrow();
        return mapping.toDto(item);
    }

    @Override
    public void create(ItemDto dto) {
        Country country = countryRepository.findById(dto.getManufacturerId())
                .orElseThrow();
        Item item = mapping.toEntity(dto, country);
        itemRepository.save(item);
    }
}
