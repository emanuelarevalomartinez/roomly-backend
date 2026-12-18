import { Transform } from 'class-transformer';
import {
  IsEnum,
  IsInt,
  IsNotEmpty,
  IsOptional,
  IsString,
  IsUUID,
  MaxLength,
  Min,
} from 'class-validator';
import { blankToUndefined } from '../../../shared/functions/utils';
import { RoomStatus } from '../enums/room.status';

export class CreateRoomRequest {
  @IsNotEmpty({ message: 'hotelId is required' })
  @IsUUID('all', { message: 'hotelId must be a valid UUID' })
  hotelId: string;

  @IsNotEmpty({ message: 'roomTypeId is required' })
  @IsUUID('all', { message: 'roomTypeId must be a valid UUID' })
  roomTypeId: string;

  @IsNotEmpty({ message: 'roomNumber is required' })
  @IsString()
  @MaxLength(20, { message: 'roomNumber must not exceed 20 characters' })
  roomNumber: string;

  @Transform(blankToUndefined)
  @IsOptional()
  @IsInt({ message: 'floor must be an integer' })
  @Min(0, { message: 'floor must be >= 0' })
  floor?: number;

  @Transform(blankToUndefined)
  @IsOptional()
  @IsEnum(RoomStatus, {
    message: 'status must be ACTIVE, MAINTENANCE or INACTIVE',
  })
  status?: RoomStatus;
}
