
import { Hotel } from '../../../../domain/entities/hotel.entity';
import { HotelResponse } from '../dto/hotel.response';

export class HotelWebMapper {
  static toResponse(hotel: Hotel): HotelResponse {
    const res = new HotelResponse();
    res.id = hotel.id;
    res.name = hotel.name;
    res.slug = hotel.slug;
    res.description = hotel.description;
    res.address = hotel.address;
    res.city = hotel.city;
    res.country = hotel.country;
    res.starRating = hotel.starRating;
    res.status = hotel.status;
    res.createdAt = hotel.createdAt;
    res.updatedAt = hotel.updatedAt;
    return res;
  }
}