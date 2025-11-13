import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyformulaTest {
    @Test
    void MyFormula2() {
        Object MyFormula;
        Assertions.assertEquals(1.732, Myformula.formula(2));
    }

    @Test
    void MyFormula3() {
        Assertions.assertEquals(3.897, Myformula.formula(3));
    }

    @Test
    void MyFormula4() {
        Assertions.assertEquals(6.928203230275509, Myformula.formula(4));
    }

    @Test
    void MyFormula5() {
        Assertions.assertEquals(10.825317547305483, Myformula.formula(5));
    }

    @Test
    void MyFormula10() {
        Assertions.assertEquals(43.30127018922193, Myformula.formula(10));
    }

    @Test
    void MyFormula11() {
        Assertions.assertEquals(52.39453692895854, Myformula.formula(11));
    }

    @Test
    void MyFormula12() {
        Assertions.assertEquals(62.35382907247958, Myformula.formula(12));
    }

    @Test
    void MyFormula13() {
        Assertions.assertEquals(73.17914661978506, Myformula.formula(13));
    }

    @Test
    void MyFormula14() {
        Assertions.assertEquals(73.17914661978506, Myformula.formula(13));
    }

    @Test
    void MyFormula100() {
        Assertions.assertEquals(4330.127018922193, Myformula.formula(100));
    }

}
