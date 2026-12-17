# Sample Reversi Java

Japanese section is [available](#目次) in below this section.

## Table of Contents

1. [Summary](#summary)
2. [Background of Development](#background-of-development)
3. [Features](#features)
4. [Installation](#installation)
5. [LICENSE](#license)

## Summary

A Simple Reversi Game made by Java Language.  
For two players only.

## Background of Development

To practice creating GUI applications using the Java programming language.

## Features

1. Automatically highlights where pieces can be placed.  
2. Automatically skips turns when no pieces can be placed.  
3. Automatic win/loss determination.  
4. Real-time display of the current turn and the number of stones for both players.

## Installation

Build This Project or Download from Releases.

## LICENSE

This project is released under the MIT License.

---

# Sample Reversi Java

## 目次

1. [概要](#概要)
2. [開発背景](#開発背景)
3. [機能](#機能)
4. [導入方法](#導入方法)
5. [ライセンス](#ライセンス)

## 概要

Java言語で作成された、シンプルなリバーシゲームです。  
二人での対戦にのみ対応しています。

## 開発背景

Java言語を用いてGUIアプリケーションを作成するための予行。

## 機能

1. 石を置けるマスの自動ハイライト表示機能  
2. どこにも石を置けない場合の自動パス（ターンスキップ）機能  
3. ゲーム終了時の自動勝敗判定機能  
4. 現在のターンと両者の石の数のリアルタイム表示機能  

## 導入方法

このプロジェクトをビルドするか、Releasesからダウンロードしてください。

## ソース構成

- `Board`: 盤面と合法手・反転の判定
- `Match`: 手番、パス、終局、初期化
- `ReversiGame` / `CellPanel`: Swing画面と操作の表示

依存ライブラリなしでビルドできます（リリースとCIはJDK 25）。以下は Bash の例です。

```bash
mkdir -p out test-out
javac -d out src/com/github/oz_coden/reversi_game_sample/*.java
javac -cp out -d test-out test/MatchTest.java
java -cp out:test-out com.github.oz_coden.reversi_game_sample.MatchTest
jar cfm JavaSimpleReversi.jar src/META-INF/MANIFEST.MF -C out .
java -jar JavaSimpleReversi.jar
```

## ライセンス

This project is released under the MIT License.
