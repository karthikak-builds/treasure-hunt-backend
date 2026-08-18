package com.karthika.treasurehunt.config;

import com.karthika.treasurehunt.entity.Door;
import com.karthika.treasurehunt.entity.DoorConnection;
import com.karthika.treasurehunt.entity.Quiz;
import com.karthika.treasurehunt.repository.DoorConnectionRepository;
import com.karthika.treasurehunt.repository.DoorRepository;
import com.karthika.treasurehunt.repository.QuizRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final DoorRepository doorRepository;
    private final DoorConnectionRepository connectionRepository;
    private final QuizRepository quizRepository;


    public DataLoader(
            DoorRepository doorRepository,
            DoorConnectionRepository connectionRepository,
            QuizRepository quizRepository) {

        this.doorRepository = doorRepository;
        this.connectionRepository = connectionRepository;
        this.quizRepository = quizRepository;
    }


    @Override
    public void run(String... args) {

        connectionRepository.deleteAll();
        quizRepository.deleteAll();
        doorRepository.deleteAll();

            // Start Doors
        doorRepository.save(new Door("D26",1,false,"NONE"));
        doorRepository.save(new Door("D27",1,false,"NONE"));
            doorRepository.save(new Door("D1",1,true,"GAS_POISON"));
            doorRepository.save(new Door("D2",1,false,"NONE"));
            doorRepository.save(new Door("D3",1,true,"LAVA"));

            doorRepository.save(new Door("D4",1,false,"NONE"));

            doorRepository.save(new Door("D5",1,false,"NONE"));
            doorRepository.save(new Door("D6",1,true,"DEAD_END"));
            doorRepository.save(new Door("D7",1,false,"NONE"));

        doorRepository.save(new Door("D8",1,true,"FIRE"));
        doorRepository.save(new Door("D9",1,false,"NONE"));
            doorRepository.save(new Door("D10",1,false,"NONE"));

            doorRepository.save(new Door("D11",1,false,"NONE"));
            doorRepository.save(new Door("D12",1,true,"ACID_RAIN"));
            doorRepository.save(new Door("D13",1,true,"METEOR_ATTACK"));

            doorRepository.save(new Door("D14",1,true,"FAKE_EXIT"));

            doorRepository.save(new Door("D15",1,false,"NONE"));
            doorRepository.save(new Door("D16",1,false,"NONE"));

            doorRepository.save(new Door("D17",1,true,"HEIGHT_FALL"));
            doorRepository.save(new Door("D18",1,false,"BACK_TO_D15"));

            doorRepository.save(new Door("D19",1,false,"NONE"));
            doorRepository.save(new Door("D20",1,true,"DEATH"));

            doorRepository.save(new Door("D21",3,false,"NONE"));
            doorRepository.save(new Door("D22",2,false,"NONE"));

            doorRepository.save(new Door("D23",1,true,"MINI_GAS"));
            doorRepository.save(new Door("D24",3,false,"BACK_TO_D2"));

            doorRepository.save(new Door("TREASURE",0,false,"WIN"));
            doorRepository.save(new Door("DIE",0,true,"GAME_OVER"));

            // Connections

            // Connections

            connectionRepository.save(new DoorConnection("START","D1"));
            connectionRepository.save(new DoorConnection("START","D2"));
            connectionRepository.save(new DoorConnection("START","D3"));
        connectionRepository.save(new DoorConnection("D21","D26"));
        connectionRepository.save(
                new DoorConnection("D21","D27")
        );

        connectionRepository.save(
                new DoorConnection("D26","TREASURE")
        );

        connectionRepository.save(
                new DoorConnection("D27","DIE")
        );

       connectionRepository.save(
                new DoorConnection("D23","DIE")
        );

        connectionRepository.save(
                new DoorConnection("D1","DIE")
        );
            connectionRepository.save(new DoorConnection("D2","D4"));
        connectionRepository.save(
                new DoorConnection("D3","DIE"));
        connectionRepository.save(
                new DoorConnection("D6","DIE"));
            connectionRepository.save(new DoorConnection("D4","D5"));
            connectionRepository.save(new DoorConnection("D4","D6"));
            connectionRepository.save(new DoorConnection("D4","D7"));

            connectionRepository.save(new DoorConnection("D7","D11"));
            connectionRepository.save(new DoorConnection("D7","D12"));
            connectionRepository.save(new DoorConnection("D7","D13"));

            connectionRepository.save(new DoorConnection("D11","D14"));
        connectionRepository.save(
                new DoorConnection("D12","DIE"));
        connectionRepository.save(
                new DoorConnection("D13","DIE"));
        connectionRepository.save(
                new DoorConnection("D17","DIE"));
        connectionRepository.save(
                new DoorConnection("D20","DIE"));
            connectionRepository.save(new DoorConnection("D5","D8"));
            connectionRepository.save(new DoorConnection("D5","D9"));
            connectionRepository.save(new DoorConnection("D5","D10"));

            connectionRepository.save(new DoorConnection("D10","D14"));

            connectionRepository.save(new DoorConnection("D9","D15"));
            connectionRepository.save(new DoorConnection("D9","D16"));

            connectionRepository.save(new DoorConnection("D15","D17"));
            connectionRepository.save(new DoorConnection("D15","D18"));

            connectionRepository.save(new DoorConnection("D16","D19"));
            connectionRepository.save(new DoorConnection("D16","D20"));

            connectionRepository.save(new DoorConnection("D19","D21"));
            connectionRepository.save(new DoorConnection("D19","D22"));

            connectionRepository.save(new DoorConnection("D22","D24"));
            connectionRepository.save(new DoorConnection("D22","D23"));


            // ======================

// D1
        Quiz d1 = new Quiz();
        d1.setDoorId("D1");
        d1.setQuestion("What has to be broken before you can use it?");
        d1.setOptionA("Glass");
        d1.setOptionB("Egg");
        d1.setOptionC("Bottle");
        d1.setOptionD("Mirror");
        d1.setCorrectAnswer("Egg");
        d1.setHint("People eat it for breakfast.");
        quizRepository.save(d1);
// D2
        quizRepository.save(new Quiz(
                "D2",
                "What has hands but cannot clap?",
                "Clock",
                "Monkey",
                "Robot",
                "Statue",
                "Clock"
        ));

// D3
        quizRepository.save(new Quiz(
                "D3",
                "What gets wetter the more it dries?",
                "Rain",
                "Towel",
                "Water",
                "Soap",
                "Towel"
        ));

// D4
        Quiz d4 = new Quiz();
        d4.setDoorId("D4");
        d4.setQuestion("I have many teeth but cannot bite. What am I?");
        d4.setOptionA("Lion");
        d4.setOptionB("Comb");
        d4.setOptionC("Shark");
        d4.setOptionD("Wolf");
        d4.setCorrectAnswer("Comb");
        d4.setHint("You use it to arrange your hair.");
        quizRepository.save(d4);

// D5
        quizRepository.save(new Quiz(
                "D5",
                "What month has 28 days?",
                "February",
                "January",
                "All Months",
                "December",
                "All Months"
        ));

// D6
        quizRepository.save(new Quiz(
                "D6",
                "The more you take, the more you leave behind. What are they?",
                "Coins",
                "Footsteps",
                "Books",
                "Keys",
                "Footsteps"
        ));

// D7
        Quiz d7 = new Quiz();
        d7.setDoorId("D7");
        d7.setQuestion("What can travel around the world while staying in one corner?");
        d7.setOptionA("Plane");
        d7.setOptionB("Bird");
        d7.setOptionC("Stamp");
        d7.setOptionD("Ship");
        d7.setCorrectAnswer("Stamp");
        d7.setHint("It is usually attached to an envelope.");
        quizRepository.save(d7);

// D8
        quizRepository.save(new Quiz(
                "D8",
                "What has one eye but cannot see?",
                "Cyclops",
                "Needle",
                "Camera",
                "Fish",
                "Needle"
        ));

// D9
        quizRepository.save(new Quiz(
                "D9",
                "What is full of holes but still holds water?",
                "Net",
                "Bucket",
                "Sponge",
                "Cup",
                "Sponge"
        ));

// D10
        Quiz d10 = new Quiz();
        d10.setDoorId("D10");
        d10.setQuestion("What goes up but never comes down?");
        d10.setOptionA("Balloon");
        d10.setOptionB("Smoke");
        d10.setOptionC("Age");
        d10.setOptionD("Rocket");
        d10.setCorrectAnswer("Age");
        d10.setHint("Everyone gets more of it every birthday.");
        quizRepository.save(d10);

// D11
        quizRepository.save(new Quiz(
                "D11",
                "What has a neck but no head?",
                "Bottle",
                "Snake",
                "Tree",
                "River",
                "Bottle"
        ));

// D12
        quizRepository.save(new Quiz(
                "D12",
                "What comes once in a minute, twice in a moment, but never in a thousand years?",
                "M",
                "A",
                "T",
                "N",
                "M"
        ));

// D13
        quizRepository.save(new Quiz(
                "D13",
                "What has legs but cannot walk?",
                "Table",
                "Dog",
                "Human",
                "Chair",
                "Table"
        ));

// D14
        quizRepository.save(new Quiz(
                "D14",
                "What begins with T, ends with T, and has T inside?",
                "Tent",
                "Teapot",
                "Ticket",
                "Toilet",
                "Teapot"
        ));

// D15
        Quiz d15 = new Quiz();
        d15.setDoorId("D15");
        d15.setQuestion("What can you catch but not throw?");
        d15.setOptionA("Ball");
        d15.setOptionB("Cold");
        d15.setOptionC("Fish");
        d15.setOptionD("Stone");
        d15.setCorrectAnswer("Cold");
        d15.setHint("People often get it during rainy or winter seasons.");
        quizRepository.save(d15);

// D16
        quizRepository.save(new Quiz(
                "D16",
                "What has an endless ring but no finger?",
                "Planet",
                "Telephone",
                "Saturn",
                "Bracelet",
                "Telephone"
        ));

// D17
        quizRepository.save(new Quiz(
                "D17",
                "What is always in front of you but can't be seen?",
                "Air",
                "Future",
                "Shadow",
                "Moon",
                "Future"
        ));

// D18
        quizRepository.save(new Quiz(
                "D18",
                "What can fill a room but takes up no space?",
                "Air",
                "Water",
                "Light",
                "Smoke",
                "Light"
        ));

// D19
        Quiz d19 = new Quiz();
        d19.setDoorId("D19");
        d19.setQuestion("I am tall when young and short when old. What am I?");
        d19.setOptionA("Tree");
        d19.setOptionB("Candle");
        d19.setOptionC("Mountain");
        d19.setOptionD("Building");
        d19.setCorrectAnswer("Candle");
        d19.setHint("It becomes smaller while giving light.");
        quizRepository.save(d19);

// D20
        quizRepository.save(new Quiz(
                "D20",
                "What has words but never speaks?",
                "Teacher",
                "Book",
                "Phone",
                "Radio",
                "Book"
        ));

// D21 - FINAL BOSS (3)

        Quiz d21_1 = new Quiz();
        d21_1.setDoorId("D21");
        d21_1.setQuestion("I have keys but no locks. What am I?");
        d21_1.setOptionA("House");
        d21_1.setOptionB("Keyboard");
        d21_1.setOptionC("Car");
        d21_1.setOptionD("Safe");
        d21_1.setCorrectAnswer("Keyboard");
        d21_1.setHint("You are probably using one right now.");
        quizRepository.save(d21_1);

        quizRepository.save(new Quiz(
                "D21",
                "The more you take from me, the bigger I become. What am I?",
                "River",
                "Hole",
                "Mountain",
                "Cloud",
                "Hole"
        ));

        quizRepository.save(new Quiz(
                "D21",
                "I speak without a mouth and hear without ears. What am I?",
                "Wind",
                "Shadow",
                "Echo",
                "Fire",
                "Echo"
        ));

// D22

        quizRepository.save(new Quiz(
                "D22",
                "What has many keys but can't open a single lock?",
                "Keyboard",
                "Piano",
                "House",
                "Safe",
                "Piano"
        ));

        quizRepository.save(new Quiz(
                "D22",
                "What has a thumb and four fingers but isn't alive?",
                "Hand",
                "Glove",
                "Robot",
                "Statue",
                "Glove"
        ));

// D23

        quizRepository.save(new Quiz(
                "D23",
                "What building has the most stories?",
                "School",
                "Library",
                "Castle",
                "Hospital",
                "Library"
        ));

// D24

        quizRepository.save(new Quiz(
                "D24",
                "What can run but never walks?",
                "Dog",
                "River",
                "Horse",
                "Tiger",
                "River"
        ));

        quizRepository.save(new Quiz(
                "D24",
                "What has cities but no houses?",
                "Map",
                "Country",
                "Village",
                "Forest",
                "Map"
        ));

        quizRepository.save(new Quiz(
                "D24",
                "What is so fragile that saying its name breaks it?",
                "Glass",
                "Silence",
                "Paper",
                "Mirror",
                "Silence"
        ));

// D26 (TREASURE PATH)

        quizRepository.save(new Quiz(
                "D26",
                "The more of me there is, the less you see. What am I?",
                "Light",
                "Darkness",
                "Water",
                "Fire",
                "Darkness"
        ));

// D27 (DEATH PATH)

        quizRepository.save(new Quiz(
                "D27",
                "I have cities but no houses, rivers but no water. What am I?",
                "Dream",
                "Book",
                "Map",
                "Painting",
                "Map"
        ));
            System.out.println("================================");
            System.out.println("TREASURE GAME LOADED");
            System.out.println("================================");
        }
    }
