import { HotelResponse } from '../dto/hotel-response.dto';
import { HotelDocument } from '../entities/hotel.entity';

export class HotelMapper {
  static toResponse(hotel: HotelDocument): HotelResponse {
    return {
      id: hotel._id.toString(),
      name: hotel.name,
      slug: hotel.slug,
      description: hotel.description,
      address: hotel.address,
      city: hotel.city,
      country: hotel.country,
      starRating: hotel.starRating,
      status: hotel.status,
      createdAt: hotel.createdAt.toISOString(),
      updatedAt: hotel.updatedAt.toISOString(),
    };
  }
}
