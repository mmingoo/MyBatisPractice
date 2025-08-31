package hello.itemservice.repository.mybatis;

import hello.itemservice.domain.Item;
import hello.itemservice.repository.ItemSearchCond;
import hello.itemservice.repository.ItemUpdateDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface ItemMapper {

    void save(Item item);

    void update(@Param("id") Long id , @Param("ItemUpdateDto")ItemUpdateDto itemUpdateDto);

    Optional<Item> findById(@Param("id") Long id);

    List<Item> findAll(ItemSearchCond itemSearchCond);

}
