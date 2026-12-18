// services/room_type.service.ts
import { Injectable } from '@nestjs/common';
import { RpcException } from '@nestjs/microservices';
import { status } from '@grpc/grpc-js';
import { isUUID } from 'class-validator';
import { Types } from 'mongoose';
import { RoomTypeRepository } from '../repository/room_type.repository';
import { RoomTypeResponse } from '../dto/room_type-response.dto';
import { RoomTypeMapper } from '../mapper/room_type.mapper';
import { CreateRoomTypeRequest } from '../dto/create-room_type.dto';
import { UpdateRoomTypeRequest } from '../dto/update-room_type.dto';

@Injectable()
export class RoomTypeService {
  constructor(private readonly roomTypeRepository: RoomTypeRepository) {}

  async create(data: CreateRoomTypeRequest): Promise<RoomTypeResponse> {

    const roomType = await this.roomTypeRepository.create(
      RoomTypeMapper.toEntity(data),
    );

    return RoomTypeMapper.toResponse(roomType);
  }

  async findAll(): Promise<RoomTypeResponse[]> {
    const roomTypes = await this.roomTypeRepository.findAll();

    return roomTypes.map((roomType) => RoomTypeMapper.toResponse(roomType));
  }

  async findByHotelId(hotelId: string): Promise<RoomTypeResponse[]> {
    this.validateId(hotelId, 'hotel');

    const roomTypes = await this.roomTypeRepository.findByHotelId(hotelId);

    return roomTypes.map((roomType) => RoomTypeMapper.toResponse(roomType));
  }

  async findOne(id: string): Promise<RoomTypeResponse> {
    this.validateId(id, 'room type');

    const roomType = await this.roomTypeRepository.findById(id);

    if (!roomType) {
      throw new RpcException({
        code: status.NOT_FOUND,
        message: 'Room type not found',
      });
    }

    return RoomTypeMapper.toResponse(roomType);
  }

  async update(data: UpdateRoomTypeRequest): Promise<RoomTypeResponse> {
    this.validateId(data.id, 'room type');

    const existingRoomType = await this.roomTypeRepository.findById(data.id);

    if (!existingRoomType) {
      throw new RpcException({
        code: status.NOT_FOUND,
        message: 'Room type not found',
      });
    }

    const updateData = RoomTypeMapper.toUpdateEntity(data);

    const roomType = await this.roomTypeRepository.update(
      data.id,
      updateData,
    );

    if (!roomType) {
      throw new RpcException({
        code: status.NOT_FOUND,
        message: 'Room type not found',
      });
    }

    return RoomTypeMapper.toResponse(roomType);
  }

  async remove(id: string): Promise<{ id: string; message: string }> {
    this.validateId(id, 'room type');

    const roomType = await this.roomTypeRepository.delete(id);

    if (!roomType) {
      throw new RpcException({
        code: status.NOT_FOUND,
        message: 'Room type not found',
      });
    }

    return {
      id: roomType._id.toString(),
      message: 'Room type deleted successfully',
    };
  }

  private validateId(id: string, entityName: string): void {
    if (!id || !isUUID(id)) {
      throw new RpcException({
        code: status.INVALID_ARGUMENT,
        message: `Invalid ${entityName} ID`,
      });
    }
  }
}