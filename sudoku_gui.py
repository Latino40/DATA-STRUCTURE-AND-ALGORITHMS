import tkinter as tk
import time
import random

class SudokuPro:
    def __init__(self, root):
        self.root = root
        self.root.title("Sudoku Pro (No Arrays)")

        # Core structures
        self.board = {}
        self.entries = {}
        self.rows = {}
        self.cols = {}
        self.boxes = {}

        # Game tracking
        self.start_time = time.time()
        self.score = 0
        self.difficulty = "Easy"

        self.timer_label = tk.Label(root, text="Time: 0s")
        self.timer_label.grid(row=9, column=0, columnspan=3)

        self.score_label = tk.Label(root, text="Score: 0")
        self.score_label.grid(row=9, column=3, columnspan=3)

        self.initialize()
        self.create_grid()
        self.create_buttons()
        self.update_timer()

    def initialize(self):
        for i in range(9):
            self.rows[i] = set()
            self.cols[i] = set()
            self.boxes[i] = set()
            for j in range(9):
                self.board[(i, j)] = 0

    def get_box(self, r, c):
        return (r // 3) * 3 + (c // 3)

    def create_grid(self):
        for r in range(9):
            for c in range(9):
                color = "#DDEEFF" if (r//3 + c//3) % 2 == 0 else "#FFFFFF"
                entry = tk.Entry(self.root, width=3, font=("Arial", 18),
                                 justify="center", bg=color)
                entry.grid(row=r, column=c)
                self.entries[(r, c)] = entry

    def create_buttons(self):
        tk.Button(self.root, text="Generate", command=self.generate_puzzle).grid(row=10, column=0, columnspan=2)
        tk.Button(self.root, text="Solve", command=self.solve_gui).grid(row=10, column=2, columnspan=2)
        tk.Button(self.root, text="Clear", command=self.clear).grid(row=10, column=4, columnspan=2)

        tk.Button(self.root, text="Easy", command=lambda: self.set_difficulty("Easy")).grid(row=11, column=0)
        tk.Button(self.root, text="Medium", command=lambda: self.set_difficulty("Medium")).grid(row=11, column=1)
        tk.Button(self.root, text="Hard", command=lambda: self.set_difficulty("Hard")).grid(row=11, column=2)

    def set_difficulty(self, level):
        self.difficulty = level

    def is_valid(self, r, c, num):
        return (num not in self.rows[r] and
                num not in self.cols[c] and
                num not in self.boxes[self.get_box(r, c)])

    def place(self, r, c, num):
        self.board[(r, c)] = num
        self.rows[r].add(num)
        self.cols[c].add(num)
        self.boxes[self.get_box(r, c)].add(num)

    def remove(self, r, c, num):
        self.board[(r, c)] = 0
        self.rows[r].remove(num)
        self.cols[c].remove(num)
        self.boxes[self.get_box(r, c)].remove(num)

    def find_empty(self):
        for r in range(9):
            for c in range(9):
                if self.board[(r, c)] == 0:
                    return r, c
        return None

    def solve(self):
        empty = self.find_empty()
        if not empty:
            return True

        r, c = empty

        for num in range(1, 10):
            if self.is_valid(r, c, num):
                self.place(r, c, num)
                if self.solve():
                    return True
                self.remove(r, c, num)

        return False

    def generate_full_board(self):
        self.initialize()

        def fill():
            empty = self.find_empty()
            if not empty:
                return True

            r, c = empty
            nums = list(range(1, 10))
            random.shuffle(nums)

            for num in nums:
                if self.is_valid(r, c, num):
                    self.place(r, c, num)
                    if fill():
                        return True
                    self.remove(r, c, num)
            return False

        fill()

    def remove_numbers(self):
        # Difficulty settings
        remove_count = {"Easy": 30, "Medium": 40, "Hard": 50}[self.difficulty]

        removed = 0
        while removed < remove_count:
            r = random.randint(0, 8)
            c = random.randint(0, 8)

            if self.board[(r, c)] != 0:
                num = self.board[(r, c)]
                self.remove(r, c, num)
                removed += 1

    def generate_puzzle(self):
        self.generate_full_board()
        self.remove_numbers()
        self.update_gui()
        self.start_time = time.time()

    def update_gui(self):
        for (r, c), val in self.board.items():
            self.entries[(r, c)].delete(0, tk.END)
            if val != 0:
                self.entries[(r, c)].insert(0, str(val))

    def load_from_gui(self):
        self.initialize()
        for (r, c), entry in self.entries.items():
            val = entry.get()
            if val.isdigit():
                num = int(val)
                self.place(r, c, num)

    def solve_gui(self):
        self.load_from_gui()
        if self.solve():
            self.update_gui()
            self.calculate_score()

    def calculate_score(self):
        time_taken = int(time.time() - self.start_time)

        base = {"Easy": 100, "Medium": 200, "Hard": 300}[self.difficulty]
        self.score = max(base - time_taken, 0)

        self.score_label.config(text=f"Score: {self.score}")

    def clear(self):
        for entry in self.entries.values():
            entry.delete(0, tk.END)
        self.initialize()

    def update_timer(self):
        elapsed = int(time.time() - self.start_time)
        self.timer_label.config(text=f"Time: {elapsed}s")
        self.root.after(1000, self.update_timer)


# Run
root = tk.Tk()
app = SudokuPro(root)
root.mainloop()