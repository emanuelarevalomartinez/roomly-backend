import { PartialType } from '@nestjs/mapped-types';
import { IsNotEmpty, IsUUID } from 'class-validator';
import { CreateHotelRequest } from './create-hotel.dto';

export class UpdateHotelRequest extends PartialType(CreateHotelRequest) {
  @IsNotEmpty({ message: 'id is required' })
  @IsUUID('all', { message: 'id must be a valid UUID' })
  id: string;
}
