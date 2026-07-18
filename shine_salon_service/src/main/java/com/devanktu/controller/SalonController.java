package com.devanktu.controller;

import com.devanktu.client.UserFeignClient;
import com.devanktu.domain.Salon;
import com.devanktu.mapper.SalonMapper;
import com.devanktu.payload.request.SalonDto;
import com.devanktu.payload.request.UserDto;
import com.devanktu.service.SalonService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class SalonController {

    private final SalonService salonService;
    private final UserFeignClient userFeignClient;

    public SalonController(SalonService salonService, UserFeignClient userFeignClient) {
        this.salonService = salonService;
        this.userFeignClient = userFeignClient;
    }

    @PostMapping("/salons")
    public ResponseEntity<SalonDto> createSalon(@RequestBody SalonDto salonDto,
                                                @RequestHeader("Authorization") String jwt) throws Exception {
        UserDto userDto = this.userFeignClient.getUserProfile(jwt).getBody();
        Salon salon = this.salonService.createSalon(salonDto, userDto);
        SalonDto salonDto1 = SalonMapper.mapToDto(salon);
        return ResponseEntity.ok(salonDto1);
    }

    @PutMapping("/salons/{salonId}")
    public ResponseEntity<SalonDto> updateSalon(@PathVariable Long salonId,
                                                @RequestBody SalonDto salonDto,
                                                @RequestHeader("Authorization") String jwt) throws Exception {

        UserDto userDto = this.userFeignClient.getUserProfile(jwt).getBody();

        Salon salon = this.salonService.updateSalon(salonDto, userDto, salonId);

        SalonDto mapped = SalonMapper.mapToDto(salon);

        return ResponseEntity.ok(mapped);
    }

    @GetMapping("/salons")
    public ResponseEntity<List<SalonDto>> getSalons() {
        List<Salon> salons = this.salonService.getAllSalons();
        List<SalonDto> salonDtoList = salons.stream().map(
                (salon) -> {
                    SalonDto salonDto = SalonMapper.mapToDto(salon);
                    return salonDto;
                }
        ).toList();
        return ResponseEntity.ok(salonDtoList);
    }

    @GetMapping("/salons/{id}")
    public ResponseEntity<SalonDto> getSalonById(@PathVariable("id") Long salonId) throws Exception {
        Salon salon = this.salonService.getSalonById(salonId);
        SalonDto salonDto = SalonMapper.mapToDto(salon);
        return ResponseEntity.ok(salonDto);
    }

    @GetMapping("/salons/search")
    public ResponseEntity<List<SalonDto>> searchSalon(@RequestParam("city") String city) {
        List<Salon> salons = this.salonService.searchSalonByCity(city);
        List<SalonDto> salonDtoList = salons.stream().map(
                (salon) -> {
                    SalonDto salonDto = SalonMapper.mapToDto(salon);
                    return salonDto;
                }
        ).toList();
        return ResponseEntity.ok(salonDtoList);
    }

    @GetMapping("/salons/owner")
    public ResponseEntity<SalonDto> getSalonByOwnerId(@RequestHeader("Authorization") String jwt) throws Exception {
        UserDto userDto = this.userFeignClient.getUserProfile(jwt).getBody();
        if (userDto == null) {
            throw new Exception("User not found from jwt");
        }
        Salon salon = this.salonService.getSalonByOwnerId(userDto.getId());
        if (salon == null) {
            throw new RuntimeException("Salon not found for this owner");
        }

        SalonDto salonDto = SalonMapper.mapToDto(salon);

        return ResponseEntity.ok(salonDto);
    }

    @DeleteMapping("/salons/{id}")
    public ResponseEntity<Void> deleteSalon(@PathVariable Long id) throws Exception {
        Salon salon = this.salonService.deleteSalonById(id);
        return ResponseEntity.ok().build();
    }

}
