Snake & Ladder (Java)

Build and run (PowerShell):

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$sources = Get-ChildItem -Recurse -File src\main\java\*.java
javac -d out $sources
java -cp out snl.Main
```

Key classes:
- `snl.game.Game`, `snl.game.GameRules`
- `snl.board.Board`, `Snake`, `Ladder`, `BoardFactory`
- `snl.player.Player`, `HumanPlayer`, `BotPlayer`
- Strategies: `StartOnSix`, `StartOnAny`, `WinExact`, `WinCross`, `WinReachOrCross`, `KillAllowed`, `KillNotAllowed`, `ThirdSixContinue`, `ThirdSixRestart`, `ThirdSixSkipNext`

Enhanced class diagram:

```text
+--------------------+        +--------------------+
|       Game         |        |     GameRules      |
| - board: Board     |<------>| - start: StartStr  |
| - players: List    |        | - win: WinStr      |
| - positions: Map   |        | - kill: KillRule   |
| - started: Map     |        | - third6: Cons6Str |
| - dice: Dice       |        +--------------------+
+---------^----------+
          |
          | uses
          v
+--------------------+      implements       +--------------------+
|       Board        |<--------------------->|    BoardEntity     |
| - size: int        |                       +---------^----------+
| - lastCell: int    |                                 |
| - start->entity:Map|                   +-------------+-------------+
| - start->end: Map  |                   |                           |
+--------------------+             +-----------+               +-----------+
                                   |   Snake   |               |  Ladder   |
                                   +-----------+               +-----------+

+--------------------+                                   +--------------------+
|      Player        |<----------------------------------|   ConsoleRunner    |
| + getName()        |  interacts via turns/logs         | - playInteractive()|
| + isBot()          |                                   +--------------------+
+---------^----------+
          |
   +------+-------+          +--------------------+
   |  HumanPlayer |          |        Dice        |
   +--------------+          |   (Singleton)      |
   |    BotPlayer |          +--------------------+
   +--------------+

Strategies:
StartStrategy { StartOnSix, StartOnAny }
WinStrategy   { WinExact, WinCross, WinReachOrCross }
KillRuleStrategy { KillAllowed, KillNotAllowed }
ConsecutiveSixStrategy { ThirdSixContinue, ThirdSixRestart, ThirdSixSkipNext }
```

Configure demo in `src/main/java/snl/Main.java`.

