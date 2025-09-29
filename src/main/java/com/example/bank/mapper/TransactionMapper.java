package com.example.bank.mapper;

import com.example.bank.DTO.TransactionDTO;
import com.example.bank.entity.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface TransactionMapper {
    TransactionMapper INSTANCE= Mappers.getMapper(TransactionMapper.class);
    TransactionDTO toDTO(Transaction transaction);
}