package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.Constants;

public class Shooter extends SubsystemBase {
    private TalonFX shooterMotor;
    
    public Shooter(CommandXboxController controller) {
        shooterMotor = new TalonFX(Constants.SHOOTER_CANID);

        setDefaultCommand(getShooterDefaultCommand(controller.getRightY(), this));
    }

    public void setMotorSpeed(double speed){
        shooterMotor.set(speed);
    }

    public Command getShooterDefaultCommand(double setPoint, Shooter instance) {
        return new InstantCommand(() ->{setMotorSpeed(setPoint); }, instance);
    }
}
