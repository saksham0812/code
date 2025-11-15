class Shape{
    public void area(){
        System.out.println("displays area");
    }
}

    class Triangle extends Shape{
        public void area(int l,int h){
            System.out.println(1/(2*l*h));


        }
    }

    class EquilateralTriangle extends Triangle{
        public void area(int l,int h){
            System.out.println(1/(2*l*h));
        }
    }

    public class MultilevelInheritance {
        public static void main(String[] args){
            EquilateralTriangle e=new  EquilateralTriangle();
            e.area(5,7 );

        }
    }


