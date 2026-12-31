package com.suvia.proverbs.fragments;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.suvia.proverbs.R;
import com.suvia.proverbs.database.QuizQuestionData;
import com.suvia.proverbs.database.SuviaDbHelper;
import com.suvia.proverbs.models.QuizQuestion;
import com.suvia.proverbs.models.QuizResult;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * Displays one multiple-choice quiz question at a time with 4 options,
 * gives instant feedback, and saves completed scores into SQLite.
 */
public class QuizFragment extends Fragment {

    private static final int QUESTIONS_PER_ROUND = 10;

    private SuviaDbHelper dbHelper;
    private List<QuizQuestion> roundQuestions = new ArrayList<>();
    private int currentIndex = 0;
    private int score = 0;
    private boolean answered = false;

    private LinearLayout activeContainer;
    private LinearLayout resultContainer;
    private TextView progressText;
    private TextView scoreText;
    private ProgressBar progressBar;
    private TextView typeText;
    private TextView questionText;
    private MaterialButton[] optionButtons;
    private MaterialCardView feedbackCard;
    private TextView feedbackTitle;
    private TextView feedbackExplanation;
    private MaterialButton nextButton;
    private TextView finalScoreText;
    private TextView bestScoreText;
    private TextView recentScoresText;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_quiz, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        dbHelper = new SuviaDbHelper(requireContext());

        activeContainer = view.findViewById(R.id.layout_quiz_active);
        resultContainer = view.findViewById(R.id.layout_quiz_result);
        progressText = view.findViewById(R.id.tv_quiz_progress);
        scoreText = view.findViewById(R.id.tv_quiz_score);
        progressBar = view.findViewById(R.id.progress_quiz);
        typeText = view.findViewById(R.id.tv_quiz_type);
        questionText = view.findViewById(R.id.tv_quiz_question);
        feedbackCard = view.findViewById(R.id.card_quiz_feedback);
        feedbackTitle = view.findViewById(R.id.tv_feedback_title);
        feedbackExplanation = view.findViewById(R.id.tv_feedback_explanation);
        nextButton = view.findViewById(R.id.btn_quiz_next);
        finalScoreText = view.findViewById(R.id.tv_final_score);
        bestScoreText = view.findViewById(R.id.tv_best_score);
        recentScoresText = view.findViewById(R.id.tv_recent_scores);

        optionButtons = new MaterialButton[]{
                view.findViewById(R.id.btn_option_0),
                view.findViewById(R.id.btn_option_1),
                view.findViewById(R.id.btn_option_2),
                view.findViewById(R.id.btn_option_3)
        };

        for (int i = 0; i < optionButtons.length; i++) {
            final int selectedIndex = i;
            optionButtons[i].setOnClickListener(v -> handleAnswer(selectedIndex));
        }

        nextButton.setOnClickListener(v -> {
            currentIndex++;
            if (currentIndex < roundQuestions.size()) {
                showCurrentQuestion();
            } else {
                showResults();
            }
        });

        view.findViewById(R.id.btn_quiz_restart).setOnClickListener(v -> startNewRound());
        view.findViewById(R.id.btn_play_again).setOnClickListener(v -> startNewRound());

        startNewRound();
    }

    private void startNewRound() {
        List<QuizQuestion> allQuestions = new ArrayList<>(QuizQuestionData.getQuestions());
        Collections.shuffle(allQuestions);
        int count = Math.min(QUESTIONS_PER_ROUND, allQuestions.size());
        roundQuestions = allQuestions.subList(0, count);

        currentIndex = 0;
        score = 0;
        progressBar.setMax(roundQuestions.size());

        activeContainer.setVisibility(View.VISIBLE);
        resultContainer.setVisibility(View.GONE);
        showCurrentQuestion();
    }

    private void showCurrentQuestion() {
        answered = false;
        QuizQuestion current = roundQuestions.get(currentIndex);

        progressText.setText(getString(R.string.quiz_progress, currentIndex + 1, roundQuestions.size()));
        scoreText.setText(getString(R.string.quiz_score, score));
        progressBar.setProgress(currentIndex + 1);
        typeText.setText(current.getType());
        questionText.setText(current.getQuestion());

        String[] options = current.getOptions();
        int primaryColor = ContextCompat.getColor(requireContext(), R.color.suvia_primary);
        for (int i = 0; i < optionButtons.length; i++) {
            MaterialButton btn = optionButtons[i];
            btn.setText(options[i]);
            btn.setEnabled(true);
            btn.setBackgroundTintList(ColorStateList.valueOf(Color.TRANSPARENT));
            btn.setTextColor(primaryColor);
            btn.setStrokeColor(ColorStateList.valueOf(primaryColor));
        }

        feedbackCard.setVisibility(View.GONE);
        nextButton.setVisibility(View.GONE);
        nextButton.setText(currentIndex == roundQuestions.size() - 1
                ? R.string.quiz_finish : R.string.quiz_next);
    }

    private void handleAnswer(int selectedIndex) {
        if (answered) {
            return;
        }
        answered = true;

        QuizQuestion current = roundQuestions.get(currentIndex);
        int correctIndex = current.getCorrectIndex();
        boolean isCorrect = (selectedIndex == correctIndex);

        int greenBg = Color.parseColor("#1B5E3A");
        int redBg = Color.parseColor("#B3261E");

        for (int i = 0; i < optionButtons.length; i++) {
            MaterialButton btn = optionButtons[i];
            btn.setEnabled(false);
            if (i == correctIndex) {
                btn.setBackgroundTintList(ColorStateList.valueOf(greenBg));
                btn.setTextColor(Color.WHITE);
                btn.setStrokeColor(ColorStateList.valueOf(greenBg));
            } else if (i == selectedIndex) {
                btn.setBackgroundTintList(ColorStateList.valueOf(redBg));
                btn.setTextColor(Color.WHITE);
                btn.setStrokeColor(ColorStateList.valueOf(redBg));
            }
        }

        if (isCorrect) {
            score++;
            feedbackTitle.setText(R.string.quiz_correct);
            feedbackTitle.setTextColor(greenBg);
        } else {
            feedbackTitle.setText(R.string.quiz_incorrect);
            feedbackTitle.setTextColor(redBg);
        }

        scoreText.setText(getString(R.string.quiz_score, score));
        feedbackExplanation.setText(current.getExplanation());
        feedbackCard.setVisibility(View.VISIBLE);
        nextButton.setVisibility(View.VISIBLE);
    }

    private void showResults() {
        dbHelper.insertQuizResult(score, roundQuestions.size());

        activeContainer.setVisibility(View.GONE);
        resultContainer.setVisibility(View.VISIBLE);
        finalScoreText.setText(getString(R.string.quiz_final_score, score, roundQuestions.size()));

        QuizResult best = dbHelper.getBestQuizResult();
        if (best != null) {
            bestScoreText.setText(getString(R.string.quiz_best_score, best.getScore(), best.getTotalQuestions()));
        } else {
            bestScoreText.setText(R.string.quiz_best_none);
        }

        List<QuizResult> history = dbHelper.getAllQuizResults();
        if (history.isEmpty()) {
            recentScoresText.setText(R.string.quiz_no_history);
            return;
        }

        SimpleDateFormat fmt = new SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault());
        StringBuilder sb = new StringBuilder();
        int limit = Math.min(5, history.size());
        for (int i = 0; i < limit; i++) {
            QuizResult r = history.get(i);
            sb.append("• ")
                    .append(r.getScore()).append("/").append(r.getTotalQuestions())
                    .append("  (").append(fmt.format(new Date(r.getCompletedAt()))).append(")");
            if (i < limit - 1) {
                sb.append("\n");
            }
        }
        recentScoresText.setText(sb.toString());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (dbHelper != null) {
            dbHelper.close();
        }
    }
}
