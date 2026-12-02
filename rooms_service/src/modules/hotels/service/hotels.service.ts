import { Injectable } from '@nestjs/common';
import { RpcException } from '@nestjs/microservices';
import { status } from '@grpc/grpc-js';
import { isUUID } from 'class-validator';

import { CreateHotelRequest } from '../dto/create-hotel.dto';
import { UpdateHotelRequest } from '../dto/update-hotel.dto';
import { HotelResponse } from '../dto/hotel-response.dto';
import { HotelsRepository } from '../repository/hotels.repository';
import { HotelStatus } from '../enums/hotel.status';
import { randomUUID } from 'crypto';
import { HotelMapper } from '../mapper/hotel.mapper';

@Injectable()
export class HotelsService {
  constructor(private readonly hotelsRepository: HotelsRepository) {}

  async create(data: CreateHotelRequest): Promise<HotelResponse> {
    const existingHotel = await this.hotelsRepository.findBySlug(data.slug);

    if (existingHotel) {
      throw new RpcException({
        code: status.ALREADY_EXISTS,
        message: 'A hotel with this slug already exists',
      });
    }

    const hotel = await this.hotelsRepository.create({
      _id: randomUUID(),
      name: data.name,
      slug: data.slug,
      description: data.description,
      address: data.address,
      city: data.city,
      country: data.country,
      starRating: data.starRating,
      status: data.status ?? HotelStatus.ACTIVE,
    });

    return HotelMapper.toResponse(hotel);
  }

  async findAll(): Promise<HotelResponse[]> {
    const hotels = await this.hotelsRepository.findAll();

    return hotels.map((hotel) => HotelMapper.toResponse(hotel));
  }

  async findOne(id: string): Promise<HotelResponse> {
    this.validateHotelId(id);

    const hotel = await this.hotelsRepository.findById(id);

    if (!hotel) {
      throw new RpcException({
        code: status.NOT_FOUND,
        message: 'Hotel not found',
      });
    }

    return HotelMapper.toResponse(hotel);
  }

  async update(data: UpdateHotelRequest): Promise<HotelResponse> {
    this.validateHotelId(data.id);

    const existingHotel = await this.hotelsRepository.findById(data.id);

    if (!existingHotel) {
      throw new RpcException({
        code: status.NOT_FOUND,
        message: 'Hotel not found',
      });
    }

    if (data.slug && data.slug !== existingHotel.slug) {
      const hotelWithSlug = await this.hotelsRepository.findBySlug(data.slug);

      if (hotelWithSlug) {
        throw new RpcException({
          code: status.ALREADY_EXISTS,
          message: 'A hotel with this slug already exists',
        });
      }
    }

    const { id, ...updateData } = data;

    const hotel = await this.hotelsRepository.update(id, updateData);

    if (!hotel) {
      throw new RpcException({
        code: status.NOT_FOUND,
        message: 'Hotel not found',
      });
    }

    return HotelMapper.toResponse(hotel);
  }

  async remove(id: string): Promise<{ id: string; message: string }> {
    this.validateHotelId(id);

    const hotel = await this.hotelsRepository.delete(id);

    if (!hotel) {
      throw new RpcException({
        code: status.NOT_FOUND,
        message: 'Hotel not found',
      });
    }

    return {
      id: hotel._id.toString(),
      message: 'Hotel deleted successfully',
    };
  }

  private validateHotelId(id: string): void {
    if (!id || !isUUID(id)) {
      throw new RpcException({
        code: status.INVALID_ARGUMENT,
        message: 'Invalid hotel ID',
      });
    }
  }
}
