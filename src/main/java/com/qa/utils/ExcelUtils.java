package com.qa.utils;
import org.apache.poi.ss.usermodel.*;
import java.io.FileInputStream;
public final class ExcelUtils {private ExcelUtils(){} public static String getCellData(String path,String sheetName,int rowIndex,int colIndex){try(FileInputStream in=new FileInputStream(path);Workbook wb=WorkbookFactory.create(in)){Sheet s=wb.getSheet(sheetName);if(s==null)throw new IllegalArgumentException("Sheet not found: "+sheetName);Row r=s.getRow(rowIndex);if(r==null)return "";Cell c=r.getCell(colIndex,Row.MissingCellPolicy.RETURN_BLANK_AS_NULL);return c==null?"":new DataFormatter().formatCellValue(c);}catch(Exception e){throw new RuntimeException("Excel read failed: "+path,e);}}}
