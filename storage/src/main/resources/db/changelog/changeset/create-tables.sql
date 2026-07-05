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

CREATE TABLE "build_order" (
                               "id" uuid PRIMARY KEY,
                               "created_at" timestamp NOT NULL,
                               "updated_at" timestamp NOT NULL,
                               "removed" bool NOT NULL DEFAULT false,
                               "status" varchar NOT NULL,
                               "order_id" uuid,
                               "car_id" uuid NOT NULL
);

CREATE TABLE "build_order_sparepart" (
                                         "build_order_id" uuid NOT NULL,
                                         "sparepart_id" uuid NOT NULL
);

CREATE TABLE "outbox" (
                          "id" uuid PRIMARY KEY,
                          "message_id" varchar NOT NULL,
                          "created_at" timestamp NOT NULL,
                          "updated_at" timestamp NOT NULL,
                          "sent" bool NOT NULL DEFAULT false,
                          "body" varchar NOT NULL,
                          "routing_key" varchar NOT NULL,
                          "trace_id" varchar NOT NULL
);

CREATE TABLE "inbox" (
                         "message_id" varchar PRIMARY KEY,
                         "processed" bool NOT NULL DEFAULT false
);

ALTER TABLE "car" ADD FOREIGN KEY ("model") REFERENCES "model" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "sparepart_model" ADD FOREIGN KEY ("sparepart_id") REFERENCES "sparepart" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "sparepart_model" ADD FOREIGN KEY ("model_id") REFERENCES "model" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "build_order" ADD FOREIGN KEY ("car_id") REFERENCES "car" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "build_order_sparepart" ADD FOREIGN KEY ("build_order_id") REFERENCES "build_order" ("id") DEFERRABLE INITIALLY IMMEDIATE;

ALTER TABLE "build_order_sparepart" ADD FOREIGN KEY ("sparepart_id") REFERENCES "sparepart" ("id") DEFERRABLE INITIALLY IMMEDIATE;