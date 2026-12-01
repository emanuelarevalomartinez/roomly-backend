import { Hotel } from '../../../domain/entities/hotel.entity';
import { HotelStatus } from '../../../domain/enums/hotel.status';
import {
  HotelDocument,
  HotelPersistenceEntity,
} from '../persistence/hotel.persistence.entity';

export class HotelPersistenceMapper {
  static toDomain(doc: HotelDocument): Hotel {
    return new Hotel({
      id: doc._id.toString(),
      name: doc.name,
      slug: doc.slug,
      description: doc.description,
      address: doc.address,
      city: doc.city,
      country: doc.country,
      starRating: doc.starRating,
      status:
        doc.status === HotelStatus.ACTIVE
          ? HotelStatus.ACTIVE
          : HotelStatus.INACTIVE,
      createdAt: doc.createdAt,
      updatedAt: doc.updatedAt,
    });
  }

  static toPersistence(hotel: Hotel): Partial<HotelPersistenceEntity> {
    return {
      name: hotel.name,
      slug: hotel.slug,
      description: hotel.description,
      address: hotel.address,
      city: hotel.city,
      country: hotel.country,
      starRating: hotel.starRating,
      status:
        hotel.status === HotelStatus.ACTIVE
          ? HotelStatus.ACTIVE
          : HotelStatus.INACTIVE,
      createdAt: hotel.createdAt,
      updatedAt: hotel.updatedAt,
    };
  }
}
