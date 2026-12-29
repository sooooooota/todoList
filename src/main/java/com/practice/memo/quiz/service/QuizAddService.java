package com.practice.memo.quiz.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practice.memo.quiz.entity.QuizQuestion;
import com.practice.memo.quiz.repository.QuizRepository;




/**
 * 問題入力画面のビジネスロジックを担当する Service
 *
 * ※ 一覧取得・削除は QuizListService に分離しています。
 */
@Service
public class QuizAddService {
    @Autowired
    private QuizRepository quizRepository;


    /**
     * 新しいクイズ問題を登録する
     */
    public void registerQuestion(
            String question,
            String answer,
            String explanation,
            List<String> category,
            String otherAnswer) {
        // =========================================================
        // TODO (QuizAddService-1): 入力チェック & DB保存ロジックを書こう
        //   1. question / answer が null または空文字なら保存せず return
        //   2. new QuizQuestion() を作成して setter で値をセット
        //   3. explanation / category / otherAnswer もセットする（category は null チェックすると安全）
        //   4. quizRepository.save(...) で保存
        // =========================================================
        if (question == null || question.trim().isEmpty() || answer == null || answer.trim().isEmpty()) {
            return;
        }
        // QuizQuestion オブジェクトを作成して値をセット
        QuizQuestion quizQuestion = new QuizQuestion();
        quizQuestion.setQuestion(question);
        quizQuestion.setAnswer(answer);
        quizQuestion.setExplanation(explanation);
        quizQuestion.setCategory(category);
        quizQuestion.setOtherAnswer(otherAnswer);
        quizRepository.save(quizQuestion);
    }
    
    /**
     * Excel ファイルからクイズ問題を一括登録する
     *
     * @param file アップロードされた Excel ファイル
     * @return 登録できた件数
     */
    public int importFromExcel(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Excel ファイルを選択してください。");
        }

        DataFormatter formatter = new DataFormatter();
        int count = 0;

        // try-with-resources で読み込み後に Workbook を自動で閉じる
        try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0); // 1枚目のシートを読む

            // i = 0 はヘッダー行なので i = 1 から開始
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }

                String question = getCellValue(row, 0, formatter);
                String answer = getCellValue(row, 1, formatter);
                String otherAnswer = getCellValue(row, 2, formatter);
                String categoryRaw = getCellValue(row, 3, formatter);
                String explanation = getCellValue(row, 4, formatter);

                // 必須項目が空の行はスキップ
                if (question.isEmpty() || answer.isEmpty()) {
                    continue;
                }

                // 「理系,スポーツ」→ ["理系", "スポーツ"] に変換（全角カンマにも対応）
                List<String> categories = parseCategories(categoryRaw);

                // 既存の登録メソッドを再利用
                registerQuestion(question, answer, explanation, categories, otherAnswer);
                count++;
            }
        }

        return count;
    }

    private String getCellValue(Row row, int colIndex, DataFormatter formatter) {
        Cell cell = row.getCell(colIndex);
        if (cell == null) {
            return "";
        }
        return formatter.formatCellValue(cell).trim();
    }

    private List<String> parseCategories(String raw) {
        if (raw == null || raw.isEmpty()) {
            return new ArrayList<>();
        }
        return Arrays.stream(raw.split("[,、]"))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
    }

}
