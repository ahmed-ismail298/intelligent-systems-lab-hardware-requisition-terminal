# Intelligent Systems Lab Hardware Requisition Terminal

A Java desktop app for requesting hardware kits for the Intelligent Systems Lab. A student signs in with their name and university ID, chooses a kit, add-ons, and a pickup option, and gets a receipt with the total.

![Order screen](screenshot.png)

## Features

- Sign in with a name and 7-digit university ID. Duplicate IDs are rejected with an error message.
- Choose one base kit: ESP32 IoT Kit ($35), Raspberry Pi 5 Edge Kit ($85), or STM32 Robotics Kit ($60)
- Choose any add-ons: LiDAR Sensor ($45), OLED Display Pack ($12), or IMU 9-Axis Module ($18)
- Choose one pickup option: Main Engineering Lab Pickup (free), Express Campus Locker ($5), or Overnight Courier ($15)
- The total updates as selections change
- Confirm to see a receipt, delete the form to start over, or reset the profile

## Design

- `Spec` is an abstract base class with a name and price, extended by `Base`, `AddOn`, and `Pickup`
- `Order` holds one student's kit, add-ons, and pickup
- `Student` validates the name and ID and keeps track of the order
- `MyFrame` builds the Swing window and handles user actions

## Limitations

Data is stored in memory only. Student IDs and orders are lost when the program closes.

## How to run

**Windows:** Download `LabRequisition-V1.2-Windows.zip` from the Releases page, extract it, and run `LabRequisition.exe`.

**From source:**

1. Compile: `javac -d bin src/*.java`
2. Copy the `assets` folder into `bin`
3. Run: `java -cp bin App`

Requires JDK 15 or newer.
