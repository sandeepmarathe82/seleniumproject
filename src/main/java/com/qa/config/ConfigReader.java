package com.qa.config;
import java.io.InputStream;
import java.util.Properties;
public final class ConfigReader {
 private static final Properties P=new Properties();
 static { String env=System.getProperty("env","qa"); String file="config-"+env+".properties"; try(InputStream in=ConfigReader.class.getClassLoader().getResourceAsStream(file)){if(in==null) throw new IllegalStateException("Missing config: "+file); P.load(in);}catch(Exception e){throw new ExceptionInInitializerError(e);} }
 private ConfigReader(){}
 public static String get(String key,String fallback){String v=System.getProperty(key);if(v==null||v.isBlank())v=System.getenv(key.toUpperCase().replace('.','_'));if(v==null||v.isBlank())v=P.getProperty(key);return v==null||v.isBlank()?fallback:v.trim();}
 public static boolean bool(String key,boolean fallback){return Boolean.parseBoolean(get(key,Boolean.toString(fallback)));}
 public static int integer(String key,int fallback){try{return Integer.parseInt(get(key,Integer.toString(fallback)));}catch(NumberFormatException e){return fallback;}}
}
