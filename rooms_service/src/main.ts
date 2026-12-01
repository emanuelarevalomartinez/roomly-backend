import { NestFactory } from '@nestjs/core';
import { AppModule } from './app.module';
import { Logger, ValidationPipe } from '@nestjs/common';
import { DocumentBuilder, SwaggerModule } from '@nestjs/swagger';
import { envs } from './shared/config/envs';

async function bootstrap() {
  const logger = new Logger(`Room-Service`);

  const app = await NestFactory.create(AppModule);

  app.setGlobalPrefix('api/v1');

  app.useGlobalPipes(
    new ValidationPipe({
      whitelist: true,
      forbidNonWhitelisted: true,
      transform: true,
    }),
  );

  const swaggerConfig = new DocumentBuilder()
    .setTitle('Room Service API')
    .setDescription(
      'REST API for hotel management. It is part of a broader service-oriented platform.',
    )
    .setVersion('1.0')
    .addBearerAuth()
    .build();

  const swaggerDocument = SwaggerModule.createDocument(app, swaggerConfig);
  SwaggerModule.setup('docs', app, swaggerDocument);

  await app.listen(envs.port);
  logger.log(`Rooms service listening on http://localhost:${envs.port}/api/v1`);
  logger.log(`Swagger docs available at http://localhost:${envs.port}/docs`);
}

bootstrap();
