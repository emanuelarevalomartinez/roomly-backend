import {
  Controller,
  Get,
  Post,
  Body,
  Patch,
  Param,
  Delete,
} from '@nestjs/common';
import { HotelUseCase } from '../../../domain/ports/in/hotel.use-case';
import { CreateHotelRequest } from './dto/create-hotel.dto';
import { HotelWebMapper } from './mappers/hotel.web.wrapper';
import { HotelResponse } from './dto/hotel.response';

@Controller('hotels')
export class HotelsController {
  constructor(private readonly hotelUseCase: HotelUseCase) {}

  @Post()
  async create(@Body() dto: CreateHotelRequest): Promise<HotelResponse> {
    const hotel = await this.hotelUseCase.create({
      name: dto.name,
      slug: dto.slug,
      description: dto.description,
      address: dto.address,
      city: dto.city,
      country: dto.country,
      starRating: dto.starRating,
    });
    return HotelWebMapper.toResponse(hotel);
  }

  @Get(':id')
  async findOne(@Param('id') id: string): Promise<HotelResponse> {
    return HotelWebMapper.toResponse(await this.hotelUseCase.findById(id));
  }

  /*  @Patch(':id')
  update(@Param('id') id: string, @Body() updateHotelDto: UpdateHotelDto) {
    return this.hotelUseCase.update(id, updateHotelDto);
  } */

  @Get()
  async findAll(): Promise<HotelResponse[]> {
    return (await this.hotelUseCase.findAll()).map(HotelWebMapper.toResponse);
  }

  @Delete(':id')
  async remove(@Param('id') id: string): Promise<void> {
    return await this.hotelUseCase.delete(id);
  }
}
