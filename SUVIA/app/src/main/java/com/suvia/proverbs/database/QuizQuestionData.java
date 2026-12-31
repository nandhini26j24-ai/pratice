package com.suvia.proverbs.database;

import com.suvia.proverbs.models.QuizQuestion;

import java.util.ArrayList;
import java.util.List;

/**
 * Contains 32 unique Tamil and English multiple-choice quiz questions
 * (16 proverb meaning + 16 missing word), each with exactly 4 options.
 */
public class QuizQuestionData {

    public static List<QuizQuestion> getQuestions() {
        List<QuizQuestion> list = new ArrayList<>(32);

        // ==================== MEANING QUESTIONS (16) ====================
        list.add(new QuizQuestion(
                "What does \"அகத்தின் அழகு முகத்தில் தெரியும்\" mean?",
                "Meaning",
                "The face is the index of the mind",
                "Time is gold",
                "Haste makes waste",
                "Health is wealth",
                0,
                "Inner feelings and kindness show in a person's face."));

        list.add(new QuizQuestion(
                "What is the English equivalent of \"சிறு துளி பெரு வெள்ளம்\"?",
                "Meaning",
                "All that glitters is not gold",
                "Little drops make a mighty ocean",
                "Still waters run deep",
                "Look before you leap",
                1,
                "Small steady efforts add up to great results."));

        list.add(new QuizQuestion(
                "\"ஆழம் தெரியாமல் காலை விடாதே\" teaches us to:",
                "Meaning",
                "Never forgive mistakes",
                "Ignore advice from elders",
                "Look before you leap",
                "Speak as fast as possible",
                2,
                "Understand the risks before starting something."));

        list.add(new QuizQuestion(
                "\"பதறாத காரியம் சிதறாது\" means:",
                "Meaning",
                "Anger solves every problem",
                "Money buys happiness",
                "Forget old friends",
                "Slow and steady wins the race",
                3,
                "Calm, careful work rarely goes wrong."));

        list.add(new QuizQuestion(
                "What does \"நோயற்ற வாழ்வே குறைவற்ற செல்வம்\" mean?",
                "Meaning",
                "Health is wealth",
                "Truth alone triumphs",
                "Practice makes perfect",
                "United we stand",
                0,
                "Good health is the greatest treasure in life."));

        list.add(new QuizQuestion(
                "\"காலம் பொன் போன்றது\" means:",
                "Meaning",
                "Patience is a virtue",
                "Time is gold",
                "Greed brings loss",
                "Love is divine",
                1,
                "Time is precious and should be used wisely."));

        list.add(new QuizQuestion(
                "\"அளவுக்கு மிஞ்சினால் அமுதமும் நஞ்சு\" warns against:",
                "Meaning",
                "Helping friends",
                "Learning new languages",
                "Too much of anything",
                "Being kind to elders",
                2,
                "Even good things become harmful in excess."));

        list.add(new QuizQuestion(
                "What does \"காற்றுள்ள போதே தூற்றிக்கொள்\" mean?",
                "Meaning",
                "After the storm comes the calm",
                "Still waters run deep",
                "Never speak kindly",
                "Make hay while the sun shines",
                3,
                "Use good opportunities while they are available."));

        list.add(new QuizQuestion(
                "\"மனம் இருந்தால் மார்க்கம் உண்டு\" corresponds to:",
                "Meaning",
                "Where there is a will, there is a way",
                "It takes two hands to clap",
                "No smoke without fire",
                "Better late than never",
                0,
                "Determination always finds a path forward."));

        list.add(new QuizQuestion(
                "What does \"மின்னுதெல்லாம் பொன்னல்ல\" mean?",
                "Meaning",
                "Hard work pays off",
                "All that glitters is not gold",
                "Knowledge is power",
                "Read many books",
                1,
                "Do not judge value only by outward appearance."));

        list.add(new QuizQuestion(
                "\"ஆபத்தில் உதவுபவனே உண்மையான நண்பன்\" means:",
                "Meaning",
                "Practice makes perfect",
                "Time waits for no one",
                "A friend in need is a friend indeed",
                "Greed brings great loss",
                2,
                "A loyal friend helps during hard times."));

        list.add(new QuizQuestion(
                "What does \"ஒன்றுபட்டால் உண்டு வாழ்வு\" teach?",
                "Meaning",
                "Haste makes waste",
                "Look before you leap",
                "Bad company corrupts",
                "United we stand, divided we fall",
                3,
                "Harmony and teamwork bring strength."));

        list.add(new QuizQuestion(
                "\"கற்றது கைமண் அளவு, கல்லாதது உலகளவு\" reminds us to:",
                "Meaning",
                "Stay humble and keep learning",
                "Stop reading after school",
                "Argue with teachers",
                "Work only once a week",
                0,
                "What we know is tiny compared to all knowledge."));

        list.add(new QuizQuestion(
                "\"பேராசை பெரு நஷ்டம்\" warns that:",
                "Meaning",
                "Kindness is weakness",
                "Greed brings great loss",
                "Patience wastes time",
                "Books are expensive",
                1,
                "Excessive greed often causes you to lose what you have."));

        list.add(new QuizQuestion(
                "\"உண்மையே வெல்லும்\" means:",
                "Meaning",
                "Time is gold",
                "Haste makes waste",
                "Truth alone triumphs",
                "Anger clouds wisdom",
                2,
                "Honesty always wins in the long run."));

        list.add(new QuizQuestion(
                "\"பொறுமை கடலினும் பெரிது\" teaches that:",
                "Meaning",
                "Rushing is faster",
                "Silence means defeat",
                "Greed is natural",
                "Patience is deeper than the ocean",
                3,
                "Calm patience is a rare and powerful virtue."));

        // ==================== MISSING WORD QUESTIONS (16) ====================
        list.add(new QuizQuestion(
                "கோடிட்ட இடத்தை நிரப்புக: \"சிறு துளி பெரு _____\"",
                "Missing Word",
                "வெள்ளம்",
                "மலை",
                "மரம்",
                "கடல்",
                0,
                "\"சிறு துளி பெரு வெள்ளம்\" — Little drops make a mighty ocean."));

        list.add(new QuizQuestion(
                "கோடிட்ட இடத்தை நிரப்புக: \"முயற்சி _____ ஆக்கும்\"",
                "Missing Word",
                "தோல்வி",
                "திருவினை",
                "கோபம்",
                "தாமதம்",
                1,
                "\"முயற்சி திருவினை ஆக்கும்\" — Effort brings fortune."));

        list.add(new QuizQuestion(
                "கோடிட்ட இடத்தை நிரப்புக: \"உழைப்பே _____ தரும்\"",
                "Missing Word",
                "துன்பம்",
                "சோம்பல்",
                "உயர்வு",
                "மயக்கம்",
                2,
                "\"உழைப்பே உயர்வு தரும்\" — Hard work always pays off."));

        list.add(new QuizQuestion(
                "கோடிட்ட இடத்தை நிரப்புக: \"காலம் _____ போன்றது\"",
                "Missing Word",
                "மண்",
                "கல்",
                "மரக் கட்டை",
                "பொன்",
                3,
                "\"காலம் பொன் போன்றது\" — Time is gold."));

        list.add(new QuizQuestion(
                "கோடிட்ட இடத்தை நிரப்புக: \"பொறுத்தார் _____ ஆள்வார்\"",
                "Missing Word",
                "பூமி",
                "கடல்",
                "காடு",
                "மழை",
                0,
                "\"பொறுத்தார் பூமி ஆள்வார்\" — Patience is a virtue."));

        list.add(new QuizQuestion(
                "கோடிட்ட இடத்தை நிரப்புக: \"கல்வியே _____ போன்றது\"",
                "Missing Word",
                "கை",
                "கண்",
                "காது",
                "கால்",
                1,
                "\"கல்வியே கண் போன்றது\" — Education is as vital as the eyes."));

        list.add(new QuizQuestion(
                "கோடிட்ட இடத்தை நிரப்புக: \"அறம் செய _____\"",
                "Missing Word",
                "மற",
                "தவிர்த்து",
                "விரும்பு",
                "அஞ்சு",
                2,
                "\"அறம் செய விரும்பு\" — Desire to do good deeds."));

        list.add(new QuizQuestion(
                "கோடிட்ட இடத்தை நிரப்புக: \"அறிவே _____\"",
                "Missing Word",
                "சுமை",
                "அச்சம்",
                "தாமதம்",
                "ஆற்றல்",
                3,
                "\"அறிவே ஆற்றல்\" — Knowledge is power."));

        list.add(new QuizQuestion(
                "கோடிட்ட இடத்தை நிரப்புக: \"இளமையில் _____\"",
                "Missing Word",
                "கல்",
                "தூங்கு",
                "மற",
                "அழு",
                0,
                "\"இளமையில் கல்\" — Learn while you are young."));

        list.add(new QuizQuestion(
                "Fill in the blank: \"A friend in need is a friend _____.\"",
                "Missing Word",
                "away",
                "indeed",
                "alone",
                "behind",
                1,
                "Matches \"ஆபத்தில் உதவுபவனே உண்மையான நண்பன்\"."));

        list.add(new QuizQuestion(
                "Fill in the blank: \"Slow and _____ wins the race.\"",
                "Missing Word",
                "loud",
                "angry",
                "steady",
                "late",
                2,
                "Matches \"பதறாத காரியம் சிதறாது\"."));

        list.add(new QuizQuestion(
                "Fill in the blank: \"All that _____ is not gold.\"",
                "Missing Word",
                "falls",
                "sleeps",
                "waits",
                "glitters",
                3,
                "Matches \"மின்னுதெல்லாம் பொன்னல்ல\"."));

        list.add(new QuizQuestion(
                "Fill in the blank: \"_____ is wealth.\"",
                "Missing Word",
                "Health",
                "Anger",
                "Greed",
                "Haste",
                0,
                "Matches \"நோயற்ற வாழ்வே குறைவற்ற செல்வம்\"."));

        list.add(new QuizQuestion(
                "Fill in the blank: \"_____ makes perfect.\"",
                "Missing Word",
                "Silence",
                "Practice",
                "Luck",
                "Rush",
                1,
                "Matches \"சித்திரமும் கைப்பழக்கம் செந்தமிழும் நாப்பழக்கம்\"."));

        list.add(new QuizQuestion(
                "Fill in the blank: \"_____ makes waste.\"",
                "Missing Word",
                "Patience",
                "Trust",
                "Haste",
                "Study",
                2,
                "Matches \"அவசரம் அழிவைத் தரும்\"."));

        list.add(new QuizQuestion(
                "Fill in the blank: \"United we stand, _____ we fall.\"",
                "Missing Word",
                "silently",
                "quickly",
                "proudly",
                "divided",
                3,
                "Matches \"ஒன்றுபட்டால் உண்டு வாழ்வு\"."));

        return list;
    }
}
