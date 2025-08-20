import java.util.Scanner;
class Item {
    String job;
    int profit;
    int deadline;
    Item(int profit , int deadline , String job) {
       
        this.profit = profit;
        this.deadline = deadline;
        this.job = job;
    }
    
}

class Main {
    public void merge(Item object[], int low, int mid, int high) {
    int i = low, j = mid + 1, k = low;
    Item new_object[] = new Item[7];

    
    while (i <= mid && j <= high) {
        if (object[i].profit > object[j].profit) {
            new_object[k++] = new Item(object[i].profit ,object[i].deadline , object[i].job);
            i++;
            
        } else {
            new_object[k++] = new Item(object[j].profit ,object[j].deadline , object[j].job);
            j++;
        }
    }

   
    while (i <= mid) {
         new_object[k++] = new Item(object[i].profit ,object[i].deadline , object[i].job );
         i++;
    }

    
    while (j <= high) {
       new_object[k++] = new Item(object[j].profit ,object[j].deadline , object[j].job);
       j++;
    }

    
    for (i = low; i <= high; i++) {
        object[i] = new_object[i];
        
    }
   
}
   
   public   void merge_sort(Item object[], int low, int high) {
    int mid;
    if (low < high) {
        mid = (low + high) / 2;
        merge_sort(object, low, mid);
        merge_sort(object, mid + 1, high);
        merge(object, low, mid, high);
    }
}

    public static void main(String args[]) {
        Item object[] = new Item[5];
        
        object[0] = new Item(100,2,"J1");
        
        object[1] = new Item(19,1,"J2");
        
        object[2] = new Item(38,2,"J3");
        
        
        object[3] = new Item(27,1,"J4");
        
        
        object[4] = new Item(52,3,"J5");
        
        Main obj = new Main();
        obj.merge_sort(object,0,4);
       
       //Job Sequencing With Deadlines  After Making The Profits in Descending Order
       String arr[] = new String[3];
       int dead,profit;
       profit = 0;
       for(int i = 0; i<5;i++) {
           dead = object[i].deadline-1;
           label1 : for(int j = 0;j<3;j++) {
               while(dead>=0) {
                   if(arr[dead] == null) {
                       arr[dead] = object[i].job;
                       profit = profit + object[i].profit;
                       break label1;
                   }
                   else {
                       dead = dead-1;
                   }
                 
               }
           }
       }
       System.out.print("Optimal Solution = ");
       for (int i = 0;i<3;i++) {
           if(i == 2) {
               System.out.println(arr[i]);
               break;
           }
           System.out.print(arr[i] + "->");
       }
       
       System.out.println("Profit = " + profit);
       
        
    }
}