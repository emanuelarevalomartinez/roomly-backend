import { HotelStatus } from "../enums/hotel.status";


export class Hotel {
  private readonly _id: string;
  private _name: string;
  private _slug: string;
  private _description?: string;
  private _address: string;
  private _city: string;
  private _country: string;
  private _starRating: number;
  private _status: HotelStatus;
  private readonly _createdAt: Date;
  private _updatedAt: Date;

  constructor(params: {
    id: string;
    name: string;
    slug: string;
    description?: string;
    address: string;
    city: string;
    country: string;
    starRating: number;
    status: HotelStatus;
    createdAt: Date;
    updatedAt: Date;
  }) {
    this.validateName(params.name);
    this.validateSlug(params.slug);
    this.validateDescription(params.description);
    this.validateAddress(params.address);
    this.validateCity(params.city);
    this.validateCountry(params.country);
    this.validateStarRating(params.starRating);

    this._id = params.id;
    this._name = params.name;
    this._slug = params.slug;
    this._description = params.description;
    this._address = params.address;
    this._city = params.city;
    this._country = params.country;
    this._starRating = params.starRating;
    this._status = params.status;
    this._createdAt = params.createdAt;
    this._updatedAt = params.updatedAt;
  }

  get id(): string {
    return this._id;
  }
  get name(): string {
    return this._name;
  }
  get slug(): string {
    return this._slug;
  }
  get description(): string | undefined {
    return this._description;
  }
  get address(): string {
    return this._address;
  }
  get city(): string {
    return this._city;
  }
  get country(): string {
    return this._country;
  }
  get starRating(): number {
    return this._starRating;
  }
  get status(): HotelStatus {
    return this._status;
  }
  get createdAt(): Date {
    return this._createdAt;
  }
  get updatedAt(): Date {
    return this._updatedAt;
  }

  updateName(name: string): void {
    this.validateName(name);
    this._name = name;
    this.touch();
  }

  updateSlug(slug: string): void {
    this.validateSlug(slug);
    this._slug = slug;
    this.touch();
  }

  updateDescription(description?: string): void {
    this.validateDescription(description);
    this._description = description;
    this.touch();
  }

  updateAddress(address: string): void {
    this.validateAddress(address);
    this._address = address;
    this.touch();
  }

  updateCity(city: string): void {
    this.validateCity(city);
    this._city = city;
    this.touch();
  }

  updateCountry(country: string): void {
    this.validateCountry(country);
    this._country = country;
    this.touch();
  }

  updateStarRating(starRating: number): void {
    this.validateStarRating(starRating);
    this._starRating = starRating;
    this.touch();
  }

  activate(): void {
    this._status = HotelStatus.ACTIVE;
    this.touch();
  }

  deactivate(): void {
    this._status = HotelStatus.INACTIVE;
    this.touch();
  }

  isActive(): boolean {
    return this._status === HotelStatus.ACTIVE;
  }

  private validateName(name: string): void {
    if (!name || name.trim().length === 0) {
      throw new Error('Hotel name is required');
    }
    if (name.length > 120) {
      throw new Error('Hotel name must not exceed 120 characters');
    }
  }

  private validateSlug(slug: string): void {
    if (!slug || slug.trim().length === 0) {
      throw new Error('Hotel slug is required');
    }
    if (slug.length > 150) {
      throw new Error('Hotel slug must not exceed 150 characters');
    }
  }

  private validateDescription(description?: string): void {
    if (description && description.length > 2000) {
      throw new Error('Hotel description must not exceed 2000 characters');
    }
  }

  private validateAddress(address: string): void {
    if (!address || address.trim().length === 0) {
      throw new Error('Hotel address is required');
    }
    if (address.length > 255) {
      throw new Error('Hotel address must not exceed 255 characters');
    }
  }

  private validateCity(city: string): void {
    if (!city || city.trim().length === 0) {
      throw new Error('Hotel city is required');
    }
    if (city.length > 100) {
      throw new Error('Hotel city must not exceed 100 characters');
    }
  }

  private validateCountry(country: string): void {
    if (!country || country.trim().length === 0) {
      throw new Error('Hotel country is required');
    }
    if (country.length > 100) {
      throw new Error('Hotel country must not exceed 100 characters');
    }
  }

  private validateStarRating(starRating: number): void {
    if (!Number.isInteger(starRating)) {
      throw new Error('Hotel starRating must be an integer');
    }
    if (starRating < 1 || starRating > 5) {
      throw new Error('Hotel starRating must be between 1 and 5');
    }
  }

  private touch(): void {
    this._updatedAt = new Date();
  }
}
