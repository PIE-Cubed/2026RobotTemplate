package frc.robot;

import static edu.wpi.first.units.Units.Hertz;
import static edu.wpi.first.units.Units.Percent;
import static edu.wpi.first.units.Units.Second;

import java.util.Map;

import edu.wpi.first.units.measure.Frequency;
import edu.wpi.first.wpilibj.AddressableLED;
import edu.wpi.first.wpilibj.AddressableLEDBuffer;
import edu.wpi.first.wpilibj.AddressableLEDBufferView;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.LEDPattern;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.LEDPattern.GradientType;
import edu.wpi.first.wpilibj.util.Color;
import frc.robot.util.AllianceUtil;

public class LED {
    // you forgot to add the specifiers here
    // private/public VariableType variableName = new VariableType();
    // we also typically use final variables at the top of the class for things that get changed manually, like the LED port here
    private final int LED_PORT = 1;

    private AddressableLED LED = new AddressableLED(LED_PORT);
    private AddressableLEDBuffer LEDBuffer = new AddressableLEDBuffer(108);

    private final AddressableLEDBufferView  rightHopper = LEDBuffer.createView(0, 33); //Left section, change # to change amount of lights in section
    private final AddressableLEDBufferView middleHopper = LEDBuffer.createView(34,76); //Middle section
    private final AddressableLEDBufferView  leftHopper = LEDBuffer.createView(77,107); //Right section

    // moved the pattern you had here so it can be stored for easier access
    // i would probably try to put most patterns up here though you don't have to
    // private final LEDPattern disabledPattern = LEDPattern.solid(Color.kBlue); // One color
    
    private final LEDPattern solidYellow = LEDPattern.solid(Color.kYellow);
    private final LEDPattern solidBlue   = LEDPattern.solid(Color.kBlue);
    private final LEDPattern solidOrange = LEDPattern.solid(new Color(248, 27, 0));
    private final LEDPattern off         = LEDPattern.solid(Color.kBlack);

    private final LEDPattern patriotic = LEDPattern.steps(Map.of(0, Color.kRed, 0.33, Color.kWhite, 0.67, Color.kBlue));
    private final LEDPattern scrollingPatriotic = patriotic.scrollAtRelativeSpeed(Percent.per(Second).of(20.0)).atBrightness(Percent.of(200));

    private final LEDPattern blinkRSL = solidOrange.synchronizedBlink(RobotController::getRSLState);

    private final LEDPattern halloween = LEDPattern.steps(Map.of(0, Color.kPurple, 0.30, new Color(248, 27,0), .70, Color.kPurple));
    private final LEDPattern scrollingHalloween = halloween.scrollAtRelativeSpeed(Percent.per(Second).of(20.0)).atBrightness(Percent.of(150));

    private final LEDPattern scrollForward = LEDPattern.gradient(
        GradientType.kContinuous, 
        new Color(248, 27,0), 
        Color.kPurple
    ).scrollAtRelativeSpeed(Frequency.ofRelativeUnits(0.3, Hertz));
    private final LEDPattern scrollBackward = LEDPattern.gradient(
        GradientType.kContinuous, 
        Color.kPurple,
        new Color(248, 27,0)
    ).scrollAtRelativeSpeed(Frequency.ofRelativeUnits(-0.8, Hertz));
    private final LEDPattern coolScrollingHalloween = scrollForward.blend(scrollBackward);
    // Taco belly
    public LED() {
        LED.setLength(LEDBuffer.getLength());
        LEDPattern.kOff.applyTo(LEDBuffer);
        LED.setData(LEDBuffer);
        LED.start();
    }

    public void periodic() {
        LED.setData(LEDBuffer);
    }

    public void applyTeamColors() {
        solidBlue.applyTo(leftHopper);
        solidYellow.applyTo(middleHopper);
        solidBlue.applyTo(rightHopper);
        //normalTeamHub.applyTo(LEDBuffer);
    }

    public void applyCoolHalloween() {
        coolScrollingHalloween.applyTo(LEDBuffer);
    }

    public void applyHalloween() {
        scrollingHalloween.applyTo(LEDBuffer);
    }

    public void applyPatrioticColors() {
        scrollingPatriotic.applyTo(LEDBuffer);
    }

    public void applyRSLSync() {
        blinkRSL.applyTo(LEDBuffer);
    }
}
