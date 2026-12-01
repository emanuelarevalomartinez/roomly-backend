import { Injectable } from '@nestjs/common';
import { InjectModel } from '@nestjs/mongoose';
import { Model } from 'mongoose';

import { HotelPersistenceMapper } from './mappers/hotel.persistence.mapper';
import { HotelRepositoryPort } from '../../domain/ports/out/hotel.repository.port';
import {
  HotelDocument,
  HotelPersistenceEntity,
} from './persistence/hotel.persistence.entity';
import { Hotel } from '../../domain/entities/hotel.entity';

@Injectable()
export class HotelMongooseRepository implements HotelRepositoryPort {
  constructor(
    @InjectModel(HotelPersistenceEntity.name)
    private readonly hotelModel: Model<HotelDocument>,
  ) {}

  async save(hotel: Hotel): Promise<Hotel> {
    const persistence = HotelPersistenceMapper.toPersistence(hotel);

    const doc = await this.hotelModel
      .findOneAndUpdate({ _id: hotel.id }, persistence, {
        new: true,
        upsert: true,
        runValidators: true,
      })
      .exec();

    return HotelPersistenceMapper.toDomain(doc);
  }

  async findById(id: string): Promise<Hotel | null> {
    const doc = await this.hotelModel.findById(id).exec();
    return doc ? HotelPersistenceMapper.toDomain(doc) : null;
  }

  async findAll(): Promise<Hotel[]> {
    const docs = await this.hotelModel.find().exec();
    return docs.map((doc) => HotelPersistenceMapper.toDomain(doc));
  }

  async findBySlug(slug: string): Promise<Hotel | null> {
    const doc = await this.hotelModel.findOne({ slug }).exec();
    return doc ? HotelPersistenceMapper.toDomain(doc) : null;
  }

  async deleteById(id: string): Promise<void> {
    await this.hotelModel.findByIdAndDelete(id).exec();
  }
}
