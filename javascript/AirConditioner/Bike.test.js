const { Bike } = require('./src/Bike');

test("testThat_WhenBike_OnSwitch_IsPressed_Bike_is_TurnedOn", () => {

    const myBike = new Bike();
    myBike.powerSwitch("on");
    expect(myBike.isOn).toBe(true);

});

test("testThatWhen_Bike_isTurnedOn_IndicatorLight_isGreen", () => {

    const myBike = new Bike();
    myBike.powerSwitch("on");
    expect(myBike.getIndicatorLight()).toBe("green");

});

test("testThatWhen_Bike_isTurnedOn_ASound_Is_Heard", () => {

    const myBike = new Bike();
    myBike.powerSwitch("on");
    expect(myBike.getSound()).toBe(true);

});

test("testThatWhen_Bike_isTurnedOn_Bike_Vibrates", () => {

    const myBike = new Bike();
    myBike.powerSwitch("on");
    expect(myBike.getVibration()).toBe(true);

});

test("testThat_When_OnSwitch_Is_Turned_Off_Bike_isTurnedOff", () => {

    const myBike = new Bike();
    myBike.powerSwitch("off");
    expect(myBike.isOn).toBe(false);

});

test("testThat_When_Throttle_isPressed_InGearOne_SpeedIncreases_ByOne", () => {

    const myBike = new Bike();
    myBike.powerSwitch("on");
    myBike.throttle("move");
    expect(myBike.speed).toBe(1);
    expect(myBike.gear).toBe(1);

});

test("testThat_When_Throttle_isPressedFiveTimes_SpeedIs_5", () => {

    const myBike = new Bike();
    myBike.powerSwitch("on");
    for (let index = 0; index < 5; index++) {
        myBike.throttle("move");

    };

    expect(myBike.speed).toBe(5);

});

test("testThat_When_SpeedIs_20_Bike_isStillInGearOne", () => {

    const myBike = new Bike();
    myBike.powerSwitch("on");
    for (let index = 0; index < 20; index++) {
        myBike.throttle("move");

    };

    expect(myBike.speed).toBe(20);
    expect(myBike.gear).toBe(1);

});

test("testThat_When_SpeedPasses_20_Bike_MovesTo_GearTwo", () => {

    const myBike = new Bike();
    myBike.powerSwitch("on");
    for (let index = 0; index < 22; index++) {
        myBike.throttle("move");

    };

    expect(myBike.gear).toBe(2);

});

test("testThat_When_Throttle_isPressed_InGearTwo_SpeedIncreases_ByTwo", () => {

    const myBike = new Bike();
    myBike.powerSwitch("on");
    for (let index = 0; index < 22; index++) {
        myBike.throttle("move");

    };

    expect(myBike.throttle("move")).toBe(25);

});

test("testThat_When_Bike_isOff_Throttle_DoesNothing", () => {

    const myBike = new Bike();
    myBike.throttle("move");
    expect(myBike.speed).toBe(0);

});

test("testThat_When_Move_isNotValid_Throttle_DoesNothing", () => {

    const myBike = new Bike();
    myBike.powerSwitch("on");
    myBike.throttle("kick");
    expect(myBike.speed).toBe(0);

});