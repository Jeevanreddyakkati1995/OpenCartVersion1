package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excelutility {
	
	public FileInputStream fi;
	public FileOutputStream fo;
	public XSSFWorkbook workbook;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	public CellStyle style;
	String path;
	
	public Excelutility(String path)
	{
		this.path=path;
	}

	public int getRowCount(String SheetName) throws Exception
	{
		fi = new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(SheetName);
		int rowcount=sheet.getLastRowNum();
		workbook.close();
		fi.close();
		return rowcount;
	}
	
	public int getCellCount(String sheetName, int rownum) throws Exception
	{
		fi = new FileInputStream(path);
	    workbook = new XSSFWorkbook(fi);
	    sheet = workbook.getSheet(sheetName);
	    row = sheet.getRow(rownum);
	    int cellCount = row.getLastCellNum();
	    workbook.close();
	    fi.close();
	    return cellCount;
	}
	public String getCellData(String sheetName, int rownum, int column) throws Exception {
	    String data = "";

	    try (FileInputStream fi = new FileInputStream(path);
	         XSSFWorkbook workbook = new XSSFWorkbook(fi)) {

	        sheet = workbook.getSheet(sheetName);
	        row = sheet.getRow(rownum);

	        if (row != null) {
	            cell = row.getCell(column);
	            DataFormatter formatter = new DataFormatter();

	            if (cell != null) {
	                data = formatter.formatCellValue(cell);
	            }
	        }
	    } catch (Exception e) {
	        data = ""; // Optional: Log the error
	    }
	    workbook.close();
		fi.close();
	    return data;
	}
	
	public void setCellData(String sheetName, int rownum, int column, String data) throws Exception
	{
		File xlfile = new File(path);
		//If file not exists the create new file
		if(!xlfile.exists())
		{
			workbook = new XSSFWorkbook();
			fo = new FileOutputStream(path);
			workbook.write(fo);
		}
		
		
			fi = new FileInputStream(path);
			workbook = new XSSFWorkbook(fi);
			
			//if sheet not exists then create new sheet
			if(workbook.getSheetIndex(sheetName)==-1)
			workbook.createSheet(sheetName);
			sheet= workbook.getSheet(sheetName);
				
			// if row not exists then create new row
			if(sheet.getRow(rownum)==null)
				sheet.createRow(rownum);
				row=sheet.getRow(rownum);
				
				cell=row.createCell(column);
				cell.setCellValue(data);
				fo=new FileOutputStream(path);
				workbook.write(fo);
				workbook.close();
				fi.close();
				fo.close();
		}
	
	public void fillGreenColor(String sheetName, int rownum, int column) throws Exception
	{
		fi= new FileInputStream(path);
		workbook= new XSSFWorkbook(fi);
		sheet=workbook.getSheet(sheetName);
		
		
		row=sheet.getRow(rownum);
		cell=row.getCell(column);
		
		style= workbook.createCellStyle();
		
		style.setFillBackgroundColor(IndexedColors.GREEN.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell.setCellStyle(style);
		workbook.write(fo);
		workbook.close();
		fi.close();
		fo.close();
				
	}
	
	public void fillRedColor(String sheetName, int rownum, int column) throws Exception
	{
		fi= new FileInputStream(path);
		workbook = new XSSFWorkbook(fi);
		sheet = workbook.getSheet(sheetName);
		row = sheet.getRow(rownum);
		cell = row.getCell(column);
		
		style = workbook.createCellStyle();
		
		style.setFillForegroundColor(IndexedColors.RED.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell.setCellStyle(style);
		workbook.write(fo);
		workbook.close();
		fi.close();
		fo.close();
		
	}
	
}
