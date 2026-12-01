import { Hotel } from '../../entities/hotel.entity';

export abstract class HotelUseCase {
  abstract create(params: {
    name: string;
    slug: string;
    description?: string;
    address: string;
    city: string;
    country: string;
    starRating: number;
  }): Promise<Hotel>;

  abstract findById(id: string): Promise<Hotel>;

  abstract findAll(): Promise<Hotel[]>;

  abstract delete(id: string): Promise<void>;
}
