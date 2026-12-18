import { Types } from 'mongoose';
import { RoomTypeResponse } from '../dto/room_type-response.dto';
import { RoomTypeDocument, RoomTypeEntity } from '../entities/room_type.entity';
import { CreateRoomTypeRequest } from '../dto/create-room_type.dto';
import { RoomTypeStatus } from '../enums/room_type.status';
import { UpdateRoomTypeRequest } from '../dto/update-room_type.dto';
import { randomUUID } from 'crypto';

export class RoomTypeMapper {
  static toEntity(data: CreateRoomTypeRequest): Partial<RoomTypeEntity> {
    return {
      _id: randomUUID(),
      hotelId: data.hotelId,
      name: data.name,
      description: data.description,
      capacity: data.capacity,
      bedConfiguration: data.bedConfiguration,
      amenities: data.amenities ?? [],
      basePrice: Types.Decimal128.fromString(data.basePrice),
      currency: data.currency,
      status: data.status ?? RoomTypeStatus.ACTIVE,
    };
  }

  static toUpdateEntity(data: UpdateRoomTypeRequest): Partial<RoomTypeEntity> {
    const result: Partial<RoomTypeEntity> = {};

    if (data.name !== undefined) result.name = data.name;
    if (data.description !== undefined) result.description = data.description;
    if (data.capacity !== undefined) result.capacity = data.capacity;
    if (data.bedConfiguration !== undefined)
      result.bedConfiguration = data.bedConfiguration;
    if (data.amenities !== undefined) result.amenities = data.amenities;
    if (data.basePrice !== undefined)
      result.basePrice = Types.Decimal128.fromString(data.basePrice);
    if (data.currency !== undefined) result.currency = data.currency;
    if (data.status !== undefined) result.status = data.status;

    return result;
  }

  static toResponse(doc: RoomTypeDocument): RoomTypeResponse {
    return {
      id: doc._id.toString(),
      hotelId: doc.hotelId.toString(),
      name: doc.name,
      description: doc.description,
      capacity: doc.capacity,
      bedConfiguration: doc.bedConfiguration,
      amenities: doc.amenities ?? [],
      basePrice: doc.basePrice.toString(),
      currency: doc.currency,
      status: doc.status,
      createdAt: doc.createdAt.toISOString(),
      updatedAt: doc.updatedAt.toISOString(),
    };
  }

  static toDeleteResponse(doc: RoomTypeDocument): {
    id: string;
    message: string;
  } {
    return {
      id: doc._id.toString(),
      message: 'Room type deleted successfully',
    };
  }
}
