package com.youtaste.service.impl;


import org.springframework.stereotype.Service;

import com.youtaste.domain.entity.MenuEntity;
import com.youtaste.repository.MenuRepository;
import com.youtaste.service.MenuService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MenuServiceImpl implements MenuService {

	private final MenuRepository menuRepository;

	
	@Override
	public MenuEntity save(MenuEntity menu) {
		// TODO Auto-generated method stub
		return menuRepository.save(menu);
	}

	
	

}
