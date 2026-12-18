import { Injectable } from '@nestjs/common';
import { InjectModel } from '@nestjs/mongoose';
import { RoomTypeDocument, RoomTypeEntity } from '../entities/room_type.entity';
import { Model, Types } from 'mongoose';

@Injectable()
export class RoomTypeRepository {
  constructor(
    @InjectModel(RoomTypeEntity.name)
    private readonly roomTypeModel: Model<RoomTypeDocument>,
  ) {}

  async create(data: Partial<RoomTypeEntity>): Promise<RoomTypeDocument> {
    const hotel = new this.roomTypeModel(data);
    return hotel.save();
  }

  async findAll(): Promise<RoomTypeDocument[]> {
    return this.roomTypeModel.find().sort({ createdAt: -1 }).exec();
  }

  async findById(id: string): Promise<RoomTypeDocument | null> {
    return this.roomTypeModel.findById(id).exec();
  }

  async update(
    id: string,
    data: Partial<RoomTypeEntity>,
  ): Promise<RoomTypeDocument | null> {
    return this.roomTypeModel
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

  async delete(id: string): Promise<RoomTypeDocument | null> {
    return this.roomTypeModel.findByIdAndDelete(id).exec();
  }

  async existsById(id: string): Promise<boolean> {
    const result = await this.roomTypeModel.exists({ _id: id });

    return Boolean(result);
  }

  async findByHotelId(hotelId: string): Promise<RoomTypeDocument[]> {
    return this.roomTypeModel.find({ hotelId }).sort({ createdAt: -1 }).exec();
  }

  async existsByHotelId(hotelId: string): Promise<boolean> {
    const result = await this.roomTypeModel.exists({ hotelId });
    return Boolean(result);
  }
}
