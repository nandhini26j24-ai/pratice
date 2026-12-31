package com.suvia.proverbs.database;

import com.suvia.proverbs.models.Proverb;

import java.util.ArrayList;
import java.util.List;

/**
 * Starter collection of Tamil and English proverbs inserted into SQLite on first launch.
 */
public class ProverbSeedData {

    public static List<Proverb> getStarterProverbs() {
        List<Proverb> list = new ArrayList<>();

        list.add(new Proverb(0,
                "அகத்தின் அழகு முகத்தில் தெரியும்",
                "Agathin azhagu mugathil theriyum",
                "The face is the index of the mind.",
                "A person's inner kindness and feelings often show in their expression.",
                "Even without saying a word, her calm smile showed how happy she was to help.",
                "Wisdom", false));

        list.add(new Proverb(0,
                "ஆழம் தெரியாமல் காலை விடாதே",
                "Aazham theriyaamal kaalai vidaadhe",
                "Look before you leap.",
                "Understand the risks of a situation before getting involved.",
                "Before starting a new business, research the market carefully.",
                "Wisdom", false));

        list.add(new Proverb(0,
                "சிறு துளி பெரு வெள்ளம்",
                "Siru thuli peru vellam",
                "Little drops make a mighty ocean.",
                "Small, steady efforts add up to great results over time.",
                "Saving a small amount every week grew into a helpful fund by the end of the year.",
                "Hard Work", false));

        list.add(new Proverb(0,
                "முயற்சி திருவினை ஆக்கும்",
                "Muyarchi thiruvinai aakkum",
                "Where there is a will, there is a way.",
                "Consistent effort brings success and good fortune.",
                "He practiced speaking every morning until he felt confident on stage.",
                "Hard Work", false));

        list.add(new Proverb(0,
                "உழைப்பே உயர்வு தரும்",
                "Uzhaippe uyarvu tharum",
                "Hard work always pays off.",
                "Honest labor is the true path to growth and respect.",
                "Her dedication during exams earned her the scholarship she hoped for.",
                "Hard Work", false));

        list.add(new Proverb(0,
                "பதறாத காரியம் சிதறாது",
                "Padharaadha kaariyam sidharaadhu",
                "Slow and steady wins the race.",
                "Work done calmly without rushing rarely goes wrong.",
                "Checking each step calmly helped him finish the project with zero mistakes.",
                "Patience", false));

        list.add(new Proverb(0,
                "பொறுத்தார் பூமி ஆள்வார்",
                "Poruthaar bhoomi aalvaar",
                "Patience is a virtue.",
                "Those who stay patient and calm achieve lasting greatness.",
                "Waiting patiently for the right opportunity paid off for the whole team.",
                "Patience", false));

        list.add(new Proverb(0,
                "காலம் பொன் போன்றது",
                "Kaalam pon pondradhu",
                "Time is gold.",
                "Time is precious and should be used wisely.",
                "She planned her study schedule early so no evening went to waste.",
                "Wisdom", false));

        list.add(new Proverb(0,
                "ஆபத்தில் உதவுபவனே உண்மையான நண்பன்",
                "Aabathil udhavubavane unmaiyaana nanban",
                "A friend in need is a friend indeed.",
                "A true friend stands by you during difficult times.",
                "When my laptop broke before the deadline, my friend lent me his immediately.",
                "Friendship", false));

        list.add(new Proverb(0,
                "நல்ல நட்பு நலம் தரும்",
                "Nalla natpu nalam tharum",
                "Good company brings good character.",
                "Positive friendships support your happiness and growth.",
                "Surrounding yourself with curious learners encourages you to improve every day.",
                "Friendship", false));

        list.add(new Proverb(0,
                "ஒன்றுபட்டால் உண்டு வாழ்வு",
                "Ondrupattaal undu vaazhvu",
                "United we stand, divided we fall.",
                "Harmony and teamwork bring strength to a family and community.",
                "When the whole neighborhood cleaned the park together, it was done in one morning.",
                "Family", false));

        list.add(new Proverb(0,
                "தாயிற் சிறந்த கோயிலும் இல்லை",
                "Thaayir sirandha koyilum illai",
                "There is no temple greater than a mother.",
                "A mother's love and guidance are unmatched.",
                "Her mother's quiet encouragement gave her the courage to chase her dream.",
                "Family", false));

        list.add(new Proverb(0,
                "கல்வியே கண் போன்றது",
                "Kalviye kan pondradhu",
                "Education is as vital as the eyes.",
                "Learning gives us vision and wisdom to navigate life.",
                "Reading every day helped him understand new ideas from around the world.",
                "Education", false));

        list.add(new Proverb(0,
                "கற்றது கைமண் அளவு, கல்லாதது உலகளவு",
                "Katradhu kaiman alavu, kallaadhadhu ulagalavu",
                "What we have learned is a handful; what remains is the world.",
                "Stay humble and keep learning throughout life.",
                "Even after years of teaching, she still reads new books every week.",
                "Education", false));

        list.add(new Proverb(0,
                "சித்திரமும் கைப்பழக்கம் செந்தமிழும் நாப்பழக்கம்",
                "Chithiramum kaipazhakkam senthamizhum naapazhakkam",
                "Practice makes perfect.",
                "Every skill improves with steady daily practice.",
                "Learning one Tamil proverb a day makes the language feel natural over time.",
                "Education", false));

        list.add(new Proverb(0,
                "அறம் செய விரும்பு",
                "Aram seya virumbu",
                "Desire to do good deeds.",
                "Always choose kindness, honesty, and right action.",
                "Returning the lost wallet reminded everyone that honesty still matters.",
                "Wisdom", false));

        return list;
    }
}
