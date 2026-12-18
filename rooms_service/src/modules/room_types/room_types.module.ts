import { MongooseModule } from "@nestjs/mongoose";
import { RoomTypeEntity, RoomTypeSchema } from "./entities/room_type.entity";
import { Module } from "@nestjs/common";
import { RoomTypeController } from "./controller/room_type.controller";
import { RoomTypeService } from "./service/room_type.service";
import { RoomTypeRepository } from "./repository/room_type.repository";


@Module({
  imports: [
    MongooseModule.forFeature([
      {
        name: RoomTypeEntity.name,
        schema: RoomTypeSchema,
      },
    ]),
  ],
  controllers: [RoomTypeController],
  providers: [RoomTypeService, RoomTypeRepository],
  exports: [RoomTypeService],
})
export class RoomTypesModule {}