import { Module } from '@nestjs/common';
import { MongooseModule } from '@nestjs/mongoose';
import { envs } from './shared/config/envs';
import { HotelsModule } from './modules/hotels/hotels.module';
import { RoomTypesModule } from './modules/room_types/room_types.module';
import { RoomModule } from './modules/rooms/room.module';

@Module({
  imports: [
    MongooseModule.forRoot(
      envs.mongoDbUrl
    ),
    HotelsModule,
    RoomTypesModule,
    RoomModule,
  ],
  controllers: [],
  providers: [],
})
export class AppModule {}
