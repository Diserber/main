import org.junit.Assert;
import org.junit.Test;

import static org.example.Main.getCategory;

public class MainTest {
    @Test
    public void testGetCategoryChild() {
        Assert.assertEquals("ребенок", getCategory(10));
        Assert.assertEquals("ребенок", getCategory(17));
        Assert.assertEquals("ребенок", getCategory(0));
    }
    @Test
    public void testGetCategoryMature() {
        Assert.assertEquals("взрослый", getCategory(18));
        Assert.assertEquals("взрослый", getCategory(64));
        Assert.assertEquals("взрослый", getCategory(65));
    }
    @Test
    public void testGetCategoryPensioner() {
        Assert.assertEquals("пенсионер", getCategory(65));
        Assert.assertEquals("пенсионер", getCategory(66));
        Assert.assertEquals("пенсионер", getCategory(150));
    }

}
