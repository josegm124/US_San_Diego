    import java.util.Arrays;
    import java.util.HashMap;

    public class Level6K{
        public static void main(String[] args) {
            String[][] transactions = {
                    { "Laptop", "ADD", "10" },
                    { "Mouse", "ADD", "20" },
                    { "Laptop", "SELL", "3" },
                    { "Keyboard", "ADD", "15" },
                    { "Mouse", "SELL", "5" },
                    { "Laptop", "ADD", "4" },
                    { "Monitor", "SELL", "2" },
                    { "Keyboard", "SELL", "20" }
            };

            HashMap<String, Integer> result = processInventory(transactions);
            System.out.println(result);
        }
        
        static HashMap<String, Integer> processInventory(String[][] transactions) {
            HashMap<String, Integer> result = new HashMap<>();
            if (transactions.length > 0 && transactions[0].length > 0) {
                for(int i=0; i<transactions.length; i++ ){
                    if(!result.containsKey(transactions[i][0].toString())){
                        result.put(transactions[i][0], 0);
                    }
                    
                    result.put(transactions[i][0], operation(transactions[i], result.get(transactions[i][0])));
                    if (result.get(transactions[i][0]) == 0) {
                        result.remove(transactions[i][0]);
                    }
                }
            }
            return result;
        }

        static int operation(String[] transaction, int weHave) {
            System.out.println(Arrays.toString(transaction));
            if ("ADD".equals(transaction[1])) {
                return weHave + Integer.parseInt(transaction[2]);
            } else if ("SELL".equals(transaction[1])
                    && weHave>=Integer.parseInt(transaction[2])){
                return weHave - Integer.parseInt(transaction[2]);
            } else{
                System.out.println("Nada");
                return weHave;
            }
        }

    }