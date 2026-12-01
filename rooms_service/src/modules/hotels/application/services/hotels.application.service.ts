import { HotelUseCase } from '../../domain/ports/in/hotel.use-case';
import { HotelRepositoryPort } from '../../domain/ports/out/hotel.repository.port';
import { Hotel } from '../../domain/entities/hotel.entity';
import { randomUUID } from 'node:crypto';
import { HotelStatus } from '../../domain/enums/hotel.status';
import { HotelSlugAlreadyExistsException } from '../../../../shared/exceptions/domain.exception';

export class HotelApplicationService implements HotelUseCase {
  constructor(private readonly hotelRepository: HotelRepositoryPort) {}

  async create(params: {
    name: string;
    slug: string;
    description?: string;
    address: string;
    city: string;
    country: string;
    starRating: number;
  }): Promise<Hotel> {
    const existing = await this.hotelRepository.findBySlug(params.slug);
    if (existing) {
      throw new HotelSlugAlreadyExistsException(params.slug);
    }

    const hotel = new Hotel({
      id: randomUUID(),
      name: params.name,
      slug: params.slug,
      description: params.description,
      address: params.address,
      city: params.city,
      country: params.country,
      starRating: params.starRating,
      status: HotelStatus.ACTIVE,
      createdAt: new Date(),
      updatedAt: new Date(),
    });

    return this.hotelRepository.save(hotel);
  }

  async findById(id: string): Promise<Hotel> {
    const hotel = await this.hotelRepository.findById(id);
    if (!hotel) {
      throw new Error(`Hotel with id ${id} not found`);
    }
    return hotel;
  }

  async findAll(): Promise<Hotel[]> {
    return this.hotelRepository.findAll();
  }

  async delete(id: string): Promise<void> {
    const hotel = await this.hotelRepository.findById(id);
    if (!hotel) {
      throw new Error(`Hotel with id ${id} not found`);
    }
    await this.hotelRepository.deleteById(id);
  }
}
