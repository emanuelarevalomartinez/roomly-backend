import { Module } from '@nestjs/common';
import { MongooseModule } from '@nestjs/mongoose';
import { envs } from './shared/config/envs';
import { HotelsModule } from './modules/hotels/hotels.module';

@Module({
  imports: [
    MongooseModule.forRoot(
      envs.mongoDbUrl
    ),
    HotelsModule,
  ],
  controllers: [],
  providers: [],
})
export class AppModule {}
