package clickbait;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ClickbaitAnalyzer analyzer = new ClickbaitAnalyzer();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Başlık girin:");
        String baslik = scanner.nextLine();

        System.out.println("Sonuç: " + analyzer.getAnalysisResult(baslik));
        scanner.close();
    }
}