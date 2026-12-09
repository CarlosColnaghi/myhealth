CREATE TABLE IF NOT EXISTS public.devices (
  id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  description text,
  type text NOT NULL DEFAULT 'SENSOR'
);

CREATE TABLE IF NOT EXISTS public.readings (
  id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
  time timestamp with time zone NOT NULL,
  device_id uuid NOT NULL,
  state text NOT NULL,
  bpm double precision NOT NULL
);

CREATE INDEX IF NOT EXISTS idx_readings_device_id_time
  ON public.readings (device_id, time DESC);
