import { Module } from '@nestjs/common';
import { HotelsService } from './service/hotels.service';
import { HotelsController } from './controller/hotels.controller';
import { MongooseModule } from '@nestjs/mongoose';
import { HotelEntity, HotelSchema } from './entities/hotel.entity';
import { HotelsRepository } from './repository/hotels.repository';

@Module({
  imports: [
    MongooseModule.forFeature([
      {
        name: HotelEntity.name,
        schema: HotelSchema,
      },
    ]),
  ],
  controllers: [HotelsController],
  providers: [HotelsService, HotelsRepository],
  exports: [HotelsService],
})
export class HotelsModule {}
