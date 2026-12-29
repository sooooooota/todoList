/**
 * 早押しクイズ画面の UI 制御（文字送り & 早押しボタン）
 */
document.addEventListener("DOMContentLoaded", () => {
  const board = document.getElementById("questionBoard");
  const streamEl = document.getElementById("questionStream");
  const statusEl = document.getElementById("quizStatus");
  const startBtn = document.getElementById("startQuizBtn");
  const nextForm = document.getElementById("nextQuestionForm");
  const buzzerBtn = document.getElementById("buzzerBtn");
  const answerSection = document.getElementById("answerSection");
  const answerInput = document.getElementById("userAnswer");

  if (!board || !streamEl || !buzzerBtn) return;

  const questionText = board.dataset.question || "";
  const isAnswered = board.dataset.answered === "true";
  const autoStart = board.dataset.autoStart === "true";
  const charIntervalMs = 90; // 1文字あたりの表示間隔（ミリ秒）

  let timerId = null;
  let currentIndex = 0;
  let isStreaming = false;

  /** 文字送りを開始する */
  function startStreaming() {
    if (!questionText) return;

    stopTimer();
    currentIndex = 0;
    streamEl.textContent = "";
    isStreaming = true;

    if (startBtn) {
      startBtn.disabled = true;
      startBtn.textContent = "出題中...";
    }

    answerSection?.classList.add("is-hidden");
    buzzerBtn.disabled = false;
    buzzerBtn.classList.add("is-ready");
    buzzerBtn.classList.remove("is-pressed");

    if (statusEl) {
      statusEl.textContent = "出題中...";
      statusEl.className = "quiz-status is-streaming";
    }

    timerId = setInterval(() => {
      if (currentIndex < questionText.length) {
        streamEl.textContent += questionText[currentIndex];
        currentIndex++;
      } else {
        stopTimer();
        isStreaming = false;
        if (statusEl) {
          statusEl.textContent = "問題文終了（早押し可能）";
          statusEl.className = "quiz-status";
        }
      }
    }, charIntervalMs);
  }

  /** 早押しボタンが押されたときに文字送りを止めて回答欄を開く */
  function handleBuzz() {
    if (buzzerBtn.disabled || isAnswered) return;

    stopTimer();
    isStreaming = false;

    buzzerBtn.disabled = true;
    buzzerBtn.classList.remove("is-ready");
    buzzerBtn.classList.add("is-pressed");

    if (statusEl) {
      statusEl.textContent = "早押し！回答を入力してください";
      statusEl.className = "quiz-status is-stopped";
    }

    answerSection?.classList.remove("is-hidden");
    answerInput?.focus();
  }

  function stopTimer() {
    if (timerId !== null) {
      clearInterval(timerId);
      timerId = null;
    }
  }

  /** キーボード操作（Space: 早押し / ArrowRight: 次の問題へ） */
  function handleKeydown(e) {
    const activeTag = document.activeElement?.tagName;
    if (activeTag === "INPUT" || activeTag === "TEXTAREA") return;

    if (e.code === "ArrowRight" && nextForm) {
      e.preventDefault();
      nextForm.requestSubmit();
      return;
    }

    if (e.code === "Space" && !isAnswered && !buzzerBtn.disabled && (isStreaming || currentIndex > 0)) {
      e.preventDefault();
      handleBuzz();
    }
  }

  document.addEventListener("keydown", handleKeydown);

  // 解答済みなら問題文をそのまま残し、ボタン類は無効状態にする
  if (isAnswered) {
    if (questionText) {
      streamEl.textContent = questionText;
    }
    buzzerBtn.disabled = true;
    if (statusEl) {
      statusEl.textContent = "解答済み";
      statusEl.className = "quiz-status";
    }
    return;
  }

  if (startBtn) {
    startBtn.addEventListener("click", startStreaming);
  }
  buzzerBtn.addEventListener("click", handleBuzz);

  // 「次の問題へ」押下直後のみ自動で文字送りを開始する（他タブから戻ったときは待機中）
  if (autoStart && questionText) {
    startStreaming();
  }
});
