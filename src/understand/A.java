package understand;

import java.util.ArrayList;

public class A {
  C1 field;

  C3 foo1(C2 x) throws C4 {
    C5 y = new C6();
    return null;
  }

  void foo2(C7 x) {
    x.bar().egg();
  }

  void foo3(Object x) {
    C9 y = (C9) x;
    if (x instanceof C10) {
    }
  }

  void foo4(ArrayList<C12> xs) {
    xs.get(0).ham(1);
    xs.get(0).ham("a");
    xs.get(0).spam(1);
  }
}
