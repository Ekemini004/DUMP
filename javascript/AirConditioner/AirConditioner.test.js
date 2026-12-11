const {AirConditioner} = require('./src/AirConditioner');

test("testThat_WhenAirConditioner_OnSwitch_IsPressed_AirConditioner_is_TurnedOn", () => {

    const myAirConditioner = new AirConditioner();
    myAirConditioner.powerSwitch("on");
    expect(myAirConditioner.isOn).toBe(true); //powerSwitch returns boolean isOn which is true in this case

});

test("testThatWhen_AirConditioner_isTurnedOn_IndicatorLight_isGreen", () => {

    const myAirConditioner = new AirConditioner();
    myAirConditioner.turnOnAirConditioner();
    expect(myAirConditioner.powerSwitch("on")).toBe(true);
    expect(myAirConditioner.getIndicatorLight()).toBe("green");

});

test("testThatWhen_AirConditioner_is_TurnedOn_ASound_Is_Heard", () => {

    const myAirConditioner = new AirConditioner();
    myAirConditioner.turnOnAirConditioner();
    expect(myAirConditioner.powerSwitch("on")).toBe(true);
    expect(myAirConditioner.getSound()).toBe(true);

});

test("testThatWhen_AirConditioner_is_TurnedOn_ATemperature_Is_Displayed", () => {

    const myAirConditioner = new AirConditioner();
    myAirConditioner.turnOnAirConditioner;
    expect(myAirConditioner.powerSwitch("on")).toBe(true);
    expect(myAirConditioner.getDisplay()).toBe(""+myAirConditioner.temperature);

});

test("testThatWhen_AirConditioner_isTurnedOn_AirCanal_is_opened", () => {

    const myAirConditioner = new AirConditioner();
    myAirConditioner.powerSwitch("on");
    expect(myAirConditioner.isOn).toBe(true);
    expect(myAirConditioner.getOpenAirCanal()).toBe(true);

});

test("testThat_When_OnSwitch_Is_Turned_Off_AirConditioner_isTurnedOff", ()=> {
    const myAirConditioner = new AirConditioner();
    myAirConditioner.powerSwitch("off");
    expect(myAirConditioner.isOn).toBe(false);
});


test("testThat_When_Temperature_isIncreased_TemperatureIncreases_ByOne", ()=> {

    const myAc = new AirConditioner();
    myAc.powerSwitch("on");
    myAc.turnOnAirConditioner();
    myAc.increaseTemperature();
    expect(myAc.getTemperature()).toBe(25);

});

test("testThat_When_Temperature_isDecreased_TemperatureDecreases_ByOne", ()=> {

    const myAc = new AirConditioner();
    myAc.powerSwitch("on");
    myAc.turnOnAirConditioner();
    myAc.decreaseTemperature();
    expect(myAc.getTemperature()).toBe(23);

});

test("testThat_When_AirConditioner_isTurnedOff_IndicatorLight_isOff", () => {

    const myAirConditioner = new AirConditioner();
    myAirConditioner.turnOffAirConditioner();
    expect(myAirConditioner.powerSwitch("off")).toBe(false);
    expect(myAirConditioner.getIndicatorLight()).toBe("");

});



test("testThat_When_AirConditioner_isTurnedOff_ATemperature_IsNotDisplayed", () => {

    const myAirConditioner = new AirConditioner();
    myAirConditioner.turnOffAirConditioner();
    expect(myAirConditioner.powerSwitch("off")).toBe(false);
    expect(myAirConditioner.getDisplay()).toBe("");

});

test("testThat_When_AirConditioner_isTurnedOff_AirCanal_isClosed", () => {

    const myAirConditioner = new AirConditioner();
    myAirConditioner.powerSwitch("off");
    expect(myAirConditioner.isOn).toBe(false);
    expect(myAirConditioner.getOpenAirCanal()).toBe(false);

});