package com.example.docker_demo.servic;

import com.example.docker_demo.model.Item;
import com.example.docker_demo.repo.ItemRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepo itemRepo;


    public Item create(Item item) {
        return itemRepo.save(item);
    }
}
