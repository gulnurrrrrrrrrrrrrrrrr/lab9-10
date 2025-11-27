package com.example.lab.services;

import com.example.lab.Entity.Country;
import java.util.List;

public interface CountryService {
    List<Country> getAll();
    Country getById(Long id);
}