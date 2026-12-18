import { PartialType } from '@nestjs/mapped-types';
import { IsNotEmpty, IsUUID } from 'class-validator';
import { CreateRoomRequest } from './create-room.dto';

export class UpdateRoomRequest extends PartialType(CreateRoomRequest) {
  @IsNotEmpty({ message: 'id is required' })
  @IsUUID('all', { message: 'id must be a valid UUID' })
  id: string;
}