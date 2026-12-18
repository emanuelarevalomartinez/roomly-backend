import { IsNotEmpty, IsUUID } from 'class-validator';

export class FindRoomsByRoomTypeRequest {
  @IsNotEmpty({ message: 'roomTypeId is required' })
  @IsUUID('all', { message: 'roomTypeId must be a valid UUID' })
  roomTypeId: string;
}