
const input = document.querySelector("#task-input");
const addBtn = document.querySelector("#add-btn");
const taskList = document.querySelector("#task-list");
const deleteBtn = document.querySelector("#delete-btn");
const doneBtn = document.querySelector("#done-btn");

let selectedTask = null;

addBtn.addEventListener("click", () => {
    const text = input.value.trim();

    if (text === "") return;

    const list = document.createElement("li");
    list.textContent = text;
    taskList.append(list);

    input.value = "";
});

taskList.addEventListener("click", (event) => {
    const list = event.target.closest("li");

    if (!list) return;

    if (selectedTask) {
        selectedTask.classList.remove("selected");
    }

    selectedTask = list;
    selectedTask.classList.add("selected");
});

doneBtn.addEventListener("click", () => {
    if (!selectedTask) return;

    selectedTask.classList.toggle("done");
});

deleteBtn.addEventListener("click", () => {
    if (!selectedTask) return;

    selectedTask.remove();
    selectedTask = null;
});
