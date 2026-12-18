import { Transform } from 'class-transformer';
import {
  ArrayMaxSize,
  IsArray,
  IsEnum,
  IsInt,
  IsUUID,
  IsNotEmpty,
  IsOptional,
  IsString,
  Matches,
  Max,
  MaxLength,
  Min,
  MinLength,
} from 'class-validator';
import { blankToUndefined } from '../../../shared/functions/utils';
import { RoomTypeStatus } from '../enums/room_type.status';

export class CreateRoomTypeRequest {
  @IsNotEmpty({ message: 'hotelId is required' })
  @IsUUID('all', { message: 'hotelId must be a valid UUID' })
  hotelId: string;

  @IsNotEmpty({ message: 'name is required' })
  @IsString()
  @MinLength(1)
  @MaxLength(100, { message: 'name must not exceed 100 characters' })
  name: string;

  @Transform(blankToUndefined)
  @IsOptional()
  @IsString()
  @MaxLength(1000, { message: 'description must not exceed 1000 characters' })
  description?: string;

  @IsInt({ message: 'capacity must be an integer' })
  @Min(1, { message: 'capacity must be >= 1' })
  @Max(20, { message: 'capacity must be <= 20' })
  capacity: number;

  @Transform(blankToUndefined)
  @IsOptional()
  @IsString()
  @MaxLength(100, { message: 'bedConfiguration must not exceed 100 characters' })
  bedConfiguration?: string;

  @IsOptional()
  @IsArray({ message: 'amenities must be an array of strings' })
  @IsString({ each: true, message: 'each amenity must be a string' })
  @ArrayMaxSize(30, { message: 'amenities must contain at most 30 elements' })
  amenities?: string[];

  @IsNotEmpty({ message: 'basePrice is required' })
  @IsString({ message: 'basePrice must be a decimal string (e.g. "150.50")' })
  @Matches(/^\d+(\.\d{1,2})?$/, {
    message: 'basePrice must be a positive decimal with up to 2 decimals',
  })
  basePrice: string;

  @IsNotEmpty({ message: 'currency is required' })
  @IsString()
  @MinLength(3)
  @MaxLength(3, { message: 'currency must be exactly 3 characters (ISO 4217)' })
  @Matches(/^[A-Z]{3}$/, {
    message: 'currency must be a valid ISO 4217 code (e.g. USD, EUR, CRC)',
  })
  currency: string;

  @IsOptional()
  @IsEnum(RoomTypeStatus, {
    message: 'status must be ACTIVE or INACTIVE',
  })
  status?: RoomTypeStatus;
}