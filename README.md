# Chess in Java

Play chess in the terminal with a friend or a local Ollama model.
The game supports castling, en passant and promotion.

## Run

With JDK 21 or later, run `java Xadrez.java` or use `.\jogar.cmd` on Windows.
Choose `1` for two players or `2` for Ollama. Enter moves like `e2 e4`.
Type `ajuda` for help or `sair` to quit.

For the optional opponent, start Ollama with `ollama serve` and run
`ollama pull qwen2.5:3b` in another terminal before playing.
Set `OLLAMA_MODEL` to use a different installed model.

## Offline move checks

Compile and count legal move sequences from the starting position.

```sh
javac -encoding UTF-8 -d out Xadrez.java XadrezTest.java
java -cp out XadrezTest
```
