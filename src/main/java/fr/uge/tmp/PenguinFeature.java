package fr.uge.tmp;

public final class PenguinFeature {

    class Penguin {
        private int children;
        private int age;
        private float mass;

        /*
        * @param mass - birth mass of penguin
         */
        Penguin(float mass){
            this.mass = mass;
            this.age = 0;
        }

        protected void get_Old(){
            this.age++;
            this.mass = penguinMassToAge(age);
        }
    }

    /*
    * calculates mass from penguin's age
    * @param age - age
     */
    public float penguinMassToAge(int age){
        return (float) Math.pow(1 + (age + 0.0) / 12, 1 + (age + 0.0));
    }

    public void fly(){
        for(;;){
            IO.println("Penguin cannot fly, it can read");
        }
    }

}
