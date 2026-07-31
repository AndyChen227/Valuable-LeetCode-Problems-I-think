# Interesting LeetCode Problems

这个仓库用于记录我在刷 LeetCode 过程中遇到的有意思、容易出错或者具有代表性的题目。

我会在这里整理每道题的解题思路、Java 代码，以及自己在思考过程中遇到的问题。这个仓库不仅是一个题解合集，也是我学习数据结构与算法的成长记录。

## Repository Goals

* 记录值得复习的 LeetCode 题目
* 总结每道题的核心解题思路
* 保存对应的 Java 实现
* 记录错误思路和改进过程
* 观察自己在算法学习中的进步

## Problems

| Number | Problem                                        | Difficulty | Topic                 |
| ------ | ---------------------------------------------- | ---------- | --------------------- |
| 409    | [Longest Palindrome](./409-Longest-Palindrome) | Easy       | Hash Table / Counting |

## Current Problem

### 409. Longest Palindrome

给定一个由大小写英文字母组成的字符串，计算使用这些字符能够组成的最长回文字符串长度。

这道题的核心是统计每个字符出现的次数：

* 偶数次出现的字符可以全部使用
* 奇数次出现的字符可以使用其中最大的偶数部分
* 如果存在至少一个奇数次字符，可以在回文字符串中心额外放置一个字符

这道题帮助我理解了如何使用字符计数来解决回文相关问题。

## Language

目前仓库中的代码主要使用：

```text
Java
```

## Learning Progress

我会随着刷题进度持续更新这个仓库，并逐渐加入更多题目。

希望通过不断记录、复习和优化代码，提高自己对数据结构、算法以及 Java 编程的理解。

## About This Repository

This repository documents interesting and challenging LeetCode problems that I encounter during my learning journey.

Each problem may include:

* Problem description
* My solution idea
* Java implementation
* Time and space complexity
* Mistakes and improvements

The goal is not only to collect solutions, but also to record my progress and growth in problem solving.
