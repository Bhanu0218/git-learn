package com.example.docker_demo.controller;

import com.example.docker_demo.model.Item;
import com.example.docker_demo.servic.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping("/item")
    public Item getItems(@RequestBody Item item) {
        return itemService.create(item);
    }

}
