# Scala3 方法缩进语法示例

## 简介

展示 Scala 3 的缩进语法特性，使代码更简洁易读。

## 基本原理

Scala 3 允许使用缩进代替大括号来定义方法体、lambda、if、try 等。

## 启动和使用

```bash
scala-cli run .
```

## 教程

### 方法定义

```scala
def greet(name: String): String =
  val prefix = "Hello"
  s"$prefix, $name!"
```

### Lambda 表达式

```scala
List(1, 2, 3).map { n =>
  val doubled = n * 2
  doubled
}
```

### If 表达式

```scala
if n > 0 then
  "positive"
else
  "negative"
```

### Try-Catch

```scala
try
  a / b
catch
  case e: Exception => "error"
```

## 关键代码详解

```scala
def calculate(a: Int, b: Int): Int =
  val sum = a + b
  val doubled = sum * 2
  finalValue
```
使用缩进定义多行方法体，不需要大括号。
