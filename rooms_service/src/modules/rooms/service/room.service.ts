import { Injectable } from '@nestjs/common';
import { RpcException } from '@nestjs/microservices';
import { status } from '@grpc/grpc-js';
import { isUUID } from 'class-validator';
import { RoomMapper } from '../mapper/room.mapper';
import { RoomRepository } from '../repository/rooms.repository';
import { CreateRoomRequest } from '../dto/create-room.dto';
import { UpdateRoomRequest } from '../dto/update-room.dto';
import { RoomResponse } from '../dto/room-response.dto';

@Injectable()
export class RoomService {
  constructor(private readonly roomRepository: RoomRepository) {}

  async create(data: CreateRoomRequest): Promise<RoomResponse> {
    this.validateId(data.hotelId, 'hotel');
    this.validateId(data.roomTypeId, 'room type');

    const room = await this.roomRepository.create(RoomMapper.toEntity(data));

    return RoomMapper.toResponse(room);
  }

  async findAll(): Promise<RoomResponse[]> {
    const rooms = await this.roomRepository.findAll();

    return rooms.map((room) => RoomMapper.toResponse(room));
  }

  async findByHotelId(hotelId: string): Promise<RoomResponse[]> {
    this.validateId(hotelId, 'hotel');

    const rooms = await this.roomRepository.findByHotelId(hotelId);

    return rooms.map((room) => RoomMapper.toResponse(room));
  }

  async findByRoomTypeId(roomTypeId: string): Promise<RoomResponse[]> {
    this.validateId(roomTypeId, 'room type');

    const rooms = await this.roomRepository.findByRoomTypeId(roomTypeId);

    return rooms.map((room) => RoomMapper.toResponse(room));
  }

  async findOne(id: string): Promise<RoomResponse> {
    this.validateId(id, 'room');

    const room = await this.roomRepository.findById(id);

    if (!room) {
      throw new RpcException({
        code: status.NOT_FOUND,
        message: 'Room not found',
      });
    }

    return RoomMapper.toResponse(room);
  }

  async update(data: UpdateRoomRequest): Promise<RoomResponse> {
    this.validateId(data.id, 'room');

    const existingRoom = await this.roomRepository.findById(data.id);

    if (!existingRoom) {
      throw new RpcException({
        code: status.NOT_FOUND,
        message: 'Room not found',
      });
    }

    const updateData = RoomMapper.toUpdateEntity(data);

    const room = await this.roomRepository.update(data.id, updateData);

    if (!room) {
      throw new RpcException({
        code: status.NOT_FOUND,
        message: 'Room not found',
      });
    }

    return RoomMapper.toResponse(room);
  }

  async remove(id: string): Promise<{ id: string; message: string }> {
    this.validateId(id, 'room');

    const room = await this.roomRepository.delete(id);

    if (!room) {
      throw new RpcException({
        code: status.NOT_FOUND,
        message: 'Room not found',
      });
    }

    return {
      id: room._id,
      message: 'Room deleted successfully',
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
