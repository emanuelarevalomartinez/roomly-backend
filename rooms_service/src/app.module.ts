import { Module } from '@nestjs/common';
import { HotelsModule } from './modules/hotels/hotels.module';
import { MongooseModule } from '@nestjs/mongoose';
import { envs } from './shared/config/envs';

@Module({
  imports: [
    HotelsModule,
    MongooseModule.forRoot(
      envs.mongoDbUrl
    ),
  ],
  controllers: [],
  providers: [],
})
export class AppModule {}
