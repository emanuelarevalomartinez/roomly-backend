import { MongooseModule } from "@nestjs/mongoose";
import { Module } from "@nestjs/common";
import { RoomEntity, RoomSchema } from "./entities/room.entity";
import { RoomController } from "./controller/room.controller";
import { RoomService } from "./service/room.service";
import { RoomRepository } from "./repository/rooms.repository";


@Module({
  imports: [
    MongooseModule.forFeature([
      {
        name: RoomEntity.name,
        schema: RoomSchema,
      },
    ]),
  ],
  controllers: [RoomController],
  providers: [RoomService, RoomRepository],
  exports: [RoomService],
})
export class RoomModule {}