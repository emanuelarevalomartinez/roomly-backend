import { RoomStatus } from '../enums/room.status';

export class RoomResponse {
  id: string;
  hotelId: string;
  roomTypeId: string;
  roomNumber: string;
  floor?: number;
  status: RoomStatus;
  createdAt: string;
  updatedAt: string;
}