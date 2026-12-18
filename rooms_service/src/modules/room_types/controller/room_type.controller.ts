import { Controller, Logger } from '@nestjs/common';
import { GrpcMethod } from '@nestjs/microservices';
import { RoomTypeService } from '../service/room_type.service';
import { CreateRoomTypeRequest } from '../dto/create-room_type.dto';
import { RoomTypeIdRequest } from '../dto/room_type-id.dto';
import { UpdateRoomTypeRequest } from '../dto/update-room_type.dto';

@Controller()
export class RoomTypeController {
  private readonly logger = new Logger(RoomTypeController.name);

  constructor(private readonly roomTypeService: RoomTypeService) {}

  @GrpcMethod('RoomTypeService', 'CreateRoomType')
  async create(data: CreateRoomTypeRequest) {
    this.logger.log(`CreateRoomType request: ${JSON.stringify(data)}`);
    return this.roomTypeService.create(data);
  }

  @GrpcMethod('RoomTypeService', 'FindAllRoomTypes')
  async findAll() {
    const roomTypes = await this.roomTypeService.findAll();
    return { roomTypes };
  }

  @GrpcMethod('RoomTypeService', 'FindRoomTypeById')
  async findOne(data: RoomTypeIdRequest) {
    return this.roomTypeService.findOne(data.id);
  }

  @GrpcMethod('RoomTypeService', 'FindRoomTypesByHotel')
  async findByHotel(data: { hotelId: string }) {
    return {
      roomTypes: await this.roomTypeService.findByHotelId(data.hotelId),
    };
  }

  @GrpcMethod('RoomTypeService', 'UpdateRoomType')
  async update(data: UpdateRoomTypeRequest) {
    return this.roomTypeService.update(data);
  }

  @GrpcMethod('RoomTypeService', 'DeleteRoomType')
  async remove(data: RoomTypeIdRequest) {
    return this.roomTypeService.remove(data.id);
  }
}
