import picocli.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

@CommandLine.Command(name="expense-tracker", mixinStandardHelpOptions = true)
public class ExpenseTracker implements Runnable{
    private final ExpenseLogic repo;
    ExpenseTracker(ExpenseLogic logic){
        this.repo=logic;
    }
    @CommandLine.Parameters(index = "0",description = "action: add/list/summary/delete")
    private String task;
    @CommandLine.Option(names={"--a","--amount"},description = "Amount spent")
    private String amount;
    @CommandLine.Option(names ={"--d","--description"}, description = "type of spending")
    private String typeOfSpending;
    @CommandLine.Option(names="--id",description ="id of expense")
    private String id;
    @CommandLine.Option(names={"--m","--month"},description ="total expense of the month")
    private String month;
    @Override
    public void run() {
        switch (task.toLowerCase()){
            case ("add"):
                //i like writing redundant code
                boolean ans=(amount == null || typeOfSpending == null) ? true : false;
                if(!ans){
                    repo.add(typeOfSpending,amount);
                }else{
                    System.out.println("description and amount are not given");
                }
                break;
            case("list"):
                repo.print();
                break;
            case("summary"):
                if(month==null){
                    repo.sumWithOutMonth();
                    break;
                }else {
                    repo.sumWithMonth(month);
                }
                break;
            case("delete"):
                if(!(id==null)){
                    repo.delete(id);
                }else{
                    System.out.println("id is needed to delete something");
                }
                break;
            default:
                break;
        }
    }

    public static void main(String[] args) throws FileNotFoundException {
        String filename = "filelocation";
        File file = new File(filename);
        Scanner scan = new Scanner(file);
        ExpenseLogic logic = new ExpenseLogic(scan,file,filename);
        ExpenseTracker exp = new ExpenseTracker(logic);
        System.exit(new CommandLine(exp).execute(args));
    }

}

