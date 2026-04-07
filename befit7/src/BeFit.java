





public class BeFit {

    private final String category;
    private final String equipment;
    private final int price;
    
public BeFit(String category, String equipment, int price){
    
    this.category = category;
    this.equipment = equipment;
    this.price = price;
}    
public void displayDetails(){
      System.out.printf(category, equipment , price);
      System.out.printf(equipment, price);
      
}
public static void bubbleSortByPrice(BeFit[] equipmentList){
    int n = equipmentList.length;
    for(int i = 0; i < n - 1; i++){
        for(int j = 0; j < n - i - 1; j++){
            if(equipmentList[j].price > equipmentList[j+1].price){
                
                BeFit temp = equipmentList[j];
                equipmentList[j] = equipmentList[j + 1];
                equipmentList[j + 1] = temp;
            }
        }
    }
}
    public static void main(String[] args) {
        
        BeFit[] equipmentList = new BeFit[4];
        equipmentList[0] = new BeFit("Strength Training", "Dumbbells", 300);
        equipmentList[1] = new BeFit("Cardio", "Treadmill", 7000);
        equipmentList[2] = new BeFit("Flexibility", "Yoga", 150);
        equipmentList[3] = new BeFit("Endurance", "Resistance Bands", 200);
        
        
        System.out.println("======= BEFIT FITNESS STORE EQUIPEMENT INVENTORY ===========");
        System.out.println();
        
    for(BeFit item: equipmentList){
        item.displayDetails();
    }
    }
}