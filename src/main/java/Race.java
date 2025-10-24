public class Race {
    Car car1, car2, car3, leader;

    Race(Car[] cars) {
        this.car1 = cars[0];
        this.car2 = cars[1];
        this.car3 = cars[2];
    }

    Car getLeader() {
        leader = car1;
        if (car2.speed > leader.speed) {
            leader = car2;
        } if (car3.speed > leader.speed) {
            leader = car3;
        }
        
        return leader;
    }
}
