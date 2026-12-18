import { PartialType } from '@nestjs/mapped-types';
import { IsNotEmpty, IsUUID } from 'class-validator';
import { CreateRoomTypeRequest } from './create-room_type.dto';

export class UpdateRoomTypeRequest extends PartialType(CreateRoomTypeRequest) {
  @IsNotEmpty({ message: 'id is required' })
  @IsUUID('all', { message: 'id must be a valid UUID' })
  id: string;
}