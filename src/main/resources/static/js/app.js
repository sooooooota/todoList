document.addEventListener("DOMContentLoaded", () => {
  initAddForm();
  initDeleteConfirm();
  initStaggerAnimation();
});

/** 追加フォームのバリデーション */
function initAddForm() {
  const form = document.querySelector(".add-form");
  if (!form) return;

  const titleInput = form.querySelector('input[name="title"]');
  const descInput = form.querySelector('input[name="description"]');

  form.addEventListener("submit", (e) => {
    let valid = true;

    [titleInput, descInput].forEach((input) => {
      input.classList.remove("input-error");
    });

    if (!titleInput.value.trim()) {
      titleInput.classList.add("input-error");
      valid = false;
    }
    if (!descInput.value.trim()) {
      descInput.classList.add("input-error");
      valid = false;
    }

    if (!valid) {
      e.preventDefault();
      const firstError = form.querySelector(".input-error");
      if (firstError) firstError.focus();
    }
  });

  [titleInput, descInput].forEach((input) => {
    input.addEventListener("input", () => {
      if (input.value.trim()) {
        input.classList.remove("input-error");
      }
    });
  });
}

/** 削除前の確認ダイアログ */
function initDeleteConfirm() {
  document.querySelectorAll(".delete-form").forEach((form) => {
    form.addEventListener("submit", (e) => {
      const title =
        form.closest(".todo-item")?.querySelector(".todo-title")?.textContent?.trim() ||
        "このタスク";

      if (!confirm(`「${title}」を削除しますか？`)) {
        e.preventDefault();
      }
    });
  });
}

/** リスト項目のアニメーション遅延を動的に設定 */
function initStaggerAnimation() {
  document.querySelectorAll(".todo-item").forEach((item, index) => {
    if (index >= 5) {
      item.style.animationDelay = `${0.05 + index * 0.05}s`;
    }
  });
}
