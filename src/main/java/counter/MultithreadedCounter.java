package counter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class MultithreadedCounter {

    public static <T> long countOccurrences(List<T> collection, T target) throws InterruptedException {

        if (collection == null || collection.isEmpty()) {
            return 0;
        }

        int threadCount = Math.min(
                Runtime.getRuntime().availableProcessors(),
                collection.size()
        );
        long[] counts = new long[threadCount];

        Thread[] threads = new Thread[threadCount];

        int chunkSize = (collection.size() + threadCount - 1)
                / threadCount;

        for (int i = 0; i < threadCount; i++) {
            final int threadIndex = i;

            int start = i * chunkSize;
            int end = Math.min(start + chunkSize, collection.size());

            threads[i] = new Thread(() -> {
                for (int j = start; j < end; j++) {
                    if (java.util.Objects.equals(collection.get(j), target)) {
                        counts[threadIndex]++;
                    }
                }
            });

            threads[i].start();
        }

        long total = 0;

        for (Thread thread : threads) {
            thread.join();
        }

        for (long count : counts) {
            total += count;
        }

        return total;
    }


//    public static <T> long countOccurrences(List<T> collection, T target)
//            throws InterruptedException, ExecutionException {
//
//        if (collection == null || collection.isEmpty()) {
//            return 0;
//        }
//
//        int threadCount = Math.min(
//                Runtime.getRuntime().availableProcessors(),
//                collection.size()
//        );
//
//        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
//
//        try {
//            List<Callable<Long>> tasks = new ArrayList<>();
//
//            int chunkSize = (collection.size() + threadCount - 1) / threadCount;
//
//            for (int i = 0; i < threadCount; i++) {
//
//                int start = i * chunkSize;
//                int end = Math.min(start + chunkSize, collection.size());
//
//                if (start >= end) {
//                    break;
//                }
//
//                tasks.add(() -> {
//                    long count = 0;
//
//                    for (int j = start; j < end; j++) {
//                        if (java.util.Objects.equals(collection.get(j), target)) {
//                            count++;
//                        }
//                    }
//
//                    return count;
//                });
//            }
//
//            List<Future<Long>> results = executor.invokeAll(tasks);
//
//            long totalCount = 0;
//
//            for (Future<Long> result : results) {
//                totalCount += result.get();
//            }
//
//            return totalCount;
//
//        } finally {
//            executor.shutdown();
//        }
//    }
}
