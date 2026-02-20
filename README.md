# Advanced Text Editor (JavaBasics_Task_143_V0.1)

## 📖 Description
This project demonstrates professional-grade text editing using `StringBuilder`. It covers the removal of specific fragments and the replacement of key terms, showcasing how to modify content efficiently without reallocating memory for new string objects.

## 📋 Requirements Compliance
- **Task**:
    1. Remove "love" from "I love Java!".
    2. Replace "Java" with "am programmer".
- **Mechanism**: Use `delete(int start, int end)` and `replace(int start, int end, String str)`.
- **Resulting Phrase**: "I am programmer!" (as per the surgery logic).

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
- **delete(2, 7)**: Removes 5 characters starting from index 2 up to index 7 (exclusive). This removes "люблю" and one space, keeping the sentence structure intact.
- **replace(start, end, "text")**: Replaces a specific range of characters with a new string. The length of the new string doesn't have to match the length of the replaced fragment.

## 📋 Expected result
```text
Updated phrase: I am programmer!
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

public class Solution {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("I love Java!");
        sb.delete(2, 7);
        sb.replace(2, 6, "am programmer");

        System.out.println("Updated phrase: " + sb.toString());
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
