package net.engineeringdigest.journalApp.repository;

import lombok.extern.slf4j.Slf4j;
import net.engineeringdigest.journalApp.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Slf4j
@Repository
public class UserRepositoryImpl {

    /* this class is used to set criteria */

    @Autowired
    private MongoTemplate mongoTemplate;

    public List<User> getUserForSA() {
        Query query = new Query();

        query.addCriteria(Criteria.where("email").
                regex("^[A-Za-z0-9+_%.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$"));

        query.addCriteria(Criteria.where("sentimentAnalysis").is(true));

        List<User> users = mongoTemplate.find(query, User.class);
        log.info("Users found for sentiment analysis: {}", users);

        return users;

    }

}

















//        query.addCriteria(Criteria.where("roles").in("USER"));

//        query.addCriteria(Criteria.where("userName").is("ansh"));
//        query.addCriteria(Criteria.where("email").is(true));
//        query.addCriteria(Criteria.where("email").ne(null).ne(""));

//        here we are also use oroperator to make a query, this is a second type method to write a query.

//        Criteria criteria = new Criteria();
//        query.addCriteria(criteria.orOperator(
//                Criteria.where("email").is(true),
//                Criteria.where("sentimentAnalysis").is(true))
//        );
