CREATE TABLE "order_car" (
                             "id" uuid PRIMARY KEY,
                             "created_at" timestamp NOT NULL,
                             "updated_at" timestamp NOT NULL,
                             "removed" bool NOT NULL DEFAULT false,
                             "car_id" uuid NOT NULL,
                             "status" varchar NOT NULL,
                             "client_id" uuid,
                             "price" integer NOT NULL
);

CREATE TABLE "order_car_configured" (
                                        "id" uuid PRIMARY KEY,
                                        "created_at" timestamp NOT NULL,
                                        "updated_at" timestamp NOT NULL,
                                        "removed" bool NOT NULL DEFAULT false,
                                        "car_id" uuid NOT NULL,
                                        "client_id" uuid,
                                        "status" varchar NOT NULL,
                                        "price" integer NOT NULL
);

CREATE TABLE "order_car_configured_parts" (
                                              "order_id" uuid NOT NULL,
                                              "sparepart_id" uuid NOT NULL
);

CREATE TABLE "order_test_drive" (
                                    "id" uuid PRIMARY KEY,
                                    "created_at" timestamp NOT NULL,
                                    "updated_at" timestamp NOT NULL,
                                    "removed" bool NOT NULL DEFAULT false,
                                    "client_id" uuid,
                                    "date" timestamp NOT NULL,
                                    "car_id" uuid
);

CREATE TABLE "outbox" (
                          "id" uuid PRIMARY KEY,
                          "message_id" varchar NOT NULL,
                          "created_at" timestamp NOT NULL,
                          "updated_at" timestamp NOT NULL,
                          "sent" bool NOT NULL DEFAULT false,
                          "body" varchar NOT NULL,
                          "trace_id" varchar NOT NULL
);

CREATE TABLE "inbox" (
                         "message_id" varchar PRIMARY KEY,
                         "processed" bool NOT NULL DEFAULT false
);

ALTER TABLE "order_car_configured_parts" ADD FOREIGN KEY ("order_id") REFERENCES "order_car_configured" ("id") DEFERRABLE INITIALLY IMMEDIATE;