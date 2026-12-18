import { IsNotEmpty, IsUUID } from 'class-validator';

export class FindRoomsByHotelRequest {
  @IsNotEmpty({ message: 'hotelId is required' })
  @IsUUID('all', { message: 'hotelId must be a valid UUID' })
  hotelId: string;
}