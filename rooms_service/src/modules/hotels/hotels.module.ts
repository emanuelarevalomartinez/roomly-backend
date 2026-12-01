import { Module } from '@nestjs/common';
import { HotelsController } from './infrastructure/in/http/hotels.controller';
import { HotelApplicationService } from './application/services/hotels.application.service';
import { MongooseModule } from '@nestjs/mongoose';
import {
  HotelPersistenceEntity,
  HotelSchema,
} from './infrastructure/out/persistence/hotel.persistence.entity';
import { HotelUseCase } from './domain/ports/in/hotel.use-case';
import { HotelRepositoryPort } from './domain/ports/out/hotel.repository.port';
import { HotelMongooseRepository } from './infrastructure/out/hotel.mongoose.repository';
import { APP_FILTER } from '@nestjs/core';
import { DomainExceptionFilter } from '../../shared/filters/domain-exception.filter';

@Module({
  imports: [
    MongooseModule.forFeature([
      { name: HotelPersistenceEntity.name, schema: HotelSchema },
    ]),
  ],
  controllers: [HotelsController],
  providers: [
    {
      provide: HotelUseCase,
      useFactory: (repo: HotelRepositoryPort) =>
        new HotelApplicationService(repo),
      inject: [HotelRepositoryPort],
    },
    {
      provide: HotelRepositoryPort,
      useClass: HotelMongooseRepository,
    },
    {
      provide: APP_FILTER,
      useClass: DomainExceptionFilter,
    },
  ],
})
export class HotelsModule {}
