package com.practice.memo.quiz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.practice.memo.quiz.entity.QuizPlayState;
import com.practice.memo.quiz.entity.QuizQuestion;
import com.practice.memo.quiz.service.QuizService;

/**
 * 早押しクイズ画面の Controller
 *
 * ※ 問題入力画面は QuizAddController、問題一覧画面は QuizListController に分離しています。
 */
@Controller
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    /**
     * 早押しクイズ画面を表示（URL: GET /quiz）
     */
    @GetMapping
    public String showQuizPage(Model model) {
        QuizPlayState playState = quizService.getOrCreatePlayState();
        QuizQuestion quiz = playState.getQuizQuestion();

        try {
            if (quiz == null) {
                quiz = quizService.getRandomQuestion();
                playState.setQuizQuestion(quiz);
                quizService.savePlayState(playState);
            }
            model.addAttribute("quiz", quiz);
        } catch (IllegalStateException e) {
            model.addAttribute("errorMessage", e.getMessage());
        }

        boolean isFirstQuestion = playState.getCorrectCount() == 0 && playState.getWrongCount() == 0;
        model.addAttribute("correctCount", playState.getCorrectCount());
        model.addAttribute("wrongCount", playState.getWrongCount());
        model.addAttribute("isFirstQuestion", isFirstQuestion);

        return "quiz/play";
    }

    /**
     * 回答を送信して正誤判定する（URL: POST /quiz/answer）
     */
    @PostMapping("/answer")
    public String checkAnswer(
            @RequestParam(required = false) Long questionId,
            @RequestParam(required = false) String userAnswer,
            Model model) {
        QuizPlayState playState = quizService.getOrCreatePlayState();
        QuizQuestion quiz = quizService.findQuestionById(questionId)
                .orElse(playState.getQuizQuestion());

        Long targetQuestionId = quiz != null ? quiz.getId() : null;
        boolean isCorrect = targetQuestionId != null && quizService.judgeAnswer(targetQuestionId, userAnswer);

        if (isCorrect) {
            playState.setCorrectCount(playState.getCorrectCount() + 1);
        } else {
            playState.setWrongCount(playState.getWrongCount() + 1);
        }
        playState.setQuizQuestion(quiz);
        quizService.savePlayState(playState);

        model.addAttribute("quiz", quiz);
        model.addAttribute("isCorrect", isCorrect);
        model.addAttribute("userAnswer", userAnswer);
        model.addAttribute("correctCount", playState.getCorrectCount());
        model.addAttribute("wrongCount", playState.getWrongCount());
        model.addAttribute("isFirstQuestion", false);

        return "quiz/play";
    }

    /**
     * 次の問題を出題する（URL: POST /quiz/next）
     */
    @PostMapping("/next")
    public String nextQuestion(RedirectAttributes redirectAttributes) {
        QuizPlayState playState = quizService.getOrCreatePlayState();
        Long currentId = playState.getQuizQuestion() != null ? playState.getQuizQuestion().getId() : null;

        try {
            QuizQuestion nextQuiz = quizService.getNextQuestion(currentId);
            playState.setQuizQuestion(nextQuiz);
            quizService.savePlayState(playState);
            redirectAttributes.addFlashAttribute("autoStart", true);
        } catch (IllegalStateException e) {
            playState.setQuizQuestion(null);
            quizService.savePlayState(playState);
        }

        return "redirect:/quiz";
    }

    /**
     * 正誤数と表示中の問題をリセットする（URL: POST /quiz/reset）
     */
    @PostMapping("/reset")
    public String resetScore() {
        quizService.resetPlayState();
        return "redirect:/quiz";
    }

}
