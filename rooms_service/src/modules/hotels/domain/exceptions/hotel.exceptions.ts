import { NotFoundException } from "../../../../shared/exceptions/domain.exception";


export class HotelNotFoundException extends NotFoundException {
  constructor(id: string) {
    super(`Hotel not found: ${id}`);
  }
}