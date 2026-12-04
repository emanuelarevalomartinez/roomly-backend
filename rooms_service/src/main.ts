import { NestFactory } from '@nestjs/core';
import { AppModule } from './app.module';
import { Logger } from '@nestjs/common';
import { Transport, MicroserviceOptions } from '@nestjs/microservices';
import { join } from 'path';
import { envs } from './shared/config/envs';
import { GrpcValidationPipe } from './shared/pipes/grpc-validation.pipe';

async function bootstrap() {
  const logger = new Logger('Room-Service');

  const app = await NestFactory.createMicroservice<MicroserviceOptions>(
    AppModule,
    {
      transport: Transport.GRPC,
      options: {
        package: [
          'rooms_service.hotels.v1',
          'rooms_service.room_types.v1',
          'rooms_service.rooms.v1',
        ],
        protoPath: [
          join(__dirname, 'proto/rooms_service/hotel.proto'),
          join(__dirname, 'proto/rooms_service/room-type.proto'),
          join(__dirname, 'proto/rooms_service/room.proto'),
        ],
        url: `0.0.0.0:${envs.grpcPort}`,
      },
    },
  );

  app.useGlobalPipes(
    new GrpcValidationPipe({
      whitelist: true,
      forbidNonWhitelisted: true,
      transform: true,
    }),
  );

  

  await app.listen();
  logger.log(`Rooms gRPC microservice listening on port ${envs.grpcPort}`);
}
void bootstrap();
