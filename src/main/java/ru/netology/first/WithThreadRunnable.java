package ru.netology.first;

import java.util.*;

public class WithThreadRunnable {
    public static void main(String[] args) throws InterruptedException {
        String[] texts = new String[25];
        for (int i = 0; i < texts.length; i++) {
            texts[i] = generateText("aab", 30_000);
        }

        List<Thread> threads = new ArrayList<>();

        long startTs = System.currentTimeMillis(); // start time
        for (int i = 0; i < texts.length; i++) {
            String currentText = texts[i];
            Thread thread = new Thread(new Runnable() {
                @Override
                public void run() {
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
                }
            });
            threads.add(thread);
            thread.start();
        }
        for(Thread thread : threads) {
            thread.join();
        }
        long endTs = System.currentTimeMillis(); // end time
        System.out.println("Time: " + (endTs - startTs) + "ms");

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


