# SOLID Principles: ISP and SRP

Small Java and C++ programs for the Software Engineering course at the University of Piraeus, showing two SOLID principles in practice.

## Interface Segregation Principle (`isp-java`, `isp-cpp`)

A protected door must be unlocked with a code. The door should not depend on a fat interface that mixes "being a door" with "being guarded by a password", so the two roles are split into `Door` and `PasswordClient`.

| File | Approach |
|---|---|
| `isp-cpp/ISP_multiple.cpp` | C++ starting point: `ProtectedDoor` inherits from both `Door` and `PasswordClient` |
| `isp-java/ISP_Delegation.java` | Java, delegation: an adapter (`DoorPasswordAdapter`) implements `PasswordClient` on the door's behalf |
| `isp-java/ISP_MultipleInheritance.java` | Java, multiple interface inheritance: the door implements both interfaces |

The correct code is `2525`; any other code raises the alarm.

```bash
cd isp-java
javac *.java
echo 2525 | java ISP_Delegation           # Code accepted. Door is unlocking...
echo 1111 | java ISP_MultipleInheritance  # ALARM: Intruder detected!

cd ../isp-cpp
g++ -o isp ISP_multiple.cpp
echo 1111 | ./isp                         # ALARM: Someone is trying to enter without code!!
```

## Single Responsibility Principle (`srp-java`)

- **Shape / GeometricShape:** drawing (`Shape`, a Swing component) is separated from geometry calculations (`GeometricShape`), so each class has one reason to change.
- **Modem:** connection management (`Connection`: dial, hang up) and data transfer (`DataChannel`: send, receive) are separate interfaces, both implemented by `ModemImplementation`.

```bash
cd srp-java
javac *.java
java Main    # opens a window with the rectangle and prints: Lower Right Corner. X: 150 Y: 200
```

## Author

Armando Kumani, Department of Informatics, University of Piraeus.
