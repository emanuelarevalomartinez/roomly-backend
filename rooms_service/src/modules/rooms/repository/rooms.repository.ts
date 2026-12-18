import { Injectable } from '@nestjs/common';
import { InjectModel } from '@nestjs/mongoose';
import { Model } from 'mongoose';
import { RoomDocument, RoomEntity } from '../entities/room.entity';

@Injectable()
export class RoomRepository {
  constructor(
    @InjectModel(RoomEntity.name)
    private readonly roomModel: Model<RoomDocument>,
  ) {}

  async create(data: Partial<RoomEntity>): Promise<RoomDocument> {
    const room = new this.roomModel(data);
    return room.save();
  }

  async findAll(): Promise<RoomDocument[]> {
    return this.roomModel.find().sort({ createdAt: -1 }).exec();
  }

  async findById(id: string): Promise<RoomDocument | null> {
    return this.roomModel.findById(id).exec();
  }

  async update(
    id: string,
    data: Partial<RoomEntity>,
  ): Promise<RoomDocument | null> {
    return this.roomModel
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

  async delete(id: string): Promise<RoomDocument | null> {
    return this.roomModel.findByIdAndDelete(id).exec();
  }

  async existsById(id: string): Promise<boolean> {
    const result = await this.roomModel.exists({ _id: id });
    return Boolean(result);
  }

  async findByHotelId(hotelId: string): Promise<RoomDocument[]> {
    return this.roomModel.find({ hotelId }).sort({ createdAt: -1 }).exec();
  }

  async existsByHotelId(hotelId: string): Promise<boolean> {
    const result = await this.roomModel.exists({ hotelId });
    return Boolean(result);
  }

  async findByRoomTypeId(roomTypeId: string): Promise<RoomDocument[]> {
    return this.roomModel.find({ roomTypeId }).sort({ createdAt: -1 }).exec();
  }

  async existsByRoomTypeId(roomTypeId: string): Promise<boolean> {
    const result = await this.roomModel.exists({ roomTypeId });
    return Boolean(result);
  }

  async findByRoomNumber(roomNumber: string): Promise<RoomDocument | null> {
    return this.roomModel.findOne({ roomNumber }).exec();
  }
}
