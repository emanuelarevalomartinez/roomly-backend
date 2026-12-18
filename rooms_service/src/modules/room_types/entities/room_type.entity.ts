import { Prop, Schema, SchemaFactory } from '@nestjs/mongoose';
import { HydratedDocument, Types } from 'mongoose';
import { RoomTypeStatus } from '../enums/room_type.status';

export type RoomTypeDocument = HydratedDocument<RoomTypeEntity>;

@Schema({
  collection: 'room_types',
  timestamps: true,
  versionKey: false,
})
export class RoomTypeEntity {
  @Prop({ type: String, required: true })
  _id: string;

  @Prop({ type: String, required: true, ref: 'HotelEntity' })
  hotelId: string;

  @Prop({ type: String, required: true, maxlength: 100 })
  name: string;

  @Prop({ type: String, required: false, maxlength: 1000 })
  description?: string;

  @Prop({ type: Number, required: true, min: 1, max: 20 })
  capacity: number;

  @Prop({ type: String, required: false, maxlength: 100 })
  bedConfiguration?: string;

  @Prop({
    type: [String],
    required: false,
    default: [],
    validate: {
      validator: (arr: string[]) => Array.isArray(arr) && arr.length <= 30,
      message: 'amenities must contain at most 30 elements',
    },
  })
  amenities: string[];

  @Prop({ type: Types.Decimal128, required: true, min: 0 })
  basePrice: Types.Decimal128;

  @Prop({
    type: String,
    required: true,
    minlength: 3,
    maxlength: 3,
    match: /^[A-Z]{3}$/,
    uppercase: true,
  })
  currency: string;

  @Prop({
    type: String,
    required: true,
    enum: RoomTypeStatus,
    default: RoomTypeStatus.ACTIVE,
  })
  status: RoomTypeStatus;

  createdAt: Date;
  updatedAt: Date;
}

export const RoomTypeSchema = SchemaFactory.createForClass(RoomTypeEntity);
