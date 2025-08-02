//package org.example.service;
//
//import lombok.RequiredArgsConstructor;
//import org.example.domain.Item;
//import org.example.domain.Supplier;
//import org.example.domain.SupplierRepository;
//
//import org.example.dto.*;
//import org.example.exception.ItemNotFoundException;
//import org.example.exception.SupplierNotFoundException;
//import org.modelmapper.ModelMapper;
//import org.example.dto.SupplierRequestDto;
//import org.example.dto.SupplierResponseDto;
//import org.example.domain.SupplierRepository;
//import org.modelmapper.ModelMapper;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//@Service("supplierService")
//@RequiredArgsConstructor
//@Transactional(readOnly = true)
//public class SupplierServiceImpl implements SupplierService{
//    private final SupplierRepository supplierRepository;
//    private final ModelMapper modelMapper;
//
//    @Override
//    @Transactional
//    public SupplierResponseDto save(SupplierRequestDto supplierRequestDto) {
//        Supplier supplier = modelMapper.map(supplierRequestDto, Supplier.class);
//
//        return convertToDto(supplierRepository.save(supplier));
//    }
//    public SupplierResponseDto findById(Long id) {
//        Supplier supplier = supplierRepository.findById(id)
//                .orElseThrow(() -> new SupplierNotFoundException(id));
//        return convertToDto(supplier);
//    }
//
//    /*
//Для конвертации в ДТО используем библиотеку modelMapper, подключаем ее через maven, файл pom
// */
//    private SupplierResponseDto convertToDto(Supplier supplier) {
//        SupplierResponseDto dto = modelMapper.map(supplier, SupplierResponseDto.class);
////        if (book.getBorrower() != null) {
////            dto.setBorrowerUsername(book.getBorrower().getUsername());
////        }
//        return dto;
//    }
//}
