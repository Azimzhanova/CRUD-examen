import java.time.LocalDate;

public class House {
        private long id;
        private String address;
        private int room;
        private double price;
        private HouseType houseType;
        private LocalDate builtDate;

        public House() {
        }

        ;

        public House(long id, String address, int room, double price, HouseType houseType, LocalDate builtDate) {
            this.id = id;
            this.address = address;
            this.room = room;
            this.price = price;
            this.houseType = houseType;
            this.builtDate = builtDate;
        }

        public long getId() {
            return id;
        }

        public void setId(long id) {
            this.id = id;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public int getRoom() {
            return room;
        }

        public void setRoom(int room) {
            this.room = room;
        }

        public double getPrice() {
            return price;
        }

        public void setPrice(double price) {
            this.price = price;
        }

        public HouseType getHouseType() {
            return houseType;
        }

        public void setHouseType(HouseType houseType) {
            this.houseType = houseType;
        }

        public LocalDate getBuiltDate() {
            return builtDate;
        }

        public void setBuiltDate(LocalDate builtDate) {
            this.builtDate = builtDate;
        }

        @Override
        public String toString() {
            return "ID: " + id +
                    "\nAddress: " + address +
                    "\nRoom: " + room +
                    "\nPrice: " + price +
                    "\nHouseType: " + houseType +
                    "\nBuiltDate: " + builtDate;
        }
    }