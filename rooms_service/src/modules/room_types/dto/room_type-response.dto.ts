import { RoomTypeStatus } from '../enums/room_type.status';

export class RoomTypeResponse {
  id: string;
  hotelId: string;
  name: string;
  description?: string;
  capacity: number;
  bedConfiguration?: string;
  amenities: string[];
  basePrice: string;
  currency: string;
  status: RoomTypeStatus;
  createdAt: string;
  updatedAt: string;
}
