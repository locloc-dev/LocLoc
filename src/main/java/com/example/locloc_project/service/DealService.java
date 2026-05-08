package com.example.locloc_project.service;

import com.example.locloc_project.entity.Deal;

public interface DealService {

    Deal createDeal(Long requestId);

    Deal getDealByRequest(Long requestId);
}