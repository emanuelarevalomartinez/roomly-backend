import { PartialType } from '@nestjs/mapped-types';
import { CreateHotelRequest } from './create-hotel.dto.js';

export class UpdateHotelRequest extends PartialType(CreateHotelRequest) {}
