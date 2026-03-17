CREATE TABLE "model" (
                         "id" uuid PRIMARY KEY,
                         "created_at" timestamp NOT NULL,
                         "updated_at" timestamp NOT NULL,
                         "removed" bool NOT NULL DEFAULT false,
                         "firm_name" varchar,
                         "model_name" varchar NOT NULL
);

CREATE TABLE "car" (
                       "id" uuid PRIMARY KEY,
                       "created_at" timestamp NOT NULL,
                       "updated_at" timestamp NOT NULL,
                       "removed" bool NOT NULL DEFAULT false,
                       "model" uuid NOT NULL,
                       "engine_type" varchar NOT NULL,
                       "engine_volume" integer NOT NULL,
                       "power" integer NOT NULL,
                       "body_type" varchar NOT NULL,
                       "drive_type" varchar NOT NULL,
                       "transmission_type" varchar NOT NULL,
                       "color" varchar NOT NULL,
                       "price" integer NOT NULL,
                       "test_drive" bool
);

CREATE TABLE "sparepart" (
                             "id" uuid PRIMARY KEY,
                             "created_at" timestamp NOT NULL,
                             "updated_at" timestamp NOT NULL,
                             "removed" bool NOT NULL DEFAULT false,
                             "type" varchar NOT NULL,
                             "name" varchar NOT NULL,
                             "cost_difference" integer NOT NULL
);

CREATE TABLE "sparepart_model" (
                                   "sparepart_id" uuid NOT NULL,
                                   "model_id" uuid
);

CREATE TABLE "user" (
                        "id" uuid PRIMARY KEY,
                        "created_at" timestamp NOT NULL,
                        "updated_at" timestamp NOT NULL,
                        "removed" bool NOT NULL DEFAULT false,
                        "role" varchar NOT NULL
);

CREATE TABLE "order_car" (
                             "id" uuid PRIMARY KEY,
                             "created_at" timestamp NOT NULL,
                             "updated_at" timestamp NOT NULL,
                             "removed" bool NOT NULL DEFAULT false,
                             "car_id" uuid NOT NULL,
                             "status" varchar NOT NULL,
                             "client_id" uuid NOT NULL,
                             "manager_id" uuid NOT NULL
);

CREATE TABLE "order_car_configured" (
                                        "id" uuid PRIMARY KEY,
                                        "created_at" timestamp NOT NULL,
                                        "updated_at" timestamp NOT NULL,
                                        "removed" bool NOT NULL DEFAULT false,
                                        "order_id" uuid NOT NULL,
                                        "price" integer NOT NULL
);

CREATE TABLE "order_car_configured_parts" (
                                              "order_id" uuid NOT NULL,
                                              "sparepart_id" uuid
);

CREATE TABLE "order_test_drive" (
                                    "id" uuid PRIMARY KEY,
                                    "created_at" timestamp NOT NULL,
                                    "updated_at" timestamp NOT NULL,
                                    "removed" bool NOT NULL DEFAULT false,
                                    "client_id" uuid NOT NULL,
                                    "date" timestamp NOT NULL,
                                    "car_id" uuid
);

ALTER TABLE "car" ADD FOREIGN KEY ("model") REFERENCES "model" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "sparepart_model" ADD FOREIGN KEY ("sparepart_id") REFERENCES "sparepart" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "sparepart_model" ADD FOREIGN KEY ("model_id") REFERENCES "model" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "order_car" ADD FOREIGN KEY ("car_id") REFERENCES "car" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "order_car" ADD FOREIGN KEY ("client_id") REFERENCES "user" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "order_car" ADD FOREIGN KEY ("manager_id") REFERENCES "user" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "order_car_configured" ADD FOREIGN KEY ("order_id") REFERENCES "order_car" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "order_car_configured_parts" ADD FOREIGN KEY ("order_id") REFERENCES "order_car_configured" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "order_car_configured_parts" ADD FOREIGN KEY ("sparepart_id") REFERENCES "sparepart" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "order_test_drive" ADD FOREIGN KEY ("client_id") REFERENCES "user" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "order_test_drive" ADD FOREIGN KEY ("car_id") REFERENCES "car" ("id") DEFERRABLE INITIALLY IMMEDIATE;