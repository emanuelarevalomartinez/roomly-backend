import { HotelStatus } from '../enums/hotel.status';

export class HotelResponse {
  id: string;
  name: string;
  slug: string;
  description?: string;
  address: string;
  city: string;
  country: string;
  starRating: number;
  status: HotelStatus;
  createdAt: string;
  updatedAt: string;
}
