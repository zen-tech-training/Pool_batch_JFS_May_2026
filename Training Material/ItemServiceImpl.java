package com.zensar.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zensar.dto.ItemDto;
import com.zensar.entity.ItemEntity;
import com.zensar.exception.InvalidItemIdException;
import com.zensar.repo.ItemRepository;

@Service
public class ItemServiceImpl implements ItemService {

	@Autowired
	ItemRepository itemRepository;
	
	@Override
	public List<ItemDto> getAllItems() {
		List<ItemEntity> itemEntityList = itemRepository.findAll();
		List<ItemDto> itemDtoList = new ArrayList<>();
		for(ItemEntity itemEntity: itemEntityList) {
			itemDtoList.add(getItemDto(itemEntity));
		}
		return itemDtoList;
	}

	private ItemDto getItemDto(ItemEntity itemEntity) {
		return new ItemDto(itemEntity.getId(), itemEntity.getName(), 
				itemEntity.getPrice(), itemEntity.getLocation());
	}
	private static List<ItemDto> items = new ArrayList<>();
	static {
		items.add(new ItemDto(1, "Chair", 2000, "Pune"));
		items.add(new ItemDto(2, "Table", 7000, "Indore"));
		items.add(new ItemDto(3, "TV", 50000, "Delhi"));
	}
	@Override
	public ItemDto getItemById(int itemId) {
		Optional<ItemEntity> opItemEntity = itemRepository.findById(itemId);
		if(opItemEntity.isPresent())
			return getItemDto(opItemEntity.get());
		else
			throw new InvalidItemIdException(""+itemId);
	}
	@Override
	public ItemDto createNewItem(ItemDto itemDto) {
		int max_item_id = items.stream().map(ItemDto::getId).reduce(Integer::max).get();
		itemDto.setId(max_item_id + 1);
		items.add(itemDto);
		return itemDto;
	}
	@Override
	public ItemDto updateItem(ItemDto itemDto, int itemId) {
		ItemDto originalItemDto = getItemById(itemId);
		if(originalItemDto!=null) {
			originalItemDto.setLocation(itemDto.getLocation());
			originalItemDto.setName(itemDto.getName());
			originalItemDto.setPrice(itemDto.getPrice());
			return originalItemDto;
		}
		return null;
	}
	@Override
	public boolean deleteItemById(int itemId) {
		ItemDto originalItemDto = getItemById(itemId);
		if(originalItemDto!=null) {
			items.remove(originalItemDto);
			return true;
		}
		return false;
	}
	@Override
	public ItemDto updateItemPrice(ItemDto itemDto, int itemId) {
		ItemDto originalItemDto = getItemById(itemId);
		if(originalItemDto!=null) {
			originalItemDto.setPrice(itemDto.getPrice());
			return originalItemDto;
		}
		return null;
	}
	@Override
	public List<ItemDto> searchItems(String name, String location) {
		return null;
	}
}






