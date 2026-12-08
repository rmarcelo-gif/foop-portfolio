# 05 - Inheritance

This folder contains Java programs demonstrating object-oriented inheritance using `extends`, constructor chaining with `super()`, method overriding with `@Override`, and subclass-specific validation.

---

## School Coop Item Inheritance (`CoopItem.java`, `Uniform.java`, & `Book.java`)
Extends the `CoopItem` superclass into two specialized subclasses: `Uniform` (which validates allowed sizes `S`, `M`, `L`, and `XL`) and `Book` (which tracks the book's `author`), overriding `showInfo()` in both subclasses.

**Sample Run:**
```text
PE Shirt
280
M
Noli Me Tangere
195
Jose Rizal
XXL
210
Item: PE Shirt
Price: P280.00
Size: M
Item: Noli Me Tangere
Price: P195.00
Author: Jose Rizal
Invalid size: XXL. Only S, M, L, or XL is allowed.
Item: PE Shirt
Price: P210.00
Size: M
```
