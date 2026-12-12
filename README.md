# Plants vs. Zombies — OOP Java | Group 35

Integrated playable version based on the original `feature/gui` and `feature/zombies` branches. The plant system and integration work have been added. No external assets or libraries are required.

## Chạy bằng Visual Studio Code (Windows)

1. Giải nén ZIP, chọn **File > Open Folder**, mở thư mục `PlantsVsZombies-Group35` (thư mục chứa `src`).
2. Cài JDK 17 trở lên và Extension Pack for Java của Microsoft nếu chưa có. Mở Terminal trong VS Code, kiểm tra `java -version` và `javac -version`.
3. Mở `src/GameFrame.java`, bấm **Run** trên `main()` hoặc bấm F5, chọn **Run Plants vs Zombies**. Nếu VS Code hỏi JDK, chọn JDK đã cài.
4. Cách chạy từ terminal PowerShell (tại thư mục project):

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -encoding UTF-8 -d out (Get-ChildItem src/*.java).FullName
java -cp out GameFrame
```

## Gameplay

- 50 Sun ban đầu; chọn Sunflower (50 Sun) và đặt vào ô cỏ, sau đó bấm Start.
- Sunflower tạo 25 Sun mỗi 100 tick (~3 giây). Mua thêm Sunflower sớm để tích lũy tài nguyên.
- Peashooter giá 100 Sun, bắn một viên đạn mỗi 50 tick (~1,5 giây), sát thương 20.
- 8 zombie xuất hiện lần lượt, gồm 6 NormalZombie và 2 ConeheadZombie. Zombie tấn công cây khi bị chặn. Mỗi hàng cần có cây bắn.
- Thắng khi cả 8 zombie đã bị tiêu diệt. Thua khi một zombie đến mép trái. Restart đưa game về trạng thái ban đầu; bấm Start để chơi tiếp.
- Thử đặt cây tại ô đã có cây hoặc mua cây không đủ Sun: giao diện báo lỗi và không trừ Sun.
- Các mốc giây là xấp xỉ vì Swing Timer có thể trễ.

## Source structure

- `GameFrame`: entry point, window, Start/Restart buttons.
- `GamePanel`: MouseAdapter, Swing Timer, Java 2D drawing.
- `GameController`: board, resource validation, spawning, simulation, collisions, cleanup, win/lose.
- `Plant`, `Sunflower`, `Peashooter`: plant hierarchy.
- `Damageable`, `Zombie`, `NormalZombie`, `ConeheadZombie`, `Projectile`: combat entities.
- `tests/GameSmokeTest.java`: automated tests (including a legal win strategy and Swing event dispatch).
- `docs/class-diagram.png`: simplified UML-style diagram (selected members, not every getter or constant); editable Graphviz source in `docs/class-diagram.dot`.
- `docs/gameplay.png`, `docs/victory.png`: actual Swing panel renderings from simulated game states, not a hand-drawn mockup.
- `docs/test-results.txt`: captured test output.

## Kiểm thử

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem src/*.java).FullName tests/GameSmokeTest.java
java -Djava.awt.headless=true -cp out GameSmokeTest
```

Tested using JDK 21. Compatible source syntax for JDK 17. Tests run in a headless environment; the Swing window also opened under a virtual display. Test results do not replace trying the game on the presentation laptop.

## Debugger: lần theo từng dòng

Mở file rồi bấm vào lề trái để đặt breakpoint. Bấm F5. F10 = Step Over; F11 = Step Into; Shift+F11 = Step Out; F5 = Continue. Quan sát Variables và Call Stack.

| Hành động | Điểm bắt đầu | Luồng chính |
|---|---|---|
| Run | GameFrame.main | invokeLater -> GameFrame constructor -> GameController -> resetGame -> GamePanel |
| Start | GameFrame constructor, startBtn listener | GamePanel.startGame -> GameController.startGame -> gameTimer.start |
| Click ô cỏ | GamePanel.mousePressed | tính row,col -> GameController.plantAt -> constructor -> grid/list -> trừ Sun -> repaint |
| Mỗi tick | GamePanel constructor, Timer listener | GameController.updateGame -> spawn -> Plant.update -> produceSun/shoot -> Projectile.move/checkHit -> Zombie.move/attack -> cleanup -> repaint |
| Vẽ | GamePanel.paintComponent | đọc danh sách controller -> vẽ ô/cây/đạn/zombie |
| Restart | GamePanel.restartGame | stop timer -> resetGame -> reset selection -> repaint |

Đặt breakpoint trong `updateGame()` chỉ khi cần: nó chạy khoảng 33 lần mỗi giây, nên dừng liên tục nếu không tắt breakpoint.

## Tích hợp với GitHub an toàn

Bản này chưa được push lên repository. Hãy lưu bản ZIP và đồng bộ nhóm trước. Có thể tạo một branch tích hợp từ `main` bằng `git switch main`, `git pull`, `git switch -c integration/demo`; sao chép `src`, `tests`, `.vscode`, `docs`, `.gitignore`, `README.md` từ bản này vào clone, kiểm tra `git status` và `git diff`, chạy game và test. Sau đó commit và push branch, mở Pull Request để nhóm review. Nếu các bạn đã sửa code mới, đối chiếu trước khi sao chép. Không force-push hay ghi đè branch của thành viên khác. `out/` không cần commit.

## Design decisions / limitations

- Board and Sun management stay in `GameController`, as in the GUI branch; no duplicate GameBoard/PlantManager classes.
- A fixed spawn order, two plant types, two zombie types, and Java 2D vector shapes keep the project explainable. No image/audio files, menus, difficulty modes, save files or lawnmowers.
- The controller still uses `instanceof` to collect plant-specific outputs, so OCP is only partially satisfied; `p.update()` itself uses runtime polymorphism.
- Most branch APIs are retained; implementation was consolidated and extended, not claimed as the original unmodified work of each teammate. Balance and restart behavior are proposed choices, to review with the group.

Original repository: https://github.com/bizos526/PlantsVsZombies-OOP-Group35
