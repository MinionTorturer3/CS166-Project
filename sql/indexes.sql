CREATE INDEX idx_booking_hotel_date
ON Booking(hotelID, bookingDate);

CREATE INDEX idx_booking_customer_price
ON Booking(customer, price DESC);

CREATE INDEX idx_booking_customer_hotel_date
ON Booking(customer, hotelID, bookingDate);

CREATE INDEX idx_maintenancecompany_name
ON MaintenanceCompany(name);

CREATE INDEX idx_repair_company
ON Repair(mCompany);

CREATE INDEX idx_repair_hotel_room_date
ON Repair(hotelID, roomNo, repairDate);

CREATE INDEX idx_staff_employer
ON Staff(employerID);

CREATE INDEX idx_assigned_hotel_room
ON Assigned(hotelID, roomNo);