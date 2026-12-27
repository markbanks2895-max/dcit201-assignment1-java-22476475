# Staff Payroll (Polymorphism)

## How to run
Requires Java 16 or later (for pattern matching with `instanceof`).

    javac *.java
    java PayrollTest

## Compile-time polymorphism (method overloading)
`Payroll` has two methods named `calculateBonus`:

- `calculateBonus(Employee e)`
- `calculateBonus(Employee e, double percent)`

They have the same name but different parameter lists. The compiler chooses one by looking at the arguments in the call.

## Run-time polymorphism (method overriding)
- `HourlyEmployee` and `CommissionEmployee` override `calculatePay()`.
- `HourlyEmployee`, `CommissionEmployee` and `Intern` override `getRole()`.
- The calls `calculatePay()` and `getRole()` inside `Employee.toString()`, and `e.calculatePay()` in `totalPayroll` and `calculateBonus`, run the version belonging to the actual object.

`super.calculatePay()` in `CommissionEmployee` is different: it always runs the `Employee` version.

## Why each employee prints the correct role
The array type `Employee[]` only says what each element can be treated as, and so which methods the compiler allows us to call. It does not change the object stored there. `staff[1]` is still an `HourlyEmployee`.

When `toString()` calls `getRole()`, Java looks at the class of the object at run time and runs that class's version. This is called dynamic method dispatch. If a class does not override a method, the inherited one is used. For example, `Intern` inherits `calculatePay()`, which returns the 1,200 stipend passed to `super`.
