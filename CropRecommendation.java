public class CropRecommendation {

    public static String recommend(double temp, double humidity, String soil) {

        // Rice
        if (temp > 25 && humidity > 60 &&
                (soil.equalsIgnoreCase("Clay") || soil.equalsIgnoreCase("Loamy"))) {
            return "Rice - Suitable for high temperature and high humidity conditions";
        }

        // Wheat
        else if (temp >= 15 && temp <= 25 && humidity < 50 &&
                soil.equalsIgnoreCase("Loamy")) {
            return "Wheat - Grows well in moderate temperature and low humidity";
        }

        // Maize
        else if (temp >= 20 && temp <= 30 && humidity >= 40 && humidity <= 60) {
            return "Maize - Suitable for moderate temperature and balanced humidity";
        }

        // Hot & Dry
        else if (temp > 28 && humidity < 40) {
            return "Millet (Jowar/Bajra) - Ideal for hot and dry conditions";
        }

        // Default fallback
        else {
            return "Groundnut or Pulses - Suitable for varying moderate conditions";
        }
    }
}