class AirConditioner {

    constructor() {
        this.indicatorLight = "";
        this.isSoundHeard = false;
        this.display = "";
        //this.defaultTemperature = 24;
        this.openAirCanal = false;
        this.temperature = 0; //default temperature
        this.isOn = false;
    }


    setIndicatorLight(indicatorLight) {
        this.indicatorLight = indicatorLight;
    }

    setSound(sound) {
        this.isSoundHeard = sound;
    }

    setDisplay(display) {
        this.display = display;
    }

    setOpenAirCanal(openAirCanal) {
        this.openAirCanal = openAirCanal;
    }

    setTemperature(temperature) {
        this.temperature = temperature;
    }

    //public void set



    getIndicatorLight() {
        return this.indicatorLight;
    }

    getDisplay() {
        return this.display;
    }

    getSound() {
        return this.isSoundHeard;
    }

    getTemperature() {
        return this.temperature;
    }

    getOpenAirCanal() {
        return this.openAirCanal;
    }




    powerSwitch(choice) {
        if (choice == "on") {
            this.isOn = true;
            this.turnOnAirConditioner();
        } else if (choice == "off") {
            this.isOn = false;
            this.turnOffAirConditioner();
        }
        return this.isOn;
    }


    turnOnAirConditioner() {

        this.setIndicatorLight("green");
        this.setSound(true);
        this.setOpenAirCanal(true);
        this.setTemperature(24);
        this.setDisplay("" + this.temperature);

    }

    turnOffAirConditioner() {

        this.setIndicatorLight("");
        this.setSound(false);
        this.setOpenAirCanal(false);
        this.setTemperature(this.temperature);
        this.setDisplay("");

    }

    increaseTemperature() {

        this.temperature += 1;
        if (this.temperature > 30) this.temperature = 30;

        return this.temperature;
    }

    decreaseTemperature() {
        this.temperature -= 1;
        if (this.temperature < 16) this.temperature = 16;

        return this.temperature;
    }

}

module.exports = { AirConditioner };