import java.io.*;
import java.time.LocalDate;
import java.time.Month;
import java.util.Arrays;
import java.util.Scanner;
public class ExpenseLogic {
    private int amount;
    private int id;
    private int month;
    private String typeOfspending;
    private Scanner scan;
    private File f;
    private String fileName;
    ExpenseLogic(Scanner scanner,File file, String fileName){
        this.scan=scanner;
        this.f=file;
        this.fileName=fileName;
    }
    public void add(String spending,String amnt){
        this.typeOfspending =spending;
        this.amount = Integer.parseInt(amnt);
        int id=numberOfLine();
        java.time.LocalDate date = java.time.LocalDate.now();
        String line = id+","+date+","+typeOfspending+","+amount;
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName,true))){ //true for append
            if(id==1){
                writer.append(line);
                System.out.println("Expense added Successfully (ID:"+id+")");
            }else{
                writer.append("\n"+line);
                System.out.println("Expense added Successfully (ID:"+id+")");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void delete(String idinString){
        String lineTobeDeleted=null;
        this.id = Integer.parseInt(idinString);
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String currentLine;
            while((currentLine=reader.readLine())!=null){
                String[] parts = currentLine.split(",");
                if(this.id==Integer.parseInt(parts[0])){
                    lineTobeDeleted=currentLine;
                    break;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try{
            customizeContent(lineTobeDeleted);
            System.out.println("successfully deleted");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public void customizeContent(String lineToBeLeft) throws IOException {
        String tempFile = "tempfile location";
        while(scan.hasNextLine()){
            String line = scan.nextLine();
            try(BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile,true))){
                if(line.equals(lineToBeLeft)){
                    continue;
                }
                writer.append(line).append("\n");
            } catch (Exception e) {
                e.getStackTrace();
            }
        }
//        try(BufferedReader reader = new BufferedReader(new FileReader(tempFile))){
//            String currentLine=null;
//            while((currentLine=reader.readLine())!=null){
//                try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))){
//                    writer.write(currentLine+"\n");
//                } catch (Exception e) {
//                    e.getStackTrace();
//                }
//            }
//        } catch (Exception e) {
//            e.getStackTrace();
//        }
        FileInputStream in = new FileInputStream(tempFile);
        FileOutputStream out = new FileOutputStream(fileName);
        try{
            int n;
            // read() function to read the
            // byte of data
            while ((n = in.read()) != -1) {
                // write() function to write
                // the byte of data
                out.write(n);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            if(in!=null){
                in.close();
            }
            if(out!=null){
                out.close();
            }
        }
    }
    public void sumWithOutMonth() {
        if(checkFileExistOrNot()){
            int sum=0;
            try(BufferedReader reader = new BufferedReader(new FileReader(fileName))){
                String line=null;
                while((line=reader.readLine())!=null){
                    String[] parts = line.split(",");
                    sum=sum+Integer.parseInt(parts[3]);
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }finally {
                System.out.println("the total expense:"+sum);
            }
        }
    }
    public void sumWithMonth(String monthNum){
        if(checkFileExistOrNot()){
            int sum=0;
            try(BufferedReader reader = new BufferedReader(new FileReader(fileName))){
                String line=null;
                while((line=reader.readLine())!=null){
                    String[] parts = line.split(",");
                    LocalDate date = LocalDate.parse(parts[1]);
                    int monthNumber = date.getMonthValue();
                    if(Integer.parseInt(monthNum)==monthNumber){
                        sum=sum+Integer.parseInt(parts[3]);
                    }
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }finally {
                Month month = Month.of(Integer.parseInt(monthNum));
                System.out.println("the total expenses for "+month+":"+sum);
            }
        }
    }
    public void print(){
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))){
            String line = null;
            System.out.printf("| %-4s | %-10s | %-20s | %-8s | %n", "ID", "DATE", "DESCRIPTION", "AMOUNT");
            while((line=reader.readLine())!=null){
                String[] parts = line.split(",");
                System.out.printf("| %-4s | %-10s | %-20s | %-8s |%n",
                            parts[0], parts[1], parts[2], parts[3]);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public int numberOfLine(){
        int count=1;
        if(checkFileExistOrNot()) {
            while(scan.hasNextLine()){
                count++;
                scan.nextLine();
            }
            return count;
        }
        throw new IllegalArgumentException("file does not exist");
    }
    public boolean checkFileExistOrNot(){
        if(f.exists() && !f.isDirectory()) {
                return true;
        }else{
            return false;
            }
        }
}

