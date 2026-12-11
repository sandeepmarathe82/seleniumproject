package com.qa.utils;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
public final class JsonUtils {private static final ObjectMapper M=new ObjectMapper();private JsonUtils(){} public static <T>T readJson(String path,Class<T> type){try{return M.readValue(new File(path),type);}catch(Exception e){throw new RuntimeException("JSON read failed: "+path,e);}}}
