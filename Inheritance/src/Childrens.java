public class Childrens extends Parents{

String gender;
    Childrens(String name, int age, String work,String gender) {
        super(name, age, work);
        this.gender=gender;
    }
    Childrens(int assets,int debts){
        super(assets,debts);

    }
}
