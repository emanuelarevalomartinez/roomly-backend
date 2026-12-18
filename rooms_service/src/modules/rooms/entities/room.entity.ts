import { Prop, Schema, SchemaFactory } from '@nestjs/mongoose';
import { HydratedDocument } from 'mongoose';
import { RoomStatus } from '../enums/room.status';

export type RoomDocument = HydratedDocument<RoomEntity>;

@Schema({
  collection: 'rooms',
  timestamps: true,
  versionKey: false,
})
export class RoomEntity {
  @Prop({ type: String, required: true })
  _id: string;

  @Prop({ type: String, required: true, ref: 'HotelEntity' })
  hotelId: string;

  @Prop({ type: String, required: true, ref: 'RoomTypeEntity' })
  roomTypeId: string;

  @Prop({ type: String, required: true, maxlength: 20 })
  roomNumber: string;

  @Prop({ type: Number, required: false })
  floor?: number;

  @Prop({
    type: String,
    required: true,
    enum: RoomStatus,
    default: RoomStatus.ACTIVE,
  })
  status: RoomStatus;

  createdAt: Date;
  updatedAt: Date;
}

export const RoomSchema = SchemaFactory.createForClass(RoomEntity);