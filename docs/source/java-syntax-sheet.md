# **Java Syntax Sheet**

This sheet prints on one page. Keep a copy next to your keyboard. New words are in the [Glossary](glossary.md).

| Mark | Name | What it does |
| :---- | :---- | :---- |
| `;` | semicolon | Ends a statement, like a period |
| `{ }` | braces | Groups lines that belong together |
| `( )` | parentheses | Holds a condition or a method's inputs |
| `" "` | quotes | Marks text |
| `//` | comment | A note for people. Java skips it. |
| `=` | assignment | Puts a value into a variable: "gets" |
| `==` | equal to | Asks whether two values are the same |
| `!=` `<` `<=` `>` `>=` | comparisons | Not equal, less, less or equal, greater, greater or equal |
| `&&` `||` `!` | logic | And, or, not |

```java
int teamNumber = 3603;               // whole number
double batteryVolts = 12.4;          // decimal number
boolean hasPiece = true;             // true or false
String robotName = "Baby Taz";       // text, capital S
System.out.println("Volts: " + batteryVolts);
```

```java
if (batteryVolts >= 12.5) {          // decide
    System.out.println("Fresh");
} else if (batteryVolts >= 11.0) {
    System.out.println("OK");
} else {
    System.out.println("Change it");
}

for (int i = 0; i < 5; i++) {        // repeat 5 times: 0, 1, 2, 3, 4
    System.out.println(i);
}

while (batteryVolts > 11.0) {        // repeat until something changes
    batteryVolts = batteryVolts - 0.5;
}
```

```java
public class Hopper {                // save as Hopper.java
    private int fuelCount;           // field: what it has

    public Hopper(int startCount) {  // constructor: sets it up
        fuelCount = startCount;
    }

    public void addFuel() {          // void: gives nothing back
        fuelCount = fuelCount + 1;
    }

    public boolean hasFuel() {       // boolean: returns true or false
        return fuelCount > 0;
    }
}
```

```java
Hopper hopper = new Hopper(2);       // make an object
hopper.addFuel();                    // call a method
if (hopper.hasFuel()) { }            // use what it returns
```

**Names:** `ClassName`, `variableName`, `methodName()`, `CONSTANT_NAME`

| VS Code says | Check for |
| :---- | :---- |
| `insert ";" to complete` | A missing semicolon on that line |
| `insert "}" to complete` | A missing closing brace, often far above |
| `cannot be resolved to a variable` | A typo in a name, or a variable you never made |
| `cannot be resolved to a type` | A typo in a type, such as `string` for `String` |
| `cannot convert from ... to ...` | The wrong data type for that value |
| `must return a result of type` | A missing `return` in a method |

<!-- Two columns and smaller text so the sheet prints on one page -->
<style>
@media print {
  @page { size: letter landscape; margin: 0.4in; }
  html, body, .md-container, .md-main, .md-main__inner { height: auto; min-height: 0; margin: 0; }
  .md-top, .md-dialog, .md-code__nav { display: none; }
  .md-content__inner { margin: 0; padding: 0; }
  .md-content__inner::before, .md-footer, .md-content__button { display: none; }
  .md-typeset { columns: 2; column-gap: 0.3in; font-size: 9pt; line-height: 1.3; }
  .md-typeset h1 { margin: 0 0 0.05in; font-size: 14pt; }
  .md-typeset p, .md-typeset pre, .md-typeset .highlight { margin: 0.05in 0; }
  .md-typeset pre, .md-typeset table:not([class]) { break-inside: avoid; }
  .md-typeset pre > code { padding: 0.05in; font-size: 8pt; }
  .md-typeset table:not([class]) { font-size: 8pt; }
  .md-typeset table:not([class]) th, .md-typeset table:not([class]) td { padding: 0.02in 0.06in; }
}
</style>
