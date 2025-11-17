import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
public class TestCalculation {
   @Test
   public void testMax(){
    assertEquals(5, Calculation.FindMax(new int[]{1,2,3,4,5}));
    assertEquals(-1, Calculation.FindMax(new int[]{-5,-4,-3,-2,-1}));
   }

   @Before
   public void setUp(){
      System.out.println("Testing started.........");
   }

}