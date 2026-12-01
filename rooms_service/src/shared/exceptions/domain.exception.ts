export class DomainException extends Error {
  constructor(message: string) {
    super(message);
    this.name = 'DomainException';
  }
}

export class NotFoundException extends DomainException {
  constructor(message: string) {
    super(message);
    this.name = 'NotFoundException';
  }
}

export class ConflictException extends DomainException {
  constructor(message: string) {
    super(message);
    this.name = 'ConflictException';
  }
}

export class HotelSlugAlreadyExistsException extends ConflictException {
  constructor(slug: string) {
    super(`Hotel with slug "${slug}" already exists`);
    this.name = 'HotelSlugAlreadyExistsException';
  }
}