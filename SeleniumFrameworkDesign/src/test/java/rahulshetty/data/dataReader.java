package rahulshetty.data;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class dataReader {
	
	 
	public List<HashMap<String, String>> getjsondata() throws IOException{
		
		Properties prop = new Properties();
		FileInputStream fil = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\rahulshettyacademy\\resources\\GlobalData.properties");
        prop.load(fil);
        String dataSource = prop.getProperty("dataSource");
        List<HashMap<String, String>> data = null;
        
        if (dataSource.equalsIgnoreCase("Json"))
        {
		//reading the json to string
	     		String jsonData = FileUtils.readFileToString(new File(System.getProperty("user.dir") + "\\src\\test\\java\\rahulshetty\\data\\loginusers.json"),
		        StandardCharsets.UTF_8);
	    //Convert String to Hashmap-Jackson DataBInd
	     		ObjectMapper mapper = new ObjectMapper();
	     		data = 
	     		        mapper.readValue(jsonData, new TypeReference<List<HashMap<String, String>>>() {});
	     		
	     		System.out.println(data);
	     		
	     		
        }
        else if (dataSource.equalsIgnoreCase("Excel"))
        {
        	

        	    data = new ArrayList<>();

        	    FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "\\src\\test\\java\\rahulshetty\\data\\loginusers.xlsx");
        	    Workbook workbook = new XSSFWorkbook(fis);
        	    Sheet sheet = workbook.getSheetAt(0);

        	    // Read header row (Email, Password, Product)
        	    Row headerRow = sheet.getRow(0);
        	    int totalColumns = headerRow.getLastCellNum();

        	    // Loop through all rows starting from row 1
        	    for (int i = 1; i <= sheet.getLastRowNum(); i++) {

        	        Row row = sheet.getRow(i);
        	        HashMap<String, String> map = new HashMap<>();

        	        for (int j = 0; j < totalColumns; j++) {
        	            String key = headerRow.getCell(j).getStringCellValue();
        	            String value = row.getCell(j).getStringCellValue();
        	            map.put(key, value);
        	        }

        	        data.add(map);
        	    }

        	    workbook.close();
        	    fis.close();

        	    
        	}
        return data;
        
	}
       
		
        }
		
        
	
	
	

