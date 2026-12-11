class Bike {

    constructor() {
        this.indicatorLight = "";
        this.isSoundHeard = false;
        this.isVibrating = false;
        this.speed = 0;
        this.gear = 0;
        this.isOn = false;
    }


    setIndicatorLight(indicatorLight) {
        this.indicatorLight = indicatorLight;
    }

    setSound(sound) {
        this.isSoundHeard = sound;
    }

    setVibration(isVibrating) {
        this.isVibrating = isVibrating;
    }

    setSpeed(speed) {
        this.speed = speed;
    }

    setGear(gear) {
        this.gear = gear;
    }



    getIndicatorLight() {
        return this.indicatorLight;
    }

    getSound() {
        return this.isSoundHeard;
    }

    getVibration() {
        return this.isVibrating;
    }

    getSpeed() {
        return this.speed;
    }

    getGear() {
        return this.gear;
    }




    powerSwitch(choice) {
        if (choice == "on") {
            this.isOn = true;
            this.turnOnBike();
        } else if (choice == "off") {
            this.isOn = false;
            this.turnOffBike();
        }
        return this.isOn;
    }


    turnOnBike() {

        this.setIndicatorLight("green");
        this.setSound(true);
        this.setVibration(true);

    }

    turnOffBike() {

        this.setIndicatorLight("");
        this.setSound(false);
        this.setVibration(false);
        this.setSpeed(0);
        this.setGear(0);

    }

    throttle(move) {

        if (this.isOn && move == "move") {

            if (this.speed > 20) this.gearTwo();
            else this.gearOne();

        }

        return this.speed;
    }

    gearOne() {
        this.setGear(1);
        this.speed += 1;
    }

    gearTwo() {
        this.setGear(2);
        this.speed += 2;
    }

}

module.exports = { Bike };