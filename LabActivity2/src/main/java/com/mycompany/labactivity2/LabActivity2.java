/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.labactivity2;
import java.util.Scanner;
/**
 *
 * @author dell
 */
public class LabActivity2 {

    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);

//
//Problem 1: Trigonometric Function Calculator
//
        System.out.println("Problem 1: Trigonometric Function Calculator");

        System.out.print("\nEnter angle in degrees: ");
        double angleDeg = input.nextDouble();

        System.out.println("\nChoose a function:");
        System.out.println("1. Sine");
        System.out.println("2. Cosine");
        System.out.println("3. Tangent");
        System.out.println("4. All three");
        System.out.print("Enter your choice: ");
        int choice = input.nextInt();

        double radians = Math.toRadians(angleDeg);
        double sine = Math.sin(radians);
        double cosine = Math.cos(radians);
        double tangent = Math.tan(radians);

        // Sine
        if (choice == 1) {

            System.out.println("\nSine = " + sine);

        }

        // Cosine
        else if (choice == 2) {

            System.out.println("\nCosine = " + cosine);

        }

        // Tangent
        else if (choice == 3) {

            if (Math.abs(angleDeg - 90) <= 1
                    || Math.abs(angleDeg - 270) <= 1) {

                System.out.println("\nWarning: Tangent is undefined or very close to undefined.");

            } else {

                System.out.println("\nTangent = " + tangent);

            }

        }

        // All three
        else if (choice == 4) {

            System.out.println("\nSine = " + sine);
            System.out.println("Cosine = " + cosine);

            if (Math.abs(angleDeg - 90) <= 1
                    || Math.abs(angleDeg - 270) <= 1) {

                System.out.println("Tangent: Undefined or very close to undefined.");

            } else {

                System.out.println("Tangent = " + tangent);

            }

        }

        // Invalid choice
        else {

            System.out.println("\nInvalid choice. Please choose 1-4.");
  
      // Critical thinking question
      //1. Why do we need to convert angles from degrees to radians?
      //Converting degrees to radians ensures the functions calculate the correct trigonometric values.
      //2. What makes tangent undefined at certain angles?
      //Tangent is defined as tan(theta)= sin/cos. When cosine equals zero, division by zero occurs, making tangent undefined. 
      //3. How could you modify this program to also calculate reciprocal functions?
      //Add formulas for the reciprocal functions: cosecant = 1/sin, secant = 1/cosine and cotangent = 1/tan.

        }

 // 
// PROBLEM 2: Angle Quadrant Detector
// 

        System.out.println("\n\nProblem 2: Angle Quadrant Detector");

        System.out.print("\nEnter angle in degrees: ");
        double quadrantAngle = input.nextDouble();

        // Normalize the angle
        quadrantAngle = quadrantAngle % 360;

        if (quadrantAngle < 0) {
            quadrantAngle = quadrantAngle + 360;
        }

        System.out.println("Normalized angle: " + quadrantAngle + "°");

        if (quadrantAngle == 0) {

            System.out.println("The angle is on the positive x-axis.");
            System.out.println("Sine: 0");
            System.out.println("Cosine: Positive");
            System.out.println("Tangent: 0");

        }

        else if (quadrantAngle == 90) {

            System.out.println("The angle is on the positive y-axis.");
            System.out.println("Sine: Positive");
            System.out.println("Cosine: 0");
            System.out.println("Tangent: Undefined");

        }

        else if (quadrantAngle == 180) {

            System.out.println("The angle is on the negative x-axis.");
            System.out.println("Sine: 0");
            System.out.println("Cosine: Negative");
            System.out.println("Tangent: 0");

        }

        else if (quadrantAngle == 270) {

            System.out.println("The angle is on the negative y-axis.");
            System.out.println("Sine: Negative");
            System.out.println("Cosine: 0");
            System.out.println("Tangent: Undefined");

        }

        // Quadrant I
        else if (quadrantAngle > 0 && quadrantAngle < 90) {

            System.out.println("Quadrant I");
            System.out.println("Sine: Positive");
            System.out.println("Cosine: Positive");
            System.out.println("Tangent: Positive");

        }

        // Quadrant II
        else if (quadrantAngle > 90 && quadrantAngle < 180) {

            System.out.println("Quadrant II");
            System.out.println("Sine: Positive");
            System.out.println("Cosine: Negative");
            System.out.println("Tangent: Negative");

        }

        // Quadrant III
        else if (quadrantAngle > 180 && quadrantAngle < 270) {

            System.out.println("Quadrant III");
            System.out.println("Sine: Negative");
            System.out.println("Cosine: Negative");
            System.out.println("Tangent: Positive");

        }

        // Quadrant IV
        else if (quadrantAngle > 270 && quadrantAngle < 360) {

            System.out.println("Quadrant IV");
            System.out.println("Sine: Negative");
            System.out.println("Cosine: Positive");
            System.out.println("Tangent: Negative");
  
            // Critical thinking question
            //1. Why is it important to normalize angles before determining their quadrant?
            //Normalizing converts angles such as -90° or 450° into an equivalent angle between 0° and 360°.
            //This makes it easier and more reliable to determine the correct quadrant.
            //2. How does the sign of trigonometric functions change across different quadrants?
            //Quadrant I: sine, cosine, and tangent are positive. Quadrant II: sine is positive, while cosine and tangent are negative.
            //Quadrant III: sine and cosine are negative, while tangent is positive. Quadrant IV: sine and tangent are negative, while cosine is positive.
            //3. What special considerations are needed for angles exactly on the axes?
            //Angles at 0°, 90°, 180°, and 270° do not belong to a quadrant.
            //Their sine and cosine values can be exactly zero or ±1, while tangent is undefined at 90° and 270°.
        }
// 
// PROBLEM 3: Right Triangle Solver
// 

        System.out.println("PROBLEM 3: Right Triangle Solver");
        
        double a = 0, b = 0, c = 0;
        double A = 0, B = 0, C = 90;
        double area;

        System.out.println("RIGHT TRIANGLE SOLVER");
        System.out.println("1. Two sides");
        System.out.println("2. One side and one angle");
        System.out.print("Enter your choice: ");
        int triangleChoice = input.nextInt();

        if (triangleChoice == 1) {

            System.out.println("\nWhich two sides do you know?");
            System.out.println("1. a and b");
            System.out.println("2. a and c");
            System.out.println("3. b and c");
            System.out.print("Enter your choice: ");

            int sideChoice = input.nextInt();

            if (sideChoice == 1) {

                System.out.print("Enter side a: ");
                a = input.nextDouble();

                System.out.print("Enter side b: ");
                b = input.nextDouble();

                if (a <= 0 || b <= 0) {
                    System.out.println("Sides must be positive.");
                    return;
                }

                c = Math.sqrt(a * a + b * b);

            } else if (sideChoice == 2) {

                System.out.print("Enter side a: ");
                a = input.nextDouble();

                System.out.print("Enter hypotenuse c: ");
                c = input.nextDouble();

                if (a <= 0 || c <= 0 || c <= a) {
                    System.out.println("Invalid side lengths.");
                    return;
                }

                b = Math.sqrt(c * c - a * a);

            } else if (sideChoice == 3) {

                System.out.print("Enter side b: ");
                b = input.nextDouble();

                System.out.print("Enter hypotenuse c: ");
                c = input.nextDouble();

                if (b <= 0 || c <= 0 || c <= b) {
                    System.out.println("Invalid side lengths.");
                    return;
                }

                a = Math.sqrt(c * c - b * b);

            } else {

                System.out.println("Invalid choice.");
                return;
            }

            // Find angles
            A = Math.toDegrees(Math.asin(a / c));
            B = 90 - A;

// ONE SIDE AND ONE ANGLE
        } else if (triangleChoice == 2) {

            System.out.println("\nWhich side do you know?");
            System.out.println("1. Side a");
            System.out.println("2. Side b");
            System.out.println("3. Hypotenuse c");
            System.out.print("Enter your choice: ");

            int sideChoice = input.nextInt();

            System.out.print("Enter the angle A in degrees: ");
            A = input.nextDouble();

            if (A <= 0 || A >= 90) {
                System.out.println("Angle must be greater than 0 and less than 90.");
                return;
            }

            if (sideChoice == 1) {

                System.out.print("Enter side a: ");
                a = input.nextDouble();

                if (a <= 0) {
                    System.out.println("Side must be positive.");
                    return;
                }

                c = a / Math.sin(Math.toRadians(A));
                b = a / Math.tan(Math.toRadians(A));

            } else if (sideChoice == 2) {

                System.out.print("Enter side b: ");
                b = input.nextDouble();

                if (b <= 0) {
                    System.out.println("Side must be positive.");
                    return;
                }

                a = b * Math.tan(Math.toRadians(A));
                c = b / Math.cos(Math.toRadians(A));

            } else if (sideChoice == 3) {

                System.out.print("Enter hypotenuse c: ");
                c = input.nextDouble();

                if (c <= 0) {
                    System.out.println("Side must be positive.");
                    return;
                }

                a = c * Math.sin(Math.toRadians(A));
                b = c * Math.cos(Math.toRadians(A));

            } else {

                System.out.println("Invalid choice.");
                return;
            }

            B = 90 - A;

        } else {

            System.out.println("Invalid choice.");
            return;
        }

// Calculate area
        area = (a * b) / 2;
        
        System.out.println("\n--- RESULTS ---");
        System.out.printf("Side a = %.2f%n", a);
        System.out.printf("Side b = %.2f%n", b);
        System.out.printf("Side c = %.2f%n", c);

        System.out.printf("Angle A = %.2f°%n", A);
        System.out.printf("Angle B = %.2f°%n", B);
        System.out.printf("Angle C = %.2f°%n", C);

        System.out.printf("Area = %.2f%n", area);
   
      //Critical thinking question
      //1. Why must we validate that angles in a right triangle are less than 90°?
      //A right triangle already has one angle equal to 90°. The other two angles must therefore be acute angles, 
      //meaning each must be greater than 0° and less than 90°.
      //2. How does your program handle the different cases of known values?
      //It uses the appropriate trigonometric function or the Pythagorean theorem depending on the known values. 
      //3. What would happen if a user entered values that don't form a valid right triangle?
      //The calculations could produce invalid or impossible results. 
      

        
 //
 //Problem 4: Trigonometric Identity Verifier
//
        System.out.println("Problem 4: Trigonometric Identity Verifier");
        System.out.print("Enter an angle in degrees: ");
        double angleDegrees = input.nextDouble();
        double angleRadians = Math.toRadians(angleDegrees);
        double tolerance = 0.000001;

        // Calculate sine, cosine, and tangent
        double sin = Math.sin(angleRadians);
        double cos = Math.cos(angleRadians);
        double tan = Math.tan(angleRadians);
        double sec = 1 / cos;

        // IDENTITY 1:
        // sin^2(theta) + cos^2(theta) = 1
        double leftSide1 = Math.pow(sin, 2) + Math.pow(cos, 2);
        double rightSide1 = 1;

        double difference1 = Math.abs(leftSide1 - rightSide1);

        System.out.println("\nIdentity 1:");
        System.out.println("sin^2(theta) + cos^2(theta) = 1");

        System.out.println("Left side  = " + leftSide1);
        System.out.println("Right side = " + rightSide1);

        if (difference1 <= tolerance) {
            System.out.println("Result: TRUE - The identity holds.");
        } else {
            System.out.println("Result: FALSE - The identity does not hold.");
            System.out.println("Difference: " + difference1);
        }

        // IDENTITY 2:
        // 1 + tan^2(theta) = sec^2(theta)
        double leftSide2 = 1 + Math.pow(tan, 2);
        double rightSide2 = Math.pow(sec, 2);

        double difference2 = Math.abs(leftSide2 - rightSide2);

        System.out.println("\nIdentity 2:");
        System.out.println("1 + tan^2(theta) = sec^2(theta)");

        System.out.println("Left side  = " + leftSide2);
        System.out.println("Right side = " + rightSide2);

        if (difference2 <= tolerance) {
            System.out.println("Result: TRUE - The identity holds.");
        } else {
            System.out.println("Result: FALSE - The identity does not hold.");
            System.out.println("Difference: " + difference2);
        }

        // IDENTITY 3:
        // sin(2theta) = 2sin(theta)cos(theta)
        double leftSide3 = Math.sin(2 * angleRadians);
        double rightSide3 = 2 * sin * cos;

        double difference3 = Math.abs(leftSide3 - rightSide3);

        System.out.println("\nIdentity 3:");
        System.out.println("sin(2theta) = 2sin(theta)cos(theta)");

        System.out.println("Left side  = " + leftSide3);
        System.out.println("Right side = " + rightSide3);

        if (difference3 <= tolerance) {
            System.out.println("Result: TRUE - The identity holds.");
        } else {
            System.out.println("Result: FALSE - The identity does not hold.");
            System.out.println("Difference: " + difference3);
            
            //Critical thinling question
            //1. Why do we need a tolerance when comparing floating-point values?
            //Computers cannot always represent decimal numbers exactly. 
            //Small rounding errors can cause two mathematically equal values to differ slightly,
            //so a tolerance determines whether their difference is small enough to be considered equal.
            //2. hich identity might be most susceptible to floating-point precision issues and why?
            //The identities involving division, especially 1 + tanrraised to 2 = sec raised to 2,
            //can be more sensitive because tangent and secant can become very large near angles where cosine is close to zero. 
           //Small rounding errors can therefore become amplified.
           //3. How could you extend this program to verify more complex identities?
           //Add more identities and create separate calculations for their left and right sides.
        }
//
//Problem 5:  Wave Properties Analyzer
//
        System.out.println(" Wave Properties Analyzer");
        System.out.print("Enter the amplitude: ");
        double amplitude = input.nextDouble();

        System.out.print("Enter the frequency (Hz): ");
        double frequency = input.nextDouble();

        System.out.print("Enter the phase shift (radians): ");
        double phaseShift = input.nextDouble();

        System.out.print("Enter the time value (seconds): ");
        double time = input.nextDouble();

        if (amplitude < 0) {
            System.out.println("Error: Amplitude cannot be negative.");
            input.close();
            return;
        }

        if (frequency <= 0) {
            System.out.println("Error: Frequency must be greater than zero.");
            input.close();
            return;
        }

        double angularFrequency = 2 * Math.PI * frequency;
        double angle = angularFrequency * time + phaseShift;
        double waveValue = amplitude * Math.sin(angle);

        System.out.println("\n===== Wave Analysis =====");
        System.out.printf("Instantaneous wave value: %.4f%n", waveValue);

        double sinValue = Math.sin(angle);

        if (amplitude == 0) {
            System.out.println("Wave status: Zero wave (amplitude is 0)");

        } else if (Math.abs(sinValue) < tolerance) {
            System.out.println("Wave status: Zero-crossing");

        } else if (Math.abs(sinValue - 1) < tolerance) {
            System.out.println("Wave status: Peak");

        } else if (Math.abs(sinValue + 1) < tolerance) {
            System.out.println("Wave status: Trough");

        } else {
            System.out.println("Wave status: Neither peak, trough, nor zero-crossing");
        }

        double period = 1 / frequency;
        double peakAngle = Math.PI / 2;
        double n = Math.ceil((angle - peakAngle) / (2 * Math.PI));
        double nextPeakAngle = peakAngle + (2 * Math.PI * n);

        double nextPeakTime
                = (nextPeakAngle - phaseShift) / angularFrequency;

        if (Math.abs(nextPeakTime - time) < tolerance) {
            nextPeakTime += period;
        }
        System.out.printf("Next peak will occur at: %.4f seconds%n",
                nextPeakTime);

        System.out.printf("Wave period: %.4f seconds%n", period);
        System.out.printf("Angular frequency: %.4f rad/s%n", angularFrequency);
 
        //Critical thinking question
        //1. How did you determine if the wave is at a peak or trough?
        //I checked the sine value. If it is 1, the wave is at a peak; if it is -1, it is at a trough; and if it is 0, it is at a zero-crossing.
        //2. What mathematical approach did you use to find the next peak?
        //Set the wave's phase equal to a value where sine reaches 1, 
        //then solve for the next time using the wave's angular frequency, phase shift, and the current time. 
        //3. How would you modify this program to handle non-sinusoidal waves?
        //I would use different equations for other wave types, such as square, triangle, or sawtooth waves.
    }
}
