public class HouseService {
        private House[] houses = new House[100];
        private int count = 0;

        //CREATE
        public String createHouse(House house){
            try {
                if (count < houses.length){
                    houses[count++] = house;
                    return "House successfully created!";
                }else {
                    return "Array is full1";
                }
            }catch (Exception e){
                return "Error creating house: " + e.getMessage();
            }
        }

        //READ by type
        public House[] getHouseByHouseType(HouseType houseType){
            try {
                int size = 0;
                for (int i = 0; i < count; i++) {
                    if (houses[i].getHouseType() == houseType)
                        size++;
                }

                House[] result = new House[size];
                int index = 0;
                for (int i = 0; i < count; i++) {
                    if (houses[i].getHouseType() == houseType){
                        result[index++] = houses[i];
                    }
                }
                return result;
            }catch (Exception e){
                System.out.println("Errror: " + e.getMessage());
                return new House[0];
            }
        }

        //READ by id
        public House getHouseById(long id){
            try {
                for (int i = 0; i < count; i++) {
                    if (houses[i].getId() == id) {
                        return houses[i];
                    }
                }
                return null;
            }catch (Exception e){
                System.out.println("Error: " + e.getMessage());
                return null;
            }
        }

        //READ get all
        public House[] getAllHouses() {
            return new House[0];
        }


        //UPDATE
        public String updateHouse(long id, House newHouse){
            try {
                for (int i = 0; i < count; i++) {
                    if (houses[i].getId() == id){
                        houses[i] = newHouse;
                        return "House successfully update";
                    }
                }
                return "House not found!";
            }catch (Exception e){
                return "Error update house: " + e.getMessage();
            }
        }

        //DELETE
        public String deleteHouse(long id){
            try {
                for (int i = 0; i < count; i++) {
                    if (houses[i].getId() == id){
                        for (int j = i; j < count - 1; j++){
                            houses[j] = houses[j + 1];
                        }
                        houses[count - 1] = null;
                        count--;
                        return "House with ID " + id + " successfully deleted!";
                    }
                }
                return "House with ID " + id + " not found!";
            }catch (Exception e){
                return "Error deleting house: " + e.getMessage();
            }
        }
}
