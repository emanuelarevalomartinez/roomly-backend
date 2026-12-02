import { Transform } from 'class-transformer';
import {
  IsEnum,
  IsInt,
  IsNotEmpty,
  IsOptional,
  IsString,
  Max,
  MaxLength,
  Min,
  MinLength,
} from 'class-validator';
import { HotelStatus } from '../enums/hotel.status';
import { blankToUndefined } from '../../../shared/functions/utils';

export class CreateHotelRequest {
  @IsNotEmpty({ message: 'name is required' })
  @IsString()
  @MinLength(1)
  @MaxLength(120, { message: 'name must not exceed 120 characters' })
  name: string;

  @IsNotEmpty({ message: 'slug is required' })
  @IsString()
  @MaxLength(150, { message: 'slug must not exceed 150 characters' })
  slug: string;

  @Transform(blankToUndefined)
  @IsOptional()
  @IsString()
  @MaxLength(2000, { message: 'description must not exceed 2000 characters' })
  description?: string;

  @IsNotEmpty({ message: 'address is required' })
  @IsString()
  @MaxLength(255, { message: 'address must not exceed 255 characters' })
  address: string;

  @IsNotEmpty({ message: 'city is required' })
  @IsString()
  @MaxLength(100, { message: 'city must not exceed 100 characters' })
  city: string;

  @IsNotEmpty({ message: 'country is required' })
  @IsString()
  @MaxLength(100, { message: 'country must not exceed 100 characters' })
  country: string;

  @IsInt({ message: 'starRating must be an integer' })
  @Min(1, { message: 'starRating must be >= 1' })
  @Max(5, { message: 'starRating must be <= 5' })
  starRating: number;

  @IsOptional()
  @IsEnum(HotelStatus, {
    message: 'status must be ACTIVE or INACTIVE',
  })
  status: HotelStatus;
}
