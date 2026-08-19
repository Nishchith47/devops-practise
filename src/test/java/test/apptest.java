package test;

import mypack.app;
import org.junit.Assert;
import org.junit.Test;

public class apptest {

    @Test
    public void testlogin() {

        app myapp = new app();

        Assert.assertEquals(0, myapp.user_login("abc", "abc@123"));
    }

    @Test
    public void testlogin1() {

        app myapp = new app();

        Assert.assertEquals(1, myapp.userlogin("abc", "abc@123"));
    }
}