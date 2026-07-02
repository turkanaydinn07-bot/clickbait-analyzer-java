package clickbait;


	import java.util.ArrayList;
	import java.util.List;

	public class ClickbaitAnalyzer {
	    private List<String> baitKeywords;

	    public ClickbaitAnalyzer() {
	        baitKeywords = new ArrayList<>();
	        baitKeywords.add("şok");
	        baitKeywords.add("inanılmaz");
	        baitKeywords.add("herkes bunu konuşuyor");
	        baitKeywords.add("sakın yapmayın");
	        baitKeywords.add("tıkla");
	    }

	    public int calculateScore(String title) {
	        int score = 0;
	        String lowerTitle = title.toLowerCase();
	        for (String word : baitKeywords) {
	            if (lowerTitle.contains(word)) score += 20;
	        }
	        if (title.contains("!!!") || title.contains("???")) score += 30;
	        return Math.min(score, 100);
	    }

	    public String getAnalysisResult(String title) {
	        int score = calculateScore(title);
	        if (score >= 60) return "YÜKSEK RİSK! (Skor: " + score + ")";
	        if (score >= 30) return "ORTA RİSK! (Skor: " + score + ")";
	        return "TEMİZ. (Skor: " + score + ")";
	    }
	}

	


