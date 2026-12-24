import LRUCache.LRU;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws ExecutionException, InterruptedException {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
//    ExecutorService executorService= Executors.newFixedThreadPool(2);
//    Future<Integer> f1= executorService.submit(()->{
//        System.out.println("F1 balance");
//        return 50000;
//    });
//    Future<Integer> f2= executorService.submit(()->{
//
//        System.out.println("F2 balance");
//        return 60000;
//    });
//    int first=f1.get();
//    Thread.sleep(1000);
//    int second=f2.get();
//    System.out.println("Total balance = "+ (first+second));
//    executorService.shutdown();

//    CompletableFuture<Integer> cf1= CompletableFuture.supplyAsync(()->{
//        System.out.println("CF1 balance");
//        return 50000;
//    });
//    CompletableFuture<Integer> cf2= CompletableFuture.supplyAsync(()->{
//        System.out.println("CF2 balance");
//        return 60000;
//    });
//
//    cf1.thenCombine(cf2, (a,b)-> a+b)
//            .thenAccept((result)->System.out.println("Result : "+result));

    LRU lru=new LRU(2);
    lru.put(1,1);
    lru.put(2,2);
    lru.get(1);
    lru.put(3,3);
    lru.get(2);
    lru.get(3);


}
