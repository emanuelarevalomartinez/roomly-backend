import { Prop, Schema, SchemaFactory } from '@nestjs/mongoose';
import { HotelStatus } from '../enums/hotel.status';
import { HydratedDocument } from 'mongoose';

export type HotelDocument = HydratedDocument<HotelEntity>;

@Schema({
  collection: 'hotels',
  timestamps: true,
  versionKey: false,
})
export class HotelEntity {
  @Prop({ type: String, required: true })
  _id: string;

  @Prop({ type: String, required: true, maxlength: 120 })
  name: string;

  @Prop({ type: String, required: true, unique: true, maxlength: 150 })
  slug: string;

  @Prop({ type: String, required: false, maxlength: 2000 })
  description?: string;

  @Prop({ type: String, required: true, maxlength: 255 })
  address: string;

  @Prop({ type: String, required: true, maxlength: 100 })
  city: string;

  @Prop({ type: String, required: true, maxlength: 100 })
  country: string;

  @Prop({ type: Number, required: true, min: 1, max: 5 })
  starRating: number;

  @Prop({
    type: String,
    required: true,
    enum: HotelStatus,
    default: HotelStatus.ACTIVE,
  })
  status: HotelStatus;

  createdAt: Date;
  updatedAt: Date;
}

export const HotelSchema = SchemaFactory.createForClass(HotelEntity);
