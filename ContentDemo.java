import java.time.Year;
import java.util.ArrayList;

public class ContentDemo {
    public static void main(String[] args) {

        ArrayList<ContentItem> items = new ArrayList<>();

        // создаём объекты
        items.add(new VideoLecture("OOP Basics", 2024, 90, "HD"));
        items.add(new VideoLecture("Advanced Java", 2023, 120, "4K"));
        items.add(new PodcastEpisode("Tech Talk", 2025, 45, "Alice"));
        items.add(new PodcastEpisode("Dev Stories", 2022, 60, "Bob"));

        int currentYear = Year.now().getValue();

        // выводим все объекты
        for (ContentItem item : items) {
            System.out.println(item +
                    " | licenseCost=" +
                    item.getLicenseCost(currentYear));

            // полиморфизм: если Downloadable → скачиваем
            if (item instanceof Downloadable downloadable) {
                downloadable.download();
                System.out.println("Max downloads/day: " +
                        downloadable.getMaxDownloadsPerDay());
            }

            System.out.println("------------------------------------------------");
        }
    }
}
