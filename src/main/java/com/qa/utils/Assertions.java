package com.qa.utils;
import org.testng.Assert;
public final class Assertions {private Assertions(){} public static void isTrue(boolean v,String m){Assert.assertTrue(v,m);} public static void isFalse(boolean v,String m){Assert.assertFalse(v,m);} public static void equals(Object a,Object e,String m){Assert.assertEquals(a,e,m);} public static void notNull(Object v,String m){Assert.assertNotNull(v,m);}}
