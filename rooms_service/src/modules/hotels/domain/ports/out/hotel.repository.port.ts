import { Hotel } from "../../entities/hotel.entity";


export abstract class HotelRepositoryPort {
  abstract save(hotel: Hotel): Promise<Hotel>;
  abstract findById(id: string): Promise<Hotel | null>;
  abstract findAll(): Promise<Hotel[]>;
  abstract findBySlug(slug: string): Promise<Hotel | null>;
  abstract deleteById(id: string): Promise<void>;
}