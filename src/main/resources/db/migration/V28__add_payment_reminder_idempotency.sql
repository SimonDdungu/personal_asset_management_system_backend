CREATE UNIQUE INDEX uq_payment_schedule_reminder
    ON notification (related_entity_id, scheduled_date, type)
    WHERE related_entity_type = 'LIABILITY_PAYMENT_SCHEDULE'
      AND type = 'PaymentReminder';
