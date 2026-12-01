import { Prop, Schema, SchemaFactory } from '@nestjs/mongoose';
import { HydratedDocument } from 'mongoose';
import { HotelStatus } from '../../../domain/enums/hotel.status';

export type HotelDocument = HydratedDocument<HotelPersistenceEntity>;

@Schema({
  collection: 'hotels',
  _id: false,
  timestamps: false,
})
export class HotelPersistenceEntity {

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

  @Prop({ type: Date, required: true })
  createdAt: Date;

  @Prop({ type: Date, required: true })
  updatedAt: Date;
}

export const HotelSchema = SchemaFactory.createForClass(HotelPersistenceEntity);