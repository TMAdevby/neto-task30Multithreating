package ru.netology.second;

import java.util.*;
import java.util.concurrent.*;

public class WithFutureInterf {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        String[] texts = new String[25];
        for (int i = 0; i < texts.length; i++) {
            texts[i] = generateText("aab", 30_000);
        }

        ExecutorService executor = Executors.newFixedThreadPool(6);
        List<Future<Result2>> futures = new ArrayList<>();

        long startTs = System.currentTimeMillis();

        for (String text : texts) {

            Future<Result2> future = executor.submit(new Size(text));
            futures.add(future);
        }

        List<Result2> results = new ArrayList<>();
        for (Future<Result2> future : futures) {
            results.add(future.get());
        }

        executor.shutdown();

        Result2 best = Collections.max(results, Comparator.comparingInt(r -> r.maxSize));

        long endTs = System.currentTimeMillis();
        System.out.println("Time: " + (endTs - startTs) + "ms");
        System.out.println("Global max: " + best.maxSize);

    }

    public static String generateText (String letters,int length){
        Random random = new Random();
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append(letters.charAt(random.nextInt(letters.length())));
        }
        return text.toString();
    }
}

class Size implements Callable<Result2>{

    private String currentText;

    public Size(String currentText) {
        this.currentText = currentText;
    }

    @Override
    public Result2 call() throws Exception {
        int maxSize = 0;
        for (int i = 0; i < currentText.length(); i++) {
            for (int j = 0; j < currentText.length(); j++) {
                if (i >= j) {
                    continue;
                }
                boolean bFound = false;
                for (int k = i; k < j; k++) {
                    if (currentText.charAt(k) == 'b') {
                        bFound = true;
                        break;
                    }
                }
                if (!bFound && maxSize < j - i) {
                    maxSize = j - i;
                }
            }
        }
        System.out.println(currentText.substring(0, 100) + " -> " + maxSize);
        return new Result2(currentText, maxSize);
    }
}

class Result2 {
    final String text;
    final int maxSize;

    Result2(String text, int maxSize) {
        this.text = text;
        this.maxSize = maxSize;
    }
}


