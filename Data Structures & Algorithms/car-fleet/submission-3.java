class Solution {
    class Car implements Comparable<Car> {
        public final double pos, speed;
        public double time = 0;
        public Car(int p, int s, int target) {
            pos = p; speed = s;
            time = ((target - pos) / speed);
        }
        public int compareTo(Car other) {
            return (int) (other.pos - pos);
        }
    }

    public int carFleet(int target, int[] position, int[] speed) {
        Stack<Car> stack = new Stack<>();
        if (position.length > 0) {
            Car[] cars = new Car[position.length];
            for (int i=0; i < position.length; i++) {
                cars[i] = new Car(position[i], speed[i], target);
            }
            Arrays.sort(cars);
            stack.push(cars[0]);
            for (int i=1; i < cars.length; i++) {
                Car car = stack.peek();
                if (cars[i].time > car.time) { stack.push(cars[i]); }
            }
        }
        return stack.size();
    }
}
