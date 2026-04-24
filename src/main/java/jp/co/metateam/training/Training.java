package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
                int pastweight = 10;
                int N = 30;
                int increase = N - pastweight;
                System.out.println(increase);
        // 問2
                int n = 50;
                int m = 3;
                int p = 10;
                int card = n - (m*p);
                System.out.println(card);

        // 問3  
        String[] messages = {"book", "pen", "car", "computer"};

        int maxLength = messages[0].length();
        int minLength = messages[0].length();

        for (int i = 1; i < messages.length; i++) {
            int X = messages[i].length();
            if (X > maxLength) {
                maxLength = X;
            }
            if (X < minLength) {
                minLength = X;
            }
        }

        int Y = maxLength - minLength;

        System.out.println(Y);
    }

    }

