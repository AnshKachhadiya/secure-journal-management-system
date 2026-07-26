package net.engineeringdigest.journalApp.Scheduler;

import net.engineeringdigest.journalApp.cache.AppCache;
import net.engineeringdigest.journalApp.entity.JournalEntry;
import net.engineeringdigest.journalApp.entity.User;
import net.engineeringdigest.journalApp.enums.Sentiment;
import net.engineeringdigest.journalApp.model.SentimentData;
import net.engineeringdigest.journalApp.repository.UserRepositoryImpl;
import net.engineeringdigest.journalApp.service.EmailService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class UserScheduler {

    @Autowired
    private EmailService emailService;

    @Autowired
    private UserRepositoryImpl userRepository;

    @Autowired
    private AppCache appCache;

    @Autowired
    private KafkaTemplate<String, SentimentData> kafkaTemplate;

    @Scheduled(cron = "0 0 9 * * ?") // This cron expression means every day at 9 AM

//    @Scheduled(fixedRate = 10000) // this send every 10 second
//    @Scheduled(cron = "0 0/1 * * * ?") // This cron expression means every minute

    public void fetchUsersAnsSendSaMail(){
        List<User> Users = userRepository.getUserForSA();
        for(User user : Users){
            List<JournalEntry> journalEntries = user.getJournalEntries();
            List<Sentiment> sentiments = journalEntries.stream().filter(x -> x.getDate().isAfter(LocalDateTime.now().minus(7, ChronoUnit.DAYS))).map(x -> x.getSentiment()).collect(Collectors.toList());
            Map<Sentiment, Integer> sentimentCount = new HashMap<>();

            for(Sentiment sentiment : sentiments){
                if(sentiment != null)
                    sentimentCount.put(sentiment, sentimentCount.getOrDefault(sentiment, 0) + 1);
            }
            Sentiment mostFrequentSentiment = null;
            int maxCount = 0;
            for(Map.Entry<Sentiment, Integer> entry : sentimentCount.entrySet()){
                if (entry.getValue() > maxCount) {
                    maxCount = entry.getValue();
                    mostFrequentSentiment = entry.getKey();
                }
            }

            if (mostFrequentSentiment != null) {
                SentimentData sentimentData = SentimentData.builder().email(user.getEmail()).
                        sentiment("sentiment for last 7 days " + mostFrequentSentiment).build();
                try{

//                    kafkaTemplate.send("weekly-sentiments" ,  sentimentData.getEmail(), sentimentData);
                } catch (Exception e){

                    /* a kafka fallback che apdi pase kafka cloud nu free version che etle time
                        expired thy jai etle a fallback lgdu che jethi mail topan sent thy.
                    */
//                    emailService.sendEmail(sentimentData.getEmail(), "sentiment for previous week", sentimentData.getSentiment());

                }

            }
        }
    }
    @Scheduled(cron = "0 0/10 * * * ?") // This cron expression means every 10 minutes
    public void clearAppCache(){
        appCache.init();
    }
}
