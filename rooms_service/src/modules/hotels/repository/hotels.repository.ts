import { Injectable } from '@nestjs/common';
import { InjectModel } from '@nestjs/mongoose';
import { Model } from 'mongoose';

import { HotelDocument, HotelEntity } from '../entities/hotel.entity';

@Injectable()
export class HotelsRepository {
  constructor(
    @InjectModel(HotelEntity.name)
    private readonly hotelModel: Model<HotelDocument>,
  ) {}

  async create(data: Partial<HotelEntity>): Promise<HotelDocument> {
    const hotel = new this.hotelModel(data);
    return hotel.save();
  }

  async findAll(): Promise<HotelDocument[]> {
    return this.hotelModel.find().sort({ createdAt: -1 }).exec();
  }

  async findById(id: string): Promise<HotelDocument | null> {
    return this.hotelModel.findById(id).exec();
  }

  async findBySlug(slug: string): Promise<HotelDocument | null> {
    return this.hotelModel.findOne({ slug }).exec();
  }

  async update(
    id: string,
    data: Partial<HotelEntity>,
  ): Promise<HotelDocument | null> {
    return this.hotelModel
      .findByIdAndUpdate(
        id,
        { $set: data },
        {
          new: true,
          runValidators: true,
        },
      )
      .exec();
  }

  async delete(id: string): Promise<HotelDocument | null> {
    return this.hotelModel.findByIdAndDelete(id).exec();
  }

  async existsById(id: string): Promise<boolean> {
    const result = await this.hotelModel.exists({ _id: id });

    return Boolean(result);
  }
}
