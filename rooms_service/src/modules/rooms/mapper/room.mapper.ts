import { randomUUID } from 'crypto';
import { RoomDocument, RoomEntity } from '../entities/room.entity';
import { RoomStatus } from '../enums/room.status';
import { CreateRoomRequest } from '../dto/create-room.dto';
import { UpdateRoomRequest } from '../dto/update-room.dto';
import { RoomResponse } from '../dto/room-response.dto';

export class RoomMapper {
  static toEntity(data: CreateRoomRequest): Partial<RoomEntity> {
    return {
      _id: randomUUID(),
      hotelId: data.hotelId,
      roomTypeId: data.roomTypeId,
      roomNumber: data.roomNumber,
      floor: data.floor,
      status: data.status ?? RoomStatus.ACTIVE,
    };
  }

  static toUpdateEntity(data: UpdateRoomRequest): Partial<RoomEntity> {
    const result: Partial<RoomEntity> = {};

    if (data.hotelId !== undefined) result.hotelId = data.hotelId;
    if (data.roomTypeId !== undefined) result.roomTypeId = data.roomTypeId;
    if (data.roomNumber !== undefined) result.roomNumber = data.roomNumber;
    if (data.floor !== undefined) result.floor = data.floor;
    if (data.status !== undefined) result.status = data.status;

    return result;
  }

  static toResponse(doc: RoomDocument): RoomResponse {
    return {
      id: doc._id,
      hotelId: doc.hotelId,
      roomTypeId: doc.roomTypeId,
      roomNumber: doc.roomNumber,
      floor: doc.floor,
      status: doc.status,
      createdAt: doc.createdAt.toISOString(),
      updatedAt: doc.updatedAt.toISOString(),
    };
  }

  static toDeleteResponse(doc: RoomDocument): {
    id: string;
    message: string;
  } {
    return {
      id: doc._id,
      message: 'Room deleted successfully',
    };
  }
}