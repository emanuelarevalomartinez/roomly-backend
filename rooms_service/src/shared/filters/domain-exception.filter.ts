import {
  ArgumentsHost,
  Catch,
  ExceptionFilter,
  HttpException,
  HttpStatus,
} from '@nestjs/common';
import { Response } from 'express';
import {
  ConflictException,
  NotFoundException,
} from '../exceptions/domain.exception';

@Catch()
export class DomainExceptionFilter implements ExceptionFilter {
  catch(exception: unknown, host: ArgumentsHost): void {
    const ctx = host.switchToHttp();
    const res = ctx.getResponse<Response>();

    if (exception instanceof NotFoundException) {
      res
        .status(HttpStatus.NOT_FOUND)
        .json({ statusCode: 404, message: exception.message });
      return;
    }

    if (exception instanceof ConflictException) {
      res
        .status(HttpStatus.CONFLICT)
        .json({ statusCode: 409, message: exception.message });
      return;
    }

    if (exception instanceof HttpException) {
      const status = exception.getStatus();
      res
        .status(status)
        .json({ statusCode: status, message: exception.message });
      return;
    }

    if (
      exception instanceof Error &&
      /required|must be/i.test(exception.message)
    ) {
      res
        .status(HttpStatus.BAD_REQUEST)
        .json({ statusCode: 400, message: exception.message });
      return;
    }

    res
      .status(HttpStatus.INTERNAL_SERVER_ERROR)
      .json({ statusCode: 500, message: 'Internal server error' });
  }
}
