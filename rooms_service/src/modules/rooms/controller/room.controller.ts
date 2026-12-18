import { Controller, Logger } from '@nestjs/common';
import { GrpcMethod } from '@nestjs/microservices';
import { RoomService } from '../service/room.service';
import { CreateRoomRequest } from '../dto/create-room.dto';
import { RoomIdRequest } from '../dto/room-id.dto';
import { UpdateRoomRequest } from '../dto/update-room.dto';
import { FindRoomsByHotelRequest } from '../dto/find-room-by-hotel-id.dto';
import { FindRoomsByRoomTypeRequest } from '../dto/find-room-by-room-type.dto';

@Controller()
export class RoomController {
  private readonly logger = new Logger(RoomController.name);

  constructor(private readonly roomService: RoomService) {}

  @GrpcMethod('RoomService', 'CreateRoom')
  async create(data: CreateRoomRequest) {
    this.logger.log(`CreateRoom request: ${JSON.stringify(data)}`);
    return this.roomService.create(data);
  }

  @GrpcMethod('RoomService', 'FindAllRooms')
  async findAll() {
    const rooms = await this.roomService.findAll();
    return { rooms };
  }

  @GrpcMethod('RoomService', 'FindRoomById')
  async findOne(data: RoomIdRequest) {
    return this.roomService.findOne(data.id);
  }

  @GrpcMethod('RoomService', 'FindRoomsByHotel')
  async findByHotel(data: FindRoomsByHotelRequest) {
    this.logger.log(`FindRoomsByHotel request: ${JSON.stringify(data)}`);
    return {
      rooms: await this.roomService.findByHotelId(data.hotelId),
    };
  }

  @GrpcMethod('RoomService', 'FindRoomsByRoomType')
  async findByRoomType(data: FindRoomsByRoomTypeRequest) {
    this.logger.log(`FindRoomsByRoomType request: ${JSON.stringify(data)}`);
    return {
      rooms: await this.roomService.findByRoomTypeId(data.roomTypeId),
    };
  }

  @GrpcMethod('RoomService', 'UpdateRoom')
  async update(data: UpdateRoomRequest) {
    this.logger.log(`UpdateRoom request: ${JSON.stringify(data)}`);
    return this.roomService.update(data);
  }

  @GrpcMethod('RoomService', 'DeleteRoom')
  async remove(data: RoomIdRequest) {
    return this.roomService.remove(data.id);
  }
}
