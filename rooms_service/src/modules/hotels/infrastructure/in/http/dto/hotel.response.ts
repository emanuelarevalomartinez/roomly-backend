export class HotelResponse {
  id: string;
  name: string;
  slug: string;
  description?: string;
  address: string;
  city: string;
  country: string;
  starRating: number;
  status: string;
  createdAt: Date;
  updatedAt: Date;
}