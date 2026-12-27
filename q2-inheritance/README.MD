Class hierarchy

Vehicle
|--Trotro
|--Taxi
L-- IntercityBus
    L VipBus

Attempted override in Taxi


@Override
public String getRegistrationNumber() {
return "TAXI";
}


Compiler error

Taxi.java:10: error: getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {

overridden method is final
1 error



Explanation
getRegistrationNumber() is declared final in Vehicle.A final method is inherited by
subclasses but cannot be overridden, so the compiler rejects the new version in Taxi . This
ensures every vehicle reports the registration number it was created with, and no subclass can
return a different one. After recording the error, remove the method so the program compiles
again.
This is also in the Question 2 README inside the zip. The line number may differ if you place the
method elsewhere in your Taxi. java.