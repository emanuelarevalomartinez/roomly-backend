import { Controller, Logger } from '@nestjs/common';
import { GrpcMethod } from '@nestjs/microservices';

import { CreateHotelRequest } from '../dto/create-hotel.dto';
import { HotelIdRequest } from '../dto/hotel-id.dto';
import { UpdateHotelRequest } from '../dto/update-hotel.dto';
import { HotelsService } from '../service/hotels.service';

@Controller()
export class HotelsController {
  private readonly logger = new Logger(HotelsController.name);

  constructor(private readonly hotelsService: HotelsService) {}

  @GrpcMethod('HotelService', 'CreateHotel')
  async create(data: CreateHotelRequest) {
    this.logger.log(`CreateHotel request: ${JSON.stringify(data)}`);
    return this.hotelsService.create(data);
  }

  @GrpcMethod('HotelService', 'FindAllHotels')
  async findAll() {
    const hotels = await this.hotelsService.findAll();

    return { hotels };
  }

  @GrpcMethod('HotelService', 'FindHotelById')
  async findOne(data: HotelIdRequest) {
    return this.hotelsService.findOne(data.id);
  }

  @GrpcMethod('HotelService', 'UpdateHotel')
  async update(data: UpdateHotelRequest) {
    return this.hotelsService.update(data);
  }

  @GrpcMethod('HotelService', 'DeleteHotel')
  async remove(data: HotelIdRequest) {
    return this.hotelsService.remove(data.id);
  }
}
