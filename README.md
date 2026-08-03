# 📚 Interesting LeetCode Problems

> A collection of interesting, challenging, and memorable LeetCode problems from my problem-solving journey.
> 记录我在 LeetCode 学习过程中遇到的有意思、有代表性或者值得复习的题目。

## 👋 About This Repository / 关于这个仓库

This repository documents LeetCode problems that I find interesting, challenging, or worth revisiting.

Instead of storing every problem I solve, I mainly include problems that teach me a new idea, introduce an important data structure, or require a solution that I want to remember.

Along with my Java solutions, I also document the key ideas and lessons I learned from each problem.

这个仓库用于记录我在刷 LeetCode 时遇到的值得保存的题目。

我不会把所有做过的题都放进来，而是主要记录那些让我学到新思路、使用了新的数据结构，或者在解题过程中遇到困难的题目。

除了最终的 Java 代码之外，我也会记录题目的核心思路，以及自己从这道题中学到的东西。

---

## 🎯 Goals / 目标

* Keep track of memorable LeetCode problems
* Summarize the key idea behind each solution
* Store my own Java implementations
* Learn new algorithms and data structures
* Track my growth in problem solving

中文：

* 记录值得复习的 LeetCode 题目
* 总结每道题最重要的解题思路
* 保存自己的 Java 实现
* 学习新的算法和数据结构
* 记录自己的算法学习成长

---

## 🧩 Problems

| #   | Problem                                        | Difficulty | Topics                         |
| --- | ---------------------------------------------- | ---------- | ------------------------------ |
| 202 | [Happy Number](./202-Happy-Number)             | Easy       | HashSet, Math, Cycle Detection |
| 409 | [Longest Palindrome](./409-Longest-Palindrome) | Easy       | Hash Table, Counting           |

**Problems recorded: 2**

---

# 📝 Problem Notes

## 202. Happy Number

### 💡 Key Idea

Repeatedly split the number into individual digits and calculate the sum of the squares of those digits.

For example:

```text
19

1² + 9²
= 1 + 81
= 82
```

Then repeat the same process with `82`.

If the process eventually reaches:

```text
1
```

the number is a Happy Number.

The important question is:

**What happens if the number never reaches 1?**

A `HashSet` can be used to store every number that has already appeared.

If a number appears again, the process has entered a cycle. At that point, we know the original number will never become `1`.

### 🧠 What I Learned

* Use `% 10` to extract the last digit of an integer
* Use `/ 10` to remove the last digit
* Use a `HashSet` to track previously seen states
* Detect cycles by checking whether a state has appeared before

### 🇨🇳 中文笔记

这道题需要不断把一个整数拆成每一位，并计算所有数字平方后的总和。

真正重要的地方不是计算本身，而是判断：

**如果数字永远不会变成 1，我们应该什么时候停止？**

解决方法是使用 `HashSet` 保存之前出现过的数字。

如果某个数字再次出现，就说明计算过程已经进入循环，因此它不可能成为 Happy Number。

通过这道题，我练习了整数拆位、`HashSet` 的使用，以及如何通过“重复状态”判断循环。

---

## 409. Longest Palindrome

### 💡 Key Idea

First count how many times each character appears.

Characters with an even frequency can be used completely in the palindrome.

For characters with an odd frequency, we can use the largest even number of them.

For example, if we have:

```text
aaaaa
```

there are five `a` characters.

Four of them can be placed symmetrically on both sides of the palindrome.

If at least one character has an odd frequency, one additional character can be placed in the center.

### 🧠 What I Learned

* Character frequency counting
* Basic use of hash tables
* Odd and even frequency patterns in palindromes
* Using counting techniques to simplify string problems

### 🇨🇳 中文笔记

这道题的核心是先统计每个字符出现的次数。

如果一个字符出现偶数次，那么这些字符全部都可以使用。

如果出现奇数次，则可以使用其中最大的偶数部分。

只要存在至少一个出现奇数次的字符，就可以额外拿一个字符放在回文字符串的正中心。

这道题让我进一步熟悉了字符计数，以及如何通过奇偶性来简化字符串问题。

---

# 💻 Language

Solutions in this repository are primarily written in:

```text
Java
```

目前这个仓库中的题目主要使用 Java 完成。

---

# 📈 Learning Progress

This repository will continue to grow as I progress through LeetCode.

My goal is not only to track how many problems I have solved, but also to see how my problem-solving approach develops over time.

I am starting with Java fundamentals, arrays, loops, and basic data structures, and gradually moving toward topics such as hash tables, two pointers, linked lists, trees, graphs, dynamic programming, and more.

I want this repository to show not only the final solutions, but also how my way of thinking improves over time.

### 🇨🇳 中文

这个仓库会随着我的 LeetCode 学习持续更新。

我希望未来回头看这个仓库时，不仅能够看到自己完成了多少道题，也能够看到自己的思考方式是如何逐渐变化的。

从 Java 基础、数组和循环开始，逐渐学习 HashSet、HashMap、双指针、链表、树、图、动态规划等更加复杂的数据结构和算法。

---

## 🚀 Keep Learning

```text
Solve → Understand → Record → Review → Improve
```

> Problem solving is not about memorizing solutions.
> It is about learning how to think.

刷题不是为了记住答案，而是为了逐渐学会如何思考。
