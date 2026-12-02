import {
  ArgumentMetadata,
  BadRequestException,
  ValidationPipe,
  ValidationPipeOptions,
} from '@nestjs/common';
import { RpcException } from '@nestjs/microservices';
import { status } from '@grpc/grpc-js';


export class GrpcValidationPipe extends ValidationPipe {
  constructor(options?: ValidationPipeOptions) {
    super(options);
  }

  async transform(value: unknown, metadata: ArgumentMetadata) {
    try {
      return await super.transform(value, metadata);
    } catch (error) {
      if (error instanceof BadRequestException) {
        throw new RpcException({
          code: status.INVALID_ARGUMENT,
          message: this.extractMessage(error),
        });
      }
      throw error;
    }
  }

  private extractMessage(error: BadRequestException): string {
    const response = error.getResponse();

    if (typeof response === 'string') {
      return response;
    }

    const message = (response as { message?: string | string[] }).message;

    if (Array.isArray(message)) {
      return message.join('; ');
    }

    return message ?? error.message;
  }
}
