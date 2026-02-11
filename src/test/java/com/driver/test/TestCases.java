package com.driver.test;

import static org.junit.Assert.*;
import org.junit.jupiter.api.Test;

// Task 1
class A {
  meth() {
    return "Invoking method from class A";
  }
}

// Task 2
class B extends A {
}

// Task 3
let obj = new B();
console.log(obj.meth());  


class B2 extends A {
  meth() {
    return "Method is overridden in Extended class B";
  }
}

// Task 5
let obj2 = new B2();
console.log(obj2.meth());  

